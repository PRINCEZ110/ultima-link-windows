package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class SpecialEffectsController$Operation$State {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SpecialEffectsController$Operation$State f1684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SpecialEffectsController$Operation$State f1685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SpecialEffectsController$Operation$State f1686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SpecialEffectsController$Operation$State f1687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ SpecialEffectsController$Operation$State[] f1688e;

    static {
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State = new SpecialEffectsController$Operation$State("REMOVED", 0);
        f1684a = specialEffectsController$Operation$State;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = new SpecialEffectsController$Operation$State("VISIBLE", 1);
        f1685b = specialEffectsController$Operation$State2;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State3 = new SpecialEffectsController$Operation$State("GONE", 2);
        f1686c = specialEffectsController$Operation$State3;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State4 = new SpecialEffectsController$Operation$State("INVISIBLE", 3);
        f1687d = specialEffectsController$Operation$State4;
        f1688e = new SpecialEffectsController$Operation$State[]{specialEffectsController$Operation$State, specialEffectsController$Operation$State2, specialEffectsController$Operation$State3, specialEffectsController$Operation$State4};
    }

    public static SpecialEffectsController$Operation$State b(int i3) {
        if (i3 == 0) {
            return f1685b;
        }
        if (i3 == 4) {
            return f1687d;
        }
        if (i3 == 8) {
            return f1686c;
        }
        throw new IllegalArgumentException(a3.n.e(i3, "Unknown visibility "));
    }

    public static SpecialEffectsController$Operation$State c(View view) {
        return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? f1687d : b(view.getVisibility());
    }

    public static SpecialEffectsController$Operation$State valueOf(String str) {
        return (SpecialEffectsController$Operation$State) Enum.valueOf(SpecialEffectsController$Operation$State.class, str);
    }

    public static SpecialEffectsController$Operation$State[] values() {
        return (SpecialEffectsController$Operation$State[]) f1688e.clone();
    }

    public final void a(View view) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                if (s0.B(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            if (s0.B(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            view.setVisibility(0);
            return;
        }
        if (iOrdinal == 2) {
            if (s0.B(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        if (s0.B(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
        }
        view.setVisibility(4);
    }
}
