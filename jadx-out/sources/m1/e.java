package m1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.k3;
import java.util.HashMap;
import java.util.WeakHashMap;
import n0.a1;
import n0.l0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends n {
    public static final k3 A;
    public static final k3 B;
    public static final k3 C;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String[] f8975x = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final k3 f8976y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final k3 f8977z;

    static {
        Class<PointF> cls = PointF.class;
        new a4.e(PointF.class, "boundsOrigin").f181b = new Rect();
        String str = "topLeft";
        f8976y = new k3(cls, str, 1);
        String str2 = "bottomRight";
        f8977z = new k3(cls, str2, 2);
        A = new k3(cls, str2, 3);
        B = new k3(cls, str, 4);
        C = new k3(cls, "position", 5);
    }

    public static void H(u uVar) {
        View view = uVar.f9030b;
        HashMap map = uVar.f9029a;
        WeakHashMap weakHashMap = a1.f9068a;
        if (!l0.c(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    @Override // m1.n
    public final void d(u uVar) {
        H(uVar);
    }

    @Override // m1.n
    public final void g(u uVar) {
        H(uVar);
    }

    @Override // m1.n
    public final Animator k(ViewGroup viewGroup, u uVar, u uVar2) {
        int i3;
        e eVar;
        Animator animatorOfObject;
        if (uVar != null) {
            HashMap map = uVar.f9029a;
            if (uVar2 != null) {
                HashMap map2 = uVar2.f9029a;
                ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
                ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
                if (viewGroup2 != null && viewGroup3 != null) {
                    View view = uVar2.f9030b;
                    Rect rect = (Rect) map.get("android:changeBounds:bounds");
                    Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
                    int i6 = rect.left;
                    int i7 = rect2.left;
                    int i8 = rect.top;
                    int i9 = rect2.top;
                    int i10 = rect.right;
                    int i11 = rect2.right;
                    int i12 = rect.bottom;
                    int i13 = rect2.bottom;
                    int i14 = i10 - i6;
                    int i15 = i12 - i8;
                    int i16 = i11 - i7;
                    int i17 = i13 - i9;
                    Rect rect3 = (Rect) map.get("android:changeBounds:clip");
                    Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
                    if ((i14 == 0 || i15 == 0) && (i16 == 0 || i17 == 0)) {
                        i3 = 0;
                    } else {
                        i3 = (i6 == i7 && i8 == i9) ? 0 : 1;
                        if (i10 != i11 || i12 != i13) {
                            i3++;
                        }
                    }
                    if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                        i3++;
                    }
                    int i18 = i3;
                    if (i18 > 0) {
                        v.a(view, i6, i8, i10, i12);
                        if (i18 != 2) {
                            eVar = this;
                            if (i6 == i7 && i8 == i9) {
                                eVar.f9015t.getClass();
                                animatorOfObject = ObjectAnimator.ofObject(view, A, (TypeConverter) null, y4.f.n(i10, i12, i11, i13));
                            } else {
                                eVar.f9015t.getClass();
                                animatorOfObject = ObjectAnimator.ofObject(view, B, (TypeConverter) null, y4.f.n(i6, i8, i7, i9));
                            }
                        } else if (i14 == i16 && i15 == i17) {
                            eVar = this;
                            eVar.f9015t.getClass();
                            animatorOfObject = ObjectAnimator.ofObject(view, C, (TypeConverter) null, y4.f.n(i6, i8, i7, i9));
                        } else {
                            eVar = this;
                            d dVar = new d();
                            dVar.f8973e = view;
                            eVar.f9015t.getClass();
                            ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(dVar, f8976y, (TypeConverter) null, y4.f.n(i6, i8, i7, i9));
                            eVar.f9015t.getClass();
                            ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(dVar, f8977z, (TypeConverter) null, y4.f.n(i10, i12, i11, i13));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
                            animatorSet.addListener(new b(dVar));
                            animatorOfObject = animatorSet;
                        }
                        if (view.getParent() instanceof ViewGroup) {
                            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                            j0.f.c(viewGroup4, true);
                            eVar.a(new c(viewGroup4));
                        }
                        return animatorOfObject;
                    }
                }
            }
        }
        return null;
    }

    @Override // m1.n
    public final String[] p() {
        return f8975x;
    }
}
