package m1;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class s extends n {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f9025z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList f9023x = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f9024y = true;
    public boolean A = false;
    public int B = 0;

    @Override // m1.n
    public final void A(o3.e eVar) {
        this.f9014s = eVar;
        this.B |= 8;
        int size = this.f9023x.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((n) this.f9023x.get(i3)).A(eVar);
        }
    }

    @Override // m1.n
    public final void C(y4.f fVar) {
        super.C(fVar);
        this.B |= 4;
        if (this.f9023x != null) {
            for (int i3 = 0; i3 < this.f9023x.size(); i3++) {
                ((n) this.f9023x.get(i3)).C(fVar);
            }
        }
    }

    @Override // m1.n
    public final void D() {
        this.B |= 2;
        int size = this.f9023x.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((n) this.f9023x.get(i3)).D();
        }
    }

    @Override // m1.n
    public final void E(long j2) {
        this.f8999b = j2;
    }

    @Override // m1.n
    public final String G(String str) {
        String strG = super.G(str);
        for (int i3 = 0; i3 < this.f9023x.size(); i3++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strG);
            sb.append("\n");
            sb.append(((n) this.f9023x.get(i3)).G(str + "  "));
            strG = sb.toString();
        }
        return strG;
    }

    public final void H(n nVar) {
        this.f9023x.add(nVar);
        nVar.f9005i = this;
        long j2 = this.f9000c;
        if (j2 >= 0) {
            nVar.z(j2);
        }
        if ((this.B & 1) != 0) {
            nVar.B(this.f9001d);
        }
        if ((this.B & 2) != 0) {
            nVar.D();
        }
        if ((this.B & 4) != 0) {
            nVar.C(this.f9015t);
        }
        if ((this.B & 8) != 0) {
            nVar.A(this.f9014s);
        }
    }

    @Override // m1.n
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final void z(long j2) {
        ArrayList arrayList;
        this.f9000c = j2;
        if (j2 < 0 || (arrayList = this.f9023x) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((n) this.f9023x.get(i3)).z(j2);
        }
    }

    @Override // m1.n
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void B(TimeInterpolator timeInterpolator) {
        this.B |= 1;
        ArrayList arrayList = this.f9023x;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((n) this.f9023x.get(i3)).B(timeInterpolator);
            }
        }
        this.f9001d = timeInterpolator;
    }

    public final void K(int i3) {
        if (i3 == 0) {
            this.f9024y = true;
        } else {
            if (i3 != 1) {
                throw new AndroidRuntimeException(a3.n.e(i3, "Invalid parameter for TransitionSet ordering: "));
            }
            this.f9024y = false;
        }
    }

    @Override // m1.n
    public final void b(View view) {
        for (int i3 = 0; i3 < this.f9023x.size(); i3++) {
            ((n) this.f9023x.get(i3)).b(view);
        }
        this.f.add(view);
    }

    @Override // m1.n
    public final void d(u uVar) {
        View view = uVar.f9030b;
        if (s(view)) {
            ArrayList arrayList = this.f9023x;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                n nVar = (n) obj;
                if (nVar.s(view)) {
                    nVar.d(uVar);
                    uVar.f9031c.add(nVar);
                }
            }
        }
    }

    @Override // m1.n
    public final void f(u uVar) {
        int size = this.f9023x.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((n) this.f9023x.get(i3)).f(uVar);
        }
    }

    @Override // m1.n
    public final void g(u uVar) {
        View view = uVar.f9030b;
        if (s(view)) {
            ArrayList arrayList = this.f9023x;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                n nVar = (n) obj;
                if (nVar.s(view)) {
                    nVar.g(uVar);
                    uVar.f9031c.add(nVar);
                }
            }
        }
    }

    @Override // m1.n
    /* JADX INFO: renamed from: j */
    public final n clone() {
        s sVar = (s) super.clone();
        sVar.f9023x = new ArrayList();
        int size = this.f9023x.size();
        for (int i3 = 0; i3 < size; i3++) {
            n nVarClone = ((n) this.f9023x.get(i3)).clone();
            sVar.f9023x.add(nVarClone);
            nVarClone.f9005i = sVar;
        }
        return sVar;
    }

    @Override // m1.n
    public final void l(ViewGroup viewGroup, androidx.emoji2.text.u uVar, androidx.emoji2.text.u uVar2, ArrayList arrayList, ArrayList arrayList2) {
        long j2 = this.f8999b;
        int size = this.f9023x.size();
        for (int i3 = 0; i3 < size; i3++) {
            n nVar = (n) this.f9023x.get(i3);
            if (j2 > 0 && (this.f9024y || i3 == 0)) {
                long j5 = nVar.f8999b;
                if (j5 > 0) {
                    nVar.E(j5 + j2);
                } else {
                    nVar.E(j2);
                }
            }
            nVar.l(viewGroup, uVar, uVar2, arrayList, arrayList2);
        }
    }

    @Override // m1.n
    public final void u(View view) {
        super.u(view);
        int size = this.f9023x.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((n) this.f9023x.get(i3)).u(view);
        }
    }

    @Override // m1.n
    public final void w(View view) {
        for (int i3 = 0; i3 < this.f9023x.size(); i3++) {
            ((n) this.f9023x.get(i3)).w(view);
        }
        this.f.remove(view);
    }

    @Override // m1.n
    public final void x(View view) {
        super.x(view);
        int size = this.f9023x.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((n) this.f9023x.get(i3)).x(view);
        }
    }

    @Override // m1.n
    public final void y() {
        if (this.f9023x.isEmpty()) {
            F();
            m();
            return;
        }
        f fVar = new f();
        fVar.f8979b = this;
        ArrayList arrayList = this.f9023x;
        int size = arrayList.size();
        int i3 = 0;
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((n) obj).a(fVar);
        }
        this.f9025z = this.f9023x.size();
        if (this.f9024y) {
            ArrayList arrayList2 = this.f9023x;
            int size2 = arrayList2.size();
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                ((n) obj2).y();
            }
            return;
        }
        for (int i7 = 1; i7 < this.f9023x.size(); i7++) {
            ((n) this.f9023x.get(i7 - 1)).a(new f(1, (n) this.f9023x.get(i7)));
        }
        n nVar = (n) this.f9023x.get(0);
        if (nVar != null) {
            nVar.y();
        }
    }
}
