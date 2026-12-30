package com.jieli.bluetooth.bean.file.small;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SmallFileInfo implements IDataOp, Parcelable {
    public static final Parcelable.Creator<SmallFileInfo> CREATOR = new Parcelable.Creator<SmallFileInfo>() { // from class: com.jieli.bluetooth.bean.file.small.SmallFileInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SmallFileInfo createFromParcel(Parcel parcel) {
            return new SmallFileInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SmallFileInfo[] newArray(int i3) {
            return new SmallFileInfo[i3];
        }
    };
    private int id;
    private int size;
    private final int type;
    private final int version;

    public SmallFileInfo(int i3) {
        this(i3, 0);
    }

    public static List<SmallFileInfo> parseSmallFileInfoList(int i3, int i6, byte[] bArr) {
        SmallFileInfo smallFileInfo;
        int data;
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (i7 < bArr.length && (data = (smallFileInfo = new SmallFileInfo(i3, i6)).parseData(Arrays.copyOfRange(bArr, i7, bArr.length))) > 0) {
            arrayList.add(smallFileInfo);
            i7 += data;
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getId() {
        return this.id;
    }

    public int getSize() {
        return this.size;
    }

    public int getType() {
        return this.type;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0 || this.version != 0 || bArr.length < 4) {
            return 0;
        }
        this.id = CHexConver.bytesToInt(bArr, 0, 2);
        this.size = CHexConver.bytesToInt(bArr, 2, 2);
        return 4;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (this.version == 0) {
                byteArrayOutputStream.write(CHexConver.int2byte2(this.id));
                byteArrayOutputStream.write(CHexConver.int2byte2(this.size));
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SmallFileInfo{type=");
        sb.append(SmallFileData.printSmallFileType(this.type));
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", size=");
        return n.k(sb, this.size, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.type);
        parcel.writeInt(this.version);
        parcel.writeInt(this.id);
        parcel.writeInt(this.size);
    }

    public SmallFileInfo(int i3, int i6) {
        this.type = i3;
        this.version = i6;
    }

    public SmallFileInfo(int i3, int i6, int i7, int i8) {
        this.type = i3;
        this.version = i6;
        this.id = i7;
        this.size = i8;
    }

    public SmallFileInfo(Parcel parcel) {
        this.type = parcel.readInt();
        this.version = parcel.readInt();
        this.id = parcel.readInt();
        this.size = parcel.readInt();
    }
}
