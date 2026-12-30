package com.bluetrum.fota;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.bluetrum.devicemanager.DeviceCommManager;
import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.fota.cmd.request.OtaInfoRequest;
import com.bluetrum.utils.CryptoUtils;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class OtaManager implements DeviceCommManager.NotificationCallback<Byte> {
    private static final int DEFAULT_TIMEOUT = 10000;
    private static final int MAX_RETRY_COUNT = 10;
    private static final String TAG = "OtaManager";
    private static final int UNDEFINED_FIRMWARE_VERSION = -1;
    protected boolean allowedUpdate;
    protected OtaDataProvider dataProvider;
    private final EventListener eventListener;
    protected boolean isUpdatePause;
    protected boolean isUpdating;
    protected int otaDataSize;
    private final RequestDelegate requestDelegate;
    private RetryCallback retryCallback;
    protected int firmwareVersion = -1;
    protected byte[] hashData = new byte[0];
    private int maxRetryCount = 10;
    private int retryCount = 0;
    private final Handler timeoutHandler = new Handler(Looper.getMainLooper());
    private final Handler notifyHandler = new Handler(Looper.getMainLooper());
    protected OtaRequestGenerator requestGenerator = new OtaRequestGenerator();

    public interface EventListener {
        void onOtaAllowUpdate(boolean z4);

        void onOtaContinue();

        void onOtaError(int i3);

        void onOtaFinish();

        void onOtaPause();

        void onOtaProgress(int i3);

        void onOtaStart();
    }

    public interface RequestDelegate {
        void sendRequest(Request request);

        void sendRequest(Request request, DeviceCommManager.RequestCallback requestCallback);
    }

    public interface RetryCallback {
        default void afterRetryCallback() {
        }

        default void beforeRetryCallback() {
        }
    }

    public OtaManager(RequestDelegate requestDelegate, EventListener eventListener) {
        this.requestDelegate = requestDelegate;
        this.eventListener = eventListener;
    }

    private void cancelTimeout() {
        this.timeoutHandler.removeCallbacksAndMessages(null);
    }

    private byte[] getHash(byte[] bArr) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byte[] md5 = CryptoUtils.getMD5(bArr);
        if (md5 != null) {
            byteBufferAllocate.put(md5, 0, 4);
        } else {
            byteBufferAllocate.putInt(-1);
        }
        return byteBufferAllocate.array();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTimeout() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRetrying() {
        return this.retryCount != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyAllowUpdate$0(boolean z4) {
        this.eventListener.onOtaAllowUpdate(z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyOnError$2(int i3) {
        this.eventListener.onOtaError(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyOnProgress$1(int i3) {
        this.eventListener.onOtaProgress(i3);
    }

    private boolean needRetryOnState(int i3) {
        if (i3 != 64 && i3 != 65) {
            return false;
        }
        int i6 = this.retryCount + 1;
        this.retryCount = i6;
        return i6 <= this.maxRetryCount;
    }

    private void retryUpdate() {
        RetryCallback retryCallback = this.retryCallback;
        if (retryCallback != null) {
            retryCallback.beforeRetryCallback();
        }
        prepareToUpdate();
        RetryCallback retryCallback2 = this.retryCallback;
        if (retryCallback2 != null) {
            retryCallback2.afterRetryCallback();
        }
    }

    private void sendRequest(Request request) {
        RequestDelegate requestDelegate = this.requestDelegate;
        if (requestDelegate != null) {
            requestDelegate.sendRequest(request);
        }
    }

    public boolean canSendNow() {
        return !this.dataProvider.isBlockSentFinish();
    }

    public void cancelOTA() {
        if (isUpdating()) {
            reset();
        }
    }

    public void doSendData() {
        while (canSendNow() && isUpdating()) {
            sendOtaDataOnce();
        }
        OtaDataProvider otaDataProvider = this.dataProvider;
        if (otaDataProvider == null || !otaDataProvider.isBlockSentFinish()) {
            return;
        }
        this.timeoutHandler.postDelayed(new a0.a(7, this), JL_BluetoothManager.f5191i);
    }

    public int getStartAddress() {
        return this.dataProvider.getStartAddress();
    }

    public boolean isReadyToUpdate() {
        return this.dataProvider != null && this.allowedUpdate;
    }

    public boolean isUpdating() {
        return this.isUpdating;
    }

    public void notifyAllowUpdate(boolean z4) {
        this.notifyHandler.post(new c(this, 0, z4));
    }

    public void notifyOnContinue() {
        Handler handler = this.notifyHandler;
        EventListener eventListener = this.eventListener;
        Objects.requireNonNull(eventListener);
        handler.post(new a(eventListener, 2));
    }

    public void notifyOnError(int i3) {
        this.notifyHandler.post(new b(this, i3, 1));
    }

    public void notifyOnFinish() {
        Handler handler = this.notifyHandler;
        EventListener eventListener = this.eventListener;
        Objects.requireNonNull(eventListener);
        handler.post(new a(eventListener, 3));
    }

    public void notifyOnPause() {
        Handler handler = this.notifyHandler;
        EventListener eventListener = this.eventListener;
        Objects.requireNonNull(eventListener);
        handler.post(new a(eventListener, 1));
    }

    public void notifyOnProgress(int i3) {
        this.notifyHandler.post(new b(this, i3, 0));
    }

    public void notifyOnStart() {
        Handler handler = this.notifyHandler;
        EventListener eventListener = this.eventListener;
        Objects.requireNonNull(eventListener);
        handler.post(new a(eventListener, 0));
    }

    public void prepareToUpdate() {
        if (this.dataProvider != null) {
            requireOtaInfo();
        }
    }

    public void requireOtaInfo() {
        sendRequest(new OtaInfoRequest(this.firmwareVersion, this.hashData, this.otaDataSize), new DeviceCommManager.RequestCallback() { // from class: com.bluetrum.fota.OtaManager.1
            @Override // com.bluetrum.devicemanager.DeviceCommManager.RequestCallback
            public void onComplete(Request request, Object obj) {
                if (obj != null) {
                    OtaInfo otaInfo = (OtaInfo) obj;
                    int startAddress = otaInfo.getStartAddress();
                    int blockSize = otaInfo.getBlockSize();
                    boolean zIsAllowUpdate = otaInfo.isAllowUpdate();
                    Log.v(OtaManager.TAG, "startAddr = " + startAddress + ", blockSize = " + blockSize + ", allowUpdate = " + zIsAllowUpdate);
                    OtaManager.this.dataProvider.setStartAddress(startAddress);
                    OtaManager.this.dataProvider.setBlockSize(blockSize);
                    OtaManager otaManager = OtaManager.this;
                    otaManager.allowedUpdate = zIsAllowUpdate;
                    if (otaManager.isRetrying()) {
                        OtaManager.this.startOTA();
                        return;
                    }
                    OtaManager otaManager2 = OtaManager.this;
                    if (!otaManager2.isUpdatePause) {
                        otaManager2.notifyAllowUpdate(zIsAllowUpdate);
                    } else {
                        otaManager2.isUpdatePause = false;
                        otaManager2.startOTA();
                    }
                }
            }

            @Override // com.bluetrum.devicemanager.DeviceCommManager.RequestCallback
            public void onTimeout(Request request) {
            }
        });
    }

    public void reset() {
        this.allowedUpdate = false;
        this.isUpdating = false;
        this.isUpdatePause = false;
        cancelTimeout();
    }

    public void sendBlock() {
        sendOtaStart();
        doSendData();
    }

    public void sendOtaData() {
        sendRequest(this.requestGenerator.getOtaSendDataRequest());
        notifyOnProgress(this.dataProvider.getProgress());
    }

    public void sendOtaDataOnce() {
        sendOtaData();
    }

    public void sendOtaStart() {
        sendRequest(this.requestGenerator.getOtaStartRequest());
        notifyOnProgress(this.dataProvider.getProgress());
    }

    public void setBlockSize(int i3) {
        this.dataProvider.setBlockSize(i3);
    }

    public void setFirmwareVersion(int i3) {
        this.firmwareVersion = i3;
    }

    public void setHashData(byte[] bArr) {
        this.hashData = bArr;
    }

    public void setMaxRetryCount(int i3) {
        this.maxRetryCount = i3;
    }

    public void setOtaData(byte[] bArr) {
        OtaDataProvider otaDataProvider = new OtaDataProvider(bArr);
        this.dataProvider = otaDataProvider;
        this.requestGenerator.setDataProvider(otaDataProvider);
        this.hashData = getHash(bArr);
        this.otaDataSize = bArr.length;
    }

    public void setPacketSize(int i3) {
        this.dataProvider.setPacketSize(i3);
    }

    public void setRetryCallback(RetryCallback retryCallback) {
        this.retryCallback = retryCallback;
    }

    public void setStartAddress(int i3) {
        this.dataProvider.setStartAddress(i3);
    }

    public void startOTA() {
        if (isReadyToUpdate()) {
            this.isUpdating = true;
            notifyOnStart();
            sendBlock();
        }
    }

    @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
    public void onReceiveNotification(Byte b3) {
        Log.v(TAG, "OTA state = " + b3);
        byte bByteValue = b3.byteValue();
        if (bByteValue == -3) {
            cancelTimeout();
            this.allowedUpdate = false;
            this.isUpdating = false;
            this.isUpdatePause = true;
            notifyOnPause();
            return;
        }
        if (bByteValue == -2) {
            notifyOnContinue();
            prepareToUpdate();
            return;
        }
        if (bByteValue == -1) {
            cancelTimeout();
            notifyOnFinish();
            return;
        }
        if (bByteValue == 0) {
            cancelTimeout();
            if (this.isUpdatePause || this.dataProvider.isAllDataSent()) {
                return;
            }
            sendBlock();
            return;
        }
        this.isUpdating = false;
        reset();
        if (needRetryOnState(b3.byteValue())) {
            retryUpdate();
        } else {
            notifyOnError(b3.byteValue());
        }
    }

    private void sendRequest(Request request, DeviceCommManager.RequestCallback requestCallback) {
        RequestDelegate requestDelegate = this.requestDelegate;
        if (requestDelegate != null) {
            requestDelegate.sendRequest(request, requestCallback);
        }
    }
}
