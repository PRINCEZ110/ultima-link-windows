package com.jieli.bluetooth.bean.settings.v0;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.utils.CHexConver;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class SDKMessage extends SettingFunction {
    public static final int CHIP_701N = 1;
    public static final int CHIP_707N = 2;
    public static final Parcelable.Creator<SDKMessage> CREATOR = new Parcelable.Creator<SDKMessage>() { // from class: com.jieli.bluetooth.bean.settings.v0.SDKMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SDKMessage createFromParcel(Parcel parcel) {
            return new SDKMessage(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SDKMessage[] newArray(int i3) {
            return new SDKMessage[i3];
        }
    };
    public static final int PRODUCT_COLOR_SCREEN = 1;
    public static final int PROJECT_CHARGING_CASE = 1;
    private int chip;
    private SDKConfigure configure;
    private int product;
    private int project;

    public SDKMessage(byte[] bArr) {
        super(bArr);
    }

    public int getChip() {
        return this.chip;
    }

    public SDKConfigure getConfigure() {
        return this.configure;
    }

    public int getProduct() {
        return this.product;
    }

    public int getProject() {
        return this.project;
    }

    public boolean isSupportGif() {
        SDKConfigure sDKConfigure = this.configure;
        return sDKConfigure != null && sDKConfigure.isSupportGif();
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int iByteToInt;
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getFunction() != 8) {
                return -1;
            }
            byte[] payload = getPayload();
            if (payload.length >= 6) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
                setProject(byteBufferWrap.getShort()).setProduct(byteBufferWrap.getShort()).setChip(byteBufferWrap.getShort());
                if (byteBufferWrap.hasRemaining() && byteBufferWrap.remaining() >= (iByteToInt = CHexConver.byteToInt(byteBufferWrap.get()))) {
                    byte[] bArr2 = new byte[iByteToInt];
                    byteBufferWrap.get(bArr2);
                    SDKConfigure sDKConfigure = new SDKConfigure();
                    sDKConfigure.parseData(bArr2);
                    setConfigure(sDKConfigure);
                }
            }
        }
        return data;
    }

    public SDKMessage setChip(int i3) {
        this.chip = i3;
        return this;
    }

    public SDKMessage setConfigure(SDKConfigure sDKConfigure) {
        this.configure = sDKConfigure;
        return this;
    }

    public SDKMessage setProduct(int i3) {
        this.product = i3;
        return this;
    }

    public SDKMessage setProject(int i3) {
        this.project = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData
    public String toString() {
        StringBuilder sb = new StringBuilder("SDKMessage{project=");
        sb.append(this.project);
        sb.append(", product=");
        sb.append(this.product);
        sb.append(", chip=");
        return n.k(sb, this.chip, '}');
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.project);
        parcel.writeInt(this.product);
        parcel.writeInt(this.chip);
        parcel.writeParcelable(this.configure, i3);
    }

    public SDKMessage() {
        super(8, 0, 0, new byte[0]);
    }

    public SDKMessage(Parcel parcel) {
        super(parcel);
        this.project = parcel.readInt();
        this.product = parcel.readInt();
        this.chip = parcel.readInt();
        this.configure = (SDKConfigure) parcel.readParcelable(SDKConfigure.class.getClassLoader());
    }
}
