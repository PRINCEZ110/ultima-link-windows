package com.jieli.bluetooth.impl.rcsp.file;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.file.BrowseResult;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback;
import com.jieli.filebrowse.bean.FileStruct;
import com.jieli.filebrowse.bean.Folder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class BrowseParam {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f5519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Folder f5520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OnFlowStateCallback<BrowseResult> f5523e;
    public final List<FileStruct> f = new ArrayList();

    public BrowseParam(BluetoothDevice bluetoothDevice, Folder folder, int i3, int i6, OnFlowStateCallback<BrowseResult> onFlowStateCallback) {
        this.f5519a = bluetoothDevice;
        this.f5520b = folder;
        this.f5521c = i3;
        this.f5522d = i6;
        this.f5523e = onFlowStateCallback;
    }

    public OnFlowStateCallback<BrowseResult> getCallback() {
        return this.f5523e;
    }

    public BluetoothDevice getDevice() {
        return this.f5519a;
    }

    public List<FileStruct> getFiles() {
        return this.f;
    }

    public Folder getFolder() {
        return this.f5520b;
    }

    public int getOffset() {
        return this.f5521c;
    }

    public int getReadNum() {
        return this.f5522d;
    }

    public String toString() {
        return "BrowseParam{device=" + this.f5519a + ", folder=" + this.f5520b + ", offset=" + this.f5521c + ", readNum=" + this.f5522d + ", callback=" + this.f5523e + '}';
    }
}
