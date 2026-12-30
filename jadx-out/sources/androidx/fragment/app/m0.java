package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p.k f1792b = new p.k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f1793a;

    public m0(s0 s0Var) {
        this.f1793a = s0Var;
    }

    public static Class a(ClassLoader classLoader, String str) throws ClassNotFoundException {
        p.k kVar = f1792b;
        p.k kVar2 = (p.k) kVar.getOrDefault(classLoader, null);
        if (kVar2 == null) {
            kVar2 = new p.k();
            kVar.put(classLoader, kVar2);
        }
        Class cls = (Class) kVar2.getOrDefault(str, null);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        kVar2.put(str, cls2);
        return cls2;
    }

    public static Class b(ClassLoader classLoader, String str) {
        try {
            return a(classLoader, str);
        } catch (ClassCastException e7) {
            throw new Fragment.InstantiationException(a3.n.i("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e7);
        } catch (ClassNotFoundException e8) {
            throw new Fragment.InstantiationException(a3.n.i("Unable to instantiate fragment ", str, ": make sure class name exists"), e8);
        }
    }
}
