package com.jieli.bluetooth.bean.translation;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.constant.Constants;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class TranslationMode implements IDataOp, Parcelable {
    public static final Parcelable.Creator<TranslationMode> CREATOR = new Parcelable.Creator<TranslationMode>() { // from class: com.jieli.bluetooth.bean.translation.TranslationMode.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslationMode createFromParcel(Parcel parcel) {
            return new TranslationMode(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslationMode[] newArray(int i3) {
            return new TranslationMode[i3];
        }
    };
    public static final int MODE_AUDIO_TRANSLATION = 4;
    public static final int MODE_CALL_RECORD = 7;
    public static final int MODE_CALL_TRANSLATION = 3;
    public static final int MODE_CALL_TRANSLATION_WITH_STEREO = 6;
    public static final int MODE_FACE_TO_FACE_TRANSLATION = 5;
    public static final int MODE_IDLE = 0;
    public static final int MODE_RECORD = 1;
    public static final int MODE_RECORDING_TRANSLATION = 2;
    public static final int STRATEGY_CUSTOM_RECORDING = 0;
    public static final int STRATEGY_DEVICE_ALWAYS_RECORDING = 1;
    public static final int STRATEGY_DEVICE_AUTO_RECORDING = 2;
    private int audioType;
    private int channel;
    private int mode;
    private int recordingStrategy;
    private int sampleRate;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RecordingStrategy {
    }

    public TranslationMode(byte[] bArr) {
        parseData(bArr);
    }

    public static String printRecordingStrategy(int i3) {
        if (i3 == 0) {
            return "STRATEGY_CUSTOM_RECORDING(0)";
        }
        if (i3 != 1) {
            return i3 != 2 ? CommonUtil.formatString("UNKNOWN_STRATEGY(%d)", Integer.valueOf(i3)) : "STRATEGY_DEVICE_AUTO_RECORDING(2)";
        }
        return "STRATEGY_DEVICE_ALWAYS_RECORDING(1)";
    }

    public static String printTranslationMode(int i3) {
        switch (i3) {
            case 0:
                return "MODE_IDLE(0)";
            case 1:
                return "MODE_RECORD(1)";
            case 2:
                return "MODE_RECORDING_TRANSLATION(2)";
            case 3:
                return "MODE_CALL_TRANSLATION(3)";
            case 4:
                return "MODE_AUDIO_TRANSLATION(4)";
            case 5:
                return "MODE_FACE_TO_FACE_TRANSLATION(5)";
            case 6:
                return "MODE_CALL_TRANSLATION_WITH_STEREO(6)";
            case 7:
                return "MODE_CALL_RECORD(7)";
            default:
                return CommonUtil.formatString("UNKNOWN_MODE(%d)", Integer.valueOf(i3));
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAudioType() {
        return this.audioType;
    }

    public int getChannel() {
        return this.channel;
    }

    public int getMode() {
        return this.mode;
    }

    public int getRecordingStrategy() {
        return this.recordingStrategy;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 7) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.mode = CHexConver.byteToInt(byteBufferWrap.get());
        this.audioType = CHexConver.byteToInt(byteBufferWrap.get());
        this.channel = CHexConver.byteToInt(byteBufferWrap.get());
        this.sampleRate = byteBufferWrap.getInt();
        return byteBufferWrap.position();
    }

    public TranslationMode setAudioType(int i3) {
        this.audioType = i3;
        return this;
    }

    public TranslationMode setChannel(int i3) {
        this.channel = i3;
        return this;
    }

    public TranslationMode setMode(int i3) {
        this.mode = i3;
        return this;
    }

    public TranslationMode setRecordingStrategy(int i3) {
        this.recordingStrategy = i3;
        return this;
    }

    public TranslationMode setSampleRate(int i3) {
        this.sampleRate = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.mode);
            byteArrayOutputStream.write(this.audioType);
            byteArrayOutputStream.write(this.channel);
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.sampleRate));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "TranslationMode{mode=" + printTranslationMode(this.mode) + ", audioType=" + Constants.printAudioType(this.audioType) + ", channel=" + this.channel + ", sampleRate=" + this.sampleRate + ", recordingStrategy=" + printRecordingStrategy(this.recordingStrategy) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.mode);
        parcel.writeInt(this.audioType);
        parcel.writeInt(this.channel);
        parcel.writeInt(this.sampleRate);
        parcel.writeInt(this.recordingStrategy);
    }

    public TranslationMode(int i3) {
        this(i3, 2);
    }

    public TranslationMode(int i3, int i6) {
        this(i3, i6, 1, 16000);
    }

    public TranslationMode(int i3, int i6, int i7, int i8) {
        this.mode = i3;
        this.audioType = i6;
        this.channel = i7;
        this.sampleRate = i8;
        if (i3 == 4) {
            this.recordingStrategy = 1;
        } else {
            this.recordingStrategy = 0;
        }
    }

    public TranslationMode(Parcel parcel) {
        this.mode = parcel.readInt();
        this.audioType = parcel.readInt();
        this.channel = parcel.readInt();
        this.sampleRate = parcel.readInt();
        this.recordingStrategy = parcel.readInt();
    }
}
