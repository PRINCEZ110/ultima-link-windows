package z5;

import androidx.emoji2.text.u;
import java.util.ArrayList;
import okhttp3.a0;
import okhttp3.r;
import okhttp3.w;
import okhttp3.x;
import y5.i;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f11195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f11196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f11197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f11199e;
    public final w f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f11201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f11202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11203j;

    public e(ArrayList arrayList, i iVar, u uVar, int i3, x xVar, w wVar, int i6, int i7, int i8) {
        this.f11195a = arrayList;
        this.f11196b = iVar;
        this.f11197c = uVar;
        this.f11198d = i3;
        this.f11199e = xVar;
        this.f = wVar;
        this.f11200g = i6;
        this.f11201h = i7;
        this.f11202i = i8;
    }

    public final a0 a(x xVar) {
        return b(xVar, this.f11196b, this.f11197c);
    }

    public final a0 b(x xVar, i iVar, u uVar) {
        ArrayList arrayList = this.f11195a;
        int size = arrayList.size();
        int i3 = this.f11198d;
        if (i3 >= size) {
            throw new AssertionError();
        }
        this.f11203j++;
        u uVar2 = this.f11197c;
        if (uVar2 != null && !((b) uVar2.f1628d).h().j(xVar.f9598a)) {
            throw new IllegalStateException("network interceptor " + arrayList.get(i3 - 1) + " must retain the same host and port");
        }
        if (uVar2 != null && this.f11203j > 1) {
            throw new IllegalStateException("network interceptor " + arrayList.get(i3 - 1) + " must call proceed() exactly once");
        }
        int i6 = i3 + 1;
        e eVar = new e(arrayList, iVar, uVar, i6, xVar, this.f, this.f11200g, this.f11201h, this.f11202i);
        r rVar = (r) arrayList.get(i3);
        a0 a0VarA = rVar.a(eVar);
        if (uVar != null && i6 < arrayList.size() && eVar.f11203j != 1) {
            throw new IllegalStateException("network interceptor " + rVar + " must call proceed() exactly once");
        }
        if (a0VarA == null) {
            throw new NullPointerException("interceptor " + rVar + " returned null");
        }
        if (a0VarA.f9442g != null) {
            return a0VarA;
        }
        throw new IllegalStateException("interceptor " + rVar + " returned a response with no body");
    }
}
