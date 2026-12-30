package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothGatt;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.search.SearchView;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import n0.g2;
import n0.y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements BaseCbManager.CallbackImpl, y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5245d;

    public /* synthetic */ g(Object obj, int i3, int i6, int i7) {
        this.f5242a = i7;
        this.f5243b = obj;
        this.f5244c = i3;
        this.f5245d = i6;
    }

    @Override // n0.y
    public g2 g(View view, g2 g2Var) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f5243b;
        int i3 = SearchView.A;
        marginLayoutParams.leftMargin = g2Var.b() + this.f5244c;
        marginLayoutParams.rightMargin = g2Var.c() + this.f5245d;
        return g2Var;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public void onCallback(Object obj) {
        switch (this.f5242a) {
            case 0:
                ((OnBtBleListener) obj).onConnectionStateChange((BluetoothGatt) this.f5243b, this.f5244c, this.f5245d);
                break;
            default:
                ((OnBtBleListener) obj).onMtuChanged((BluetoothGatt) this.f5243b, this.f5244c, this.f5245d);
                break;
        }
    }
}
