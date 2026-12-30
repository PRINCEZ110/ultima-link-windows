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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b implements bq<b, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<e, cc> f8041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f8042e = -6496538196005191531L;
    private static final cu f = new cu("IdSnapshot");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ck f8043g = new ck("identity", (byte) 11, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ck f8044h = new ck("ts", (byte) 10, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ck f8045i = new ck("version", (byte) 8, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f8046j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f8047k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f8048l = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8051c;
    private byte m;

    public static class a extends cz<b> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, b bVar) throws bw {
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
                            cs.a(cpVar, b3);
                        } else if (b3 == 8) {
                            bVar.f8051c = cpVar.w();
                            bVar.c(true);
                        } else {
                            cs.a(cpVar, b3);
                        }
                    } else if (b3 == 10) {
                        bVar.f8050b = cpVar.x();
                        bVar.b(true);
                    } else {
                        cs.a(cpVar, b3);
                    }
                } else if (b3 == 11) {
                    bVar.f8049a = cpVar.z();
                    bVar.a(true);
                } else {
                    cs.a(cpVar, b3);
                }
                cpVar.m();
            }
            cpVar.k();
            if (!bVar.g()) {
                throw new cq("Required field 'ts' was not found in serialized data! Struct: " + toString());
            }
            if (bVar.j()) {
                bVar.k();
            } else {
                throw new cq("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, b bVar) throws bw {
            bVar.k();
            cpVar.a(b.f);
            if (bVar.f8049a != null) {
                cpVar.a(b.f8043g);
                cpVar.a(bVar.f8049a);
                cpVar.c();
            }
            cpVar.a(b.f8044h);
            cpVar.a(bVar.f8050b);
            cpVar.c();
            cpVar.a(b.f8045i);
            cpVar.a(bVar.f8051c);
            cpVar.c();
            cpVar.d();
            cpVar.b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.b$b, reason: collision with other inner class name */
    public static class C0013b implements cy {
        private C0013b() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    public static class c extends da<b> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cx
        public void a(cp cpVar, b bVar) throws bw {
            cv cvVar = (cv) cpVar;
            cvVar.a(bVar.f8049a);
            cvVar.a(bVar.f8050b);
            cvVar.a(bVar.f8051c);
        }

        @Override // com.umeng.analytics.pro.cx
        public void b(cp cpVar, b bVar) throws bw {
            cv cvVar = (cv) cpVar;
            bVar.f8049a = cvVar.z();
            bVar.a(true);
            bVar.f8050b = cvVar.x();
            bVar.b(true);
            bVar.f8051c = cvVar.w();
            bVar.c(true);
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
        f8046j = map;
        map.put(cz.class, new C0013b());
        map.put(da.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.IDENTITY, new cc("identity", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.TS, new cc("ts", (byte) 1, new cd((byte) 10)));
        enumMap.put(e.VERSION, new cc("version", (byte) 1, new cd((byte) 8)));
        Map<e, cc> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f8041d = mapUnmodifiableMap;
        cc.a(b.class, mapUnmodifiableMap);
    }

    public b() {
        this.m = (byte) 0;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b deepCopy() {
        return new b(this);
    }

    public String b() {
        return this.f8049a;
    }

    public void c() {
        this.f8049a = null;
    }

    @Override // com.umeng.analytics.pro.bq
    public void clear() {
        this.f8049a = null;
        b(false);
        this.f8050b = 0L;
        c(false);
        this.f8051c = 0;
    }

    public boolean d() {
        return this.f8049a != null;
    }

    public long e() {
        return this.f8050b;
    }

    public void f() {
        this.m = bn.b(this.m, 0);
    }

    public boolean g() {
        return bn.a(this.m, 0);
    }

    public int h() {
        return this.f8051c;
    }

    public void i() {
        this.m = bn.b(this.m, 1);
    }

    public boolean j() {
        return bn.a(this.m, 1);
    }

    public void k() throws bw {
        if (this.f8049a != null) {
            return;
        }
        throw new cq("Required field 'identity' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f8046j.get(cpVar.D()).b().b(cpVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(identity:");
        String str = this.f8049a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f8050b);
        sb.append(", ");
        sb.append("version:");
        return n.l(sb, this.f8051c, ")");
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f8046j.get(cpVar.D()).b().a(cpVar, this);
    }

    public b a(String str) {
        this.f8049a = str;
        return this;
    }

    public void b(boolean z4) {
        this.m = bn.a(this.m, 0, z4);
    }

    public void c(boolean z4) {
        this.m = bn.a(this.m, 1, z4);
    }

    public enum e implements bx {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, "version");


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, e> f8055d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f8057e;
        private final String f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f8055d.put(eVar.b(), eVar);
            }
        }

        e(short s4, String str) {
            this.f8057e = s4;
            this.f = str;
        }

        public static e a(int i3) {
            if (i3 == 1) {
                return IDENTITY;
            }
            if (i3 == 2) {
                return TS;
            }
            if (i3 != 3) {
                return null;
            }
            return VERSION;
        }

        public static e b(int i3) {
            e eVarA = a(i3);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException(n.f(i3, "Field ", " doesn't exist!"));
        }

        public static e a(String str) {
            return f8055d.get(str);
        }

        @Override // com.umeng.analytics.pro.bx
        public short a() {
            return this.f8057e;
        }

        @Override // com.umeng.analytics.pro.bx
        public String b() {
            return this.f;
        }
    }

    public b(String str, long j2, int i3) {
        this();
        this.f8049a = str;
        this.f8050b = j2;
        b(true);
        this.f8051c = i3;
        c(true);
    }

    public void a(boolean z4) {
        if (z4) {
            return;
        }
        this.f8049a = null;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i3) {
        return e.a(i3);
    }

    public b a(long j2) {
        this.f8050b = j2;
        b(true);
        return this;
    }

    public b a(int i3) {
        this.f8051c = i3;
        c(true);
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cj(new db(objectOutputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }

    public b(b bVar) {
        this.m = (byte) 0;
        this.m = bVar.m;
        if (bVar.d()) {
            this.f8049a = bVar.f8049a;
        }
        this.f8050b = bVar.f8050b;
        this.f8051c = bVar.f8051c;
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.m = (byte) 0;
            read(new cj(new db(objectInputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }
}
