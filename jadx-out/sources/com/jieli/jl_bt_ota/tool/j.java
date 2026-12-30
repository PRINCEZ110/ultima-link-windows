package com.jieli.jl_bt_ota.tool;

import com.jieli.jl_bt_ota.model.DataInfo;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataHandlerModify f6299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DataInfo f6300c;

    public /* synthetic */ j(DataHandlerModify dataHandlerModify, DataInfo dataInfo, int i3) {
        this.f6298a = i3;
        this.f6299b = dataHandlerModify;
        this.f6300c = dataInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6298a) {
            case 0:
                this.f6299b.a(this.f6300c);
                break;
            default:
                this.f6299b.b(this.f6300c);
                break;
        }
    }
}
