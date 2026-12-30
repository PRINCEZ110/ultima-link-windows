package com.jieli.bluetooth.bean.data;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.interfaces.bluetooth.CommandCallback;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.tool.ParseHelper;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class SendDataInfo extends DataInfo {
    private CommandCallback callback;
    private final int cmdType;
    private CommandBase command;
    private final BluetoothDevice device;
    private int deviceReceiveMtu;
    private boolean isSend;
    private RcspCommandCallback rcspCmdCallback;
    private int reSendCount;
    private int reSendMax;
    private long sendTime;
    private int timeoutMs;

    public SendDataInfo(BluetoothDevice bluetoothDevice, int i3, CommandBase commandBase, int i6, CommandCallback commandCallback, RcspCommandCallback rcspCommandCallback) {
        super(0);
        this.deviceReceiveMtu = 530;
        this.reSendMax = 3;
        this.device = bluetoothDevice;
        this.cmdType = i3;
        this.command = commandBase;
        this.timeoutMs = i6;
        this.callback = commandCallback;
        this.rcspCmdCallback = rcspCommandCallback;
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            SendDataInfo sendDataInfo = (SendDataInfo) obj;
            if (this.cmdType == sendDataInfo.cmdType && Objects.equals(this.device, sendDataInfo.device) && Objects.equals(this.command, sendDataInfo.command)) {
                return true;
            }
        }
        return false;
    }

    public BasePacket getBasePacket() {
        CommandBase commandBase = this.command;
        if (commandBase == null) {
            return null;
        }
        return ParseHelper.convert2BasePacket(commandBase, this.cmdType);
    }

    @Deprecated
    public CommandCallback getCallback() {
        return this.callback;
    }

    public int getCmdType() {
        return this.cmdType;
    }

    public CommandBase getCommand() {
        return this.command;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public int getDeviceReceiveMtu() {
        return this.deviceReceiveMtu;
    }

    public int getOpCode() {
        CommandBase commandBase = this.command;
        if (commandBase == null) {
            return Integer.MAX_VALUE;
        }
        return commandBase.getId();
    }

    public RcspCommandCallback getRcspCmdCallback() {
        return this.rcspCmdCallback;
    }

    public int getReSendCount() {
        return this.reSendCount;
    }

    public int getReSendMax() {
        return this.reSendMax;
    }

    public byte[] getSendData() {
        BasePacket basePacket = getBasePacket();
        return basePacket == null ? new byte[0] : ParseHelper.packSendBasePacket(basePacket);
    }

    public long getSendTime() {
        return this.sendTime;
    }

    public int getSn() {
        CommandBase commandBase = this.command;
        if (commandBase == null) {
            return -1;
        }
        return commandBase.getOpCodeSn();
    }

    public int getTimeoutMs() {
        return this.timeoutMs;
    }

    public int hashCode() {
        return Objects.hash(this.device, Integer.valueOf(this.cmdType), this.command);
    }

    public boolean isSend() {
        return this.isSend;
    }

    public void setCommand(CommandBase commandBase) {
        if (commandBase == null) {
            return;
        }
        this.command = commandBase;
    }

    public SendDataInfo setDeviceReceiveMtu(int i3) {
        this.deviceReceiveMtu = i3;
        return this;
    }

    public SendDataInfo setRcspCmdCallback(RcspCommandCallback rcspCommandCallback) {
        this.rcspCmdCallback = rcspCommandCallback;
        return this;
    }

    public SendDataInfo setReSendCount(int i3) {
        this.reSendCount = i3;
        return this;
    }

    public SendDataInfo setReSendMax(int i3) {
        this.reSendMax = i3;
        return this;
    }

    public SendDataInfo setSend(boolean z4) {
        this.isSend = z4;
        return this;
    }

    public SendDataInfo setSendTime(long j2) {
        this.sendTime = j2;
        return this;
    }

    public SendDataInfo setTimeoutMs(int i3) {
        this.timeoutMs = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.data.DataInfo
    public String toString() {
        return "SendDataInfo{device=" + this.device + ",\n cmdType=" + this.cmdType + ", command=" + this.command + ",\n timeoutMs=" + this.timeoutMs + ", callback=" + this.callback + ", rcspCmdCallback=" + this.rcspCmdCallback + ", deviceReceiveMtu=" + this.deviceReceiveMtu + ", reSendMax=" + this.reSendMax + ", reSendCount=" + this.reSendCount + ", isSend=" + this.isSend + ", sendTime=" + this.sendTime + '}';
    }
}
