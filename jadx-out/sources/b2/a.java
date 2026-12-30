package b2;

import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0.u f2584a = a0.u.w("k", "x", "y");

    public static t1.c a(com.airbnb.lottie.parser.moshi.b bVar, com.airbnb.lottie.j jVar) throws JsonEncodingException, EOFException {
        ArrayList arrayList = new ArrayList();
        if (bVar.K() == JsonReader$Token.f3049a) {
            bVar.b();
            while (bVar.t()) {
                com.airbnb.lottie.parser.moshi.b bVar2 = bVar;
                com.airbnb.lottie.j jVar2 = jVar;
                arrayList.add(new u1.l(jVar2, q.b(bVar2, jVar2, d2.g.c(), f.f2601e, bVar.K() == JsonReader$Token.f3051c, false)));
                bVar = bVar2;
                jVar = jVar2;
            }
            bVar.m();
            r.b(arrayList);
        } else {
            arrayList.add(new e2.a(p.b(bVar, d2.g.c())));
        }
        return new t1.c(arrayList);
    }

    public static x1.e b(com.airbnb.lottie.parser.moshi.b bVar, com.airbnb.lottie.j jVar) throws JsonEncodingException, EOFException {
        bVar.d();
        t1.c cVarA = null;
        x1.b bVarU = null;
        boolean z4 = false;
        x1.b bVarU2 = null;
        while (bVar.K() != JsonReader$Token.f3052d) {
            int iR = bVar.R(f2584a);
            if (iR != 0) {
                JsonReader$Token jsonReader$Token = JsonReader$Token.f;
                if (iR != 1) {
                    if (iR != 2) {
                        bVar.S();
                        bVar.T();
                    } else if (bVar.K() == jsonReader$Token) {
                        bVar.T();
                        z4 = true;
                    } else {
                        bVarU = o3.e.u(bVar, jVar, true);
                    }
                } else if (bVar.K() == jsonReader$Token) {
                    bVar.T();
                    z4 = true;
                } else {
                    bVarU2 = o3.e.u(bVar, jVar, true);
                }
            } else {
                cVarA = a(bVar, jVar);
            }
        }
        bVar.n();
        if (z4) {
            jVar.a("Lottie doesn't support expressions.");
        }
        return cVarA != null ? cVarA : new x1.c(bVarU2, bVarU);
    }
}
