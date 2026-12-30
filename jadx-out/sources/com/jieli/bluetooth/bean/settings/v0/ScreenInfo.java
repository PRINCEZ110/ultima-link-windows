package com.jieli.bluetooth.bean.settings.v0;

import a3.n;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.utils.CHexConver;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ScreenInfo extends SettingFunction {
    public static final Parcelable.Creator<ScreenInfo> CREATOR = new Parcelable.Creator<ScreenInfo>() { // from class: com.jieli.bluetooth.bean.settings.v0.ScreenInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScreenInfo createFromParcel(Parcel parcel) {
            return new ScreenInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScreenInfo[] newArray(int i3) {
            return new ScreenInfo[i3];
        }
    };
    public static final int SHAPE_CIRCULAR = 1;
    public static final int SHAPE_RECTANGLE = 2;
    public static final int SHAPE_ROUNDED_RECTANGLE = 3;
    private int color;
    private int height;
    private int radius;
    private int shape;
    private int width;

    public ScreenInfo(byte[] bArr) {
        super(bArr);
    }

    public static int argb(byte b3, byte b5, byte b7, byte b8) {
        return Color.argb(b3 & 255, b5 & 255, b7 & 255, b8 & 255);
    }

    public static byte[] int2Argb(int i3) {
        return CHexConver.intToBigBytes(i3);
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getColor() {
        return this.color;
    }

    public int getHeight() {
        return this.height;
    }

    public int getRadius() {
        return this.radius;
    }

    public int getShape() {
        return this.shape;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isCircular() {
        int i3 = this.shape;
        return i3 <= 0 || i3 == 1;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            byte[] payload = getPayload();
            if (payload.length >= 7) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
                this.shape = CHexConver.byteToInt(byteBufferWrap.get());
                this.radius = byteBufferWrap.getShort();
                byte[] bArr2 = new byte[4];
                ByteBuffer byteBuffer = byteBufferWrap.get(bArr2);
                this.color = argb(bArr2[0], bArr2[1], bArr2[2], bArr2[3]);
                if (byteBuffer.remaining() >= 2) {
                    this.width = byteBuffer.getShort();
                }
                if (byteBuffer.remaining() >= 2) {
                    this.height = byteBuffer.getShort();
                }
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData
    public String toString() {
        StringBuilder sb = new StringBuilder("ScreenInfo{shape=");
        sb.append(this.shape);
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        return n.k(sb, this.height, '}');
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.shape);
        parcel.writeInt(this.radius);
        parcel.writeInt(this.color);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
    }

    public ScreenInfo() {
        super(7, 0, 0, new byte[0]);
    }

    public ScreenInfo(Parcel parcel) {
        super(parcel);
        this.shape = parcel.readInt();
        this.radius = parcel.readInt();
        this.color = parcel.readInt();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
    }
}
