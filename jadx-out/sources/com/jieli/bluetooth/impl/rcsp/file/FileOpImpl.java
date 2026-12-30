package com.jieli.bluetooth.impl.rcsp.file;

import a3.n;
import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.file.BrowseResult;
import com.jieli.bluetooth.bean.file.op.CreateFileParam;
import com.jieli.bluetooth.bean.file.op.DeleteFileParam;
import com.jieli.bluetooth.bean.file.op.ReadFileParam;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.rcsp.BaseFunction;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.impl.rcsp.task.CreateFileTask;
import com.jieli.bluetooth.impl.rcsp.task.DeleteFileTask;
import com.jieli.bluetooth.impl.rcsp.task.ReadFileTask;
import com.jieli.bluetooth.impl.rcsp.task.TaskBase;
import com.jieli.bluetooth.interfaces.rcsp.IFileOp;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.filebrowse.FileBrowseManager;
import com.jieli.filebrowse.bean.FileStruct;
import com.jieli.filebrowse.bean.Folder;
import com.jieli.filebrowse.bean.RegFile;
import com.jieli.filebrowse.bean.SDCardBean;
import com.jieli.filebrowse.interfaces.DeleteCallback;
import com.jieli.filebrowse.interfaces.FileObserver;
import com.jieli.filebrowse.interfaces.OperatCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FileOpImpl extends BaseFunction implements IFileOp {
    public static volatile FileOpImpl f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileBrowseManager f5524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TaskBase f5525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BrowseParam f5526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OnRcspActionCallback<Boolean> f5527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FileObserver f5528e;

    public FileOpImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
        this.f5525b = null;
        FileObserver fileObserver = new FileObserver() { // from class: com.jieli.bluetooth.impl.rcsp.file.FileOpImpl.2
            @Override // com.jieli.filebrowse.interfaces.FileObserver
            public void OnFlayCallback(boolean z4) {
                OnRcspActionCallback onRcspActionCallback = FileOpImpl.this.f5527d;
                if (onRcspActionCallback == null) {
                    return;
                }
                onRcspActionCallback.onSuccess(FileOpImpl.this.a(), Boolean.valueOf(z4));
                FileOpImpl.this.f5527d = null;
            }

            @Override // com.jieli.filebrowse.interfaces.FileObserver
            public void onFileReadFailed(int i3) {
                BrowseParam browseParam = FileOpImpl.this.f5526c;
                if (browseParam == null) {
                    return;
                }
                OnFlowStateCallback<BrowseResult> callback = browseParam.getCallback();
                BluetoothDevice device = browseParam.getDevice();
                FileOpImpl.this.b();
                FileOpImpl.this.a("onFileReadFailed", callback, device, i3);
            }

            @Override // com.jieli.filebrowse.interfaces.FileObserver
            public void onFileReadStart() {
            }

            @Override // com.jieli.filebrowse.interfaces.FileObserver
            public void onFileReadStop(boolean z4) {
                BrowseParam browseParam = FileOpImpl.this.f5526c;
                if (browseParam == null) {
                    return;
                }
                OnFlowStateCallback<BrowseResult> callback = browseParam.getCallback();
                BrowseResult browseResult = new BrowseResult(browseParam.getFolder(), new ArrayList(browseParam.getFiles()), z4);
                FileOpImpl.this.b();
                if (callback != null) {
                    callback.onStop(FileOpImpl.this.a(), browseResult);
                }
            }

            @Override // com.jieli.filebrowse.interfaces.FileObserver
            public void onFileReceiver(List<FileStruct> list) {
                BrowseParam browseParam = FileOpImpl.this.f5526c;
                if (browseParam == null) {
                    return;
                }
                browseParam.getFiles().addAll(list);
            }

            @Override // com.jieli.filebrowse.interfaces.FileObserver
            public void onSdCardStatusChange(List<SDCardBean> list) {
            }
        };
        this.f5528e = fileObserver;
        FileBrowseManager fileBrowseManager = FileBrowseManager.getInstance();
        this.f5524a = fileBrowseManager;
        fileBrowseManager.addFileObserver(fileObserver);
    }

    public static FileOpImpl instance(RcspOpImpl rcspOpImpl) {
        if (f == null) {
            synchronized (FileOpImpl.class) {
                try {
                    if (f == null) {
                        f = new FileOpImpl(rcspOpImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IFileOp
    public void cancelBigFileTransfer(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (isFileTransferring(bluetoothDevice)) {
            int iCancel = this.f5525b.cancel(i3);
            JL_Log.i(this.tag, "cancelBigFileTransfer", "ret = " + iCancel);
            if (iCancel == 0) {
                if (onRcspActionCallback != null) {
                    onRcspActionCallback.onSuccess(bluetoothDevice, Boolean.TRUE);
                    return;
                }
                return;
            }
        }
        if (onRcspActionCallback != null) {
            onRcspActionCallback.onSuccess(bluetoothDevice, Boolean.FALSE);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IFileOp
    public void createBigFile(CreateFileParam createFileParam, OnTaskStateListener onTaskStateListener) {
        TaskBase taskBase = this.f5525b;
        if (taskBase != null && taskBase.isRun()) {
            a("createBigFile", onTaskStateListener, 12305);
            return;
        }
        CreateFileTask createFileTask = new CreateFileTask(this.rcspOp, createFileParam, onTaskStateListener);
        this.f5525b = createFileTask;
        int iStart = createFileTask.start();
        if (iStart != 0) {
            a("createBigFile", onTaskStateListener, iStart);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IFileOp
    public void deleteFile(DeleteFileParam deleteFileParam, DeleteCallback deleteCallback) {
        TaskBase taskBase = this.f5525b;
        if (taskBase != null && taskBase.isRun()) {
            if (deleteCallback != null) {
                deleteCallback.onError(12305, null);
                deleteCallback.onFinish();
                return;
            }
            return;
        }
        DeleteFileTask deleteFileTask = new DeleteFileTask(this.rcspOp, deleteFileParam, deleteCallback, null);
        this.f5525b = deleteFileTask;
        int iStart = deleteFileTask.start();
        if (iStart == 0 || deleteCallback == null) {
            return;
        }
        deleteCallback.onError(iStart, null);
        deleteCallback.onFinish();
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BaseFunction, com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice, com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void destroy() {
        super.destroy();
        TaskBase taskBase = this.f5525b;
        if (taskBase != null) {
            taskBase.cancel(0);
            this.f5525b = null;
        }
        b();
        this.f5527d = null;
        this.f5524a.removeFileObserver(this.f5528e);
        f = null;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IFileOp
    public void formatStorage(final SDCardBean sDCardBean, final OnFlowStateCallback<Integer> onFlowStateCallback) {
        final BluetoothDevice device = sDCardBean.getDevice();
        if (device == null) {
            device = a();
        }
        if (onFlowStateCallback != null) {
            onFlowStateCallback.onStart(device);
        }
        int device2 = this.f5524a.formatDevice(sDCardBean, new OperatCallback() { // from class: com.jieli.bluetooth.impl.rcsp.file.FileOpImpl.1
            @Override // com.jieli.filebrowse.interfaces.OperatCallback
            public void onError(int i3) {
                FileOpImpl.this.a("formatStorage", onFlowStateCallback, device, i3);
            }

            @Override // com.jieli.filebrowse.interfaces.OperatCallback
            public void onSuccess() {
                OnFlowStateCallback onFlowStateCallback2 = onFlowStateCallback;
                if (onFlowStateCallback2 != null) {
                    onFlowStateCallback2.onStop(device, Integer.valueOf(sDCardBean.getDevHandler()));
                }
            }
        });
        if (device2 != 0) {
            a("formatStorage", onFlowStateCallback, device, device2);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IFileOp
    public Folder getCurrentFolder(SDCardBean sDCardBean) {
        return this.f5524a.getCurrentReadFile(sDCardBean);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IFileOp
    public List<SDCardBean> getOnlineStorage() {
        return this.f5524a.getOnlineDev();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IFileOp
    public boolean isFileOperating(BluetoothDevice bluetoothDevice) {
        return this.f5524a.isReading() || isFlowRunning(bluetoothDevice, 1);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IFileOp
    public boolean isFileTransferring(BluetoothDevice bluetoothDevice) {
        TaskBase taskBase = this.f5525b;
        return ((taskBase instanceof CreateFileTask) || (taskBase instanceof ReadFileTask)) && taskBase.isRun();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IFileOp
    public void listFiles(BluetoothDevice bluetoothDevice, Folder folder, int i3, int i6, OnFlowStateCallback<BrowseResult> onFlowStateCallback) {
        if (this.f5526c != null) {
            a("listFiles", onFlowStateCallback, bluetoothDevice, 12305);
            return;
        }
        this.f5526c = new BrowseParam(bluetoothDevice, folder, i3, i6, onFlowStateCallback);
        if (this.f5524a.getPageSize() != i6) {
            this.f5524a.setPageSize(i6);
        }
        if (onFlowStateCallback != null) {
            onFlowStateCallback.onStart(bluetoothDevice);
        }
        int iListFiles = this.f5524a.listFiles(folder, i3);
        if (iListFiles != 0) {
            b();
            a("listFiles", onFlowStateCallback, bluetoothDevice, iListFiles);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IFileOp
    public void playMusic(BluetoothDevice bluetoothDevice, RegFile regFile, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (this.f5527d != null) {
            n.s(12305, this.tag, "playMusic", onRcspActionCallback, bluetoothDevice);
            return;
        }
        this.f5527d = onRcspActionCallback;
        int iPlayFile = this.f5524a.playFile(regFile);
        if (iPlayFile != 0) {
            n.s(iPlayFile, this.tag, "playMusic", onRcspActionCallback, bluetoothDevice);
            this.f5527d = null;
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IFileOp
    public void readBigFile(ReadFileParam readFileParam, OnTaskStateListener onTaskStateListener) {
        TaskBase taskBase = this.f5525b;
        if (taskBase != null && taskBase.isRun()) {
            a("readBigFile", onTaskStateListener, 12305);
            return;
        }
        ReadFileTask readFileTask = new ReadFileTask(this.rcspOp, readFileParam, onTaskStateListener);
        this.f5525b = readFileTask;
        int iStart = readFileTask.start();
        if (iStart != 0) {
            a("readBigFile", onTaskStateListener, iStart);
        }
    }

    public final void b() {
        BrowseParam browseParam = this.f5526c;
        if (browseParam != null) {
            browseParam.getFiles().clear();
        }
        this.f5526c = null;
    }

    public final BluetoothDevice a() {
        return this.rcspOp.getConnectedDevice();
    }

    public final <T> void a(String str, OnFlowStateCallback<T> onFlowStateCallback, BluetoothDevice bluetoothDevice, int i3) {
        a(str, onFlowStateCallback, bluetoothDevice, i3, ErrorCode.code2Msg(i3));
    }

    public final <T> void a(String str, OnFlowStateCallback<T> onFlowStateCallback, BluetoothDevice bluetoothDevice, int i3, String str2) {
        JL_Log.e(this.tag, str, "(onFlowError) ---> device : " + bluetoothDevice + ", code : " + i3 + ", " + str2);
        if (onFlowStateCallback == null) {
            return;
        }
        onFlowStateCallback.onError(bluetoothDevice, i3, str2);
    }

    public final void a(String str, OnTaskStateListener onTaskStateListener, int i3) {
        a(str, onTaskStateListener, i3, ErrorCode.code2Msg(i3));
    }

    public final void a(String str, OnTaskStateListener onTaskStateListener, int i3, String str2) {
        JL_Log.e(this.tag, str, "(onTaskError) ---> code : " + i3 + ", " + str2);
        if (onTaskStateListener == null) {
            return;
        }
        onTaskStateListener.onError(i3, str2);
    }
}
