package com.jieli.bluetooth.impl.rcsp.task;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.command.file_op.DeleteFileByNameCmd;
import com.jieli.bluetooth.bean.file.op.DeleteFileByClusterParam;
import com.jieli.bluetooth.bean.file.op.DeleteFileByNameParam;
import com.jieli.bluetooth.bean.file.op.DeleteFileParam;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.filebrowse.FileBrowseManager;
import com.jieli.filebrowse.bean.FileStruct;
import com.jieli.filebrowse.interfaces.DeleteCallback;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeleteFileTask extends TaskBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DeleteFileParam f5597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DeleteCallback f5598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5599c;

    public DeleteFileTask(RcspOpImpl rcspOpImpl, DeleteFileParam deleteFileParam, DeleteCallback deleteCallback, OnTaskStateListener onTaskStateListener) {
        super(rcspOpImpl, onTaskStateListener);
        this.f5599c = 0;
        this.f5597a = deleteFileParam;
        this.f5598b = deleteCallback;
    }

    public static /* synthetic */ int b(DeleteFileTask deleteFileTask) {
        int i3 = deleteFileTask.f5599c;
        deleteFileTask.f5599c = i3 + 1;
        return i3;
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public int cancel(int i3) {
        JL_Log.i(this.tag, "cancel", "Not support. reason = " + i3);
        return 4118;
    }

    public final void e() {
        int way = this.f5597a.getWay();
        if (way != 0) {
            if (way == 1) {
                this.rcspOp.sendRcspCommand(getDevice(), new DeleteFileByNameCmd(new DeleteFileByNameCmd.Param(((DeleteFileByNameParam) this.f5597a).getFilename())), new BooleanRcspActionCallback("deleteFileByName", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.task.DeleteFileTask.2
                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                        DeleteFileTask.this.onFailed("deleteFileByName", baseError.getSubCode(), baseError.getMessage());
                    }

                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                        DeleteFileTask.this.d();
                    }
                }));
                return;
            } else {
                onFailed("startDeleteFile", 4118, "Unsupported Feature. way = " + this.f5597a.getWay());
                return;
            }
        }
        final List<FileStruct> listAsList = Arrays.asList(((DeleteFileByClusterParam) this.f5597a).getFileStructs());
        if (listAsList.isEmpty()) {
            onFailed("deleteFileByCluster", 4097, "File is empty.");
            return;
        }
        this.f5599c = 0;
        int iDeleteFile = FileBrowseManager.getInstance().deleteFile(listAsList, new DeleteCallback() { // from class: com.jieli.bluetooth.impl.rcsp.task.DeleteFileTask.1
            @Override // com.jieli.filebrowse.interfaces.DeleteCallback
            public void onError(int i3, FileStruct fileStruct) {
                if (DeleteFileTask.this.f5598b != null) {
                    DeleteFileTask.this.f5598b.onError(i3, fileStruct);
                }
            }

            @Override // com.jieli.filebrowse.interfaces.DeleteCallback
            public void onFinish() {
                DeleteFileTask deleteFileTask = DeleteFileTask.this;
                JL_Log.i(deleteFileTask.tag, "deleteFileByCluster", CommonUtil.formatString("onFinish : success = %d, failed = %d", Integer.valueOf(deleteFileTask.f5599c), Integer.valueOf(listAsList.size() - DeleteFileTask.this.f5599c)));
                if (DeleteFileTask.this.f5598b != null) {
                    DeleteFileTask.this.f5598b.onFinish();
                }
                DeleteFileTask.this.d();
            }

            @Override // com.jieli.filebrowse.interfaces.DeleteCallback
            public void onSuccess(FileStruct fileStruct) {
                DeleteFileTask.b(DeleteFileTask.this);
                DeleteFileTask.this.callbackProgress((DeleteFileTask.this.f5599c * 100) / listAsList.size());
                if (DeleteFileTask.this.f5598b != null) {
                    DeleteFileTask.this.f5598b.onSuccess(fileStruct);
                }
            }
        });
        if (iDeleteFile != 0) {
            onFailed("deleteFileByCluster", iDeleteFile);
        }
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public BluetoothDevice getDevice() {
        return this.f5597a.getDevice();
    }

    public void onFailed(String str, int i3) {
        onFailed(str, i3, ErrorCode.code2Msg(i3));
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public int start() {
        int iCheckDeviceIsReady = checkDeviceIsReady();
        if (iCheckDeviceIsReady != 0) {
            return iCheckDeviceIsReady;
        }
        c();
        e();
        return 0;
    }

    private void c() {
        setFileWorkState(getDevice(), true);
        callbackStart();
    }

    public final void d() {
        setFileWorkState(getDevice(), false);
        callbackStop();
    }

    public void onFailed(String str, int i3, String str2) {
        JL_Log.w(this.tag, "onFailed", CommonUtil.formatString("%s : code = %d, %s.", str, Integer.valueOf(i3), str2));
        setFileWorkState(getDevice(), false);
        callbackError(i3, str2);
    }
}
