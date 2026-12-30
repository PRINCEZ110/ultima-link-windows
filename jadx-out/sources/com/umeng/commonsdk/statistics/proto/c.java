package com.umeng.commonsdk.statistics.proto;

import a3.n;
import com.umeng.analytics.pro.bq;
import com.umeng.analytics.pro.bw;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.cc;
import com.umeng.analytics.pro.cd;
import com.umeng.analytics.pro.ce;
import com.umeng.analytics.pro.cf;
import com.umeng.analytics.pro.ch;
import com.umeng.analytics.pro.cj;
import com.umeng.analytics.pro.ck;
import com.umeng.analytics.pro.cl;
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
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c implements bq<c, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<e, cc> f8058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f8059e = -5764118265293965743L;
    private static final cu f = new cu("IdTracking");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ck f8060g = new ck("snapshots", (byte) 13, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ck f8061h = new ck("journals", (byte) 15, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ck f8062i = new ck("checksum", (byte) 11, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f8063j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, com.umeng.commonsdk.statistics.proto.b> f8064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<com.umeng.commonsdk.statistics.proto.a> f8065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8066c;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e[] f8067k;

    public static class a extends cz<c> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, c cVar) throws bw {
            cpVar.j();
            while (true) {
                ck ckVarL = cpVar.l();
                byte b3 = ckVarL.f7271b;
                if (b3 == 0) {
                    cpVar.k();
                    cVar.n();
                    return;
                }
                short s4 = ckVarL.f7272c;
                int i3 = 0;
                if (s4 != 1) {
                    if (s4 != 2) {
                        if (s4 != 3) {
                            cs.a(cpVar, b3);
                        } else if (b3 == 11) {
                            cVar.f8066c = cpVar.z();
                            cVar.c(true);
                        } else {
                            cs.a(cpVar, b3);
                        }
                    } else if (b3 == 15) {
                        cl clVarP = cpVar.p();
                        cVar.f8065b = new ArrayList(clVarP.f7274b);
                        while (i3 < clVarP.f7274b) {
                            com.umeng.commonsdk.statistics.proto.a aVar = new com.umeng.commonsdk.statistics.proto.a();
                            aVar.read(cpVar);
                            cVar.f8065b.add(aVar);
                            i3++;
                        }
                        cpVar.q();
                        cVar.b(true);
                    } else {
                        cs.a(cpVar, b3);
                    }
                } else if (b3 == 13) {
                    cm cmVarN = cpVar.n();
                    cVar.f8064a = new HashMap(cmVarN.f7277c * 2);
                    while (i3 < cmVarN.f7277c) {
                        String strZ = cpVar.z();
                        com.umeng.commonsdk.statistics.proto.b bVar = new com.umeng.commonsdk.statistics.proto.b();
                        bVar.read(cpVar);
                        cVar.f8064a.put(strZ, bVar);
                        i3++;
                    }
                    cpVar.o();
                    cVar.a(true);
                } else {
                    cs.a(cpVar, b3);
                }
                cpVar.m();
            }
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, c cVar) throws bw {
            cVar.n();
            cpVar.a(c.f);
            if (cVar.f8064a != null) {
                cpVar.a(c.f8060g);
                cpVar.a(new cm((byte) 11, (byte) 12, cVar.f8064a.size()));
                for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f8064a.entrySet()) {
                    cpVar.a(entry.getKey());
                    entry.getValue().write(cpVar);
                }
                cpVar.e();
                cpVar.c();
            }
            if (cVar.f8065b != null && cVar.j()) {
                cpVar.a(c.f8061h);
                cpVar.a(new cl((byte) 12, cVar.f8065b.size()));
                Iterator<com.umeng.commonsdk.statistics.proto.a> it = cVar.f8065b.iterator();
                while (it.hasNext()) {
                    it.next().write(cpVar);
                }
                cpVar.f();
                cpVar.c();
            }
            if (cVar.f8066c != null && cVar.m()) {
                cpVar.a(c.f8062i);
                cpVar.a(cVar.f8066c);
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

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.c$c, reason: collision with other inner class name */
    public static class C0014c extends da<c> {
        private C0014c() {
        }

        @Override // com.umeng.analytics.pro.cx
        public void a(cp cpVar, c cVar) throws bw {
            cv cvVar = (cv) cpVar;
            cvVar.a(cVar.f8064a.size());
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f8064a.entrySet()) {
                cvVar.a(entry.getKey());
                entry.getValue().write(cvVar);
            }
            BitSet bitSet = new BitSet();
            if (cVar.j()) {
                bitSet.set(0);
            }
            if (cVar.m()) {
                bitSet.set(1);
            }
            cvVar.a(bitSet, 2);
            if (cVar.j()) {
                cvVar.a(cVar.f8065b.size());
                Iterator<com.umeng.commonsdk.statistics.proto.a> it = cVar.f8065b.iterator();
                while (it.hasNext()) {
                    it.next().write(cvVar);
                }
            }
            if (cVar.m()) {
                cvVar.a(cVar.f8066c);
            }
        }

        @Override // com.umeng.analytics.pro.cx
        public void b(cp cpVar, c cVar) throws bw {
            cv cvVar = (cv) cpVar;
            cm cmVar = new cm((byte) 11, (byte) 12, cvVar.w());
            cVar.f8064a = new HashMap(cmVar.f7277c * 2);
            for (int i3 = 0; i3 < cmVar.f7277c; i3++) {
                String strZ = cvVar.z();
                com.umeng.commonsdk.statistics.proto.b bVar = new com.umeng.commonsdk.statistics.proto.b();
                bVar.read(cvVar);
                cVar.f8064a.put(strZ, bVar);
            }
            cVar.a(true);
            BitSet bitSetB = cvVar.b(2);
            if (bitSetB.get(0)) {
                cl clVar = new cl((byte) 12, cvVar.w());
                cVar.f8065b = new ArrayList(clVar.f7274b);
                for (int i6 = 0; i6 < clVar.f7274b; i6++) {
                    com.umeng.commonsdk.statistics.proto.a aVar = new com.umeng.commonsdk.statistics.proto.a();
                    aVar.read(cvVar);
                    cVar.f8065b.add(aVar);
                }
                cVar.b(true);
            }
            if (bitSetB.get(1)) {
                cVar.f8066c = cvVar.z();
                cVar.c(true);
            }
        }
    }

    public static class d implements cy {
        private d() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0014c b() {
            return new C0014c();
        }
    }

    static {
        HashMap map = new HashMap();
        f8063j = map;
        map.put(cz.class, new b());
        map.put(da.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.SNAPSHOTS, new cc("snapshots", (byte) 1, new cf((byte) 13, new cd((byte) 11), new ch((byte) 12, com.umeng.commonsdk.statistics.proto.b.class))));
        enumMap.put(e.JOURNALS, new cc("journals", (byte) 2, new ce((byte) 15, new ch((byte) 12, com.umeng.commonsdk.statistics.proto.a.class))));
        enumMap.put(e.CHECKSUM, new cc("checksum", (byte) 2, new cd((byte) 11)));
        Map<e, cc> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f8058d = mapUnmodifiableMap;
        cc.a(c.class, mapUnmodifiableMap);
    }

    public c() {
        this.f8067k = new e[]{e.JOURNALS, e.CHECKSUM};
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c deepCopy() {
        return new c(this);
    }

    public int b() {
        Map<String, com.umeng.commonsdk.statistics.proto.b> map = this.f8064a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public Map<String, com.umeng.commonsdk.statistics.proto.b> c() {
        return this.f8064a;
    }

    @Override // com.umeng.analytics.pro.bq
    public void clear() {
        this.f8064a = null;
        this.f8065b = null;
        this.f8066c = null;
    }

    public void d() {
        this.f8064a = null;
    }

    public boolean e() {
        return this.f8064a != null;
    }

    public int f() {
        List<com.umeng.commonsdk.statistics.proto.a> list = this.f8065b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Iterator<com.umeng.commonsdk.statistics.proto.a> g() {
        List<com.umeng.commonsdk.statistics.proto.a> list = this.f8065b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    public List<com.umeng.commonsdk.statistics.proto.a> h() {
        return this.f8065b;
    }

    public void i() {
        this.f8065b = null;
    }

    public boolean j() {
        return this.f8065b != null;
    }

    public String k() {
        return this.f8066c;
    }

    public void l() {
        this.f8066c = null;
    }

    public boolean m() {
        return this.f8066c != null;
    }

    public void n() throws bw {
        if (this.f8064a != null) {
            return;
        }
        throw new cq("Required field 'snapshots' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f8063j.get(cpVar.D()).b().b(cpVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdTracking(snapshots:");
        Map<String, com.umeng.commonsdk.statistics.proto.b> map = this.f8064a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        if (j()) {
            sb.append(", ");
            sb.append("journals:");
            List<com.umeng.commonsdk.statistics.proto.a> list = this.f8065b;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("checksum:");
            String str = this.f8066c;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f8063j.get(cpVar.D()).b().a(cpVar, this);
    }

    public void a(String str, com.umeng.commonsdk.statistics.proto.b bVar) {
        if (this.f8064a == null) {
            this.f8064a = new HashMap();
        }
        this.f8064a.put(str, bVar);
    }

    public void b(boolean z4) {
        if (z4) {
            return;
        }
        this.f8065b = null;
    }

    public void c(boolean z4) {
        if (z4) {
            return;
        }
        this.f8066c = null;
    }

    public enum e implements bx {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, e> f8071d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f8073e;
        private final String f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f8071d.put(eVar.b(), eVar);
            }
        }

        e(short s4, String str) {
            this.f8073e = s4;
            this.f = str;
        }

        public static e a(int i3) {
            if (i3 == 1) {
                return SNAPSHOTS;
            }
            if (i3 == 2) {
                return JOURNALS;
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
            return f8071d.get(str);
        }

        @Override // com.umeng.analytics.pro.bx
        public short a() {
            return this.f8073e;
        }

        @Override // com.umeng.analytics.pro.bx
        public String b() {
            return this.f;
        }
    }

    public c(Map<String, com.umeng.commonsdk.statistics.proto.b> map) {
        this();
        this.f8064a = map;
    }

    public c(c cVar) {
        this.f8067k = new e[]{e.JOURNALS, e.CHECKSUM};
        if (cVar.e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f8064a.entrySet()) {
                map.put(entry.getKey(), new com.umeng.commonsdk.statistics.proto.b(entry.getValue()));
            }
            this.f8064a = map;
        }
        if (cVar.j()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.umeng.commonsdk.statistics.proto.a> it = cVar.f8065b.iterator();
            while (it.hasNext()) {
                arrayList.add(new com.umeng.commonsdk.statistics.proto.a(it.next()));
            }
            this.f8065b = arrayList;
        }
        if (cVar.m()) {
            this.f8066c = cVar.f8066c;
        }
    }

    public c a(Map<String, com.umeng.commonsdk.statistics.proto.b> map) {
        this.f8064a = map;
        return this;
    }

    public void a(boolean z4) {
        if (z4) {
            return;
        }
        this.f8064a = null;
    }

    public void a(com.umeng.commonsdk.statistics.proto.a aVar) {
        if (this.f8065b == null) {
            this.f8065b = new ArrayList();
        }
        this.f8065b.add(aVar);
    }

    public c a(List<com.umeng.commonsdk.statistics.proto.a> list) {
        this.f8065b = list;
        return this;
    }

    public c a(String str) {
        this.f8066c = str;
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

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            read(new cj(new db(objectInputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }
}
