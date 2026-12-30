package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final class MusicControlRequest extends Request {
    public static final byte CONTROL_TYPE_NEXT = 5;
    public static final byte CONTROL_TYPE_PAUSE = 3;
    public static final byte CONTROL_TYPE_PLAY = 2;
    public static final byte CONTROL_TYPE_PREVIOUS = 4;
    public static final byte CONTROL_TYPE_VOLUME = 1;
    private final byte controlType;
    private byte volume;

    private MusicControlRequest(byte b3) {
        super(Command.COMMAND_MUSIC_CONTROL);
        this.controlType = b3;
    }

    public static MusicControlRequest MusicControlNextRequest() {
        return new MusicControlRequest((byte) 5);
    }

    public static MusicControlRequest MusicControlPauseRequest() {
        return new MusicControlRequest((byte) 3);
    }

    public static MusicControlRequest MusicControlPlayRequest() {
        return new MusicControlRequest((byte) 2);
    }

    public static MusicControlRequest MusicControlPreviousRequest() {
        return new MusicControlRequest((byte) 4);
    }

    public static MusicControlRequest MusicControlVolumeRequest(byte b3) {
        MusicControlRequest musicControlRequest = new MusicControlRequest((byte) 1);
        musicControlRequest.volume = b3;
        return musicControlRequest;
    }

    public byte getControlType() {
        return this.controlType;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        byte b3 = this.controlType;
        return b3 == 1 ? new byte[]{b3, this.volume} : new byte[]{b3};
    }

    public byte getVolume() {
        return this.volume;
    }
}
