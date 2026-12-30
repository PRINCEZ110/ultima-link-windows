package com.jieli.filebrowse;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.emoji2.text.l;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.filebrowse.bean.File;
import com.jieli.filebrowse.bean.FileStruct;
import com.jieli.filebrowse.bean.Folder;
import com.jieli.filebrowse.bean.PathData;
import com.jieli.filebrowse.bean.RegFile;
import com.jieli.filebrowse.bean.SDCardBean;
import com.jieli.filebrowse.callback.FileObserverCbManager;
import com.jieli.filebrowse.callback.LrcReadObserverCbManager;
import com.jieli.filebrowse.impl.RcspFileBrowseHandler;
import com.jieli.filebrowse.impl.RcspFileBrowseImpl;
import com.jieli.filebrowse.impl.RcspLrcReadImpl;
import com.jieli.filebrowse.interfaces.DeleteCallback;
import com.jieli.filebrowse.interfaces.FileBrowseOperator;
import com.jieli.filebrowse.interfaces.FileObserver;
import com.jieli.filebrowse.interfaces.LrcDecoder;
import com.jieli.filebrowse.interfaces.OnFileBrowseCallback;
import com.jieli.filebrowse.interfaces.OperatCallback;
import com.jieli.filebrowse.interfaces.lrc.LrcReadObserver;
import com.jieli.filebrowse.interfaces.lrc.LrcReadOperator;
import com.jieli.filebrowse.interfaces.lrc.OnLrcCallback;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FileBrowseManager implements OnFileBrowseCallback, OnLrcCallback {
    public static int MAX_FOLDER_LEVEL = 8;
    public static long WAITING_CMD_TIMEOUT = 20000;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f6034t = "FileBrowseManager";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f6035u = 4112;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static volatile FileBrowseManager f6036v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f6037w = 3072;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static String f6038x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RcspOpImpl f6039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileBrowseOperator f6040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LrcReadOperator f6041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FileObserverCbManager f6042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LrcReadObserverCbManager f6043e;
    public final Map<String, Folder> f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ByteArrayOutputStream f6044g = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<SDCardBean> f6045h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6046i = 10;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f6047j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile SDCardBean f6048k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile PathData f6049l;
    public volatile RcspFileBrowseHandler m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Handler f6050n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f6051o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6052p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public FileStruct f6053q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LrcDecoder f6054r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6055s;

    public FileBrowseManager() {
        Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.filebrowse.FileBrowseManager.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == 4112) {
                    int i3 = message.arg1;
                    String str = FileBrowseManager.f6034t;
                    StringBuilder sbP = n.p(i3, "type = ", ", ");
                    sbP.append(FileBrowseManager.this.f6048k);
                    JL_Log.d(str, "MSG_WAITING_FOR_DATA_TIMEOUT", sbP.toString());
                    if (i3 == 1) {
                        FileBrowseManager.this.d();
                        FileBrowseManager.this.f6042d.OnFlayCallback(false);
                    } else {
                        FileBrowseManager.this.onFileReadFailed(12304);
                    }
                }
                return true;
            }
        });
        this.f6050n = handler;
        this.f6052p = 0;
        this.f6055s = true;
        this.f6042d = new FileObserverCbManager(handler);
        this.f6043e = new LrcReadObserverCbManager(handler);
    }

    public static FileBrowseManager getInstance() {
        if (f6036v == null) {
            synchronized (FileBrowseManager.class) {
                f6036v = new FileBrowseManager();
            }
        }
        return f6036v;
    }

    public void addFileObserver(FileObserver fileObserver) {
        this.f6042d.addCallback(fileObserver);
    }

    public void addLrcReadObserver(LrcReadObserver lrcReadObserver) {
        this.f6043e.addCallback(lrcReadObserver);
    }

    public int appenBrowse(FileStruct fileStruct, SDCardBean sDCardBean) {
        int iListFiles = 4097;
        if (fileStruct != null && sDCardBean != null) {
            if (b(sDCardBean)) {
                return 12306;
            }
            Folder currentReadFile = getCurrentReadFile(sDCardBean);
            if (currentReadFile == null) {
                JL_Log.w(f6034t, "appenBrowse", "No file found. " + fileStruct);
                return 24578;
            }
            File childFile = currentReadFile.getChildFile(fileStruct.getCluster());
            if (childFile == null) {
                childFile = new Folder(currentReadFile, fileStruct);
            }
            if (childFile.isFile()) {
                JL_Log.w(f6034t, "appenBrowse", "Target is not folder. " + fileStruct);
                return 4097;
            }
            Folder folder = (Folder) childFile;
            if (folder.getLevel() > MAX_FOLDER_LEVEL) {
                JL_Log.w(f6034t, "appenBrowse", "Folders are too deep. limit level = " + MAX_FOLDER_LEVEL);
                return 24577;
            }
            if (isReading()) {
                JL_Log.w(f6034t, "appenBrowse", "Reading file data.");
                return 12305;
            }
            String str = f6034t;
            JL_Log.d(str, "appenBrowse", folder.toString());
            this.f.put(a(sDCardBean), folder);
            iListFiles = listFiles(folder, 1);
            if (iListFiles != 0) {
                this.f.put(a(sDCardBean), currentReadFile);
                JL_Log.i(str, "appenBrowse", "result = " + iListFiles + ", target = " + folder + ",\n cacheFolder = " + currentReadFile);
            }
        }
        return iListFiles;
    }

    public int backBrowse(SDCardBean sDCardBean) {
        return backBrowse(sDCardBean, true);
    }

    public void cleanCache() {
        JL_Log.i(f6034t, "cleanCache", "clear all");
        Iterator<SDCardBean> it = this.f6045h.iterator();
        while (it.hasNext()) {
            cleanCache(it.next());
        }
        this.f6045h.clear();
    }

    public final void d() {
        a(false);
        this.f6044g.reset();
        b();
        this.f6050n.removeCallbacksAndMessages(null);
        this.f6048k = null;
        this.f6049l = null;
    }

    public int deleteFile(SDCardBean sDCardBean, List<FileStruct> list, DeleteCallback deleteCallback) {
        if (sDCardBean == null || list == null || list.isEmpty()) {
            return 4097;
        }
        if (b(sDCardBean)) {
            return 12306;
        }
        if (isReading()) {
            return 12305;
        }
        return a(sDCardBean, new ArrayList(list), deleteCallback);
    }

    public int formatDevice(final SDCardBean sDCardBean, final OperatCallback operatCallback) {
        if (sDCardBean == null) {
            return 4097;
        }
        if (b(sDCardBean)) {
            return 12306;
        }
        if (isReading()) {
            return 12305;
        }
        a(true);
        this.f6040b.formatDevice(sDCardBean.getDevHandler(), new OperatCallback() { // from class: com.jieli.filebrowse.FileBrowseManager.2
            @Override // com.jieli.filebrowse.interfaces.OperatCallback
            public void onError(int i3) {
                FileBrowseManager.this.d();
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onError(i3);
                }
            }

            @Override // com.jieli.filebrowse.interfaces.OperatCallback
            public void onSuccess() {
                FileBrowseManager.this.cleanCache(sDCardBean);
                FileBrowseManager.this.d();
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onSuccess();
                }
            }
        });
        return 0;
    }

    public List<FileStruct> getCurrentFileStructs(SDCardBean sDCardBean) {
        Folder currentReadFile = getCurrentReadFile(sDCardBean);
        return currentReadFile == null ? new ArrayList() : currentReadFile.getChildFileStructs();
    }

    public Folder getCurrentReadFile(SDCardBean sDCardBean) {
        if (b(sDCardBean)) {
            return null;
        }
        return this.f.get(a(sDCardBean));
    }

    public List<SDCardBean> getOnlineDev() {
        ArrayList arrayList = new ArrayList();
        for (SDCardBean sDCardBean : getSdCardBeans()) {
            if (sDCardBean.isOnline()) {
                arrayList.add(sDCardBean);
            }
        }
        return arrayList;
    }

    public SDCardBean getOnlineStorage(FileStruct fileStruct) {
        if (fileStruct == null) {
            return null;
        }
        return a(fileStruct.getDevIndex());
    }

    public int getPageSize() {
        return this.f6046i;
    }

    public List<SDCardBean> getSdCardBeans() {
        return new ArrayList(this.f6045h);
    }

    public void initRcsp(RcspOpImpl rcspOpImpl) {
        if (isRcspInit()) {
            return;
        }
        this.f6039a = rcspOpImpl;
        setFileBrowseOperator(new RcspFileBrowseImpl(rcspOpImpl));
        setLrcReadOperator(new RcspLrcReadImpl(rcspOpImpl));
        this.m = new RcspFileBrowseHandler(rcspOpImpl, this, this);
        rcspOpImpl.registerOnRcspCallback(this.m);
    }

    public boolean isOnline(int i3) {
        for (SDCardBean sDCardBean : getSdCardBeans()) {
            if (sDCardBean.getIndex() == i3) {
                return sDCardBean.isOnline();
            }
        }
        return false;
    }

    public boolean isOpenLrcCache() {
        return this.f6055s;
    }

    public boolean isRcspInit() {
        return this.f6039a != null;
    }

    public boolean isReading() {
        return this.f6047j;
    }

    public int listFiles(Folder folder, int i3) {
        return listFiles(folder, i3, true);
    }

    public int loadMore(SDCardBean sDCardBean) {
        if (b(sDCardBean)) {
            return 12306;
        }
        Folder currentReadFile = getCurrentReadFile(sDCardBean);
        if (currentReadFile == null) {
            return 24578;
        }
        if (currentReadFile.isLoadFinished(false)) {
            return 24576;
        }
        int childCount = currentReadFile.getChildCount() + 1;
        JL_Log.d(f6034t, "loadMore", currentReadFile + ", offset = " + childCount);
        return listFiles(currentReadFile, childCount);
    }

    @Override // com.jieli.filebrowse.interfaces.OnFileBrowseCallback
    public void onBluetoothConnectionChange(BluetoothDevice bluetoothDevice, int i3) {
        if (bluetoothDevice == null) {
            return;
        }
        JL_Log.i(f6034t, "onBluetoothConnectionChange", "device : " + BluetoothUtil.printBtDeviceInfo(bluetoothDevice) + ", status : " + BluetoothUtil.printConnectionState(i3));
        if (i3 == 0) {
            if (isReading()) {
                onFileReadFailed(8198);
            }
            cleanCache(bluetoothDevice);
        }
    }

    @Override // com.jieli.filebrowse.interfaces.OnFileBrowseCallback
    public void onFileDataReceive(byte[] bArr) {
        if (isReading()) {
            try {
                String str = f6034t;
                StringBuilder sb = new StringBuilder("data size = ");
                sb.append(bArr == null ? 0 : bArr.length);
                JL_Log.d(str, "onFileDataReceive", sb.toString());
                b(0);
                this.f6044g.write(bArr);
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        }
    }

    @Override // com.jieli.filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadFailed(int i3) {
        if (isReading()) {
            PathData pathData = this.f6049l;
            SDCardBean sDCardBean = this.f6048k;
            JL_Log.i(f6034t, "onFileReadFailed", "reason : " + i3);
            if (i3 == 3 && pathData != null && pathData.getRepeatTimes() > 0) {
                this.f6050n.postDelayed(new l(this, pathData, sDCardBean, 6), 500L);
            } else {
                d();
                this.f6042d.onFileReadFailed(i3);
            }
        }
    }

    @Override // com.jieli.filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadStart() {
        this.f6042d.onFileReadStart();
    }

    @Override // com.jieli.filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadStop(boolean z4) {
        if (isReading()) {
            SDCardBean sDCardBean = this.f6048k;
            PathData pathData = this.f6049l;
            byte[] byteArray = this.f6044g.toByteArray();
            String str = f6034t;
            JL_Log.d(str, "onFileReadStop", "isEnd = " + z4 + ", storage = " + sDCardBean + ", data size = " + byteArray.length);
            List<FileStruct> dataHasPacket = this.f6040b.dataHasPacket() ? FileBrowseUtil.parseDataHasPacket(byteArray) : FileBrowseUtil.parseData(byteArray);
            this.f6044g.reset();
            Folder currentReadFile = getCurrentReadFile(sDCardBean);
            if (currentReadFile == null) {
                JL_Log.w(str, "onFileReadStop", "not found read folder. " + sDCardBean);
                onFileReadFailed(24578);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (FileStruct fileStruct : dataHasPacket) {
                if (fileStruct != null) {
                    JL_Log.d(f6034t, "onFileReadStop", fileStruct.toString());
                    arrayList.add(fileStruct.isFile() ? new RegFile(currentReadFile, fileStruct) : new Folder(currentReadFile, fileStruct));
                }
            }
            if (!arrayList.isEmpty() && ((File) arrayList.get(0)).getDevIndex() != currentReadFile.getDevIndex()) {
                JL_Log.w(f6034t, "onFileReadStop", "File data does not match.");
                b(pathData, sDCardBean);
                return;
            }
            if (!z4 && dataHasPacket.isEmpty()) {
                z4 = true;
            }
            currentReadFile.addFiles(arrayList);
            currentReadFile.setLoadFinished(z4);
            d();
            this.f6042d.onFileReceiver(dataHasPacket);
            this.f6042d.onFileReadStop(z4);
        }
    }

    @Override // com.jieli.filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcDataReceive(byte[] bArr) throws Throwable {
        byte[] bArr2 = this.f6051o;
        if (bArr2 != null) {
            int i3 = this.f6052p;
            if (bArr.length + i3 > bArr2.length) {
                byte[] bArr3 = new byte[bArr2.length * 2];
                System.arraycopy(bArr2, 0, bArr3, 0, i3);
                this.f6051o = bArr3;
            }
            JL_Log.d(f6034t, "onLrcDataReceive", "lrcBuffer ---> " + CHexConverUtil.bytesToStr(this.f6051o));
            System.arraycopy(bArr, 3, this.f6051o, this.f6052p, bArr.length - 3);
            this.f6052p = (bArr.length - 3) + this.f6052p;
            if ((bArr[0] & 255) == 255) {
                onLrcReadStop();
            }
        }
    }

    @Override // com.jieli.filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadFailed(int i3) {
        JL_Log.d(f6034t, "onLrcReadFailed", "reason : " + i3);
        this.f6052p = 0;
        this.f6051o = null;
        this.f6043e.onLrcReadFailed(i3);
    }

    @Override // com.jieli.filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadStart() {
        this.f6052p = 0;
        this.f6051o = new byte[f6037w];
        this.f6043e.onLrcReadStart();
    }

    /* JADX WARN: Code duplicated, block: B:72:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.jieli.filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadStop() throws Throwable {
        int i3;
        String str;
        Throwable th;
        FileOutputStream fileOutputStream;
        byte[] bArr = this.f6051o;
        if (bArr == null || (i3 = this.f6052p) < 5) {
            onLrcReadFailed(-1);
            return;
        }
        byte[] bytes = new byte[i3];
        System.arraycopy(bArr, 0, bytes, 0, i3);
        LrcDecoder lrcDecoder = this.f6054r;
        if (lrcDecoder != null) {
            bytes = lrcDecoder.decode(bytes);
        }
        byte b3 = bytes[0];
        if (b3 == -1) {
            str = "utf_16le";
        } else if (b3 == -2 && bytes[1] == -1) {
            str = "utf_16be";
        } else {
            str = (b3 == -17 && bytes[1] == -69 && bytes[2] == -65) ? "utf-8" : "gbk";
        }
        try {
            bytes = new String(bytes, str).getBytes(StandardCharsets.UTF_8);
        } catch (UnsupportedEncodingException e7) {
            e7.printStackTrace();
        }
        try {
            fileOutputStream = new FileOutputStream(a(this.f6053q));
            try {
                try {
                    fileOutputStream.write(bytes);
                    this.f6052p = 0;
                    this.f6051o = null;
                    try {
                        fileOutputStream.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                    a(a(this.f6053q));
                } catch (Exception e9) {
                    e = e9;
                    e.printStackTrace();
                    onLrcReadFailed(20482);
                    this.f6052p = 0;
                    this.f6051o = null;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                this.f6052p = 0;
                this.f6051o = null;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
            this.f6052p = 0;
            this.f6051o = null;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th;
        }
    }

    @Override // com.jieli.filebrowse.interfaces.OnFileBrowseCallback
    public void onPlayCallback(boolean z4) {
        JL_Log.d(f6034t, "onPlayCallback", "isSuccess : " + z4);
        d();
        this.f6042d.OnFlayCallback(z4);
    }

    @Override // com.jieli.filebrowse.interfaces.OnFileBrowseCallback
    public void onSdCardChange(List<SDCardBean> list) {
        SDCardBean sDCardBean = this.f6048k;
        this.f6045h.clear();
        this.f6045h.addAll(list);
        for (SDCardBean sDCardBean2 : list) {
            if (!sDCardBean2.isOnline()) {
                cleanCache(sDCardBean2);
                if (sDCardBean2.equals(sDCardBean)) {
                    this.f6050n.removeCallbacksAndMessages(null);
                    if (isReading()) {
                        onFileReadFailed(12306);
                    }
                }
            } else if (getCurrentReadFile(sDCardBean2) == null) {
                this.f.put(a(sDCardBean2), File.createRootFolder(sDCardBean2.getIndex()));
            }
        }
        this.f6042d.onSdCardStatusChange(getOnlineDev());
    }

    public int playFile(FileStruct fileStruct, SDCardBean sDCardBean) {
        if (fileStruct != null && sDCardBean != null) {
            if (b(sDCardBean)) {
                return 12306;
            }
            Folder currentReadFile = getCurrentReadFile(sDCardBean);
            if (currentReadFile == null) {
                return 24578;
            }
            File childFile = currentReadFile.getChildFile(fileStruct.getCluster());
            if (childFile != null && !childFile.isFolder()) {
                return playFile((RegFile) childFile);
            }
        }
        return 4097;
    }

    public void release() {
        JL_Log.i(f6034t, "release", "");
        RcspOpImpl rcspOpImpl = this.f6039a;
        if (rcspOpImpl != null) {
            rcspOpImpl.unregisterOnRcspCallback(this.m);
        }
        d();
        cleanCache();
        this.f.clear();
        this.f6042d.release();
        this.f6043e.release();
        f6036v = null;
    }

    public void removeFileObserver(FileObserver fileObserver) {
        this.f6042d.removeCallback(fileObserver);
    }

    public void removeLrcReadObserver(LrcReadObserver lrcReadObserver) {
        this.f6043e.removeCallback(lrcReadObserver);
    }

    public void setFileBrowseOperator(FileBrowseOperator fileBrowseOperator) {
        this.f6040b = fileBrowseOperator;
    }

    public void setLrcDecoder(LrcDecoder lrcDecoder) {
        this.f6054r = lrcDecoder;
    }

    public void setLrcReadOperator(LrcReadOperator lrcReadOperator) {
        this.f6041c = lrcReadOperator;
    }

    public void setOpenLrcCache(boolean z4) {
        this.f6055s = z4;
    }

    public void setPageSize(int i3) {
        this.f6046i = i3;
    }

    public void startLrcRead(FileStruct fileStruct) {
        if (this.f6041c != null) {
            java.io.File file = new java.io.File(a(fileStruct));
            JL_Log.d(f6034t, "startLrcRead", "path : " + file.getPath());
            if (file.exists()) {
                if (isOpenLrcCache()) {
                    a(file.getPath());
                    return;
                }
                file.delete();
            }
            this.f6053q = fileStruct;
            this.f6041c.startLrcRead(new OperatCallback() { // from class: com.jieli.filebrowse.FileBrowseManager.5
                @Override // com.jieli.filebrowse.interfaces.OperatCallback
                public void onError(int i3) {
                    FileBrowseManager.this.onLrcReadFailed(i3);
                }

                @Override // com.jieli.filebrowse.interfaces.OperatCallback
                public void onSuccess() {
                    FileBrowseManager.this.onLrcReadStart();
                }
            });
        }
    }

    public final boolean b(SDCardBean sDCardBean) {
        if (sDCardBean == null) {
            return true;
        }
        return !isOnline(sDCardBean.getIndex());
    }

    public int backBrowse(SDCardBean sDCardBean, boolean z4) {
        if (sDCardBean == null) {
            return 4097;
        }
        if (b(sDCardBean)) {
            return 12306;
        }
        Folder currentReadFile = getCurrentReadFile(sDCardBean);
        if (currentReadFile == null) {
            return 24578;
        }
        if (isReading()) {
            JL_Log.w(f6034t, "backBrowse", "Reading file data.");
            return 12305;
        }
        Folder parent = currentReadFile.getParent();
        if (parent == null) {
            parent = currentReadFile;
        }
        String str = f6034t;
        JL_Log.d(str, "backBrowse", parent.toString());
        this.f.put(a(sDCardBean), parent);
        int iListFiles = listFiles(parent, 1, z4);
        if (iListFiles != 0) {
            this.f.put(a(sDCardBean), currentReadFile);
            JL_Log.d(str, "backBrowse", "result = " + iListFiles + ", target = " + parent + ",\n currentFolder = " + currentReadFile);
        }
        return iListFiles;
    }

    public final String c() {
        if (TextUtils.isEmpty(f6038x)) {
            Context mainContext = CommonUtil.getMainContext();
            if (mainContext == null) {
                return "";
            }
            StringBuilder sbQ = n.q(mainContext.getFilesDir().getPath());
            String str = java.io.File.separator;
            sbQ.append(str);
            sbQ.append(mainContext.getPackageName());
            sbQ.append(str);
            sbQ.append("lrcCache");
            f6038x = sbQ.toString();
        }
        java.io.File file = new java.io.File(f6038x);
        if (file.exists() || file.mkdirs()) {
            return file.getPath();
        }
        JL_Log.w(f6034t, "getLrcCachePath", "create lrc cache file failed.");
        return "";
    }

    public int listFiles(Folder folder, int i3, boolean z4) {
        if (folder == null) {
            return 4097;
        }
        SDCardBean onlineStorage = getOnlineStorage(folder);
        if (onlineStorage == null || b(onlineStorage)) {
            JL_Log.i(f6034t, "listFiles", CommonUtil.formatString("Storage[%s] is offline.", onlineStorage));
            return 12306;
        }
        if (onlineStorage.getDevice() == null) {
            JL_Log.i(f6034t, "listFiles", "Wrong parameters.");
            return 4097;
        }
        if (isReading()) {
            JL_Log.i(f6034t, "listFiles", "Reading file data.");
            return 12305;
        }
        List<FileStruct> listA = a(folder, i3);
        int size = listA.size();
        String str = f6034t;
        JL_Log.d(str, "listFiles", folder + ", offset = " + i3 + ", cacheFiles size = " + size);
        if (size > 0) {
            if (z4) {
                JL_Log.d(str, "listFiles", "callback cache file list.");
                this.f6050n.postDelayed(new a(0, this, listA, a(folder, listA.get(size - 1))), 300L);
            }
            return 0;
        }
        PathData pathDataConvertPathData = folder.convertPathData(onlineStorage, (short) i3, this.f6046i);
        if (pathDataConvertPathData == null) {
            JL_Log.i(str, "listFiles", "File is not in storage.");
            return 24579;
        }
        a(true);
        b(pathDataConvertPathData, onlineStorage);
        return 0;
    }

    public final void b(int i3) {
        b();
        Handler handler = this.f6050n;
        handler.sendMessageDelayed(handler.obtainMessage(4112, i3, 0), WAITING_CMD_TIMEOUT);
    }

    public final void b() {
        this.f6050n.removeMessages(4112);
    }

    public void cleanCache(BluetoothDevice bluetoothDevice) {
        Folder value;
        if (bluetoothDevice == null) {
            return;
        }
        JL_Log.i(f6034t, "cleanCache", "device : " + bluetoothDevice);
        for (Map.Entry<String, Folder> entry : this.f.entrySet()) {
            if (entry.getKey().endsWith(bluetoothDevice.getAddress()) && (value = entry.getValue()) != null) {
                entry.setValue(a(value));
            }
        }
    }

    public int deleteFile(List<FileStruct> list, DeleteCallback deleteCallback) {
        if (list == null || list.isEmpty()) {
            return 4097;
        }
        return deleteFile(getOnlineStorage(list.get(0)), new ArrayList(list), deleteCallback);
    }

    public final /* synthetic */ void a(List list, boolean z4) {
        this.f6042d.onFileReceiver(list);
        this.f6042d.onFileReadStop(z4);
    }

    public final void b(final PathData pathData, final SDCardBean sDCardBean) {
        if (pathData == null || sDCardBean == null) {
            return;
        }
        this.f6049l = pathData;
        this.f6048k = sDCardBean;
        JL_Log.d(f6034t, "sendPathDataToDevice", pathData + ", \n" + sDCardBean);
        this.f6040b.sendPathDataCmd(pathData, FileBrowseUtil.coverPathDataToCmd(pathData), new OperatCallback() { // from class: com.jieli.filebrowse.FileBrowseManager.4
            @Override // com.jieli.filebrowse.interfaces.OperatCallback
            public void onError(int i3) {
                String str = FileBrowseManager.f6034t;
                StringBuilder sbP = n.p(i3, "onError : code = ", ", data = ");
                sbP.append(pathData);
                sbP.append(", ");
                sbP.append(sDCardBean);
                JL_Log.d(str, "sendPathDataToDevice", sbP.toString());
                if (pathData.getType() == 0) {
                    FileBrowseManager.this.onFileReadFailed(i3);
                } else {
                    FileBrowseManager.this.onPlayCallback(false);
                }
            }

            @Override // com.jieli.filebrowse.interfaces.OperatCallback
            public void onSuccess() {
                FileBrowseManager.this.b(pathData.getType());
                if (pathData.getType() != 0) {
                    JL_Log.d(FileBrowseManager.f6034t, "sendPathDataToDevice", "Ready to play music.");
                } else {
                    JL_Log.d(FileBrowseManager.f6034t, "sendPathDataToDevice", "Ready to receive file data.");
                    FileBrowseManager.this.onFileReadStart();
                }
            }
        });
    }

    public int playFile(RegFile regFile) {
        if (regFile == null) {
            return 4097;
        }
        SDCardBean onlineStorage = getOnlineStorage(regFile);
        if (onlineStorage == null || b(onlineStorage)) {
            return 12306;
        }
        if (isReading()) {
            return 12305;
        }
        JL_Log.d(f6034t, "playFile", regFile.toString());
        a(true);
        b(regFile.convertPathData(onlineStorage, (short) 1, this.f6046i), onlineStorage);
        return 0;
    }

    public final /* synthetic */ void a(PathData pathData, SDCardBean sDCardBean) {
        pathData.setRepeatTimes(pathData.getRepeatTimes() - 1);
        b(pathData, sDCardBean);
    }

    public final void a(boolean z4) {
        this.f6047j = z4;
    }

    public final void b(FileStruct fileStruct) {
        SDCardBean sDCardBeanA;
        Folder currentReadFile;
        if (fileStruct == null || (sDCardBeanA = a(fileStruct.getDevIndex())) == null || (currentReadFile = getCurrentReadFile(sDCardBeanA)) == null) {
            return;
        }
        for (currentReadFile = getCurrentReadFile(sDCardBeanA); currentReadFile != null && !currentReadFile.removeFile(fileStruct.getCluster()); currentReadFile = currentReadFile.getParent()) {
        }
    }

    public final SDCardBean a(int i3) {
        for (SDCardBean sDCardBean : getSdCardBeans()) {
            if (i3 == sDCardBean.getIndex() && sDCardBean.isOnline()) {
                return sDCardBean;
            }
        }
        return null;
    }

    public void cleanCache(SDCardBean sDCardBean) {
        String strA;
        Folder folder;
        if (sDCardBean == null || (folder = this.f.get((strA = a(sDCardBean)))) == null) {
            return;
        }
        JL_Log.d(f6034t, "cleanCache", sDCardBean + ",\n " + folder);
        this.f.put(strA, a(folder));
    }

    public final int a(final SDCardBean sDCardBean, final List<FileStruct> list, final DeleteCallback deleteCallback) {
        if (sDCardBean == null || list == null) {
            return 4097;
        }
        if (list.isEmpty()) {
            return 0;
        }
        final boolean z4 = list.size() == 1;
        final FileStruct fileStructRemove = list.remove(list.size() - 1);
        a(true);
        this.f6040b.deleteFile(sDCardBean.getDevHandler(), fileStructRemove.isFile() ? (byte) 1 : (byte) 0, fileStructRemove.getCluster(), z4, new OperatCallback() { // from class: com.jieli.filebrowse.FileBrowseManager.3
            @Override // com.jieli.filebrowse.interfaces.OperatCallback
            public void onError(int i3) {
                FileBrowseManager.this.d();
                DeleteCallback deleteCallback2 = deleteCallback;
                if (deleteCallback2 != null) {
                    deleteCallback2.onError(i3, fileStructRemove);
                }
                if (!z4) {
                    FileBrowseManager.this.a(sDCardBean, list, deleteCallback);
                    return;
                }
                DeleteCallback deleteCallback3 = deleteCallback;
                if (deleteCallback3 != null) {
                    deleteCallback3.onFinish();
                }
            }

            @Override // com.jieli.filebrowse.interfaces.OperatCallback
            public void onSuccess() {
                FileBrowseManager.this.b(fileStructRemove);
                FileBrowseManager.this.d();
                DeleteCallback deleteCallback2 = deleteCallback;
                if (deleteCallback2 != null) {
                    deleteCallback2.onSuccess(fileStructRemove);
                }
                if (!z4) {
                    FileBrowseManager.this.a(sDCardBean, list, deleteCallback);
                    return;
                }
                DeleteCallback deleteCallback3 = deleteCallback;
                if (deleteCallback3 != null) {
                    deleteCallback3.onFinish();
                }
            }
        });
        return 0;
    }

    public final String a(SDCardBean sDCardBean) {
        if (sDCardBean == null) {
            return "";
        }
        BluetoothDevice device = sDCardBean.getDevice();
        if (device == null) {
            return String.valueOf(sDCardBean.getIndex());
        }
        return sDCardBean.getIndex() + "-" + device.getAddress();
    }

    public int appenBrowse(Folder folder) {
        if (folder == null) {
            return 4097;
        }
        SDCardBean sDCardBeanA = a(folder.getDevIndex());
        if (sDCardBeanA == null || b(sDCardBeanA)) {
            return 12306;
        }
        return appenBrowse(folder.getFileStruct(), sDCardBeanA);
    }

    public final List<FileStruct> a(Folder folder, int i3) {
        SDCardBean onlineStorage = getOnlineStorage(folder);
        if (onlineStorage == null) {
            return new ArrayList();
        }
        Folder currentReadFile = getCurrentReadFile(onlineStorage);
        if (currentReadFile == null) {
            return new ArrayList();
        }
        int childCount = currentReadFile.getChildCount();
        boolean zIsLoadFinished = currentReadFile.isLoadFinished(false);
        JL_Log.d(f6034t, "readCacheFiles", "cacheDataSize = " + childCount + ", offset = " + i3 + ", isLoadFinished = " + zIsLoadFinished);
        if (zIsLoadFinished && childCount >= i3) {
            int i6 = i3 - 1;
            return currentReadFile.getChildFileStructs().subList(i6, childCount + i6);
        }
        if (childCount < (this.f6046i + i3) - 1) {
            return new ArrayList();
        }
        int i7 = i3 - 1;
        return currentReadFile.getChildFileStructs().subList(i7, this.f6046i + i7);
    }

    public final boolean a(Folder folder, FileStruct fileStruct) {
        SDCardBean onlineStorage;
        Folder currentReadFile;
        if (folder == null || fileStruct == null || (onlineStorage = getOnlineStorage(folder)) == null || (currentReadFile = getCurrentReadFile(onlineStorage)) == null) {
            return false;
        }
        return currentReadFile.isEndElement(fileStruct);
    }

    public final Folder a(Folder folder) {
        if (folder == null) {
            return null;
        }
        folder.clean();
        Folder parent = folder.getParent();
        while (true) {
            Folder folder2 = parent;
            Folder folder3 = folder;
            folder = folder2;
            if (folder != null) {
                folder.clean();
                parent = folder.getParent();
            } else {
                folder3.clean();
                return folder3;
            }
        }
    }

    public final void a(String str) {
        this.f6043e.onLrcReadStop(str);
    }

    public final String a(FileStruct fileStruct) {
        if (fileStruct == null) {
            return "lrc_Default";
        }
        return c() + java.io.File.separator + fileStruct.getName() + fileStruct.getCluster();
    }
}
