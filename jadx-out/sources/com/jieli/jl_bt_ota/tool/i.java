package com.jieli.jl_bt_ota.tool;

import com.jieli.jl_bt_ota.interfaces.CommandCallback;
import com.jieli.jl_bt_ota.model.DataInfo;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.BasePacket;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6297d;

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, int i3) {
        this.f6294a = i3;
        this.f6295b = obj;
        this.f6296c = obj2;
        this.f6297d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6294a) {
            case 0:
                ((DataHandler.DataHandlerThread) this.f6295b).a((BasePacket) this.f6296c, (CommandCallback) this.f6297d);
                break;
            default:
                ((DataHandlerModify) this.f6295b).b((DataInfo) this.f6296c, (BaseError) this.f6297d);
                break;
        }
    }
}
