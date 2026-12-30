package c1;

import androidx.appcompat.app.u0;
import androidx.lifecycle.r;
import androidx.lifecycle.r0;
import java.io.PrintWriter;
import p.l;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f2809b;

    public c(r rVar, r0 r0Var) {
        this.f2808a = rVar;
        this.f2809b = (b) new u0(r0Var, b.f2806b).s(b.class);
    }

    public final void b(String str, PrintWriter printWriter) {
        l lVar = this.f2809b.f2807a;
        if (lVar.f9794c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (lVar.f9794c <= 0) {
                return;
            }
            if (lVar.f9793b[0] != null) {
                throw new ClassCastException();
            }
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(lVar.f9792a[0]);
            printWriter.print(": ");
            throw null;
        }
    }

    public final String toString() {
        int iLastIndexOf;
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Object obj = this.f2808a;
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(iLastIndexOf + 1);
        }
        sb.append(simpleName);
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}}");
        return sb.toString();
    }
}
