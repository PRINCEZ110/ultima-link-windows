package com.jieli.bluetooth.bean.device.voice;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class SmartNoPick extends VoiceFunc {
    public static final int CLOSE_TIME_LONG = 3;
    public static final int CLOSE_TIME_NONE = 0;
    public static final int CLOSE_TIME_SHORT = 1;
    public static final int CLOSE_TIME_STANDARD = 2;
    public static final int SENSITIVITY_HIGH = 0;
    public static final int SENSITIVITY_LOW = 1;
    private int closeTime;
    private boolean isOn;
    private int op;
    private int sensitivity;

    public SmartNoPick() {
        super(2);
    }

    private void setOpByIndex(int i3) {
        if (getOp() == 0) {
            setOp(1 << i3);
        } else {
            setOp((1 << i3) | getOp());
        }
    }

    public int getCloseTime() {
        return this.closeTime;
    }

    public int getOp() {
        return this.op;
    }

    public int getSensitivity() {
        return this.sensitivity;
    }

    public boolean isOn() {
        return this.isOn;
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
        int iByteToInt = CHexConver.byteToInt(bArr[1]);
        if (iByteToInt == 0) {
            if (bArr.length > 2) {
                setOpByIndex(0);
                setOn(CHexConver.byteToInt(bArr[2]) == 1);
                return;
            }
            return;
        }
        if (iByteToInt == 1) {
            if (bArr.length > 2) {
                setOpByIndex(1);
                setSensitivity(CHexConver.byteToInt(bArr[2]));
                return;
            }
            return;
        }
        if (iByteToInt == 2) {
            if (bArr.length > 2) {
                setOpByIndex(2);
                setCloseTime(CHexConver.byteToInt(bArr[2]));
                return;
            }
            return;
        }
        if (iByteToInt == 255 && bArr.length > 4) {
            setOp(iByteToInt);
            setOn(CHexConver.byteToInt(bArr[2]) == 1);
            setSensitivity(CHexConver.byteToInt(bArr[3]));
            setCloseTime(CHexConver.byteToInt(bArr[4]));
        }
    }

    public void setCloseTime(int i3) {
        this.closeTime = i3;
        setOpByIndex(2);
    }

    public void setOn(boolean z4) {
        this.isOn = z4;
        setOpByIndex(0);
    }

    public void setOp(int i3) {
        this.op = i3;
    }

    public void setSensitivity(int i3) {
        this.sensitivity = i3;
        setOpByIndex(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.jieli.bluetooth.bean.device.voice.VoiceFunc
    public byte[] toRawData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(getVersion());
        if (getVersion() == 0) {
            int i3 = this.op;
            Object[] objArr = (i3 & 1) == 1;
            Object[] objArr2 = ((i3 >> 1) & 1) == 1;
            Object[] objArr3 = ((i3 >> 2) & 1) == 1;
            try {
                if (objArr == true && objArr2 == true && objArr3 == true) {
                    byteArrayOutputStream.write(255);
                    byteArrayOutputStream.write(new byte[]{CHexConver.intToByte(this.isOn ? 1 : 0), CHexConver.intToByte(this.sensitivity), CHexConver.intToByte(this.closeTime)});
                } else if (objArr == true) {
                    byteArrayOutputStream.write(0);
                    byteArrayOutputStream.write(this.isOn ? 1 : 0);
                } else if (objArr2 == true) {
                    byteArrayOutputStream.write(1);
                    byteArrayOutputStream.write(this.sensitivity);
                } else if (objArr3 != false) {
                    byteArrayOutputStream.write(2);
                    byteArrayOutputStream.write(this.closeTime);
                }
            } catch (IOException e7) {
                throw new RuntimeException(e7);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SmartNoPick{version=");
        sb.append(getVersion());
        sb.append(", isOn=");
        sb.append(this.isOn);
        sb.append(", sensitivity=");
        sb.append(this.sensitivity);
        sb.append(", closeTime=");
        return n.k(sb, this.closeTime, '}');
    }
}
