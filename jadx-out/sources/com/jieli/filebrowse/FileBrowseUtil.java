package com.jieli.filebrowse;

import a3.n;
import androidx.exifinterface.media.ExifInterface;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.filebrowse.bean.FileStruct;
import com.jieli.filebrowse.bean.PathData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FileBrowseUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static byte f6069a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f6070b = {-2, -36, -70};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte f6071c = -17;

    public static byte[] coverPathDataToCmd(PathData pathData) {
        if (pathData == null) {
            return new byte[0];
        }
        byte[] data = pathData.toData();
        if (data == null || data.length == 0) {
            return new byte[0];
        }
        short length = (short) (data.length + 1);
        byte[] bArr = new byte[length + 8];
        System.arraycopy(f6070b, 0, bArr, 0, 3);
        bArr[3] = -64;
        bArr[4] = 12;
        bArr[5] = (byte) (length >> 8);
        bArr[6] = (byte) (length & 255);
        byte b3 = f6069a;
        f6069a = (byte) (b3 + 1);
        bArr[7] = b3;
        System.arraycopy(data, 0, bArr, 8, data.length);
        bArr[length + 7] = -17;
        JL_Log.d("FileBrowseUtil", "coverPathDataToCmd", "data : " + CHexConver.byte2HexStr(bArr));
        return bArr;
    }

    public static String getDevName(int i3) {
        switch (i3) {
            case 0:
                return "USB";
            case 1:
                return "SD Card 0";
            case 2:
                return "SD Card 1";
            case 3:
                return ExifInterface.TAG_FLASH;
            case 4:
                return "LineIn";
            case 5:
                return "Flash 2";
            case 6:
                return "Flash 3";
            case 7:
                return "Reserved Area";
            default:
                return n.e(i3, "Unknown Storage Index : ");
        }
    }

    public static List<FileStruct> parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        FileStruct.parseFileStruct(bArr, 0, arrayList);
        return arrayList;
    }

    public static List<FileStruct> parseDataHasPacket(byte[] bArr) {
        if (bArr == null || bArr.length < 10) {
            return new ArrayList();
        }
        int length = bArr.length - 10;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 9, bArr2, 0, length);
        return parseData(bArr2);
    }
}
