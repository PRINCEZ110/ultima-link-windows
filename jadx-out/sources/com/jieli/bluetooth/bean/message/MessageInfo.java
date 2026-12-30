package com.jieli.bluetooth.bean.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.HealthUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class MessageInfo implements IDataOp, Parcelable {
    public static final Parcelable.Creator<MessageInfo> CREATOR = new Parcelable.Creator<MessageInfo>() { // from class: com.jieli.bluetooth.bean.message.MessageInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageInfo createFromParcel(Parcel parcel) {
            return new MessageInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageInfo[] newArray(int i3) {
            return new MessageInfo[i3];
        }
    };
    public static final int FLAG_DEFAULT = 0;
    public static final int FLAG_DING_TALK = 4;
    public static final int FLAG_QQ = 3;
    public static final int FLAG_SMS = 1;
    public static final int FLAG_WECHAT = 2;
    public static final int LIMIT_PACKAGE = 240;
    public static final int LIMIT_PACKAGE_NAME = 31;
    public static final int LIMIT_TITLE = 36;
    public static final int LIMIT_TOTAL_LEN = 512;
    public static final int TYPE_APP_FLAG = 2;
    public static final int TYPE_CONTENT = 4;
    public static final int TYPE_PACKAGE_NAME = 1;
    public static final int TYPE_TIME = 0;
    public static final int TYPE_TITLE = 3;
    private String appPackageName;
    private String content;
    private int flag;
    private long timestamp;
    private String title;

    public MessageInfo() {
        this("", 0, "", "", 0L);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAppPackageName() {
        return this.appPackageName;
    }

    public String getContent() {
        return this.content;
    }

    public int getFlag() {
        return this.flag;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getTitle() {
        return this.title;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return -1;
        }
        int i3 = 0;
        while (true) {
            int i6 = i3 + 3;
            if (i6 >= bArr.length) {
                break;
            }
            int iBytesToInt = CHexConver.bytesToInt(bArr, i3, 2);
            if (i3 + iBytesToInt + 2 > bArr.length) {
                break;
            }
            int iByteToInt = CHexConver.byteToInt(bArr[i3 + 2]);
            int i7 = iBytesToInt - 1;
            byte[] bArr2 = new byte[i7];
            if (i7 > 0) {
                System.arraycopy(bArr, i6, bArr2, 0, i7);
                i6 += i7;
            }
            if (iByteToInt != 0) {
                if (iByteToInt == 1) {
                    try {
                        this.appPackageName = new String(bArr2);
                    } catch (Exception e7) {
                        e7.printStackTrace();
                    }
                } else if (iByteToInt != 2) {
                    if (iByteToInt == 3) {
                        try {
                            this.title = new String(bArr2);
                        } catch (Exception e8) {
                            e8.printStackTrace();
                        }
                    } else if (iByteToInt == 4) {
                        try {
                            this.content = new String(bArr2);
                        } catch (Exception e9) {
                            e9.printStackTrace();
                        }
                    }
                } else if (i7 >= 1) {
                    this.flag = CHexConver.byteToInt(bArr[0]);
                }
            } else if (i7 >= 4) {
                this.timestamp = HealthUtil.intToTime(CHexConver.bytesToInt(bArr2, 0, 4));
            }
            i3 = i6;
        }
        return i3;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(HealthUtil.packLTVPacket2(0, CHexConver.intToBigBytes(HealthUtil.time2Int(this.timestamp))));
            byteArrayOutputStream.write(HealthUtil.packLTVPacket2(1, HealthUtil.getData(this.appPackageName, 31)));
            byteArrayOutputStream.write(HealthUtil.packLTVPacket2(2, new byte[]{(byte) this.flag}));
            String str = this.title;
            if (str != null) {
                byteArrayOutputStream.write(HealthUtil.packLTVPacket2(3, HealthUtil.getData(str, 36)));
            }
            String str2 = this.content;
            if (str2 != null) {
                byteArrayOutputStream.write(HealthUtil.packLTVPacket2(4, HealthUtil.getData(str2, 439)));
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "MessageInfo{appPackageName='" + this.appPackageName + "', flag=" + this.flag + ", title='" + this.title + "', content='" + this.content + "', timestamp=" + this.timestamp + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.appPackageName);
        parcel.writeInt(this.flag);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeLong(this.timestamp);
    }

    public MessageInfo(String str, int i3, String str2, String str3, long j2) {
        this.appPackageName = str;
        this.flag = i3;
        this.title = str2;
        this.content = str3;
        this.timestamp = j2;
    }

    public MessageInfo(Parcel parcel) {
        this.appPackageName = parcel.readString();
        this.flag = parcel.readInt();
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.timestamp = parcel.readLong();
    }
}
