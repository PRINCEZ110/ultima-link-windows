package androidx.appcompat.app;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Method f365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f366d;

    public i0(View view, String str) {
        this.f363a = view;
        this.f364b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f365c != null) {
            break;
        }
        View view2 = this.f363a;
        Context context = view2.getContext();
        while (true) {
            String str2 = this.f364b;
            if (context == null) {
                int id = view2.getId();
                if (id == -1) {
                    str = "";
                } else {
                    str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                }
                StringBuilder sbR = a3.n.r("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                sbR.append(view2.getClass());
                sbR.append(str);
                throw new IllegalStateException(sbR.toString());
            }
            try {
                if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                    this.f365c = method;
                    this.f366d = context;
                    break;
                }
            } catch (NoSuchMethodException unused) {
            }
            context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
        }
        try {
            this.f365c.invoke(this.f366d, view);
        } catch (IllegalAccessException e7) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e7);
        } catch (InvocationTargetException e8) {
            throw new IllegalStateException("Could not execute method for android:onClick", e8);
        }
    }
}
