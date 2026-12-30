package com.yscoco.kanha.model;

import androidx.lifecycle.z;
import com.yscoco.kanha.manager.VolumeChangeManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements z, VolumeChangeManager.VolumeChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DeviceModelImpl f8173b;

    public /* synthetic */ a(DeviceModelImpl deviceModelImpl, int i3) {
        this.f8172a = i3;
        this.f8173b = deviceModelImpl;
    }

    @Override // androidx.lifecycle.z
    public void onChanged(Object obj) {
        switch (this.f8172a) {
            case 0:
                this.f8173b.lambda$setDoubleConnectListener$4((Byte) obj);
                break;
            case 1:
                this.f8173b.lambda$setLdacModeListener$5((Byte) obj);
                break;
            case 2:
                this.f8173b.lambda$setWorkModeListener$2((Byte) obj);
                break;
            case 3:
                this.f8173b.lambda$setAncModeListener$1((Byte) obj);
                break;
            default:
                this.f8173b.lambda$setSpaceModeListener$3((Byte) obj);
                break;
        }
    }

    @Override // com.yscoco.kanha.manager.VolumeChangeManager.VolumeChangeListener
    public void onSystemVolumeChanged(int i3) {
        this.f8173b.lambda$new$0(i3);
    }
}
