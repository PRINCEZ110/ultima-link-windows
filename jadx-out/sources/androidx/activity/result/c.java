package androidx.activity.result;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.b f257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f258d;

    public /* synthetic */ c(f fVar, String str, d.b bVar, int i3) {
        this.f255a = i3;
        this.f258d = fVar;
        this.f256b = str;
        this.f257c = bVar;
    }

    @Override // androidx.activity.result.b
    public final void a(Object obj) throws Exception {
        switch (this.f255a) {
            case 0:
                f fVar = this.f258d;
                HashMap map = fVar.f265c;
                String str = this.f256b;
                Integer num = (Integer) map.get(str);
                d.b bVar = this.f257c;
                if (num != null) {
                    fVar.f267e.add(str);
                    try {
                        fVar.b(num.intValue(), bVar, obj);
                        return;
                    } catch (Exception e7) {
                        fVar.f267e.remove(str);
                        throw e7;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + bVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            default:
                f fVar2 = this.f258d;
                HashMap map2 = fVar2.f265c;
                String str2 = this.f256b;
                Integer num2 = (Integer) map2.get(str2);
                d.b bVar2 = this.f257c;
                if (num2 != null) {
                    fVar2.f267e.add(str2);
                    try {
                        fVar2.b(num2.intValue(), bVar2, obj);
                        return;
                    } catch (Exception e8) {
                        fVar2.f267e.remove(str2);
                        throw e8;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + bVar2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }
    }

    public void b() {
        this.f258d.f(this.f256b);
    }
}
