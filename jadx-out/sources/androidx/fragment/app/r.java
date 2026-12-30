package androidx.fragment.app;

import android.animation.Animator;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class r implements j0.c, androidx.lifecycle.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1814b;

    public /* synthetic */ r(int i3, Object obj) {
        this.f1813a = i3;
        this.f1814b = obj;
    }

    public androidx.activity.result.f a() {
        switch (this.f1813a) {
            case 0:
                Fragment fragment = (Fragment) this.f1814b;
                Object obj = fragment.mHost;
                return obj instanceof androidx.activity.result.g ? ((androidx.activity.result.g) obj).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
            default:
                return (androidx.activity.result.f) this.f1814b;
        }
    }

    @Override // j0.c
    public void onCancel() {
        switch (this.f1813a) {
            case 1:
                ((Animator) this.f1814b).end();
                break;
            default:
                ((n1) this.f1814b).a();
                break;
        }
    }

    @Override // androidx.lifecycle.z
    public void onChanged(Object obj) {
        androidx.lifecycle.r rVar = (androidx.lifecycle.r) obj;
        o oVar = (o) this.f1814b;
        if (rVar == null || !oVar.mShowsDialog) {
            return;
        }
        View viewRequireView = oVar.requireView();
        if (viewRequireView.getParent() != null) {
            throw new IllegalStateException("DialogFragment can not be attached to a container view");
        }
        if (oVar.mDialog != null) {
            if (s0.B(3)) {
                Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + oVar.mDialog);
            }
            oVar.mDialog.setContentView(viewRequireView);
        }
    }
}
