package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u.a f1229j;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f1229j = new u.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f1392b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 15) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 14) {
                    this.f1229j.f10363j0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 16) {
                    this.f1229j.f10364k0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
        }
        this.f1240d = this.f1229j;
        l();
    }

    public int getMargin() {
        return this.f1229j.f10364k0;
    }

    public int getType() {
        return this.f1227h;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void h(h hVar, u.i iVar, n nVar, SparseArray sparseArray) {
        super.h(hVar, iVar, nVar, sparseArray);
        i iVar2 = hVar.f1314d;
        if (iVar instanceof u.a) {
            u.a aVar = (u.a) iVar;
            m(aVar, iVar2.f1320b0, ((u.e) iVar.K).f10419k0);
            aVar.f10363j0 = iVar2.f1334j0;
            aVar.f10364k0 = iVar2.f1322c0;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void i(u.d dVar, boolean z4) {
        m(dVar, this.f1227h, z4);
    }

    public final void m(u.d dVar, int i3, boolean z4) {
        this.f1228i = i3;
        if (z4) {
            int i6 = this.f1227h;
            if (i6 == 5) {
                this.f1228i = 1;
            } else if (i6 == 6) {
                this.f1228i = 0;
            }
        } else {
            int i7 = this.f1227h;
            if (i7 == 5) {
                this.f1228i = 0;
            } else if (i7 == 6) {
                this.f1228i = 1;
            }
        }
        if (dVar instanceof u.a) {
            ((u.a) dVar).i0 = this.f1228i;
        }
    }

    public void setAllowsGoneWidget(boolean z4) {
        this.f1229j.f10363j0 = z4;
    }

    public void setDpMargin(int i3) {
        this.f1229j.f10364k0 = (int) ((i3 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i3) {
        this.f1229j.f10364k0 = i3;
    }

    public void setType(int i3) {
        this.f1227h = i3;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        super.setVisibility(8);
    }
}
