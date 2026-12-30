package com.jieli.jl_bt_ota.tool;

import com.jieli.jl_bt_ota.interfaces.CommandCallback;
import com.jieli.jl_bt_ota.model.DataInfo;
import com.jieli.jl_bt_ota.model.base.CommandBase;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6293c;

    public /* synthetic */ h(int i3, Object obj, Object obj2) {
        this.f6291a = i3;
        this.f6292b = obj;
        this.f6293c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6291a) {
            case 0:
                ((DataHandler.DataHandlerThread) this.f6292b).a((CommandCallback) this.f6293c);
                break;
            default:
                DataHandlerModify.b((DataInfo) this.f6292b, (CommandBase) this.f6293c);
                break;
        }
    }
}
