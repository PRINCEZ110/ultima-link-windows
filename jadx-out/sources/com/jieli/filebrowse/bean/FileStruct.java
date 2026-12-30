package com.jieli.filebrowse.bean;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class FileStruct implements IDataOp, Parcelable {
    public static final Parcelable.Creator<FileStruct> CREATOR = new Parcelable.Creator<FileStruct>() { // from class: com.jieli.filebrowse.bean.FileStruct.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FileStruct createFromParcel(Parcel parcel) {
            return new FileStruct(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FileStruct[] newArray(int i3) {
            return new FileStruct[i3];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6082e;
    public byte f;

    public FileStruct() {
        this.f6079b = true;
        this.f6080c = 0;
        this.f6081d = 1;
        this.f6082e = "";
    }

    public static int parseFileStruct(byte[] bArr, int i3, List<FileStruct> list) {
        if (bArr.length - i3 < 8) {
            return 0;
        }
        while (i3 < bArr.length) {
            int length = bArr.length - i3;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, i3, bArr2, 0, length);
            FileStruct fileStruct = new FileStruct();
            int data = fileStruct.parseData(bArr2);
            if (data <= 0) {
                break;
            }
            list.add(fileStruct);
            i3 += data;
        }
        return i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            FileStruct fileStruct = (FileStruct) obj;
            if (this.f6078a == fileStruct.f6078a && this.f6080c == fileStruct.f6080c && this.f == fileStruct.f) {
                return true;
            }
        }
        return false;
    }

    public int getCluster() {
        return this.f6080c;
    }

    public byte getDevIndex() {
        return this.f;
    }

    public int getFileNum() {
        return this.f6081d;
    }

    public String getName() {
        return this.f6082e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f6078a), Integer.valueOf(this.f6080c), Byte.valueOf(this.f));
    }

    public boolean isFile() {
        return this.f6078a;
    }

    public boolean isUnicode() {
        return this.f6079b;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 8) {
            return 0;
        }
        byte b3 = bArr[0];
        this.f6078a = CHexConver.checkBitValue(b3, 0);
        this.f6079b = !CHexConver.checkBitValue(b3, 1);
        this.f = (byte) ((b3 & 124) >> 2);
        this.f6080c = CHexConver.bytesToInt(bArr, 1, 4);
        this.f6081d = CHexConver.bytesToInt(bArr, 5, 2);
        byte b5 = bArr[7];
        int i3 = b5 + 8;
        if (i3 <= bArr.length) {
            try {
                this.f6082e = new String(bArr, 8, b5, this.f6079b ? "utf-16le" : "gbk");
                return i3;
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        return 8;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write((byte) (CHexConver.setBitValue(CHexConver.setBitValue((byte) 0, 0, this.f6078a), 1, !this.f6079b) | ((byte) (this.f << 2))));
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.f6080c));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.f6081d));
            byte[] bytes = this.f6082e.getBytes(this.f6079b ? "utf-16le" : "gbk");
            byteArrayOutputStream.write(bytes.length);
            byteArrayOutputStream.write(bytes);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FileStruct{file=");
        sb.append(this.f6078a);
        sb.append(", isUnicode=");
        sb.append(this.f6079b);
        sb.append(", cluster=");
        sb.append(this.f6080c);
        sb.append(", fileNum=");
        sb.append(this.f6081d);
        sb.append(", devIndex=");
        sb.append((int) this.f);
        sb.append(", name='");
        return n.m(sb, this.f6082e, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f6078a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6079b ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f6080c);
        parcel.writeInt(this.f6081d);
        parcel.writeString(this.f6082e);
        parcel.writeByte(this.f);
    }

    public FileStruct(boolean z4, boolean z6, int i3, int i6, String str, byte b3) {
        this.f6078a = z4;
        this.f6079b = z6;
        this.f6080c = i3;
        this.f6081d = i6;
        this.f6082e = str;
        this.f = b3;
    }

    public FileStruct(Parcel parcel) {
        this.f6079b = true;
        this.f6080c = 0;
        this.f6081d = 1;
        this.f6082e = "";
        this.f6078a = parcel.readByte() != 0;
        this.f6079b = parcel.readByte() != 0;
        this.f6080c = parcel.readInt();
        this.f6081d = parcel.readInt();
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.f6082e = string;
        this.f = parcel.readByte();
    }
}
