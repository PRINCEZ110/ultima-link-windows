package com.bluetrum.devicemanager;

import a3.n;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.bluetrum.utils.ParserUtils;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
class ResponseHandler {
    private static final int HEAD_SIZE = 5;
    static final int RESPONSE_TYPE_ERROR = 2;
    static final int RESPONSE_TYPE_NOTIFICATION = 1;
    static final int RESPONSE_TYPE_RESPONSE = 0;
    private static final String TAG = "ResponseHandler";
    private static final String THREAD_NAME_HANDLE_FRAME = "THREAD_NAME_HANDLE_FRAME";
    private byte expectedSeqNum = 0;
    private final Handler frameHandler;
    private final ResponseMerger merger;
    private final Handler payloadHandler;

    public ResponseHandler(Handler handler) {
        this.merger = new ResponseMerger(handler);
        this.payloadHandler = handler;
        HandlerThread handlerThread = new HandlerThread(THREAD_NAME_HANDLE_FRAME);
        handlerThread.start();
        this.frameHandler = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleFrameData$0(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        while (byteBufferWrap.remaining() >= 5) {
            byte b3 = byteBufferWrap.get();
            byte b5 = (byte) (b3 & 15);
            ParserUtils.getBitValue(b3, 7);
            if (b5 != this.expectedSeqNum) {
                Log.w(TAG, "Frame seq mismatch: Expected " + ((int) this.expectedSeqNum) + " but got " + ((int) b5));
                sendErrorMessage(0);
            }
            this.expectedSeqNum = (byte) ((b5 + 1) & 15);
            byte b7 = byteBufferWrap.get();
            byte b8 = byteBufferWrap.get();
            byte b9 = byteBufferWrap.get();
            byte b10 = (byte) (b9 & 15);
            byte b11 = (byte) (((b9 >> 4) & 15) + 1);
            int i3 = byteBufferWrap.get() & 255;
            if (byteBufferWrap.remaining() < i3) {
                String str = TAG;
                StringBuilder sbP = n.p(i3, "The length of payload mismatch: Expected ", " but got ");
                sbP.append(byteBufferWrap.remaining());
                Log.w(str, sbP.toString());
                sendErrorMessage(2);
                return;
            }
            byte[] bArr2 = new byte[i3];
            byteBufferWrap.get(bArr2);
            this.merger.merge(b7, b8, bArr2, b11, b10);
            if (byteBufferWrap.remaining() == 0) {
                return;
            }
        }
        Log.w(TAG, "The length of received data is too short, " + byteBufferWrap.remaining());
        sendErrorMessage(1);
    }

    private void sendErrorMessage(int i3) {
        Message messageObtainMessage = this.payloadHandler.obtainMessage(2);
        messageObtainMessage.arg1 = i3;
        this.payloadHandler.sendMessage(messageObtainMessage);
    }

    public void handleFrameData(byte[] bArr) {
        this.frameHandler.post(new d(4, this, bArr));
    }

    public void reset() {
        this.expectedSeqNum = (byte) 0;
        this.merger.reset();
    }
}
