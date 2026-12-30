package com.jieli.jl_bt_ota.model;

import a3.n;
import android.bluetooth.BluetoothAdapter;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ReConnectDevMsg {
    public static final int STATE_CONNECTING = 2;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SCANNING = 1;
    private String address;
    private boolean isUseADV;
    private int state;
    private int way;

    public ReConnectDevMsg(int i3, String str) {
        this(i3, str, false);
    }

    public boolean checkIsValid() {
        return BluetoothAdapter.checkBluetoothAddress(this.address);
    }

    public ReConnectDevMsg cloneObject() {
        return new ReConnectDevMsg(this.way, this.address, this.isUseADV).setState(this.state);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ReConnectDevMsg reConnectDevMsg = (ReConnectDevMsg) obj;
            if (this.way == reConnectDevMsg.way && Objects.equals(this.address, reConnectDevMsg.address)) {
                return true;
            }
        }
        return false;
    }

    public String getAddress() {
        return this.address;
    }

    public int getState() {
        return this.state;
    }

    public int getWay() {
        return this.way;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.way), this.address);
    }

    public boolean isUseADV() {
        return this.isUseADV;
    }

    public ReConnectDevMsg setAddress(String str) {
        this.address = str;
        return this;
    }

    public ReConnectDevMsg setState(int i3) {
        this.state = i3;
        return this;
    }

    public ReConnectDevMsg setUseADV(boolean z4) {
        this.isUseADV = z4;
        return this;
    }

    public ReConnectDevMsg setWay(int i3) {
        this.way = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ReConnectDevMsg{way=");
        sb.append(this.way);
        sb.append(", address='");
        sb.append(this.address);
        sb.append("', isUseADV=");
        sb.append(this.isUseADV);
        sb.append(", state=");
        return n.k(sb, this.state, '}');
    }

    public ReConnectDevMsg(int i3, String str, boolean z4) {
        setWay(i3).setAddress(str).setUseADV(z4);
    }
}
