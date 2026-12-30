package com.bluetrum.devicemanager.models;

/* JADX INFO: loaded from: classes.dex */
public abstract class EarbudsBeacon extends DeviceBeacon {
    protected static final int DEVICE_CONNECTION_STATE_CONNECTED = 1;
    protected static final int DEVICE_CONNECTION_STATE_DISCONNECTED = 0;
    protected static final int POS_CONNECTION_STATE = 2;
    protected static final int POS_CUSTOM_SPP_UUID = 4;
    protected static final int POS_NEED_AUTH = 0;
    protected int connectionState;
    protected String mBtAddress;
    protected boolean needAuth;
    protected boolean useCustomSppUuid;

    public EarbudsBeacon(byte[] bArr) {
        super(bArr);
    }

    public String getBtAddress() {
        return this.mBtAddress;
    }

    public boolean isConnected() {
        return this.connectionState == 1;
    }

    public boolean needAuth() {
        return this.needAuth;
    }

    public boolean useCustomSppUuid() {
        return this.useCustomSppUuid;
    }
}
