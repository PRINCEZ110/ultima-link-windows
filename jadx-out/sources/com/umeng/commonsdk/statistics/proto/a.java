package com.umeng.commonsdk.statistics.proto;

import a3.n;
import com.umeng.analytics.pro.bn;
import com.umeng.analytics.pro.bq;
import com.umeng.analytics.pro.bw;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.cc;
import com.umeng.analytics.pro.cd;
import com.umeng.analytics.pro.cj;
import com.umeng.analytics.pro.ck;
import com.umeng.analytics.pro.cp;
import com.umeng.analytics.pro.cq;
import com.umeng.analytics.pro.cs;
import com.umeng.analytics.pro.cu;
import com.umeng.analytics.pro.cv;
import com.umeng.analytics.pro.cx;
import com.umeng.analytics.pro.cy;
import com.umeng.analytics.pro.cz;
import com.umeng.analytics.pro.da;
import com.umeng.analytics.pro.db;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a implements bq<a, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map<e, cc> f8021e;
    private static final long f = 9132678615281394583L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final cu f8022g = new cu("IdJournal");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ck f8023h = new ck("domain", (byte) 11, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ck f8024i = new ck("old_id", (byte) 11, 2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ck f8025j = new ck("new_id", (byte) 11, 3);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ck f8026k = new ck("ts", (byte) 10, 4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f8027l;
    private static final int m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8031d;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte f8032n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private e[] f8033o;

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.a$a, reason: collision with other inner class name */
    public static class C0012a extends cz<a> {
        private C0012a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, a aVar) throws bw {
            cpVar.j();
            while (true) {
                ck ckVarL = cpVar.l();
                byte b3 = ckVarL.f7271b;
                if (b3 == 0) {
                    break;
                }
                short s4 = ckVarL.f7272c;
                if (s4 != 1) {
                    if (s4 != 2) {
                        if (s4 != 3) {
                            if (s4 != 4) {
                                cs.a(cpVar, b3);
                            } else if (b3 == 10) {
                                aVar.f8031d = cpVar.x();
                                aVar.d(true);
                            } else {
                                cs.a(cpVar, b3);
                            }
                        } else if (b3 == 11) {
                            aVar.f8030c = cpVar.z();
                            aVar.c(true);
                        } else {
                            cs.a(cpVar, b3);
                        }
                    } else if (b3 == 11) {
                        aVar.f8029b = cpVar.z();
                        aVar.b(true);
                    } else {
                        cs.a(cpVar, b3);
                    }
                } else if (b3 == 11) {
                    aVar.f8028a = cpVar.z();
                    aVar.a(true);
                } else {
                    cs.a(cpVar, b3);
                }
                cpVar.m();
            }
            cpVar.k();
            if (aVar.m()) {
                aVar.n();
            } else {
                throw new cq("Required field 'ts' was not found in serialized data! Struct: " + toString());
            }
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, a aVar) throws bw {
            aVar.n();
            cpVar.a(a.f8022g);
            if (aVar.f8028a != null) {
                cpVar.a(a.f8023h);
                cpVar.a(aVar.f8028a);
                cpVar.c();
            }
            if (aVar.f8029b != null && aVar.g()) {
                cpVar.a(a.f8024i);
                cpVar.a(aVar.f8029b);
                cpVar.c();
            }
            if (aVar.f8030c != null) {
                cpVar.a(a.f8025j);
                cpVar.a(aVar.f8030c);
                cpVar.c();
            }
            cpVar.a(a.f8026k);
            cpVar.a(aVar.f8031d);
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
        public C0012a b() {
            return new C0012a();
        }
    }

    public static class c extends da<a> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cx
        public void a(cp cpVar, a aVar) throws bw {
            cv cvVar = (cv) cpVar;
            cvVar.a(aVar.f8028a);
            cvVar.a(aVar.f8030c);
            cvVar.a(aVar.f8031d);
            BitSet bitSet = new BitSet();
            if (aVar.g()) {
                bitSet.set(0);
            }
            cvVar.a(bitSet, 1);
            if (aVar.g()) {
                cvVar.a(aVar.f8029b);
            }
        }

        @Override // com.umeng.analytics.pro.cx
        public void b(cp cpVar, a aVar) throws bw {
            cv cvVar = (cv) cpVar;
            aVar.f8028a = cvVar.z();
            aVar.a(true);
            aVar.f8030c = cvVar.z();
            aVar.c(true);
            aVar.f8031d = cvVar.x();
            aVar.d(true);
            if (cvVar.b(1).get(0)) {
                aVar.f8029b = cvVar.z();
                aVar.b(true);
            }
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
        f8027l = map;
        map.put(cz.class, new b());
        map.put(da.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.DOMAIN, new cc("domain", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.OLD_ID, new cc("old_id", (byte) 2, new cd((byte) 11)));
        enumMap.put(e.NEW_ID, new cc("new_id", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.TS, new cc("ts", (byte) 1, new cd((byte) 10)));
        Map<e, cc> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f8021e = mapUnmodifiableMap;
        cc.a(a.class, mapUnmodifiableMap);
    }

    public a() {
        this.f8032n = (byte) 0;
        this.f8033o = new e[]{e.OLD_ID};
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a deepCopy() {
        return new a(this);
    }

    public String b() {
        return this.f8028a;
    }

    public void c() {
        this.f8028a = null;
    }

    @Override // com.umeng.analytics.pro.bq
    public void clear() {
        this.f8028a = null;
        this.f8029b = null;
        this.f8030c = null;
        d(false);
        this.f8031d = 0L;
    }

    public boolean d() {
        return this.f8028a != null;
    }

    public String e() {
        return this.f8029b;
    }

    public void f() {
        this.f8029b = null;
    }

    public boolean g() {
        return this.f8029b != null;
    }

    public String h() {
        return this.f8030c;
    }

    public void i() {
        this.f8030c = null;
    }

    public boolean j() {
        return this.f8030c != null;
    }

    public long k() {
        return this.f8031d;
    }

    public void l() {
        this.f8032n = bn.b(this.f8032n, 0);
    }

    public boolean m() {
        return bn.a(this.f8032n, 0);
    }

    public void n() throws bw {
        if (this.f8028a == null) {
            throw new cq("Required field 'domain' was not present! Struct: " + toString());
        }
        if (this.f8030c != null) {
            return;
        }
        throw new cq("Required field 'new_id' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f8027l.get(cpVar.D()).b().b(cpVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdJournal(domain:");
        String str = this.f8028a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (g()) {
            sb.append(", ");
            sb.append("old_id:");
            String str2 = this.f8029b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("new_id:");
        String str3 = this.f8030c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f8031d);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f8027l.get(cpVar.D()).b().a(cpVar, this);
    }

    public a a(String str) {
        this.f8028a = str;
        return this;
    }

    public a b(String str) {
        this.f8029b = str;
        return this;
    }

    public a c(String str) {
        this.f8030c = str;
        return this;
    }

    public void d(boolean z4) {
        this.f8032n = bn.a(this.f8032n, 0, z4);
    }

    public void a(boolean z4) {
        if (z4) {
            return;
        }
        this.f8028a = null;
    }

    public void b(boolean z4) {
        if (z4) {
            return;
        }
        this.f8029b = null;
    }

    public void c(boolean z4) {
        if (z4) {
            return;
        }
        this.f8030c = null;
    }

    public enum e implements bx {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map<String, e> f8038e = new HashMap();
        private final short f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f8040g;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f8038e.put(eVar.b(), eVar);
            }
        }

        e(short s4, String str) {
            this.f = s4;
            this.f8040g = str;
        }

        public static e a(int i3) {
            if (i3 == 1) {
                return DOMAIN;
            }
            if (i3 == 2) {
                return OLD_ID;
            }
            if (i3 == 3) {
                return NEW_ID;
            }
            if (i3 != 4) {
                return null;
            }
            return TS;
        }

        public static e b(int i3) {
            e eVarA = a(i3);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException(n.f(i3, "Field ", " doesn't exist!"));
        }

        public static e a(String str) {
            return f8038e.get(str);
        }

        @Override // com.umeng.analytics.pro.bx
        public short a() {
            return this.f;
        }

        @Override // com.umeng.analytics.pro.bx
        public String b() {
            return this.f8040g;
        }
    }

    public a(String str, String str2, long j2) {
        this();
        this.f8028a = str;
        this.f8030c = str2;
        this.f8031d = j2;
        d(true);
    }

    public a a(long j2) {
        this.f8031d = j2;
        d(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i3) {
        return e.a(i3);
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cj(new db(objectOutputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }

    public a(a aVar) {
        this.f8032n = (byte) 0;
        this.f8033o = new e[]{e.OLD_ID};
        this.f8032n = aVar.f8032n;
        if (aVar.d()) {
            this.f8028a = aVar.f8028a;
        }
        if (aVar.g()) {
            this.f8029b = aVar.f8029b;
        }
        if (aVar.j()) {
            this.f8030c = aVar.f8030c;
        }
        this.f8031d = aVar.f8031d;
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f8032n = (byte) 0;
            read(new cj(new db(objectInputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }
}
