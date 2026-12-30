package f4;

import a3.n;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import y0.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends m2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y.b f8428i;

    public /* synthetic */ a(y.b bVar, int i3) {
        this.f8427h = i3;
        this.f8428i = bVar;
    }

    @Override // m2.a
    public final void K(int i3) {
        switch (this.f8427h) {
            case 0:
                if (i3 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f8428i;
                    if (bottomSheetBehavior.K) {
                        bottomSheetBehavior.D(1);
                    }
                }
                break;
            default:
                if (i3 == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f8428i;
                    if (sideSheetBehavior.f4751g) {
                        sideSheetBehavior.s(1);
                    }
                }
                break;
        }
    }

    @Override // m2.a
    public final void L(View view, int i3, int i6) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f8427h) {
            case 0:
                ((BottomSheetBehavior) this.f8428i).v(i6);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f8428i;
                WeakReference weakReference = sideSheetBehavior.f4759p;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    h hVar = sideSheetBehavior.f4746a;
                    int left = view.getLeft();
                    view.getRight();
                    int i7 = ((SideSheetBehavior) hVar.f10817a).m;
                    if (left <= i7) {
                        marginLayoutParams.rightMargin = i7 - left;
                    }
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f4763t;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                h hVar2 = sideSheetBehavior.f4746a;
                Object obj = hVar2.f10817a;
                hVar2.a();
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw n.d(it);
                }
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x008b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x0103  */
    @Override // m2.a
    public final void M(View view, float f, float f3) {
        switch (this.f8427h) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f8428i;
                int i3 = 6;
                if (f3 < 0.0f) {
                    if (bottomSheetBehavior.f4070b) {
                        i3 = 3;
                    } else {
                        int top = view.getTop();
                        System.currentTimeMillis();
                        bottomSheetBehavior.getClass();
                        if (top <= bottomSheetBehavior.E) {
                            i3 = 3;
                        }
                    }
                } else if (bottomSheetBehavior.I && bottomSheetBehavior.E(view, f3)) {
                    if (Math.abs(f) >= Math.abs(f3) || f3 <= bottomSheetBehavior.f4074d) {
                        if (view.getTop() > (bottomSheetBehavior.y() + bottomSheetBehavior.T) / 2) {
                            i3 = 5;
                        } else if (bottomSheetBehavior.f4070b || Math.abs(view.getTop() - bottomSheetBehavior.y()) < Math.abs(view.getTop() - bottomSheetBehavior.E)) {
                            i3 = 3;
                        }
                    } else {
                        i3 = 5;
                    }
                } else if (f3 == 0.0f || Math.abs(f) > Math.abs(f3)) {
                    int top2 = view.getTop();
                    if (!bottomSheetBehavior.f4070b) {
                        int i6 = bottomSheetBehavior.E;
                        if (top2 < i6) {
                            if (top2 < Math.abs(top2 - bottomSheetBehavior.G)) {
                                i3 = 3;
                            } else {
                                bottomSheetBehavior.getClass();
                            }
                        } else if (Math.abs(top2 - i6) < Math.abs(top2 - bottomSheetBehavior.G)) {
                            bottomSheetBehavior.getClass();
                        } else {
                            i3 = 4;
                        }
                    } else if (Math.abs(top2 - bottomSheetBehavior.D) < Math.abs(top2 - bottomSheetBehavior.G)) {
                        i3 = 3;
                    } else {
                        i3 = 4;
                    }
                } else if (bottomSheetBehavior.f4070b) {
                    i3 = 4;
                } else {
                    int top3 = view.getTop();
                    if (Math.abs(top3 - bottomSheetBehavior.E) < Math.abs(top3 - bottomSheetBehavior.G)) {
                        bottomSheetBehavior.getClass();
                    } else {
                        i3 = 4;
                    }
                }
                bottomSheetBehavior.getClass();
                bottomSheetBehavior.F(view, i3, true);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f8428i;
                h hVar = sideSheetBehavior.f4746a;
                SideSheetBehavior sideSheetBehavior2 = (SideSheetBehavior) hVar.f10817a;
                int i7 = 3;
                if (f >= 0.0f) {
                    if (Math.abs((sideSheetBehavior2.f4755k * f) + view.getRight()) > 0.5f) {
                        if ((Math.abs(f) > Math.abs(f3) && f3 > 500) || view.getLeft() > (sideSheetBehavior2.m - hVar.a()) / 2) {
                            i7 = 5;
                        }
                    } else if (f == 0.0f || Math.abs(f) <= Math.abs(f3)) {
                        int left = view.getLeft();
                        if (Math.abs(left - hVar.a()) >= Math.abs(left - sideSheetBehavior2.m)) {
                            i7 = 5;
                        }
                    } else {
                        i7 = 5;
                    }
                }
                sideSheetBehavior.u(view, i7, true);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0048  */
    @Override // m2.a
    public final boolean Q(View view, int i3) {
        WeakReference weakReference;
        WeakReference weakReference2;
        switch (this.f8427h) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f8428i;
                int i6 = bottomSheetBehavior.L;
                if (i6 != 1 && !bottomSheetBehavior.f4071b0) {
                    if (i6 == 3 && bottomSheetBehavior.Z == i3) {
                        WeakReference weakReference3 = bottomSheetBehavior.W;
                        View view2 = weakReference3 != null ? (View) weakReference3.get() : null;
                        if (view2 == null || !view2.canScrollVertically(-1)) {
                            System.currentTimeMillis();
                            weakReference = bottomSheetBehavior.U;
                            if (weakReference == null) {
                            }
                        }
                    } else {
                        System.currentTimeMillis();
                        weakReference = bottomSheetBehavior.U;
                        if (weakReference == null && weakReference.get() == view) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f8428i;
                return (sideSheetBehavior.f4752h == 1 || (weakReference2 = sideSheetBehavior.f4758o) == null || weakReference2.get() != view) ? false : true;
        }
    }

    @Override // m2.a
    public final int e(View view, int i3) {
        switch (this.f8427h) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f8428i;
                return m2.a.d(i3, sideSheetBehavior.f4746a.a(), sideSheetBehavior.m);
        }
    }

    @Override // m2.a
    public final int f(View view, int i3) {
        switch (this.f8427h) {
            case 0:
                return m2.a.d(i3, ((BottomSheetBehavior) this.f8428i).y(), z());
            default:
                return view.getTop();
        }
    }

    @Override // m2.a
    public int y(View view) {
        switch (this.f8427h) {
            case 1:
                return ((SideSheetBehavior) this.f8428i).m;
            default:
                return super.y(view);
        }
    }

    @Override // m2.a
    public int z() {
        switch (this.f8427h) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f8428i;
                return bottomSheetBehavior.I ? bottomSheetBehavior.T : bottomSheetBehavior.G;
            default:
                return super.z();
        }
    }
}
