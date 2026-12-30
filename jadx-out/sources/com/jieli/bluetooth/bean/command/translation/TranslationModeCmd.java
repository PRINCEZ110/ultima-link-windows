package com.jieli.bluetooth.bean.command.translation;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.translation.AudioData;
import com.jieli.bluetooth.bean.translation.CacheBufInfo;
import com.jieli.bluetooth.bean.translation.TranslationMode;
import com.jieli.bluetooth.exception.ParseDataException;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class TranslationModeCmd extends CommandBase<Param, Response> {
    public static final int OP_CHECK_CACHE_INFO = 4;
    public static final int OP_NOTIFY_CACHE_INFO = 5;
    public static final int OP_NOTIFY_MODE_INFO = 2;
    public static final int OP_PUSH_AUDIO_DATA = 3;
    public static final int OP_READ_MODE_INFO = 0;
    public static final int OP_SET_MODE_INFO = 1;

    public static class CheckCacheInfoParam extends Param {
        public static final Parcelable.Creator<CheckCacheInfoParam> CREATOR = new Parcelable.Creator<CheckCacheInfoParam>() { // from class: com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.CheckCacheInfoParam.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CheckCacheInfoParam createFromParcel(Parcel parcel) {
                return new CheckCacheInfoParam(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CheckCacheInfoParam[] newArray(int i3) {
                return new CheckCacheInfoParam[i3];
            }
        };
        private int source;

        public CheckCacheInfoParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            int data = super.parseData(bArr);
            if (data <= 0) {
                return data;
            }
            if (getOp() != 4) {
                return -2;
            }
            byte[] payload = getPayload();
            if (payload.length < 1) {
                return -1;
            }
            this.source = CHexConver.byteToInt(payload[0]);
            return data;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.k(new StringBuilder("CheckCacheInfoParam{source="), this.source, '}');
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.source);
        }

        public CheckCacheInfoParam(int i3) {
            super(4, new byte[]{CHexConver.intToByte(i3)});
            this.source = i3;
        }

        public CheckCacheInfoParam(Parcel parcel) {
            super(parcel);
            this.source = parcel.readInt();
        }
    }

    public static class CheckCacheInfoResponse extends Response {
        public static final Parcelable.Creator<CheckCacheInfoResponse> CREATOR = new Parcelable.Creator<CheckCacheInfoResponse>() { // from class: com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.CheckCacheInfoResponse.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CheckCacheInfoResponse createFromParcel(Parcel parcel) {
                return new CheckCacheInfoResponse(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CheckCacheInfoResponse[] newArray(int i3) {
                return new CheckCacheInfoResponse[i3];
            }
        };
        private CacheBufInfo cacheBufInfo;

        public CheckCacheInfoResponse(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        public CacheBufInfo getCacheBufInfo() {
            return this.cacheBufInfo;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            int data = super.parseData(bArr);
            if (data <= 0) {
                return data;
            }
            if (getOp() != 4) {
                return -2;
            }
            try {
                setCacheBufInfo(new CacheBufInfo(getResponseData()));
                return data;
            } catch (ParseDataException e7) {
                e7.printStackTrace();
                return data;
            }
        }

        public CheckCacheInfoResponse setCacheBufInfo(CacheBufInfo cacheBufInfo) {
            this.cacheBufInfo = cacheBufInfo;
            return this;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return "CheckCacheInfoResponse{cacheBufInfo=" + this.cacheBufInfo + '}';
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Response, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
        }

        public CheckCacheInfoResponse(CacheBufInfo cacheBufInfo) {
            super(4, cacheBufInfo == null ? new byte[0] : cacheBufInfo.toData());
            this.cacheBufInfo = cacheBufInfo;
        }

        public CheckCacheInfoResponse(Parcel parcel) {
            super(parcel);
        }
    }

    public static class NotifyCacheInfoParam extends Param {
        private CacheBufInfo cacheBufInfo;

        public NotifyCacheInfoParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        public CacheBufInfo getCacheBufInfo() {
            return this.cacheBufInfo;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            int data = super.parseData(bArr);
            if (data <= 0) {
                return data;
            }
            if (getOp() != 5) {
                return -2;
            }
            try {
                this.cacheBufInfo = new CacheBufInfo(getPayload());
                return data;
            } catch (ParseDataException e7) {
                e7.printStackTrace();
                return data;
            }
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "NotifyCacheInfoParam{cacheBufInfo=" + this.cacheBufInfo + '}';
        }

        public NotifyCacheInfoParam(CacheBufInfo cacheBufInfo) {
            super(5, cacheBufInfo == null ? new byte[0] : cacheBufInfo.toData());
            this.cacheBufInfo = cacheBufInfo;
        }
    }

    public static class NotifyModeParam extends Param implements Parcelable {
        public static final Parcelable.Creator<NotifyModeParam> CREATOR = new Parcelable.Creator<NotifyModeParam>() { // from class: com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.NotifyModeParam.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public NotifyModeParam createFromParcel(Parcel parcel) {
                return new NotifyModeParam(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public NotifyModeParam[] newArray(int i3) {
                return new NotifyModeParam[i3];
            }
        };
        private TranslationMode mode;

        public NotifyModeParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        public TranslationMode getMode() {
            return this.mode;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            int data = super.parseData(bArr);
            if (data > 0) {
                if (getOp() != 2) {
                    return -2;
                }
                TranslationMode translationMode = new TranslationMode(new byte[0]);
                this.mode = translationMode;
                if (translationMode.parseData(getPayload()) <= 0) {
                    this.mode = null;
                }
            }
            return data;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "NotifyModeParam{mode=" + this.mode + '}';
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeParcelable(this.mode, i3);
        }

        public NotifyModeParam(TranslationMode translationMode) {
            super(2, translationMode.toData());
            this.mode = translationMode;
        }

        public NotifyModeParam(Parcel parcel) {
            super(parcel);
            this.mode = (TranslationMode) parcel.readParcelable(TranslationMode.class.getClassLoader());
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Operation {
    }

    public static class PushAudioDataParam extends Param implements Parcelable {
        public static final Parcelable.Creator<PushAudioDataParam> CREATOR = new Parcelable.Creator<PushAudioDataParam>() { // from class: com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.PushAudioDataParam.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PushAudioDataParam createFromParcel(Parcel parcel) {
                return new PushAudioDataParam(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PushAudioDataParam[] newArray(int i3) {
                return new PushAudioDataParam[i3];
            }
        };
        private AudioData audioData;

        public PushAudioDataParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        public AudioData getAudioData() {
            return this.audioData;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            int data = super.parseData(bArr);
            if (data <= 0) {
                return data;
            }
            if (getOp() != 3) {
                return -2;
            }
            try {
                this.audioData = new AudioData(getPayload());
                return data;
            } catch (ParseDataException e7) {
                e7.printStackTrace();
                return data;
            }
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "PushAudioDataParam{audioData=" + this.audioData + '}';
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeParcelable(this.audioData, i3);
        }

        public PushAudioDataParam(AudioData audioData) {
            super(3, audioData.toData());
            this.audioData = audioData;
        }

        public PushAudioDataParam(Parcel parcel) {
            super(parcel);
            this.audioData = (AudioData) parcel.readParcelable(AudioData.class.getClassLoader());
        }
    }

    public static class ReadModeParam extends Param {
        public ReadModeParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            int data = super.parseData(bArr);
            if (data > 0 && getOp() != 0) {
                return -2;
            }
            return data;
        }

        public ReadModeParam() {
            super(0, new byte[0]);
        }
    }

    public static class ReadModeResponse extends Response implements Parcelable {
        public static final Parcelable.Creator<ReadModeResponse> CREATOR = new Parcelable.Creator<ReadModeResponse>() { // from class: com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.ReadModeResponse.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ReadModeResponse createFromParcel(Parcel parcel) {
                return new ReadModeResponse(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ReadModeResponse[] newArray(int i3) {
                return new ReadModeResponse[i3];
            }
        };
        private TranslationMode mode;

        public ReadModeResponse(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        public TranslationMode getMode() {
            return this.mode;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            int data = super.parseData(bArr);
            if (data > 0) {
                if (getOp() != 0) {
                    return -2;
                }
                TranslationMode translationMode = new TranslationMode(new byte[0]);
                this.mode = translationMode;
                if (translationMode.parseData(getResponseData()) <= 0) {
                    this.mode = null;
                }
            }
            return data;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return "ReadModeResponse{mode=" + this.mode + '}';
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Response, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeParcelable(this.mode, i3);
        }

        public ReadModeResponse(TranslationMode translationMode) {
            super(0, translationMode == null ? new byte[0] : translationMode.toData());
            this.mode = translationMode;
        }

        public ReadModeResponse(Parcel parcel) {
            super(parcel);
            this.mode = (TranslationMode) parcel.readParcelable(TranslationMode.class.getClassLoader());
        }
    }

    public static class SetModeParam extends Param implements Parcelable {
        public static final Parcelable.Creator<SetModeParam> CREATOR = new Parcelable.Creator<SetModeParam>() { // from class: com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.SetModeParam.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SetModeParam createFromParcel(Parcel parcel) {
                return new SetModeParam(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SetModeParam[] newArray(int i3) {
                return new SetModeParam[i3];
            }
        };
        private TranslationMode mode;

        public SetModeParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        public TranslationMode getMode() {
            return this.mode;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            int data = super.parseData(bArr);
            if (data > 0) {
                if (getOp() != 1) {
                    return -2;
                }
                TranslationMode translationMode = new TranslationMode(new byte[0]);
                this.mode = translationMode;
                if (translationMode.parseData(getPayload()) <= 0) {
                    this.mode = null;
                }
            }
            return data;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "SetModeParam{mode=" + this.mode + '}';
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeParcelable(this.mode, i3);
        }

        public SetModeParam(TranslationMode translationMode) {
            super(1, translationMode.toData());
            this.mode = translationMode;
        }

        public SetModeParam(Parcel parcel) {
            super(parcel);
            this.mode = (TranslationMode) parcel.readParcelable(TranslationMode.class.getClassLoader());
        }
    }

    public static class SetModeResponse extends Response implements Parcelable {
        public static final Parcelable.Creator<SetModeResponse> CREATOR = new Parcelable.Creator<SetModeResponse>() { // from class: com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.SetModeResponse.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SetModeResponse createFromParcel(Parcel parcel) {
                return new SetModeResponse(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SetModeResponse[] newArray(int i3) {
                return new SetModeResponse[i3];
            }
        };
        private int result;

        public SetModeResponse(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        public int getResult() {
            return this.result;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            int data = super.parseData(bArr);
            if (data > 0) {
                if (getOp() != 1) {
                    return -2;
                }
                byte[] responseData = getResponseData();
                if (responseData.length > 0) {
                    this.result = CHexConver.byteToInt(responseData[0]);
                }
            }
            return data;
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return n.k(new StringBuilder("SetModeResponse{result="), this.result, '}');
        }

        @Override // com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Response, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.result);
        }

        public SetModeResponse(int i3) {
            super(1, new byte[]{CHexConver.intToByte(i3)});
        }

        public SetModeResponse(Parcel parcel) {
            super(parcel);
            this.result = parcel.readInt();
        }
    }

    public TranslationModeCmd(Param param) {
        this(2, param);
    }

    public static TranslationModeCmd buildCheckCacheInfoCmd(int i3) {
        return new TranslationModeCmd(new CheckCacheInfoParam(i3));
    }

    public static TranslationModeCmd buildPushAudioDataCmd(AudioData audioData) {
        return new TranslationModeCmd(1, new PushAudioDataParam(audioData));
    }

    public static TranslationModeCmd buildReadModeCmd() {
        return new TranslationModeCmd(new ReadModeParam());
    }

    public static TranslationModeCmd buildSetModeCmd(TranslationMode translationMode) {
        return new TranslationModeCmd(new SetModeParam(translationMode));
    }

    public TranslationModeCmd(int i3, Param param) {
        super(52, "TranslationModeCmd", i3);
        setParam(param);
    }

    public static class Param extends BaseParameter implements IDataOp, Parcelable {
        public static final Parcelable.Creator<Param> CREATOR = new Parcelable.Creator<Param>() { // from class: com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Param.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Param createFromParcel(Parcel parcel) {
                return new Param(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Param[] newArray(int i3) {
                return new Param[i3];
            }
        };
        private int op;
        private byte[] payload;

        public Param(byte[] bArr) throws ParseDataException {
            this.payload = new byte[0];
            int data = parseData(bArr);
            if (data < 0) {
                throw new ParseDataException(data);
            }
            setParamData(bArr);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getOp() {
            return this.op;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        public byte[] getPayload() {
            return this.payload;
        }

        public int parseData(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            if (bArr.length < 2) {
                return -1;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            this.op = CHexConver.byteToInt(byteBufferWrap.get());
            int iByteToInt = CHexConver.byteToInt(byteBufferWrap.get());
            if (iByteToInt > 0 && byteBufferWrap.remaining() >= iByteToInt) {
                byte[] bArr2 = new byte[iByteToInt];
                this.payload = bArr2;
                byteBufferWrap = byteBufferWrap.get(bArr2);
            }
            return byteBufferWrap.position();
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(this.op);
                int length = this.payload.length;
                byteArrayOutputStream.write(length);
                if (length > 0) {
                    byteArrayOutputStream.write(this.payload);
                }
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("Param{op=");
            sb.append(this.op);
            sb.append(", payload=");
            return n.k(sb, this.payload.length, '}');
        }

        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.op);
            parcel.writeByteArray(this.payload);
        }

        public Param(int i3, byte[] bArr) {
            this.op = i3;
            this.payload = bArr;
        }

        public Param(Parcel parcel) {
            this.op = parcel.readInt();
            byte[] bArrCreateByteArray = parcel.createByteArray();
            Objects.requireNonNull(bArrCreateByteArray);
            this.payload = bArrCreateByteArray;
        }
    }

    public static class Response extends CommonResponse implements IDataOp, Parcelable {
        public static final Parcelable.Creator<Response> CREATOR = new Parcelable.Creator<Response>() { // from class: com.jieli.bluetooth.bean.command.translation.TranslationModeCmd.Response.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Response createFromParcel(Parcel parcel) {
                return new Response(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Response[] newArray(int i3) {
                return new Response[i3];
            }
        };
        private int op;
        private byte[] responseData;

        public Response(byte[] bArr) throws ParseDataException {
            this.responseData = new byte[0];
            int data = parseData(bArr);
            if (data < 0) {
                throw new ParseDataException(data);
            }
            setRawData(bArr);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getOp() {
            return this.op;
        }

        public byte[] getResponseData() {
            return this.responseData;
        }

        public int parseData(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            if (bArr.length < 2) {
                return -1;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            this.op = CHexConver.byteToInt(byteBufferWrap.get());
            int iByteToInt = CHexConver.byteToInt(byteBufferWrap.get());
            if (iByteToInt > 0 && byteBufferWrap.remaining() >= iByteToInt) {
                byte[] bArr2 = new byte[iByteToInt];
                this.responseData = bArr2;
                byteBufferWrap = byteBufferWrap.get(bArr2);
            }
            return byteBufferWrap.position();
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(this.op);
                int length = this.responseData.length;
                byteArrayOutputStream.write(length);
                if (length > 0) {
                    byteArrayOutputStream.write(this.responseData);
                }
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            StringBuilder sb = new StringBuilder("Response{op=");
            sb.append(this.op);
            sb.append(", responseData=");
            return n.k(sb, this.responseData.length, '}');
        }

        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.op);
            parcel.writeByteArray(this.responseData);
        }

        public Response(int i3, byte[] bArr) {
            this.op = i3;
            this.responseData = bArr;
        }

        public Response(Parcel parcel) {
            this.op = parcel.readInt();
            byte[] bArrCreateByteArray = parcel.createByteArray();
            Objects.requireNonNull(bArrCreateByteArray);
            this.responseData = bArrCreateByteArray;
        }
    }
}
