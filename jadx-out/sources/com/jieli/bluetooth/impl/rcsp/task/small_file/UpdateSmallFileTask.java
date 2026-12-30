package com.jieli.bluetooth.impl.rcsp.task.small_file;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.bean.file.small.SmallFileData;
import com.jieli.bluetooth.bean.file.small.param.UpdateSmallFileParam;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener;

/* JADX INFO: loaded from: classes.dex */
public class UpdateSmallFileTask extends CreateSmallFileTask {

    public static class Param extends CreateSmallFileTask.Param {
        public final int f;

        public Param(int i3, int i6, byte[] bArr) {
            this(i3, i6, 0, bArr);
        }

        public int getFileId() {
            return this.f;
        }

        @Override // com.jieli.bluetooth.impl.rcsp.task.small_file.CreateSmallFileTask.Param
        public String toString() {
            return "Param{fileType=" + SmallFileData.printSmallFileType(getFileType()) + ", fileId=" + this.f + ", offset=" + getOffset() + ", packetLen=" + getPacketLen() + ", data=" + getDataLen() + ", packetCrc=" + ((int) getPacketCrc()) + '}';
        }

        public Param(int i3, int i6, int i7, byte[] bArr) {
            super(i3, i7, bArr);
            this.f = i6;
        }
    }

    public UpdateSmallFileTask(RcspOpImpl rcspOpImpl, BluetoothDevice bluetoothDevice, Param param, OnTaskStateListener onTaskStateListener) {
        super(rcspOpImpl, bluetoothDevice, param, onTaskStateListener);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.small_file.CreateSmallFileTask
    public SmallFileTransferCmd.Param createParam(int i3, short s4, byte[] bArr) {
        Param param = (Param) this.param;
        return new UpdateSmallFileParam(param.getFileType(), param.getFileId(), i3, param.getDataLen(), s4, bArr);
    }
}
