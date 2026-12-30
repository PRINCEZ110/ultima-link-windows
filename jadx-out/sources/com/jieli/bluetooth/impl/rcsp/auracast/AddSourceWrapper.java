package com.jieli.bluetooth.impl.rcsp.auracast;

import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;

/* JADX INFO: loaded from: classes.dex */
class AddSourceWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AuracastBroadcast f5343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OnRcspActionCallback<Boolean> f5344b;

    public AddSourceWrapper(AuracastBroadcast auracastBroadcast, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.f5343a = auracastBroadcast;
        this.f5344b = onRcspActionCallback;
    }

    public AuracastBroadcast getBroadcast() {
        return this.f5343a;
    }

    public OnRcspActionCallback<Boolean> getCallback() {
        return this.f5344b;
    }

    public String toString() {
        return "AddSourceWrapper{broadcast=" + this.f5343a + ", callback=" + this.f5344b + '}';
    }
}
