package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f1239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u.i f1240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1241e;
    public View[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f1242g;

    public ConstraintHelper(Context context) {
        super(context);
        this.f1237a = new int[32];
        this.f = null;
        this.f1242g = new HashMap();
        this.f1239c = context;
        g(null);
    }

    public final void a(String str) {
        if (str == null || str.length() == 0 || this.f1239c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iE = e(strTrim);
        if (iE != 0) {
            this.f1242g.put(Integer.valueOf(iE), strTrim);
            b(iE);
        } else {
            Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
        }
    }

    public final void b(int i3) {
        if (i3 == getId()) {
            return;
        }
        int i6 = this.f1238b + 1;
        int[] iArr = this.f1237a;
        if (i6 > iArr.length) {
            this.f1237a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f1237a;
        int i7 = this.f1238b;
        iArr2[i7] = i3;
        this.f1238b = i7 + 1;
    }

    public final void c() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) parent;
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i3 = 0; i3 < this.f1238b; i3++) {
            View viewById = constraintLayout.getViewById(this.f1237a[i3]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    public final int d(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str != null && (resources = this.f1239c.getResources()) != null) {
            int childCount = constraintLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = constraintLayout.getChildAt(i3);
                if (childAt.getId() != -1) {
                    try {
                        resourceEntryName = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        resourceEntryName = null;
                    }
                    if (str.equals(resourceEntryName)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    public final int e(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iD = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                iD = ((Integer) designInformation).intValue();
            }
        }
        if (iD == 0 && constraintLayout != null) {
            iD = d(constraintLayout, str);
        }
        if (iD == 0) {
            try {
                iD = p.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (iD != 0) {
            return iD;
        }
        Context context = this.f1239c;
        return context.getResources().getIdentifier(str, "id", context.getPackageName());
    }

    public final View[] f(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f;
        if (viewArr == null || viewArr.length != this.f1238b) {
            this.f = new View[this.f1238b];
        }
        for (int i3 = 0; i3 < this.f1238b; i3++) {
            this.f[i3] = constraintLayout.getViewById(this.f1237a[i3]);
        }
        return this.f;
    }

    public void g(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f1392b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 19) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f1241e = string;
                    setIds(string);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f1237a, this.f1238b);
    }

    public void h(h hVar, u.i iVar, n nVar, SparseArray sparseArray) {
        i iVar2 = hVar.f1314d;
        int[] iArr = iVar2.f1326e0;
        int i3 = 0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = iVar2.f1327f0;
            if (str != null && str.length() > 0) {
                String[] strArrSplit = iVar2.f1327f0.split(",");
                getContext();
                int[] iArrCopyOf = new int[strArrSplit.length];
                int i6 = 0;
                for (String str2 : strArrSplit) {
                    int iE = e(str2.trim());
                    if (iE != 0) {
                        iArrCopyOf[i6] = iE;
                        i6++;
                    }
                }
                if (i6 != strArrSplit.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i6);
                }
                iVar2.f1326e0 = iArrCopyOf;
            }
        }
        iVar.f10466h0 = 0;
        Arrays.fill(iVar.f10465g0, (Object) null);
        if (iVar2.f1326e0 == null) {
            return;
        }
        while (true) {
            int[] iArr2 = iVar2.f1326e0;
            if (i3 >= iArr2.length) {
                return;
            }
            u.d dVar = (u.d) sparseArray.get(iArr2[i3]);
            if (dVar != null) {
                iVar.C(dVar);
            }
            i3++;
        }
    }

    public void k(ConstraintLayout constraintLayout) {
    }

    public final void l() {
        if (this.f1240d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof c) {
            ((c) layoutParams).f1277l0 = this.f1240d;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f1241e;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i6) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f1241e = str;
        if (str == null) {
            return;
        }
        int i3 = 0;
        this.f1238b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i3);
            if (iIndexOf == -1) {
                a(str.substring(i3));
                return;
            } else {
                a(str.substring(i3, iIndexOf));
                i3 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f1241e = null;
        this.f1238b = 0;
        for (int i3 : iArr) {
            b(i3);
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1237a = new int[32];
        this.f = null;
        this.f1242g = new HashMap();
        this.f1239c = context;
        g(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f1237a = new int[32];
        this.f = null;
        this.f1242g = new HashMap();
        this.f1239c = context;
        g(attributeSet);
    }

    public void j() {
    }

    public void i(u.d dVar, boolean z4) {
    }
}
