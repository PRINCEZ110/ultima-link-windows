package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothGatt;
import android.view.View;
import android.view.ViewParent;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import n0.a1;
import n0.l0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements BaseCbManager.CallbackImpl, o0.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5237c;

    public /* synthetic */ e(int i3, int i6, Object obj) {
        this.f5235a = i6;
        this.f5236b = obj;
        this.f5237c = i3;
    }

    @Override // o0.t
    public boolean b(View view) {
        SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f5236b;
        int i3 = this.f5237c;
        if (i3 == 1 || i3 == 2) {
            throw new IllegalArgumentException(a3.n.m(new StringBuilder("STATE_"), i3 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = sideSheetBehavior.f4758o;
        if (weakReference == null || weakReference.get() == null) {
            sideSheetBehavior.s(i3);
            return true;
        }
        View view2 = (View) sideSheetBehavior.f4758o.get();
        com.yscoco.kanha.ui.d dVar = new com.yscoco.kanha.ui.d(i3, 3, sideSheetBehavior);
        ViewParent parent = view2.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (l0.b(view2)) {
                view2.post(dVar);
                return true;
            }
        }
        dVar.run();
        return true;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public void onCallback(Object obj) {
        switch (this.f5235a) {
            case 0:
                ((OnBtBleListener) obj).onReliableWriteCompleted((BluetoothGatt) this.f5236b, this.f5237c);
                break;
            default:
                ((OnBtBleListener) obj).onServicesDiscovered((BluetoothGatt) this.f5236b, this.f5237c);
                break;
        }
    }
}
