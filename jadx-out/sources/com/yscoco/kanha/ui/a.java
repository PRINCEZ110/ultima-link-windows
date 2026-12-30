package com.yscoco.kanha.ui;

import androidx.lifecycle.z;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements y3.a, z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DeviceFindActivity f8194a;

    public /* synthetic */ a(DeviceFindActivity deviceFindActivity) {
        this.f8194a = deviceFindActivity;
    }

    @Override // y3.a
    public void a(y3.b bVar) {
        this.f8194a.lambda$startLocation$0(bVar);
    }

    @Override // androidx.lifecycle.z
    public void onChanged(Object obj) {
        this.f8194a.updateConnectStateUI((Boolean) obj);
    }
}
