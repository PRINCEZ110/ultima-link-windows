package com.jieli.bluetooth.bean.translation;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class TranslationResult implements Parcelable {
    public static final Parcelable.Creator<TranslationResult> CREATOR = new Parcelable.Creator<TranslationResult>() { // from class: com.jieli.bluetooth.bean.translation.TranslationResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslationResult createFromParcel(Parcel parcel) {
            return new TranslationResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslationResult[] newArray(int i3) {
            return new TranslationResult[i3];
        }
    };
    private int channel;
    private String destLanguage;
    private int format;
    private long id;
    private String nlpText;
    private int sampleRate;
    private String srcLanguage;
    private AudioData translationTTSData;
    private String translationText;

    public TranslationResult() {
        this.id = 0L;
        this.nlpText = "";
        this.srcLanguage = "zho";
        this.destLanguage = "eng";
        this.translationText = "";
        this.channel = 1;
        this.sampleRate = 16000;
        this.format = 2;
    }

    public TranslationResult cloneObject() {
        return new TranslationResult().setId(this.id).setNlpText(this.nlpText).setSrcLanguage(this.srcLanguage).setDestLanguage(this.destLanguage).setTranslationText(this.translationText).setChannel(this.channel).setSampleRate(this.sampleRate).setFormat(this.format).setTranslationTTSData(this.translationTTSData);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getChannel() {
        return this.channel;
    }

    public String getDestLanguage() {
        return this.destLanguage;
    }

    public int getFormat() {
        return this.format;
    }

    public long getId() {
        return this.id;
    }

    public String getNlpText() {
        return this.nlpText;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public String getSrcLanguage() {
        return this.srcLanguage;
    }

    public AudioData getTranslationTTSData() {
        return this.translationTTSData;
    }

    public String getTranslationText() {
        return this.translationText;
    }

    public TranslationResult setChannel(int i3) {
        this.channel = i3;
        return this;
    }

    public TranslationResult setDestLanguage(String str) {
        this.destLanguage = str;
        return this;
    }

    public TranslationResult setFormat(int i3) {
        this.format = i3;
        return this;
    }

    public TranslationResult setId(long j2) {
        this.id = j2;
        return this;
    }

    public TranslationResult setNlpText(String str) {
        this.nlpText = str;
        return this;
    }

    public TranslationResult setSampleRate(int i3) {
        this.sampleRate = i3;
        return this;
    }

    public TranslationResult setSrcLanguage(String str) {
        this.srcLanguage = str;
        return this;
    }

    public TranslationResult setTranslationTTSData(AudioData audioData) {
        this.translationTTSData = audioData;
        return this;
    }

    public TranslationResult setTranslationText(String str) {
        this.translationText = str;
        return this;
    }

    public String toString() {
        return "TranslateResult{id=" + this.id + ", nlpText='" + this.nlpText + "', srcLanguage='" + this.srcLanguage + "', destLanguage='" + this.destLanguage + "', translationText='" + this.translationText + "', channel=" + this.channel + ", sampleRate=" + this.sampleRate + ", format=" + this.format + ", translationTTSData=" + this.translationTTSData + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.id);
        parcel.writeString(this.nlpText);
        parcel.writeString(this.srcLanguage);
        parcel.writeString(this.destLanguage);
        parcel.writeString(this.translationText);
        parcel.writeInt(this.channel);
        parcel.writeInt(this.sampleRate);
        parcel.writeInt(this.format);
        parcel.writeParcelable(this.translationTTSData, i3);
    }

    public TranslationResult(Parcel parcel) {
        this.id = 0L;
        this.nlpText = "";
        this.srcLanguage = "zho";
        this.destLanguage = "eng";
        this.translationText = "";
        this.channel = 1;
        this.sampleRate = 16000;
        this.format = 2;
        this.id = parcel.readLong();
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.nlpText = string;
        String string2 = parcel.readString();
        Objects.requireNonNull(string2);
        this.srcLanguage = string2;
        String string3 = parcel.readString();
        Objects.requireNonNull(string3);
        this.destLanguage = string3;
        String string4 = parcel.readString();
        Objects.requireNonNull(string4);
        this.translationText = string4;
        this.channel = parcel.readInt();
        this.sampleRate = parcel.readInt();
        this.format = parcel.readInt();
        this.translationTTSData = (AudioData) parcel.readParcelable(AudioData.class.getClassLoader());
    }
}
