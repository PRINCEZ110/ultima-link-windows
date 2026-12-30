package com.jieli.bluetooth.bean.device.voice;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class SceneDenoising extends VoiceFunc {
    public static final int MODE_BALANCE = 2;
    public static final int MODE_DEPTH = 3;
    public static final int MODE_MILD = 1;
    public static final int MODE_SMART = 0;
    private int mode;

    public SceneDenoising() {
        super(3);
    }

    public int getMode() {
        return this.mode;
    }

    @Override // com.jieli.bluetooth.bean.device.voice.VoiceFunc
    public void parseRawData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        setVersion(CHexConver.byteToInt(bArr[0]));
        if (getVersion() != 0 || bArr.length <= 1) {
            return;
        }
        setMode(CHexConver.byteToInt(bArr[1]));
    }

    public void setMode(int i3) {
        this.mode = i3;
    }

    @Override // com.jieli.bluetooth.bean.device.voice.VoiceFunc
    public byte[] toRawData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(getVersion());
        if (getVersion() == 0) {
            byteArrayOutputStream.write(this.mode);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SceneDenoising{version=");
        sb.append(getVersion());
        sb.append(", mode=");
        return n.k(sb, this.mode, '}');
    }
}
