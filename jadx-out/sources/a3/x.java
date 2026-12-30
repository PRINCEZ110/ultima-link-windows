package a3;

import android.view.View;
import com.google.android.gms.common.Feature;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f166e;

    public x(a0.u uVar, Feature[] featureArr, boolean z4, int i3) {
        this.f162a = 0;
        this.f166e = uVar;
        this.f165d = featureArr;
        boolean z6 = false;
        if (featureArr != null && z4) {
            z6 = true;
        }
        this.f164c = z6;
        this.f163b = i3;
    }

    public void a(int i3) {
        int i6 = this.f162a;
        Object obj = this.f165d;
        Object obj2 = this.f166e;
        switch (i6) {
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj2;
                WeakReference weakReference = bottomSheetBehavior.U;
                if (weakReference != null && weakReference.get() != null) {
                    this.f163b = i3;
                    if (!this.f164c) {
                        WeakHashMap weakHashMap = a1.f9068a;
                        i0.m((View) bottomSheetBehavior.U.get(), (l) obj);
                        this.f164c = true;
                    }
                    break;
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj2;
                WeakReference weakReference2 = sideSheetBehavior.f4758o;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f163b = i3;
                    if (!this.f164c) {
                        WeakHashMap weakHashMap2 = a1.f9068a;
                        i0.m((View) sideSheetBehavior.f4758o.get(), (a0.a) obj);
                        this.f164c = true;
                    }
                    break;
                }
                break;
        }
    }

    public x(SideSheetBehavior sideSheetBehavior) {
        this.f162a = 2;
        this.f166e = sideSheetBehavior;
        this.f165d = new a0.a(21, this);
    }

    public x(BottomSheetBehavior bottomSheetBehavior) {
        this.f162a = 1;
        this.f166e = bottomSheetBehavior;
        this.f165d = new l(13, this);
    }
}
