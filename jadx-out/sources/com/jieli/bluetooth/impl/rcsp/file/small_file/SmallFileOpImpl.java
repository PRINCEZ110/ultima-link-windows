package com.jieli.bluetooth.impl.rcsp.file.small_file;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.bean.file.small.SmallFileData;
import com.jieli.bluetooth.bean.file.small.SmallFileInfo;
import com.jieli.bluetooth.bean.file.small.response.DeleteSmallFileResponse;
import com.jieli.bluetooth.bean.file.small.response.QuerySmallFileResponse;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.rcsp.BaseFunction;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.impl.rcsp.task.TaskBase;
import com.jieli.bluetooth.impl.rcsp.task.small_file.CreateSmallFileTask;
import com.jieli.bluetooth.impl.rcsp.task.small_file.ReadSmallFileTask;
import com.jieli.bluetooth.impl.rcsp.task.small_file.UpdateSmallFileTask;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener;
import com.jieli.bluetooth.interfaces.rcsp.small_file.ISmallFileOp;
import com.jieli.bluetooth.interfaces.rcsp.small_file.OnSmallFileListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SmallFileOpImpl extends BaseFunction implements ISmallFileOp {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile SmallFileOpImpl f5534d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, List<SmallFileInfo>> f5535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CallbackManager f5536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TaskBase f5537c;

    public static class CallbackManager extends CbBasicHelper<OnSmallFileListener> implements OnSmallFileListener {
        public CallbackManager(Handler handler) {
            super(handler);
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.small_file.OnSmallFileListener
        public void onSmallFileChange(final BluetoothDevice bluetoothDevice, final int i3, final List<SmallFileInfo> list) {
            postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.impl.rcsp.file.small_file.c
                @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
                public final void onCallback(Object obj) {
                    ((OnSmallFileListener) obj).onSmallFileChange(bluetoothDevice, i3, list);
                }
            });
        }
    }

    public class CustomTaskListener<T> implements OnTaskStateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BluetoothDevice f5542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final OnFlowStateCallback<T> f5543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IGetResult<T> f5544c;

        public CustomTaskListener(BluetoothDevice bluetoothDevice, OnFlowStateCallback<T> onFlowStateCallback, IGetResult<T> iGetResult) {
            this.f5542a = bluetoothDevice;
            this.f5543b = onFlowStateCallback;
            this.f5544c = iGetResult;
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener
        public void onCancel(int i3) {
            onError(ErrorCode.SUB_ERR_OPERATION_CANCEL, ErrorCode.code2Msg(ErrorCode.SUB_ERR_OPERATION_CANCEL));
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener
        public void onError(int i3, String str) {
            SmallFileOpImpl.this.a(this.f5543b, this.f5542a, i3, str);
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener
        public void onProgress(int i3) {
            OnFlowStateCallback<T> onFlowStateCallback = this.f5543b;
            if (onFlowStateCallback != null) {
                onFlowStateCallback.onProgress(this.f5542a, i3);
            }
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener
        public void onStart() {
            OnFlowStateCallback<T> onFlowStateCallback = this.f5543b;
            if (onFlowStateCallback != null) {
                onFlowStateCallback.onStart(this.f5542a);
            }
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener
        public void onStop() {
            IGetResult<T> iGetResult = this.f5544c;
            T result = iGetResult == null ? null : iGetResult.getResult();
            SmallFileOpImpl.this.f5537c = null;
            OnFlowStateCallback<T> onFlowStateCallback = this.f5543b;
            if (onFlowStateCallback != null) {
                onFlowStateCallback.onStop(this.f5542a, result);
            }
        }
    }

    public interface IGetResult<T> {
        T getResult();
    }

    public SmallFileOpImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
        this.f5535a = new HashMap();
        this.f5536b = new CallbackManager(this.uiHandler);
    }

    public static SmallFileOpImpl getInstance(RcspOpImpl rcspOpImpl) {
        if (f5534d == null) {
            synchronized (SmallFileOpImpl.class) {
                try {
                    if (f5534d == null) {
                        f5534d = new SmallFileOpImpl(rcspOpImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5534d;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.small_file.ISmallFileOp
    public void addOnSmallFileListener(OnSmallFileListener onSmallFileListener) {
        this.f5536b.addCallback(onSmallFileListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.small_file.ISmallFileOp
    public void createSmallFile(BluetoothDevice bluetoothDevice, CreateSmallFileTask.Param param, OnFlowStateCallback<SmallFileInfo> onFlowStateCallback) {
        if (bluetoothDevice == null) {
            if (onFlowStateCallback != null) {
                onFlowStateCallback.onError(null, 4097, ErrorCode.code2Msg(4097));
                return;
            }
            return;
        }
        TaskBase taskBase = this.f5537c;
        if (taskBase != null && taskBase.isRun()) {
            a(onFlowStateCallback, bluetoothDevice, 12305);
            return;
        }
        CreateSmallFileTask createSmallFileTask = new CreateSmallFileTask(this.rcspOp, bluetoothDevice, param, new CustomTaskListener(bluetoothDevice, onFlowStateCallback, new b(this, bluetoothDevice, 0)));
        this.f5537c = createSmallFileTask;
        int iStart = createSmallFileTask.start();
        if (iStart != 0) {
            a(onFlowStateCallback, bluetoothDevice, iStart);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.small_file.ISmallFileOp
    public void deleteSmallFile(BluetoothDevice bluetoothDevice, final int i3, final int i6, OnRcspActionCallback<Integer> onRcspActionCallback) {
        this.rcspOp.sendRcspCommand(bluetoothDevice, SmallFileTransferCmd.buildDeleteFileCmd(i3, i6), new CustomRcspActionCallback("deleteSmallFile", onRcspActionCallback, new IResponseParser<Integer>() { // from class: com.jieli.bluetooth.impl.rcsp.file.small_file.SmallFileOpImpl.2
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public Integer obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (commandBase == null || commandBase.getStatus() != 0) {
                    return -1;
                }
                SmallFileTransferCmd.Response response = (SmallFileTransferCmd.Response) ((SmallFileTransferCmd) commandBase).getResponse();
                if (!(response instanceof DeleteSmallFileResponse)) {
                    JL_Log.w(((BaseFunction) SmallFileOpImpl.this).tag, "deleteSmallFile", "Not found delete response.");
                    return -1;
                }
                if (((DeleteSmallFileResponse) response).getResult() == 0) {
                    SmallFileOpImpl.this.a(bluetoothDevice2, i3, i6);
                }
                return 0;
            }
        }));
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BaseFunction, com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice, com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void destroy() {
        super.destroy();
        this.f5535a.clear();
        this.f5536b.release();
        f5534d = null;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.small_file.ISmallFileOp
    public boolean isOperating(BluetoothDevice bluetoothDevice) {
        return isFlowRunning(bluetoothDevice, 1);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.small_file.ISmallFileOp
    public void querySmallFiles(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<List<SmallFileInfo>> onRcspActionCallback) {
        if (bluetoothDevice == null) {
            n.s(4097, this.tag, "querySmallFiles", onRcspActionCallback, null);
            return;
        }
        List<SmallFileInfo> listA = a(bluetoothDevice, i3);
        if (listA == null || listA.isEmpty()) {
            this.rcspOp.sendRcspCommand(bluetoothDevice, SmallFileTransferCmd.buildQueryFileCmd(i3), new CustomRcspActionCallback("querySmallFiles", onRcspActionCallback, new IResponseParser<List<SmallFileInfo>>() { // from class: com.jieli.bluetooth.impl.rcsp.file.small_file.SmallFileOpImpl.1
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    return 0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public List<SmallFileInfo> obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    if (commandBase == null || commandBase.getStatus() != 0) {
                        return Collections.EMPTY_LIST;
                    }
                    SmallFileTransferCmd.Response response = (SmallFileTransferCmd.Response) ((SmallFileTransferCmd) commandBase).getResponse();
                    if (!(response instanceof QuerySmallFileResponse)) {
                        return Collections.EMPTY_LIST;
                    }
                    QuerySmallFileResponse querySmallFileResponse = (QuerySmallFileResponse) response;
                    List<SmallFileInfo> files = querySmallFileResponse.getFiles();
                    SmallFileOpImpl.this.f5535a.put(SmallFileOpImpl.this.b(bluetoothDevice2, querySmallFileResponse.getFileType()), files);
                    SmallFileOpImpl.this.f5536b.onSmallFileChange(bluetoothDevice2, querySmallFileResponse.getFileType(), files);
                    return files;
                }
            }));
            return;
        }
        JL_Log.d(this.tag, "querySmallFiles", "Successfully queried the file cache. size : " + listA.size());
        if (onRcspActionCallback != null) {
            onRcspActionCallback.onSuccess(bluetoothDevice, listA);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.small_file.ISmallFileOp
    public void readSmallFile(BluetoothDevice bluetoothDevice, ReadSmallFileTask.Param param, OnFlowStateCallback<SmallFileData> onFlowStateCallback) {
        if (bluetoothDevice == null) {
            if (onFlowStateCallback != null) {
                onFlowStateCallback.onError(null, 4097, ErrorCode.code2Msg(4097));
                return;
            }
            return;
        }
        TaskBase taskBase = this.f5537c;
        if (taskBase != null && taskBase.isRun()) {
            a(onFlowStateCallback, bluetoothDevice, 12305);
            return;
        }
        ReadSmallFileTask readSmallFileTask = new ReadSmallFileTask(this.rcspOp, bluetoothDevice, param, new CustomTaskListener(bluetoothDevice, onFlowStateCallback, new IGetResult() { // from class: com.jieli.bluetooth.impl.rcsp.file.small_file.a
            @Override // com.jieli.bluetooth.impl.rcsp.file.small_file.SmallFileOpImpl.IGetResult
            public final Object getResult() {
                return this.f5546a.a();
            }
        }));
        this.f5537c = readSmallFileTask;
        int iStart = readSmallFileTask.start();
        if (iStart != 0) {
            a(onFlowStateCallback, bluetoothDevice, iStart);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.small_file.ISmallFileOp
    public void removeOnSmallFileListener(OnSmallFileListener onSmallFileListener) {
        this.f5536b.removeCallback(onSmallFileListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.small_file.ISmallFileOp
    public void updateSmallFile(BluetoothDevice bluetoothDevice, UpdateSmallFileTask.Param param, OnFlowStateCallback<SmallFileInfo> onFlowStateCallback) {
        if (bluetoothDevice == null) {
            if (onFlowStateCallback != null) {
                onFlowStateCallback.onError(null, 4097, ErrorCode.code2Msg(4097));
                return;
            }
            return;
        }
        TaskBase taskBase = this.f5537c;
        if (taskBase != null && taskBase.isRun()) {
            a(onFlowStateCallback, bluetoothDevice, 12305);
            return;
        }
        UpdateSmallFileTask updateSmallFileTask = new UpdateSmallFileTask(this.rcspOp, bluetoothDevice, param, new CustomTaskListener(bluetoothDevice, onFlowStateCallback, new b(this, bluetoothDevice, 1)));
        this.f5537c = updateSmallFileTask;
        int iStart = updateSmallFileTask.start();
        if (iStart != 0) {
            a(onFlowStateCallback, bluetoothDevice, iStart);
        }
    }

    public final /* synthetic */ SmallFileInfo b(BluetoothDevice bluetoothDevice) {
        TaskBase taskBase = this.f5537c;
        SmallFileInfo smallFileInfo = taskBase instanceof UpdateSmallFileTask ? ((UpdateSmallFileTask) taskBase).getSmallFileInfo() : null;
        a(bluetoothDevice, smallFileInfo);
        return smallFileInfo;
    }

    public final String b(BluetoothDevice bluetoothDevice, int i3) {
        if (bluetoothDevice == null) {
            return "";
        }
        return bluetoothDevice.getAddress() + "_" + i3;
    }

    public final /* synthetic */ SmallFileData a() {
        TaskBase taskBase = this.f5537c;
        if (taskBase instanceof ReadSmallFileTask) {
            return ((ReadSmallFileTask) taskBase).getSmallFileData();
        }
        return null;
    }

    public final /* synthetic */ SmallFileInfo a(BluetoothDevice bluetoothDevice) {
        TaskBase taskBase = this.f5537c;
        SmallFileInfo smallFileInfo = taskBase instanceof CreateSmallFileTask ? ((CreateSmallFileTask) taskBase).getSmallFileInfo() : null;
        a(bluetoothDevice, smallFileInfo);
        return smallFileInfo;
    }

    public final List<SmallFileInfo> a(BluetoothDevice bluetoothDevice, int i3) {
        String strB = b(bluetoothDevice, i3);
        if (strB.isEmpty()) {
            return null;
        }
        return this.f5535a.get(strB);
    }

    public final void a(BluetoothDevice bluetoothDevice, SmallFileInfo smallFileInfo) {
        List<SmallFileInfo> listA;
        SmallFileInfo next;
        if (smallFileInfo == null || (listA = a(bluetoothDevice, smallFileInfo.getType())) == null || listA.isEmpty()) {
            return;
        }
        Iterator<SmallFileInfo> it = listA.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.getId() != smallFileInfo.getId());
        if (next != null) {
            listA.remove(next);
        }
        listA.add(smallFileInfo);
        this.f5535a.put(b(bluetoothDevice, smallFileInfo.getType()), listA);
        this.f5536b.onSmallFileChange(bluetoothDevice, smallFileInfo.getType(), listA);
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, int i6) {
        SmallFileInfo next;
        List<SmallFileInfo> listA = a(bluetoothDevice, i3);
        if (listA == null || listA.isEmpty()) {
            return;
        }
        Iterator<SmallFileInfo> it = listA.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.getId() != i6);
        if (next != null) {
            listA.remove(next);
            this.f5535a.put(b(bluetoothDevice, i3), listA);
            this.f5536b.onSmallFileChange(bluetoothDevice, i3, listA);
        }
    }

    public final <T> void a(OnFlowStateCallback<T> onFlowStateCallback, BluetoothDevice bluetoothDevice, int i3) {
        a(onFlowStateCallback, bluetoothDevice, i3, ErrorCode.code2Msg(i3));
    }

    public final <T> void a(OnFlowStateCallback<T> onFlowStateCallback, BluetoothDevice bluetoothDevice, int i3, String str) {
        if (i3 != 12305) {
            this.f5537c = null;
        }
        if (onFlowStateCallback != null) {
            onFlowStateCallback.onError(bluetoothDevice, i3, str);
        }
    }
}
