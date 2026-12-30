package com.umeng.analytics.pro;

import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.ca;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class ca<T extends ca<?, ?>, F extends bx> implements bq<T, F> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f7210c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f7211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected F f7212b;

    public static class a extends cz<ca> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, ca caVar) throws bw {
            caVar.f7212b = null;
            caVar.f7211a = null;
            cpVar.j();
            ck ckVarL = cpVar.l();
            Object objA = caVar.a(cpVar, ckVarL);
            caVar.f7211a = objA;
            if (objA != null) {
                caVar.f7212b = (F) caVar.a(ckVarL.f7272c);
            }
            cpVar.m();
            cpVar.l();
            cpVar.k();
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, ca caVar) throws bw {
            if (caVar.a() == null || caVar.b() == null) {
                throw new cq("Cannot write a TUnion with no set value!");
            }
            cpVar.a(caVar.d());
            cpVar.a(caVar.c(caVar.f7212b));
            caVar.a(cpVar);
            cpVar.c();
            cpVar.d();
            cpVar.b();
        }
    }

    public static class b implements cy {
        private b() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    public static class c extends da<ca> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, ca caVar) throws bw {
            caVar.f7212b = null;
            caVar.f7211a = null;
            short sV = cpVar.v();
            Object objA = caVar.a(cpVar, sV);
            caVar.f7211a = objA;
            if (objA != null) {
                caVar.f7212b = (F) caVar.a(sV);
            }
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, ca caVar) throws bw {
            if (caVar.a() == null || caVar.b() == null) {
                throw new cq("Cannot write a TUnion with no set value!");
            }
            cpVar.a(caVar.f7212b.a());
            caVar.b(cpVar);
        }
    }

    public static class d implements cy {
        private d() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap map = new HashMap();
        f7210c = map;
        map.put(cz.class, new b());
        map.put(da.class, new d());
    }

    public ca() {
        this.f7212b = null;
        this.f7211a = null;
    }

    private static Object a(Object obj) {
        if (obj instanceof bq) {
            return ((bq) obj).deepCopy();
        }
        if (obj instanceof ByteBuffer) {
            return br.d((ByteBuffer) obj);
        }
        if (obj instanceof List) {
            return a((List) obj);
        }
        if (obj instanceof Set) {
            return a((Set) obj);
        }
        return obj instanceof Map ? a((Map<Object, Object>) obj) : obj;
    }

    public abstract F a(short s4);

    public abstract Object a(cp cpVar, ck ckVar) throws bw;

    public abstract Object a(cp cpVar, short s4) throws bw;

    public abstract void a(cp cpVar) throws bw;

    public Object b() {
        return this.f7211a;
    }

    public abstract void b(F f, Object obj) throws ClassCastException;

    public abstract void b(cp cpVar) throws bw;

    public abstract ck c(F f);

    public boolean c() {
        return this.f7212b != null;
    }

    @Override // com.umeng.analytics.pro.bq
    public final void clear() {
        this.f7212b = null;
        this.f7211a = null;
    }

    public abstract cu d();

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f7210c.get(cpVar.D()).b().b(cpVar, this);
    }

    public String toString() {
        StringBuilder sbQ = a3.n.q("<");
        sbQ.append(getClass().getSimpleName());
        sbQ.append(" ");
        if (a() != null) {
            Object objB = b();
            sbQ.append(c(a()).f7270a);
            sbQ.append(":");
            if (objB instanceof ByteBuffer) {
                br.a((ByteBuffer) objB, sbQ);
            } else {
                sbQ.append(objB.toString());
            }
        }
        sbQ.append(">");
        return sbQ.toString();
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f7210c.get(cpVar.D()).b().a(cpVar, this);
    }

    public boolean b(F f) {
        return this.f7212b == f;
    }

    public boolean b(int i3) {
        return b(a((short) i3));
    }

    public ca(F f, Object obj) {
        a(f, obj);
    }

    public ca(ca<T, F> caVar) {
        if (caVar.getClass().equals(getClass())) {
            this.f7212b = caVar.f7212b;
            this.f7211a = a(caVar.f7211a);
            return;
        }
        throw new ClassCastException();
    }

    private static Map a(Map<Object, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            map2.put(a(entry.getKey()), a(entry.getValue()));
        }
        return map2;
    }

    private static Set a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(a(it.next()));
        }
        return hashSet;
    }

    private static List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public F a() {
        return this.f7212b;
    }

    public Object a(F f) {
        if (f == this.f7212b) {
            return b();
        }
        throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.f7212b);
    }

    public Object a(int i3) {
        return a(a((short) i3));
    }

    public void a(F f, Object obj) {
        b(f, obj);
        this.f7212b = f;
        this.f7211a = obj;
    }

    public void a(int i3, Object obj) {
        a(a((short) i3), obj);
    }
}
