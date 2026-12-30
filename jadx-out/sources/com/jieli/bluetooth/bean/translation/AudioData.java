package com.jieli.bluetooth.bean.translation;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.constant.Command;
import com.jieli.bluetooth.constant.Constants;
import com.jieli.bluetooth.exception.ParseDataException;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CryptoUtil;
import com.yscoco.lib.util.LicenseUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class AudioData implements IDataOp, Parcelable {
    public static final Parcelable.Creator<AudioData> CREATOR = new Parcelable.Creator<AudioData>() { // from class: com.jieli.bluetooth.bean.translation.AudioData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AudioData createFromParcel(Parcel parcel) {
            return new AudioData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AudioData[] newArray(int i3) {
            return new AudioData[i3];
        }
    };
    public static final int SOURCE_DEVICE_MIC = 1;
    public static final int SOURCE_E_SCO_DOWN_LINK = 4;
    public static final int SOURCE_E_SCO_MIX = 6;
    public static final int SOURCE_E_SCO_UP_LINK = 3;
    public static final int SOURCE_FILE = 0;
    public static final int SOURCE_M_SBC = 5;
    public static final int SOURCE_PHONE_MIC = 2;
    public static final int SOURCE_UNKNOWN = -1;
    private byte[] audioData;
    private int blockMtu;
    private int count;
    private short crc;
    private int source;
    private int type;

    public AudioData(byte[] bArr) throws ParseDataException {
        this.audioData = new byte[0];
        int data = parseData(bArr);
        if (data <= 0) {
            throw new ParseDataException(data);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getAudioData() {
        return this.audioData;
    }

    public int getBlockMtu() {
        return this.blockMtu;
    }

    public int getCount() {
        return this.count;
    }

    public short getCrc() {
        return this.crc;
    }

    public int getSource() {
        return this.source;
    }

    public int getType() {
        return this.type;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 7) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.source = CHexConver.byteToInt(byteBufferWrap.get());
        this.type = CHexConver.byteToInt(byteBufferWrap.get());
        this.count = CHexConver.byteToInt(byteBufferWrap.get());
        this.crc = byteBufferWrap.getShort();
        int i3 = byteBufferWrap.getShort();
        if (i3 > 0 && byteBufferWrap.remaining() >= i3) {
            byte[] bArr2 = new byte[i3];
            this.audioData = bArr2;
            byteBufferWrap = byteBufferWrap.get(bArr2);
        }
        return byteBufferWrap.position();
    }

    public AudioData setBlockMtu(int i3) {
        this.blockMtu = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.source);
            byteArrayOutputStream.write(this.type);
            byteArrayOutputStream.write(this.count);
            byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.crc));
            int length = this.audioData.length;
            byteArrayOutputStream.write(CHexConver.int2byte2(length));
            if (length > 0) {
                byteArrayOutputStream.write(this.audioData);
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioData{source=");
        sb.append(this.source);
        sb.append(", type=");
        sb.append(Constants.printAudioType(this.type));
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", crc=");
        sb.append((int) this.crc);
        sb.append(", audioData=");
        sb.append(this.audioData.length);
        sb.append(", blockMtu=");
        return n.k(sb, this.blockMtu, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.source);
        parcel.writeInt(this.type);
        parcel.writeInt(this.count);
        parcel.writeInt(this.crc);
        parcel.writeByteArray(this.audioData);
        parcel.writeInt(this.blockMtu);
    }

    public AudioData(int i3, int i6, byte[] bArr) {
        this(i3, i6, 0, CryptoUtil.CRC16(bArr, (short) 0), bArr);
    }

    public AudioData(int i3, int i6, int i7, short s4, byte[] bArr) {
        this.source = i3;
        this.type = i6;
        this.count = i7;
        this.crc = s4;
        this.audioData = bArr;
        if (i6 == 4) {
            this.blockMtu = Command.CMD_RECEIVE_SPEECH_CANCEL;
        } else {
            this.blockMtu = LicenseUtil.VALIDATE_SUCCESS;
        }
    }

    public AudioData(Parcel parcel) {
        this.source = parcel.readInt();
        this.type = parcel.readInt();
        this.count = parcel.readInt();
        this.crc = (short) parcel.readInt();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        Objects.requireNonNull(bArrCreateByteArray);
        this.audioData = bArrCreateByteArray;
        this.blockMtu = parcel.readInt();
    }
}
