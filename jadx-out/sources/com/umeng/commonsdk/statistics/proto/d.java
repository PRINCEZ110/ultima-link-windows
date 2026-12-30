package com.umeng.commonsdk.statistics.proto;

import a3.n;
import com.umeng.analytics.pro.bn;
import com.umeng.analytics.pro.bq;
import com.umeng.analytics.pro.bw;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.cc;
import com.umeng.analytics.pro.cd;
import com.umeng.analytics.pro.cf;
import com.umeng.analytics.pro.ch;
import com.umeng.analytics.pro.cj;
import com.umeng.analytics.pro.ck;
import com.umeng.analytics.pro.cm;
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
public class d implements bq<d, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<e, cc> f8074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f8075e = 2846460275012375038L;
    private static final cu f = new cu("Imprint");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ck f8076g = new ck("property", (byte) 13, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ck f8077h = new ck("version", (byte) 8, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ck f8078i = new ck("checksum", (byte) 11, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f8079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f8080k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, com.umeng.commonsdk.statistics.proto.e> f8081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8083c;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f8084l;

    public static class a extends cz<d> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, d dVar) throws bw {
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
                        } else if (b3 == 11) {
                            dVar.f8083c = cpVar.z();
                            dVar.c(true);
                        } else {
                            cs.a(cpVar, b3);
                        }
                    } else if (b3 == 8) {
                        dVar.f8082b = cpVar.w();
                        dVar.b(true);
                    } else {
                        cs.a(cpVar, b3);
                    }
                } else if (b3 == 13) {
                    cm cmVarN = cpVar.n();
                    dVar.f8081a = new HashMap(cmVarN.f7277c * 2);
                    for (int i3 = 0; i3 < cmVarN.f7277c; i3++) {
                        String strZ = cpVar.z();
                        com.umeng.commonsdk.statistics.proto.e eVar = new com.umeng.commonsdk.statistics.proto.e();
                        eVar.read(cpVar);
                        dVar.f8081a.put(strZ, eVar);
                    }
                    cpVar.o();
                    dVar.a(true);
                } else {
                    cs.a(cpVar, b3);
                }
                cpVar.m();
            }
            cpVar.k();
            if (!dVar.h()) {
                throw new cq("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
            dVar.l();
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, d dVar) throws bw {
            dVar.l();
            cpVar.a(d.f);
            if (dVar.f8081a != null) {
                cpVar.a(d.f8076g);
                cpVar.a(new cm((byte) 11, (byte) 12, dVar.f8081a.size()));
                for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar.f8081a.entrySet()) {
                    cpVar.a(entry.getKey());
                    entry.getValue().write(cpVar);
                }
                cpVar.e();
                cpVar.c();
            }
            cpVar.a(d.f8077h);
            cpVar.a(dVar.f8082b);
            cpVar.c();
            if (dVar.f8083c != null) {
                cpVar.a(d.f8078i);
                cpVar.a(dVar.f8083c);
                cpVar.c();
            }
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

    public static class c extends da<d> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cx
        public void a(cp cpVar, d dVar) throws bw {
            cv cvVar = (cv) cpVar;
            cvVar.a(dVar.f8081a.size());
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar.f8081a.entrySet()) {
                cvVar.a(entry.getKey());
                entry.getValue().write(cvVar);
            }
            cvVar.a(dVar.f8082b);
            cvVar.a(dVar.f8083c);
        }

        @Override // com.umeng.analytics.pro.cx
        public void b(cp cpVar, d dVar) throws bw {
            cv cvVar = (cv) cpVar;
            cm cmVar = new cm((byte) 11, (byte) 12, cvVar.w());
            dVar.f8081a = new HashMap(cmVar.f7277c * 2);
            for (int i3 = 0; i3 < cmVar.f7277c; i3++) {
                String strZ = cvVar.z();
                com.umeng.commonsdk.statistics.proto.e eVar = new com.umeng.commonsdk.statistics.proto.e();
                eVar.read(cvVar);
                dVar.f8081a.put(strZ, eVar);
            }
            dVar.a(true);
            dVar.f8082b = cvVar.w();
            dVar.b(true);
            dVar.f8083c = cvVar.z();
            dVar.c(true);
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.d$d, reason: collision with other inner class name */
    public static class C0015d implements cy {
        private C0015d() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap map = new HashMap();
        f8079j = map;
        map.put(cz.class, new b());
        map.put(da.class, new C0015d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.PROPERTY, new cc("property", (byte) 1, new cf((byte) 13, new cd((byte) 11), new ch((byte) 12, com.umeng.commonsdk.statistics.proto.e.class))));
        enumMap.put(e.VERSION, new cc("version", (byte) 1, new cd((byte) 8)));
        enumMap.put(e.CHECKSUM, new cc("checksum", (byte) 1, new cd((byte) 11)));
        Map<e, cc> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f8074d = mapUnmodifiableMap;
        cc.a(d.class, mapUnmodifiableMap);
    }

    public d() {
        this.f8084l = (byte) 0;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d deepCopy() {
        return new d(this);
    }

    public int b() {
        Map<String, com.umeng.commonsdk.statistics.proto.e> map = this.f8081a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public Map<String, com.umeng.commonsdk.statistics.proto.e> c() {
        return this.f8081a;
    }

    @Override // com.umeng.analytics.pro.bq
    public void clear() {
        this.f8081a = null;
        b(false);
        this.f8082b = 0;
        this.f8083c = null;
    }

    public void d() {
        this.f8081a = null;
    }

    public boolean e() {
        return this.f8081a != null;
    }

    public int f() {
        return this.f8082b;
    }

    public void g() {
        this.f8084l = bn.b(this.f8084l, 0);
    }

    public boolean h() {
        return bn.a(this.f8084l, 0);
    }

    public String i() {
        return this.f8083c;
    }

    public void j() {
        this.f8083c = null;
    }

    public boolean k() {
        return this.f8083c != null;
    }

    public void l() throws bw {
        if (this.f8081a == null) {
            throw new cq("Required field 'property' was not present! Struct: " + toString());
        }
        if (this.f8083c != null) {
            return;
        }
        throw new cq("Required field 'checksum' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f8079j.get(cpVar.D()).b().b(cpVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Imprint(property:");
        Map<String, com.umeng.commonsdk.statistics.proto.e> map = this.f8081a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f8082b);
        sb.append(", ");
        sb.append("checksum:");
        String str = this.f8083c;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f8079j.get(cpVar.D()).b().a(cpVar, this);
    }

    public void a(String str, com.umeng.commonsdk.statistics.proto.e eVar) {
        if (this.f8081a == null) {
            this.f8081a = new HashMap();
        }
        this.f8081a.put(str, eVar);
    }

    public void b(boolean z4) {
        this.f8084l = bn.a(this.f8084l, 0, z4);
    }

    public void c(boolean z4) {
        if (z4) {
            return;
        }
        this.f8083c = null;
    }

    public enum e implements bx {
        PROPERTY(1, "property"),
        VERSION(2, "version"),
        CHECKSUM(3, "checksum");


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, e> f8088d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f8090e;
        private final String f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f8088d.put(eVar.b(), eVar);
            }
        }

        e(short s4, String str) {
            this.f8090e = s4;
            this.f = str;
        }

        public static e a(int i3) {
            if (i3 == 1) {
                return PROPERTY;
            }
            if (i3 == 2) {
                return VERSION;
            }
            if (i3 != 3) {
                return null;
            }
            return CHECKSUM;
        }

        public static e b(int i3) {
            e eVarA = a(i3);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException(n.f(i3, "Field ", " doesn't exist!"));
        }

        public static e a(String str) {
            return f8088d.get(str);
        }

        @Override // com.umeng.analytics.pro.bx
        public short a() {
            return this.f8090e;
        }

        @Override // com.umeng.analytics.pro.bx
        public String b() {
            return this.f;
        }
    }

    public d(Map<String, com.umeng.commonsdk.statistics.proto.e> map, int i3, String str) {
        this();
        this.f8081a = map;
        this.f8082b = i3;
        b(true);
        this.f8083c = str;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i3) {
        return e.a(i3);
    }

    public d a(Map<String, com.umeng.commonsdk.statistics.proto.e> map) {
        this.f8081a = map;
        return this;
    }

    public void a(boolean z4) {
        if (z4) {
            return;
        }
        this.f8081a = null;
    }

    public d a(int i3) {
        this.f8082b = i3;
        b(true);
        return this;
    }

    public d(d dVar) {
        this.f8084l = (byte) 0;
        this.f8084l = dVar.f8084l;
        if (dVar.e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar.f8081a.entrySet()) {
                map.put(entry.getKey(), new com.umeng.commonsdk.statistics.proto.e(entry.getValue()));
            }
            this.f8081a = map;
        }
        this.f8082b = dVar.f8082b;
        if (dVar.k()) {
            this.f8083c = dVar.f8083c;
        }
    }

    public d a(String str) {
        this.f8083c = str;
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cj(new db(objectOutputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f8084l = (byte) 0;
            read(new cj(new db(objectInputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }
}
