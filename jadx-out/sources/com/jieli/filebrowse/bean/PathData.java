package com.jieli.filebrowse.bean;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PathData implements IDataOp, Parcelable {
    public static final Parcelable.Creator<PathData> CREATOR = new Parcelable.Creator<PathData>() { // from class: com.jieli.filebrowse.bean.PathData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PathData createFromParcel(Parcel parcel) {
            return new PathData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PathData[] newArray(int i3) {
            return new PathData[i3];
        }
    };
    public static final byte PATH_TYPE_FILE = 1;
    public static final byte PATH_TYPE_FlODER = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short f6087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<Integer> f6089e;
    public int f;

    public PathData() {
        this.f6085a = 0;
        this.f6086b = 10;
        this.f6087c = (short) 1;
        this.f6088d = 0;
        this.f = 3;
        ArrayList arrayList = new ArrayList();
        this.f6089e = arrayList;
        arrayList.add(0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDevHandle() {
        return this.f6088d;
    }

    public short getOffset() {
        return this.f6087c;
    }

    public List<Integer> getPath() {
        return this.f6089e;
    }

    public int getReadNum() {
        return this.f6086b;
    }

    public int getRepeatTimes() {
        return this.f;
    }

    public int getType() {
        return this.f6085a;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int i3;
        int i6 = 0;
        if (bArr == null || bArr.length < 10) {
            return 0;
        }
        this.f6085a = CHexConver.byteToInt(bArr[0]);
        this.f6086b = CHexConver.byteToInt(bArr[1]);
        this.f6087c = (short) CHexConver.bytesToInt(bArr, 2, 2);
        this.f6088d = CHexConver.bytesToInt(bArr, 4, 4);
        int iBytesToInt = CHexConver.bytesToInt(bArr, 8, 2);
        this.f6089e.clear();
        if (iBytesToInt <= 0 || (i3 = iBytesToInt + 10) > bArr.length) {
            return 10;
        }
        byte[] bArr2 = new byte[iBytesToInt];
        System.arraycopy(bArr, 10, bArr2, 0, iBytesToInt);
        while (true) {
            int i7 = i6 + 4;
            if (i7 > iBytesToInt) {
                return i3;
            }
            this.f6089e.add(Integer.valueOf(CHexConver.bytesToInt(bArr2, i6, 4)));
            i6 = i7;
        }
    }

    public void setRepeatTimes(int i3) {
        this.f = i3;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.f6085a);
            byteArrayOutputStream.write(this.f6086b);
            byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.f6087c));
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.f6088d));
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            for (Integer num : this.f6089e) {
                if (num != null) {
                    byteArrayOutputStream2.write(CHexConver.intToBigBytes(num.intValue()));
                }
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            byteArrayOutputStream.write(CHexConver.int2byte2(byteArray.length));
            byteArrayOutputStream.write(byteArray);
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PathData{type=");
        sb.append(this.f6085a);
        sb.append(", readNum=");
        sb.append(this.f6086b);
        sb.append(", offset=");
        sb.append((int) this.f6087c);
        sb.append(", devHandle=");
        sb.append(this.f6088d);
        sb.append(", path=");
        sb.append(this.f6089e);
        sb.append(", repeatTimes=");
        return n.k(sb, this.f, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f6085a);
        parcel.writeInt(this.f6086b);
        parcel.writeInt(this.f6087c);
        parcel.writeInt(this.f6088d);
        parcel.writeInt(this.f);
        int[] iArr = new int[this.f6089e.size()];
        for (int i6 = 0; i6 < this.f6089e.size(); i6++) {
            iArr[i6] = this.f6089e.get(i6).intValue();
        }
        parcel.writeIntArray(iArr);
    }

    public PathData(int i3, short s4, int i6, int i7, List<Integer> list) {
        this.f = 3;
        this.f6085a = i3;
        this.f6086b = i6;
        this.f6087c = s4;
        this.f6088d = i7;
        ArrayList arrayList = new ArrayList();
        this.f6089e = arrayList;
        arrayList.addAll(list);
        if (arrayList.isEmpty()) {
            arrayList.add(0);
        }
    }

    public PathData(Parcel parcel) {
        this.f6085a = 0;
        this.f6086b = 10;
        this.f6087c = (short) 1;
        this.f6088d = 0;
        this.f = 3;
        this.f6085a = parcel.readInt();
        this.f6086b = parcel.readInt();
        this.f6087c = (short) parcel.readInt();
        this.f6088d = parcel.readInt();
        this.f = parcel.readInt();
        int[] iArrCreateIntArray = parcel.createIntArray();
        iArrCreateIntArray = iArrCreateIntArray == null ? new int[0] : iArrCreateIntArray;
        this.f6089e = new ArrayList();
        for (int i3 : iArrCreateIntArray) {
            this.f6089e.add(Integer.valueOf(i3));
        }
    }
}
