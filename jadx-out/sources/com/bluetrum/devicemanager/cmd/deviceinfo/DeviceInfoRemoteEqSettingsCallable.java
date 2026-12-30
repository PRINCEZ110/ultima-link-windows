package com.bluetrum.devicemanager.cmd.deviceinfo;

import com.bluetrum.devicemanager.models.RemoteEqSetting;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class DeviceInfoRemoteEqSettingsCallable extends DeviceInfoCallable<List<RemoteEqSetting>> {
    public DeviceInfoRemoteEqSettingsCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public List<RemoteEqSetting> call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length <= 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
        int i3 = byteBufferWrap.get();
        while (byteBufferWrap.remaining() >= i3 + 1) {
            byte b3 = byteBufferWrap.get();
            byte[] bArr = new byte[i3];
            byteBufferWrap.get(bArr);
            arrayList.add(new RemoteEqSetting(b3, bArr));
        }
        return arrayList;
    }
}
