package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f1760a;

    public h0(s0 s0Var) {
        this.f1760a = s0Var;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        x0 x0VarF;
        View view2;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        int id = 0;
        s0 s0Var = this.f1760a;
        if (zEquals) {
            FragmentContainerView fragmentContainerView = new FragmentContainerView(context, attributeSet);
            fragmentContainerView.f1655d = true;
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z0.a.f11082b);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
            }
            String string = typedArrayObtainStyledAttributes.getString(1);
            typedArrayObtainStyledAttributes.recycle();
            int id2 = fragmentContainerView.getId();
            Fragment fragmentV = s0Var.v(id2);
            if (classAttribute != null && fragmentV == null) {
                if (id2 <= 0) {
                    throw new IllegalStateException(a3.n.i("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                }
                m0 m0VarY = s0Var.y();
                context.getClassLoader();
                Fragment fragmentInstantiate = Fragment.instantiate(m0VarY.f1793a.f1832n.f1741b, classAttribute, null);
                fragmentInstantiate.onInflate(context, attributeSet, (Bundle) null);
                a aVar = new a(s0Var);
                aVar.f1719o = true;
                fragmentInstantiate.mContainer = fragmentContainerView;
                aVar.c(fragmentContainerView.getId(), fragmentInstantiate, string, 1);
                if (aVar.f1712g) {
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
                aVar.f1689p.t(aVar, true);
            }
            ArrayList arrayListD = s0Var.f1823c.d();
            int size = arrayListD.size();
            while (id < size) {
                Object obj = arrayListD.get(id);
                id++;
                x0 x0Var = (x0) obj;
                Fragment fragment = x0Var.f1876c;
                if (fragment.mContainerId == fragmentContainerView.getId() && (view2 = fragment.mView) != null && view2.getParent() == null) {
                    fragment.mContainer = fragmentContainerView;
                    x0Var.a();
                }
            }
            return fragmentContainerView;
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, z0.a.f11081a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes2.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(1, -1);
            String string2 = typedArrayObtainStyledAttributes2.getString(2);
            typedArrayObtainStyledAttributes2.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = Fragment.class.isAssignableFrom(m0.a(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string2 == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    Fragment fragmentV2 = resourceId != -1 ? s0Var.v(resourceId) : null;
                    if (fragmentV2 == null && string2 != null) {
                        fragmentV2 = s0Var.w(string2);
                    }
                    if (fragmentV2 == null && id != -1) {
                        fragmentV2 = s0Var.v(id);
                    }
                    if (fragmentV2 == null) {
                        m0 m0VarY2 = s0Var.y();
                        context.getClassLoader();
                        fragmentV2 = Fragment.instantiate(m0VarY2.f1793a.f1832n.f1741b, attributeValue, null);
                        fragmentV2.mFromLayout = true;
                        fragmentV2.mFragmentId = resourceId != 0 ? resourceId : id;
                        fragmentV2.mContainerId = id;
                        fragmentV2.mTag = string2;
                        fragmentV2.mInLayout = true;
                        fragmentV2.mFragmentManager = s0Var;
                        f0 f0Var = s0Var.f1832n;
                        fragmentV2.mHost = f0Var;
                        fragmentV2.onInflate((Context) f0Var.f1741b, attributeSet, fragmentV2.mSavedFragmentState);
                        x0VarF = s0Var.a(fragmentV2);
                        if (s0.B(2)) {
                            Log.v("FragmentManager", "Fragment " + fragmentV2 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (fragmentV2.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string2 + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        fragmentV2.mInLayout = true;
                        fragmentV2.mFragmentManager = s0Var;
                        f0 f0Var2 = s0Var.f1832n;
                        fragmentV2.mHost = f0Var2;
                        fragmentV2.onInflate((Context) f0Var2.f1741b, attributeSet, fragmentV2.mSavedFragmentState);
                        x0VarF = s0Var.f(fragmentV2);
                        if (s0.B(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + fragmentV2 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    fragmentV2.mContainer = (ViewGroup) view;
                    x0VarF.j();
                    x0VarF.i();
                    View view3 = fragmentV2.mView;
                    if (view3 == null) {
                        throw new IllegalStateException(a3.n.i("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view3.setId(resourceId);
                    }
                    if (fragmentV2.mView.getTag() == null) {
                        fragmentV2.mView.setTag(string2);
                    }
                    fragmentV2.mView.addOnAttachStateChangeListener(new g0(this, x0VarF));
                    return fragmentV2.mView;
                }
            }
        }
        return null;
    }
}
