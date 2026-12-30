package com.jieli.bluetooth.bean.command.health.message;

import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.HealthUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class Weather extends BaseInfo {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss", Locale.ENGLISH);
    private String city;
    private int humidity;
    private String province;
    private int temperature;
    private long time;
    private int weather;
    private int windDirection;
    private int windPower;

    public Weather(byte[] bArr) {
        super(bArr);
    }

    private static byte[] beanToData(String str, String str2, int i3, int i6, int i7, int i8, int i9, long j2) {
        int length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int length2 = 0;
        if (str == null) {
            length = 0;
        } else {
            try {
                length = str.getBytes().length;
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        }
        byteArrayOutputStream.write(length);
        if (length > 0) {
            byteArrayOutputStream.write(str.getBytes());
        }
        if (str2 != null) {
            length2 = str2.getBytes().length;
        }
        byteArrayOutputStream.write(length2);
        if (length2 > 0) {
            byteArrayOutputStream.write(str2.getBytes());
        }
        byteArrayOutputStream.write(i3);
        byteArrayOutputStream.write(i6);
        byteArrayOutputStream.write(i7);
        byteArrayOutputStream.write(i8);
        byteArrayOutputStream.write(i9);
        byteArrayOutputStream.write(CHexConver.intToBigBytes(HealthUtil.time2Int(j2)));
        return byteArrayOutputStream.toByteArray();
    }

    public String getCity() {
        return this.city;
    }

    public int getHumidity() {
        return this.humidity;
    }

    public String getProvince() {
        return this.province;
    }

    public int getTemperature() {
        return this.temperature;
    }

    public long getTime() {
        return this.time;
    }

    public int getWeather() {
        return this.weather;
    }

    public int getWindDirection() {
        return this.windDirection;
    }

    public int getWindPower() {
        return this.windPower;
    }

    @Override // com.jieli.bluetooth.bean.command.health.message.BaseInfo, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        byte[] messageData;
        int data = super.parseData(bArr);
        if (data > 0 && (messageData = getMessageData()) != null && messageData.length != 0) {
            if (messageData.length < 11) {
                return -1;
            }
            int iByteToInt = CHexConver.byteToInt(messageData[0]);
            int i3 = iByteToInt + 1;
            if (i3 <= messageData.length) {
                try {
                    this.province = new String(messageData, 1, iByteToInt);
                    int iByteToInt2 = CHexConver.byteToInt(messageData[i3]);
                    int i6 = i3 + iByteToInt2;
                    if (i6 <= messageData.length) {
                        this.city = new String(messageData, i3, iByteToInt2);
                        int i7 = i6 + 1;
                        if (i7 <= messageData.length) {
                            this.weather = messageData[i6];
                            int i8 = i6 + 2;
                            if (i8 <= messageData.length) {
                                this.temperature = messageData[i7];
                                int i9 = i6 + 3;
                                if (i9 <= messageData.length) {
                                    this.humidity = messageData[i8];
                                    int i10 = i6 + 4;
                                    if (i10 <= messageData.length) {
                                        this.windDirection = messageData[i9];
                                        int i11 = i6 + 5;
                                        if (i11 <= messageData.length) {
                                            this.windPower = messageData[i10];
                                            if (i6 + 9 <= messageData.length) {
                                                this.time = HealthUtil.intToTime(CHexConver.bytesToInt(messageData, i11, 4));
                                                return data;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
        }
        return data;
    }

    public String toString() {
        return "Weather{province=" + this.province + ", city=" + this.city + ", weather=" + this.weather + ", temperature=" + this.temperature + ", humidity=" + this.humidity + ", windDirection=" + this.windDirection + ", windPower=" + this.windPower + ", time=" + DATE_FORMAT.format(new Date(this.time)) + '}';
    }

    public Weather(String str, String str2, int i3, int i6, int i7, int i8, int i9, long j2) {
        super(1, 0, beanToData(str, str2, i3, i6, i7, i8, i9, j2));
        this.province = str;
        this.city = str2;
        this.weather = i3;
        this.temperature = i6;
        this.humidity = i7;
        this.windDirection = i8;
        this.windPower = i9;
        this.time = j2;
    }
}
