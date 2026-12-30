package com.jieli.bluetooth.impl.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.rcsp.IMusicOp;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.utils.CommandBuilder;

/* JADX INFO: loaded from: classes.dex */
class MusicControlImpl extends VolumeControlImpl implements IMusicOp {
    public MusicControlImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void closeID3MusicNotification(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildID3DataPushSwitch((byte) 0), new BooleanRcspActionCallback("closeID3MusicNotification", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void getDeviceMusicInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetMusicSysInfoCmd(7), new BooleanRcspActionCallback("getDeviceMusicInfo", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void getDeviceMusicStatusInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetMusicStatusInfoCmd(), new BooleanRcspActionCallback("getDeviceMusicStatusInfo", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void getID3MusicInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetBtSysInfoCmd(511), new BooleanRcspActionCallback("getID3MusicInfo", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void getPlayFileFormat(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetBrowseFileTypeCmd(), new BooleanRcspActionCallback("getPlayFileFormat", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void iD3MusicPlayNext(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildID3PlayNextCmd(), new BooleanRcspActionCallback("iD3MusicPlayNext", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void iD3MusicPlayOrPause(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildID3PlayOrPauseCmd(), new BooleanRcspActionCallback("iD3MusicPlayOrPause", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void iD3MusicPlayPrev(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildID3PlayPrevCmd(), new BooleanRcspActionCallback("iD3MusicPlayPrev", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void musicPlayNext(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildPlayNextCmd(), new BooleanRcspActionCallback("musicPlayNext", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void musicPlayOrPause(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildPlayOrPauseCmd(), new BooleanRcspActionCallback("musicPlayOrPause", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void musicPlayPrev(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildPlayPrevCmd(), new BooleanRcspActionCallback("musicPlayPrev", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void musicSeekToProgress(BluetoothDevice bluetoothDevice, int i3, short s4, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, i3 == 1 ? CommandBuilder.buildRetreatQuicklyCmd(s4) : CommandBuilder.buildFastForwardCmd(s4), new BooleanRcspActionCallback("musicSeekToProgress", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void musicSwitchNextPlayMode(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildNextPlaymodeCmd(), new BooleanRcspActionCallback("musicSwitchNextPlayMode", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void openID3MusicNotification(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildID3DataPushSwitch((byte) 1), new BooleanRcspActionCallback("openID3MusicNotification", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public void setDevStorage(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetDeviceStorageCmd(i3), new BooleanRcspActionCallback("setDevStorage", onRcspActionCallback));
    }
}
