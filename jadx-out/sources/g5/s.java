package g5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.room.s f8524d;

    public s(androidx.room.s sVar, ArrayList arrayList, int i3, ArrayList arrayList2) {
        this.f8524d = sVar;
        this.f8521a = arrayList;
        this.f8522b = i3;
        this.f8523c = arrayList2;
    }

    @Override // g5.g
    public final void onDenied(List list, boolean z4) {
        t tVar = (t) this.f8524d.f2416e;
        if (tVar.isAdded()) {
            ArrayList arrayList = this.f8521a;
            int[] iArr = new int[arrayList.size()];
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                iArr[i3] = u.e(this.f8523c, (String) arrayList.get(i3)) ? -1 : 0;
            }
            tVar.onRequestPermissionsResult(this.f8522b, (String[]) arrayList.toArray(new String[0]), iArr);
        }
    }

    @Override // g5.g
    public final void onGranted(List list, boolean z4) {
        t tVar = (t) this.f8524d.f2416e;
        if (z4 && tVar.isAdded()) {
            ArrayList arrayList = this.f8521a;
            int[] iArr = new int[arrayList.size()];
            Arrays.fill(iArr, 0);
            tVar.onRequestPermissionsResult(this.f8522b, (String[]) arrayList.toArray(new String[0]), iArr);
        }
    }
}
