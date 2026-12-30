package n0;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f9146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f9147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f9148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f9150e;

    public v(ViewGroup viewGroup) {
        this.f9148c = viewGroup;
    }

    public final boolean a(float f, float f3, boolean z4) {
        ViewParent viewParentE;
        if (this.f9149d && (viewParentE = e(0)) != null) {
            try {
                return f1.a(viewParentE, this.f9148c, f, f3, z4);
            } catch (AbstractMethodError e7) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedFling", e7);
            }
        }
        return false;
    }

    public final boolean b(float f, float f3) {
        ViewParent viewParentE;
        if (this.f9149d && (viewParentE = e(0)) != null) {
            try {
                return f1.b(viewParentE, this.f9148c, f, f3);
            } catch (AbstractMethodError e7) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedPreFling", e7);
            }
        }
        return false;
    }

    public final boolean c(int i3, int i6, int[] iArr, int[] iArr2, int i7) {
        ViewParent viewParentE;
        int i8;
        int i9;
        if (!this.f9149d || (viewParentE = e(i7)) == null) {
            return false;
        }
        if (i3 == 0 && i6 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f9148c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i8 = iArr2[0];
            i9 = iArr2[1];
        } else {
            i8 = 0;
            i9 = 0;
        }
        if (iArr == null) {
            if (this.f9150e == null) {
                this.f9150e = new int[2];
            }
            iArr = this.f9150e;
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (viewParentE instanceof w) {
            ((w) viewParentE).c(viewGroup, i3, i6, iArr3, i7);
        } else if (i7 == 0) {
            try {
                f1.c(viewParentE, viewGroup, i3, i6, iArr3);
            } catch (AbstractMethodError e7) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedPreScroll", e7);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i8;
            iArr2[1] = iArr2[1] - i9;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public final boolean d(int i3, int i6, int i7, int i8, int[] iArr, int i9, int[] iArr2) {
        ViewParent viewParentE;
        int i10;
        int i11;
        int[] iArr3;
        if (this.f9149d && (viewParentE = e(i9)) != null) {
            if (i3 != 0 || i6 != 0 || i7 != 0 || i8 != 0) {
                ViewGroup viewGroup = this.f9148c;
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    i10 = iArr[0];
                    i11 = iArr[1];
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                if (iArr2 == null) {
                    if (this.f9150e == null) {
                        this.f9150e = new int[2];
                    }
                    int[] iArr4 = this.f9150e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (viewParentE instanceof x) {
                    ((x) viewParentE).g(viewGroup, i3, i6, i7, i8, i9, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i7;
                    iArr3[1] = iArr3[1] + i8;
                    if (viewParentE instanceof w) {
                        ((w) viewParentE).i(viewGroup, i3, i6, i7, i8, i9);
                    } else if (i9 == 0) {
                        try {
                            f1.d(viewParentE, viewGroup, i3, i6, i7, i8);
                        } catch (AbstractMethodError e7) {
                            Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedScroll", e7);
                        }
                    }
                }
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i10;
                    iArr[1] = iArr[1] - i11;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public final ViewParent e(int i3) {
        if (i3 == 0) {
            return this.f9146a;
        }
        if (i3 != 1) {
            return null;
        }
        return this.f9147b;
    }

    public final boolean f(int i3) {
        return e(i3) != null;
    }

    public final boolean g(int i3, int i6) {
        boolean zF;
        if (!f(i6)) {
            if (this.f9149d) {
                ViewGroup viewGroup = this.f9148c;
                View view = viewGroup;
                for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z4 = parent instanceof w;
                    if (z4) {
                        zF = ((w) parent).j(view, viewGroup, i3, i6);
                    } else if (i6 == 0) {
                        try {
                            zF = f1.f(parent, view, viewGroup, i3);
                        } catch (AbstractMethodError e7) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e7);
                            zF = false;
                        }
                    } else {
                        zF = false;
                    }
                    if (zF) {
                        if (i6 == 0) {
                            this.f9146a = parent;
                        } else if (i6 == 1) {
                            this.f9147b = parent;
                        }
                        if (z4) {
                            ((w) parent).a(view, viewGroup, i3, i6);
                        } else if (i6 == 0) {
                            try {
                                f1.e(parent, view, viewGroup, i3);
                            } catch (AbstractMethodError e8) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e8);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void h(int i3) {
        ViewParent viewParentE = e(i3);
        if (viewParentE != null) {
            boolean z4 = viewParentE instanceof w;
            ViewGroup viewGroup = this.f9148c;
            if (z4) {
                ((w) viewParentE).b(viewGroup, i3);
            } else if (i3 == 0) {
                try {
                    f1.g(viewParentE, viewGroup);
                } catch (AbstractMethodError e7) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onStopNestedScroll", e7);
                }
            }
            if (i3 == 0) {
                this.f9146a = null;
            } else {
                if (i3 != 1) {
                    return;
                }
                this.f9147b = null;
            }
        }
    }
}
