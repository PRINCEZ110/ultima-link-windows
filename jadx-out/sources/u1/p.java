package u1;

import a0.u;
import android.graphics.PointF;
import com.airbnb.lottie.f0;
import com.airbnb.lottie.model.DocumentData$Justification;

/* JADX INFO: loaded from: classes.dex */
public final class p extends u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2.b f10506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f10507e;
    public final /* synthetic */ w1.b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(e2.b bVar, u uVar, w1.b bVar2) {
        super(16);
        this.f10506d = bVar;
        this.f10507e = uVar;
        this.f = bVar2;
    }

    @Override // a0.u
    public final Object t(e2.b bVar) {
        float f = bVar.f8412a;
        float f3 = bVar.f8413b;
        String str = ((w1.b) bVar.f8414c).f10705a;
        String str2 = ((w1.b) bVar.f8415d).f10705a;
        float f7 = bVar.f8416e;
        float f8 = bVar.f;
        float f9 = bVar.f8417g;
        e2.b bVar2 = this.f10506d;
        bVar2.f8412a = f;
        bVar2.f8413b = f3;
        bVar2.f8414c = str;
        bVar2.f8415d = str2;
        bVar2.f8416e = f7;
        bVar2.f = f8;
        bVar2.f8417g = f9;
        String str3 = (String) ((f0) this.f10507e.f39c);
        w1.b bVar3 = (w1.b) (bVar.f == 1.0f ? bVar.f8415d : bVar.f8414c);
        String str4 = bVar3.f10706b;
        float f10 = bVar3.f10707c;
        DocumentData$Justification documentData$Justification = bVar3.f10708d;
        int i3 = bVar3.f10709e;
        float f11 = bVar3.f;
        float f12 = bVar3.f10710g;
        int i6 = bVar3.f10711h;
        int i7 = bVar3.f10712i;
        float f13 = bVar3.f10713j;
        boolean z4 = bVar3.f10714k;
        PointF pointF = bVar3.f10715l;
        PointF pointF2 = bVar3.m;
        w1.b bVar4 = this.f;
        bVar4.f10705a = str3;
        bVar4.f10706b = str4;
        bVar4.f10707c = f10;
        bVar4.f10708d = documentData$Justification;
        bVar4.f10709e = i3;
        bVar4.f = f11;
        bVar4.f10710g = f12;
        bVar4.f10711h = i6;
        bVar4.f10712i = i7;
        bVar4.f10713j = f13;
        bVar4.f10714k = z4;
        bVar4.f10715l = pointF;
        bVar4.m = pointF2;
        return bVar4;
    }
}
