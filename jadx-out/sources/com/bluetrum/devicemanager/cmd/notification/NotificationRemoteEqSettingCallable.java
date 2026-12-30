package com.bluetrum.devicemanager.cmd.notification;

import com.bluetrum.devicemanager.models.RemoteEqSetting;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class NotificationRemoteEqSettingCallable extends NotificationCallable<RemoteEqSetting> {
    public NotificationRemoteEqSettingCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public RemoteEqSetting call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length <= 2) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
        int i3 = byteBufferWrap.get();
        if (byteBufferWrap.remaining() != i3 + 1) {
            return null;
        }
        byte b3 = byteBufferWrap.get();
        byte[] bArr = new byte[i3];
        byteBufferWrap.get(bArr);
        return new RemoteEqSetting(b3, bArr);
    }
}
