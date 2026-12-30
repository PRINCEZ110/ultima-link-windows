package com.jieli.bluetooth.bean.tone;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ToneInfo implements IDataOp, Parcelable {
    public static final Parcelable.Creator<ToneInfo> CREATOR = new Parcelable.Creator<ToneInfo>() { // from class: com.jieli.bluetooth.bean.tone.ToneInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ToneInfo createFromParcel(Parcel parcel) {
            return new ToneInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ToneInfo[] newArray(int i3) {
            return new ToneInfo[i3];
        }
    };
    private int index;
    private int length;
    private String name;
    private String nickname;
    private int offset;

    public ToneInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getIndex() {
        return this.index;
    }

    public int getLength() {
        return this.length;
    }

    public String getName() {
        return this.name;
    }

    public String getNickname() {
        return this.nickname;
    }

    public int getOffset() {
        return this.offset;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 11) {
            return 0;
        }
        this.index = CHexConver.byteToInt(bArr[0]);
        this.offset = CHexConver.bytesToInt(bArr, 1, 4);
        this.length = CHexConver.bytesToInt(bArr, 5, 4);
        int iByteToInt = CHexConver.byteToInt(bArr[9]);
        int i3 = iByteToInt + 10;
        if (i3 <= bArr.length) {
            try {
                this.name = new String(bArr, 10, iByteToInt).trim();
            } catch (Exception e7) {
                e7.printStackTrace();
                i3 = 10;
            }
        } else {
            i3 = 10;
        }
        if (i3 >= bArr.length) {
            return i3;
        }
        int iByteToInt2 = CHexConver.byteToInt(bArr[i3]);
        int i6 = i3 + 1;
        int i7 = i6 + iByteToInt2;
        if (i7 > bArr.length) {
            return i6;
        }
        try {
            this.nickname = new String(bArr, i6, iByteToInt2).trim();
            return i7;
        } catch (Exception e8) {
            e8.printStackTrace();
            return i6;
        }
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.index);
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.offset));
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.length));
            String str = this.name;
            int length = 0;
            int length2 = str == null ? 0 : str.getBytes().length;
            byteArrayOutputStream.write(length2);
            if (length2 > 0) {
                byteArrayOutputStream.write(this.name.getBytes());
            }
            String str2 = this.nickname;
            if (str2 != null) {
                length = str2.getBytes().length;
            }
            if (length > 0) {
                byteArrayOutputStream.write(this.nickname.getBytes());
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ToneInfo{index=");
        sb.append(this.index);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", length=");
        sb.append(this.length);
        sb.append(", name='");
        sb.append(this.name);
        sb.append("', nickname='");
        return n.m(sb, this.nickname, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.index);
        parcel.writeInt(this.offset);
        parcel.writeInt(this.length);
        parcel.writeString(this.name);
        parcel.writeString(this.nickname);
    }

    public ToneInfo(int i3, int i6, int i7, String str, String str2) {
        this.index = i3;
        this.offset = i6;
        this.length = i7;
        this.name = str;
        this.nickname = str2;
    }

    public ToneInfo(Parcel parcel) {
        this.index = parcel.readInt();
        this.offset = parcel.readInt();
        this.length = parcel.readInt();
        this.name = parcel.readString();
        this.nickname = parcel.readString();
    }
}
