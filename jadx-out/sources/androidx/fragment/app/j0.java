package androidx.fragment.app;

import android.util.Log;
import androidx.activity.result.ActivityResult;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements androidx.activity.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s0 f1773b;

    public /* synthetic */ j0(s0 s0Var, int i3) {
        this.f1772a = i3;
        this.f1773b = s0Var;
    }

    @Override // androidx.activity.result.a
    public final void a(Object obj) {
        switch (this.f1772a) {
            case 0:
                ActivityResult activityResult = (ActivityResult) obj;
                s0 s0Var = this.f1773b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) s0Var.f1841w.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                } else {
                    String str = fragmentManager$LaunchedFragmentInfo.f1656a;
                    int i3 = fragmentManager$LaunchedFragmentInfo.f1657b;
                    Fragment fragmentC = s0Var.f1823c.c(str);
                    if (fragmentC == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
                    } else {
                        fragmentC.onActivityResult(i3, activityResult.f245a, activityResult.f246b);
                    }
                }
                break;
            case 1:
                Map map = (Map) obj;
                String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    iArr[i6] = ((Boolean) arrayList.get(i6)).booleanValue() ? 0 : -1;
                }
                s0 s0Var2 = this.f1773b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) s0Var2.f1841w.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    String str2 = fragmentManager$LaunchedFragmentInfo2.f1656a;
                    int i7 = fragmentManager$LaunchedFragmentInfo2.f1657b;
                    Fragment fragmentC2 = s0Var2.f1823c.c(str2);
                    if (fragmentC2 == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str2);
                    } else {
                        fragmentC2.onRequestPermissionsResult(i7, strArr, iArr);
                    }
                }
                break;
            default:
                ActivityResult activityResult2 = (ActivityResult) obj;
                s0 s0Var3 = this.f1773b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) s0Var3.f1841w.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                } else {
                    String str3 = fragmentManager$LaunchedFragmentInfo3.f1656a;
                    int i8 = fragmentManager$LaunchedFragmentInfo3.f1657b;
                    Fragment fragmentC3 = s0Var3.f1823c.c(str3);
                    if (fragmentC3 == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str3);
                    } else {
                        fragmentC3.onActivityResult(i8, activityResult2.f245a, activityResult2.f246b);
                    }
                }
                break;
        }
    }
}
