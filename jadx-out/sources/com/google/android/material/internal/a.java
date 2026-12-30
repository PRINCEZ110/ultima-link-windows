package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f4445a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f4446b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a2.b f4447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4449e;

    public final boolean a(g gVar) {
        int id = gVar.getId();
        Integer numValueOf = Integer.valueOf(id);
        HashSet hashSet = this.f4446b;
        if (hashSet.contains(numValueOf)) {
            return false;
        }
        g gVar2 = (g) this.f4445a.get(Integer.valueOf(c()));
        if (gVar2 != null) {
            e(gVar2, false);
        }
        boolean zAdd = hashSet.add(Integer.valueOf(id));
        if (!gVar.isChecked()) {
            gVar.setChecked(true);
        }
        return zAdd;
    }

    public final ArrayList b(ViewGroup viewGroup) {
        HashSet hashSet = new HashSet(this.f4446b);
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if ((childAt instanceof g) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public final int c() {
        if (!this.f4448d) {
            return -1;
        }
        HashSet hashSet = this.f4446b;
        if (hashSet.isEmpty()) {
            return -1;
        }
        return ((Integer) hashSet.iterator().next()).intValue();
    }

    public final void d() {
        a2.b bVar = this.f4447c;
        if (bVar != null) {
            new HashSet(this.f4446b);
            ChipGroup chipGroup = (ChipGroup) bVar.f65b;
            i4.g gVar = chipGroup.f4221g;
            if (gVar != null) {
                chipGroup.f4222h.b(chipGroup);
                ChipGroup chipGroup2 = (ChipGroup) ((a2.c) gVar).f68b;
                if (chipGroup2.f4222h.f4448d) {
                    chipGroup2.getCheckedChipId();
                    throw null;
                }
            }
        }
    }

    public final boolean e(g gVar, boolean z4) {
        int id = gVar.getId();
        Integer numValueOf = Integer.valueOf(id);
        HashSet hashSet = this.f4446b;
        if (!hashSet.contains(numValueOf)) {
            return false;
        }
        if (z4 && hashSet.size() == 1 && hashSet.contains(Integer.valueOf(id))) {
            gVar.setChecked(true);
            return false;
        }
        boolean zRemove = hashSet.remove(Integer.valueOf(id));
        if (gVar.isChecked()) {
            gVar.setChecked(false);
        }
        return zRemove;
    }
}
