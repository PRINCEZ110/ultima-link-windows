package com.bluetrum.devicemanager;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.bluetrum.devicemanager.cmd.Notification;
import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.devicemanager.cmd.Response;
import com.bluetrum.devicemanager.cmd.payloadhandler.PayloadHandler;
import com.bluetrum.utils.ThreadUtils;
import java.nio.ByteBuffer;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public class DeviceCommManager {
    public static final int RESPONSE_ERROR_BAD_PAYLOAD_LENGTH = 2;
    public static final int RESPONSE_ERROR_PACKET_INFO_MISMATCH = 4;
    public static final int RESPONSE_ERROR_PAYLOAD_TOO_SMALL = 1;
    public static final int RESPONSE_ERROR_SEQ_NUMBER_NOT_FROM_ZERO = 3;
    public static final int RESPONSE_ERROR_WRONG_FRAME_SEQ_NUMBER = 5;
    public static final int RESPONSE_ERROR_WRONG_SEQ_NUMBER = 0;
    private static final String TAG = "DeviceCommManager";
    private static final String THREAD_NAME_RECEIVE_RESPONSE = "THREAD_NAME_RECEIVE_RESPONSE";
    private static final String THREAD_NAME_TIMEOUT = "THREAD_NAME_TIMEOUT";
    private DeviceCommDelegate commDelegate;
    private DeviceResponseErrorHandler responseErrorHandler;
    private final ResponseHandler responseHandler;
    private final Handler timeoutHandler;
    private final Deque<Request> requestQueue = new LinkedBlockingDeque();
    private Request currentRequest = null;
    private final Map<Request, RequestCallback> requestCallbackMap = new LinkedHashMap();
    private final Map<Request, Runnable> timeoutMap = new HashMap();
    private final Map<Byte, Class<? extends PayloadHandler<?>>> responseCallableCreatorMap = new HashMap();
    private final Map<Byte, Class<? extends PayloadHandler<?>>> notificationCallableCreatorMap = new HashMap();
    private final Map<Byte, NotificationCallback<?>> notificationCallbackMap = new HashMap();
    private final Map<Byte, Class<? extends PayloadHandler<?>>> deviceInfoCallableCreatorMap = new HashMap();
    private final Map<Byte, DeviceInfoCallback<?>> deviceInfoCallbackMap = new HashMap();
    private final RequestHandler requestHandler = new RequestHandler();

    public interface DeviceCommDelegate {
        void sendRequestData(byte[] bArr);
    }

    public interface DeviceInfoCallback<T> {
        void onReceiveInfo(T t6);
    }

    public interface DeviceResponseErrorHandler {
        void onError(int i3);
    }

    public interface NotificationCallback<T> {
        void onReceiveNotification(T t6);
    }

    public interface RequestCallback {
        void onComplete(Request request, Object obj);

        void onTimeout(Request request);
    }

    public DeviceCommManager() {
        HandlerThread handlerThread = new HandlerThread(THREAD_NAME_RECEIVE_RESPONSE);
        handlerThread.start();
        this.responseHandler = new ResponseHandler(new Handler(handlerThread.getLooper(), new g(0, this)));
        HandlerThread handlerThread2 = new HandlerThread(THREAD_NAME_TIMEOUT);
        handlerThread2.start();
        this.timeoutHandler = new Handler(handlerThread2.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleResponseMessage(Message message) {
        int i3 = message.what;
        if (i3 == 0) {
            onReceiveResponse((Response) message.obj);
            return true;
        }
        if (i3 == 1) {
            onReceiveNotification((Notification) message.obj);
            return true;
        }
        if (i3 != 2) {
            return false;
        }
        onError(message.arg1);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onReceiveResponse$6(Response response, Map.Entry entry) {
        return ((Request) entry.getKey()).getCommand() == response.getCommand();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processDeviceInfo$3(PayloadHandler payloadHandler, Object obj) {
        try {
            int i3 = 7;
            ThreadUtils.postOnMainThread(new d(i3, (DeviceInfoCallback) obj, ThreadUtils.postOnBackgroundThread(payloadHandler).get()));
        } catch (Exception e7) {
            Log.w(TAG, "Device info parse error", e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processNotification$5(PayloadHandler payloadHandler, Object obj) {
        try {
            int i3 = 5;
            ThreadUtils.postOnMainThread(new d(i3, (NotificationCallback) obj, ThreadUtils.postOnBackgroundThread(payloadHandler).get()));
        } catch (Exception e7) {
            Log.w(TAG, "Notification parse error", e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendRequest$1(Request request, RequestCallback requestCallback) {
        this.currentRequest = null;
        nextRequest();
        this.requestCallbackMap.remove(request);
        this.timeoutMap.remove(request);
        ThreadUtils.postOnMainThread(new d(6, requestCallback, request));
    }

    private void nextRequest() {
        Request requestPollFirst;
        if (this.currentRequest != null || (requestPollFirst = this.requestQueue.pollFirst()) == null) {
            return;
        }
        if (requestPollFirst.withResponse()) {
            this.currentRequest = requestPollFirst;
        }
        Deque<byte[]> dequeHandleRequest = this.requestHandler.handleRequest(requestPollFirst);
        while (true) {
            byte[] bArrPollFirst = dequeHandleRequest.pollFirst();
            if (bArrPollFirst == null) {
                return;
            }
            DeviceCommDelegate deviceCommDelegate = this.commDelegate;
            if (deviceCommDelegate != null) {
                deviceCommDelegate.sendRequestData(bArrPollFirst);
            }
        }
    }

    private void onError(int i3) {
        DeviceResponseErrorHandler deviceResponseErrorHandler = this.responseErrorHandler;
        if (deviceResponseErrorHandler != null) {
            deviceResponseErrorHandler.onError(i3);
        }
    }

    private void onReceiveNotification(Notification notification) {
        byte command = notification.getCommand();
        byte[] payload = notification.getPayload();
        if (command == 40) {
            processNotificationData(payload);
        } else {
            processNotification(command, payload);
        }
    }

    private void onReceiveResponse(final Response response) {
        RequestCallback requestCallbackRemove;
        Class<? extends PayloadHandler<?>> cls;
        Runnable runnableRemove;
        this.currentRequest = null;
        nextRequest();
        Request request = (Request) this.requestCallbackMap.entrySet().stream().filter(new Predicate() { // from class: com.bluetrum.devicemanager.h
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DeviceCommManager.lambda$onReceiveResponse$6(response, (Map.Entry) obj);
            }
        }).findFirst().map(new i()).orElse(null);
        if (request != null && (runnableRemove = this.timeoutMap.remove(request)) != null) {
            this.timeoutHandler.removeCallbacks(runnableRemove);
        }
        byte command = response.getCommand();
        byte[] payload = response.getPayload();
        if (command == 39) {
            if (request != null) {
                this.requestCallbackMap.remove(request);
            }
            processDeviceInfoData(payload);
        } else {
            if (request == null || (requestCallbackRemove = this.requestCallbackMap.remove(request)) == null || (cls = this.responseCallableCreatorMap.get(Byte.valueOf(command))) == null) {
                return;
            }
            try {
                try {
                    ThreadUtils.postOnMainThread(new a(requestCallbackRemove, request, ThreadUtils.postOnBackgroundThread(cls.getDeclaredConstructor(byte[].class).newInstance(payload)).get(), 2));
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            } catch (Exception e8) {
                e8.printStackTrace();
            }
        }
    }

    public void cancelAllRequests() {
        while (true) {
            Request requestPollFirst = this.requestQueue.pollFirst();
            if (requestPollFirst == null) {
                return;
            }
            this.timeoutMap.remove(requestPollFirst);
            this.requestCallbackMap.remove(requestPollFirst);
        }
    }

    public boolean cancelRequest(Request request) {
        if (!this.requestQueue.remove(request)) {
            return false;
        }
        this.timeoutMap.remove(request);
        this.requestCallbackMap.remove(request);
        return true;
    }

    public int getMaxPayloadSize() {
        return this.requestHandler.getMaxPayloadSize();
    }

    public void handleData(byte[] bArr) {
        this.responseHandler.handleFrameData(bArr);
    }

    public void processDeviceInfo(byte b3, byte[] bArr) {
        Class<? extends PayloadHandler<?>> cls;
        DeviceInfoCallback<?> deviceInfoCallback;
        synchronized (this) {
            cls = this.deviceInfoCallableCreatorMap.get(Byte.valueOf(b3));
            deviceInfoCallback = this.deviceInfoCallbackMap.get(Byte.valueOf(b3));
        }
        if (cls == null || deviceInfoCallback == null) {
            return;
        }
        try {
            ThreadUtils.postOnBackgroundThread(new f(cls.getDeclaredConstructor(byte[].class).newInstance(bArr), deviceInfoCallback, 0)).get();
        } catch (Exception e7) {
            Log.w(TAG, "DeviceInfoCallback<?> error", e7);
        }
    }

    public void processDeviceInfoData(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        while (byteBufferWrap.remaining() >= 2) {
            byte b3 = byteBufferWrap.get();
            int i3 = byteBufferWrap.get();
            if (i3 <= byteBufferWrap.remaining()) {
                byte[] bArr2 = new byte[i3];
                byteBufferWrap.get(bArr2);
                processDeviceInfo(b3, bArr2);
            }
        }
    }

    public void processNotification(byte b3, byte[] bArr) {
        Class<? extends PayloadHandler<?>> cls;
        NotificationCallback<?> notificationCallback;
        synchronized (this) {
            cls = this.notificationCallableCreatorMap.get(Byte.valueOf(b3));
            notificationCallback = this.notificationCallbackMap.get(Byte.valueOf(b3));
        }
        if (cls == null || notificationCallback == null) {
            return;
        }
        try {
            ThreadUtils.postOnBackgroundThread(new f(cls.getDeclaredConstructor(byte[].class).newInstance(bArr), notificationCallback, 1)).get();
        } catch (Exception e7) {
            Log.w(TAG, "NotificationCallable<?> error", e7);
        }
    }

    public void processNotificationData(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        while (byteBufferWrap.remaining() >= 2) {
            byte b3 = byteBufferWrap.get();
            int i3 = byteBufferWrap.get();
            if (i3 <= byteBufferWrap.remaining()) {
                byte[] bArr2 = new byte[i3];
                byteBufferWrap.get(bArr2);
                processNotification(b3, bArr2);
            }
        }
    }

    public <T> void registerDeviceInfoCallback(byte b3, Class<? extends PayloadHandler<T>> cls, DeviceInfoCallback<T> deviceInfoCallback) {
        synchronized (this) {
            this.deviceInfoCallableCreatorMap.put(Byte.valueOf(b3), cls);
            this.deviceInfoCallbackMap.put(Byte.valueOf(b3), deviceInfoCallback);
        }
    }

    public <T> void registerNotificationCallback(byte b3, Class<? extends PayloadHandler<T>> cls, NotificationCallback<T> notificationCallback) {
        synchronized (this) {
            this.notificationCallableCreatorMap.put(Byte.valueOf(b3), cls);
            this.notificationCallbackMap.put(Byte.valueOf(b3), notificationCallback);
        }
    }

    public void registerResponseCallable(byte b3, Class<? extends PayloadHandler<?>> cls) {
        this.responseCallableCreatorMap.put(Byte.valueOf(b3), cls);
    }

    public void registerResponseCallables(Map<Byte, Class<? extends PayloadHandler<?>>> map) {
        this.responseCallableCreatorMap.putAll(map);
    }

    public void reset() {
        cancelAllRequests();
        this.currentRequest = null;
        this.requestHandler.reset();
        this.responseHandler.reset();
    }

    public void sendRequest(Request request) {
        sendRequest(request, null);
    }

    public void setCommDelegate(DeviceCommDelegate deviceCommDelegate) {
        this.commDelegate = deviceCommDelegate;
    }

    public void setMaxPacketSize(int i3) {
        this.requestHandler.setMaxPacketSize(i3);
    }

    public void setResponseErrorHandler(DeviceResponseErrorHandler deviceResponseErrorHandler) {
        this.responseErrorHandler = deviceResponseErrorHandler;
    }

    public void unregisterDeviceInfoCallback(byte b3) {
        synchronized (this) {
            this.deviceInfoCallableCreatorMap.remove(Byte.valueOf(b3));
            this.deviceInfoCallbackMap.remove(Byte.valueOf(b3));
        }
    }

    public void unregisterNotificationCallback(byte b3) {
        synchronized (this) {
            this.notificationCallableCreatorMap.remove(Byte.valueOf(b3));
            this.notificationCallbackMap.remove(Byte.valueOf(b3));
        }
    }

    public void unregisterResponseCallable(byte b3) {
        this.responseCallableCreatorMap.remove(Byte.valueOf(b3));
    }

    public void sendRequest(Request request, RequestCallback requestCallback) {
        if (requestCallback != null) {
            this.requestCallbackMap.put(request, requestCallback);
            a aVar = new a(this, request, requestCallback, 3);
            this.timeoutMap.put(request, aVar);
            this.timeoutHandler.postDelayed(aVar, request.getTimeout());
        }
        this.requestQueue.add(request);
        nextRequest();
    }
}
