package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class FunctionConfiguration implements IDataOp, Parcelable {
    public static final Parcelable.Creator<FunctionConfiguration> CREATOR = new Parcelable.Creator<FunctionConfiguration>() { // from class: com.jieli.bluetooth.bean.device.FunctionConfiguration.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FunctionConfiguration createFromParcel(Parcel parcel) {
            return new FunctionConfiguration(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FunctionConfiguration[] newArray(int i3) {
            return new FunctionConfiguration[i3];
        }
    };
    private int curFunction;
    private int functionMask;
    private boolean hideNetRadio;
    private boolean supportOfflineShow;
    private boolean supportSd0;
    private boolean supportSd1;
    private boolean supportUsb;

    public FunctionConfiguration() {
        this.supportUsb = true;
        this.supportSd0 = true;
        this.supportSd1 = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCurFunction() {
        return this.curFunction;
    }

    public int getFunctionMask() {
        return this.functionMask;
    }

    public boolean isHideNetRadio() {
        return this.hideNetRadio;
    }

    public boolean isSupportOfflineShow() {
        return this.supportOfflineShow;
    }

    public boolean isSupportSd0() {
        return this.supportSd0;
    }

    public boolean isSupportSd1() {
        return this.supportSd1;
    }

    public boolean isSupportUsb() {
        return this.supportUsb;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 5) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        setFunctionMask(byteBufferWrap.getInt()).setCurFunction(CHexConver.byteToInt(byteBufferWrap.get()));
        if (byteBufferWrap.hasRemaining()) {
            byte b3 = byteBufferWrap.get();
            setSupportOfflineShow(CHexConver.checkBitValue(b3, 0)).setSupportUsb(CHexConver.checkBitValue(b3, 1)).setSupportSd0(CHexConver.checkBitValue(b3, 2)).setSupportSd1(CHexConver.checkBitValue(b3, 3)).setHideNetRadio(CHexConver.checkBitValue(b3, 4));
        }
        return byteBufferWrap.position();
    }

    public FunctionConfiguration setCurFunction(int i3) {
        this.curFunction = i3;
        return this;
    }

    public FunctionConfiguration setFunctionMask(int i3) {
        this.functionMask = i3;
        return this;
    }

    public FunctionConfiguration setHideNetRadio(boolean z4) {
        this.hideNetRadio = z4;
        return this;
    }

    public FunctionConfiguration setSupportOfflineShow(boolean z4) {
        this.supportOfflineShow = z4;
        return this;
    }

    public FunctionConfiguration setSupportSd0(boolean z4) {
        this.supportSd0 = z4;
        return this;
    }

    public FunctionConfiguration setSupportSd1(boolean z4) {
        this.supportSd1 = z4;
        return this;
    }

    public FunctionConfiguration setSupportUsb(boolean z4) {
        this.supportUsb = z4;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.functionMask));
            byteArrayOutputStream.write(this.curFunction);
            byteArrayOutputStream.write(CHexConver.setBitValue(CHexConver.setBitValue(CHexConver.setBitValue(CHexConver.setBitValue(CHexConver.setBitValue((byte) 0, 0, this.supportOfflineShow), 1, this.supportUsb), 2, this.supportSd0), 3, this.supportSd1), 4, this.hideNetRadio));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FunctionConfiguration{functionMask=");
        sb.append(this.functionMask);
        sb.append(", curFunction=");
        sb.append(this.curFunction);
        sb.append(", supportOfflineShow=");
        sb.append(this.supportOfflineShow);
        sb.append(", supportUsb=");
        sb.append(this.supportUsb);
        sb.append(", supportSd0=");
        sb.append(this.supportSd0);
        sb.append(", supportSd1=");
        sb.append(this.supportSd1);
        sb.append(", hideNetRadio=");
        return n.n(sb, this.hideNetRadio, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.functionMask);
        parcel.writeInt(this.curFunction);
        parcel.writeByte(this.supportOfflineShow ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.supportUsb ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.supportSd0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.supportSd1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideNetRadio ? (byte) 1 : (byte) 0);
    }

    public FunctionConfiguration(Parcel parcel) {
        this.supportUsb = true;
        this.supportSd0 = true;
        this.supportSd1 = true;
        this.functionMask = parcel.readInt();
        this.curFunction = parcel.readInt();
        this.supportOfflineShow = parcel.readByte() != 0;
        this.supportUsb = parcel.readByte() != 0;
        this.supportSd0 = parcel.readByte() != 0;
        this.supportSd1 = parcel.readByte() != 0;
        this.hideNetRadio = parcel.readByte() != 0;
    }
}
