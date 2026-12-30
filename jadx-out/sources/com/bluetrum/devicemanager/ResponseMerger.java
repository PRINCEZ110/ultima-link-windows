package com.bluetrum.devicemanager;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.bluetrum.devicemanager.cmd.Notification;
import com.bluetrum.devicemanager.cmd.Response;
import java.io.ByteArrayOutputStream;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class ResponseMerger {
    private static final String TAG = "ResponseMerger";
    private byte currentCommand;
    private byte currentCommandType;
    private int expectedIndex;
    private final Handler payloadHandler;
    private final ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    private Integer totalFrame = null;

    public ResponseMerger(Handler handler) {
        this.payloadHandler = handler;
    }

    private void sendErrorMessage(int i3) {
        Message messageObtainMessage = this.payloadHandler.obtainMessage(2);
        messageObtainMessage.arg1 = i3;
        this.payloadHandler.sendMessage(messageObtainMessage);
    }

    private void sendNotificationMessage(Notification notification) {
        Message messageObtainMessage = this.payloadHandler.obtainMessage(1);
        messageObtainMessage.obj = notification;
        this.payloadHandler.sendMessage(messageObtainMessage);
    }

    private void sendResponseMessage(Response response) {
        Message messageObtainMessage = this.payloadHandler.obtainMessage(0);
        messageObtainMessage.obj = response;
        this.payloadHandler.sendMessage(messageObtainMessage);
    }

    public boolean merge(byte b3, byte b5, byte[] bArr, int i3, int i6) {
        Integer num = this.totalFrame;
        if (num == null) {
            if (i6 != 0) {
                Log.w(TAG, "Wrong seq number: Expected 0, but got " + i3);
                sendErrorMessage(3);
                return false;
            }
            this.totalFrame = Integer.valueOf(i3);
            this.currentCommand = b3;
            this.currentCommandType = b5;
            this.expectedIndex = 0;
        } else {
            if (this.currentCommand != b3 && this.currentCommandType != b5 && num.intValue() != i3) {
                Log.w(TAG, "Merge response packet error (cmd, cmdType, total): ".concat(String.format(Locale.getDefault(), "Expected (%d, %d, %d), but got (%d, %d, %d)", Byte.valueOf(this.currentCommand), Byte.valueOf(this.currentCommandType), this.totalFrame, Byte.valueOf(b3), Byte.valueOf(b5), Integer.valueOf(i3))));
                sendErrorMessage(4);
                reset();
                return false;
            }
            if (this.expectedIndex != i6) {
                Log.w(TAG, "Frame seq mismatch: Expected " + this.expectedIndex + " but got parameter " + i6);
                sendErrorMessage(5);
                reset();
                return false;
            }
        }
        this.buffer.write(bArr, 0, bArr.length);
        if (i6 != this.totalFrame.intValue() - 1) {
            this.expectedIndex++;
            return true;
        }
        if (b5 == 3) {
            sendNotificationMessage(new Notification(b3, this.buffer.toByteArray()));
        } else if (b5 == 2) {
            sendResponseMessage(new Response(b3, this.buffer.toByteArray()));
        }
        reset();
        return true;
    }

    public void reset() {
        this.buffer.reset();
        this.totalFrame = null;
        this.currentCommand = (byte) 0;
        this.currentCommandType = (byte) 0;
        this.expectedIndex = 0;
    }
}
