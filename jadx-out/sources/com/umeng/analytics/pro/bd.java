package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class bd implements bq<bd, e>, Serializable, Cloneable {
    private static final int A = 2;
    private static final int B = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Map<e, cc> f7097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f7098l = 420342210744516016L;
    private static final cu m = new cu("UMEnvelope");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ck f7099n = new ck("version", (byte) 11, 1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final ck f7100o = new ck("address", (byte) 11, 2);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final ck f7101p = new ck(com.umeng.ccg.a.f7641x, (byte) 11, 3);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final ck f7102q = new ck("serial_num", (byte) 8, 4);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final ck f7103r = new ck("ts_secs", (byte) 8, 5);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final ck f7104s = new ck("length", (byte) 8, 6);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final ck f7105t = new ck("entity", (byte) 11, 7);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ck f7106u = new ck("guid", (byte) 11, 8);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final ck f7107v = new ck("checksum", (byte) 11, 9);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final ck f7108w = new ck("codex", (byte) 8, 10);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f7109x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f7110y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f7111z = 1;
    private byte C;
    private e[] D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f7114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7116e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f7117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f7118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f7119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7120j;

    public static class a extends cz<bd> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, bd bdVar) throws bw {
            cpVar.j();
            while (true) {
                ck ckVarL = cpVar.l();
                byte b3 = ckVarL.f7271b;
                if (b3 == 0) {
                    cpVar.k();
                    if (!bdVar.m()) {
                        throw new cq("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    }
                    if (!bdVar.p()) {
                        throw new cq("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    }
                    if (!bdVar.s()) {
                        throw new cq("Required field 'length' was not found in serialized data! Struct: " + toString());
                    }
                    bdVar.G();
                    return;
                }
                switch (ckVarL.f7272c) {
                    case 1:
                        if (b3 != 11) {
                            cs.a(cpVar, b3);
                        } else {
                            bdVar.f7112a = cpVar.z();
                            bdVar.a(true);
                        }
                        break;
                    case 2:
                        if (b3 != 11) {
                            cs.a(cpVar, b3);
                        } else {
                            bdVar.f7113b = cpVar.z();
                            bdVar.b(true);
                        }
                        break;
                    case 3:
                        if (b3 != 11) {
                            cs.a(cpVar, b3);
                        } else {
                            bdVar.f7114c = cpVar.z();
                            bdVar.c(true);
                        }
                        break;
                    case 4:
                        if (b3 != 8) {
                            cs.a(cpVar, b3);
                        } else {
                            bdVar.f7115d = cpVar.w();
                            bdVar.d(true);
                        }
                        break;
                    case 5:
                        if (b3 != 8) {
                            cs.a(cpVar, b3);
                        } else {
                            bdVar.f7116e = cpVar.w();
                            bdVar.e(true);
                        }
                        break;
                    case 6:
                        if (b3 != 8) {
                            cs.a(cpVar, b3);
                        } else {
                            bdVar.f = cpVar.w();
                            bdVar.f(true);
                        }
                        break;
                    case 7:
                        if (b3 != 11) {
                            cs.a(cpVar, b3);
                        } else {
                            bdVar.f7117g = cpVar.A();
                            bdVar.g(true);
                        }
                        break;
                    case 8:
                        if (b3 != 11) {
                            cs.a(cpVar, b3);
                        } else {
                            bdVar.f7118h = cpVar.z();
                            bdVar.h(true);
                        }
                        break;
                    case 9:
                        if (b3 != 11) {
                            cs.a(cpVar, b3);
                        } else {
                            bdVar.f7119i = cpVar.z();
                            bdVar.i(true);
                        }
                        break;
                    case 10:
                        if (b3 != 8) {
                            cs.a(cpVar, b3);
                        } else {
                            bdVar.f7120j = cpVar.w();
                            bdVar.j(true);
                        }
                        break;
                    default:
                        cs.a(cpVar, b3);
                        break;
                }
                cpVar.m();
            }
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, bd bdVar) throws bw {
            bdVar.G();
            cpVar.a(bd.m);
            if (bdVar.f7112a != null) {
                cpVar.a(bd.f7099n);
                cpVar.a(bdVar.f7112a);
                cpVar.c();
            }
            if (bdVar.f7113b != null) {
                cpVar.a(bd.f7100o);
                cpVar.a(bdVar.f7113b);
                cpVar.c();
            }
            if (bdVar.f7114c != null) {
                cpVar.a(bd.f7101p);
                cpVar.a(bdVar.f7114c);
                cpVar.c();
            }
            cpVar.a(bd.f7102q);
            cpVar.a(bdVar.f7115d);
            cpVar.c();
            cpVar.a(bd.f7103r);
            cpVar.a(bdVar.f7116e);
            cpVar.c();
            cpVar.a(bd.f7104s);
            cpVar.a(bdVar.f);
            cpVar.c();
            if (bdVar.f7117g != null) {
                cpVar.a(bd.f7105t);
                cpVar.a(bdVar.f7117g);
                cpVar.c();
            }
            if (bdVar.f7118h != null) {
                cpVar.a(bd.f7106u);
                cpVar.a(bdVar.f7118h);
                cpVar.c();
            }
            if (bdVar.f7119i != null) {
                cpVar.a(bd.f7107v);
                cpVar.a(bdVar.f7119i);
                cpVar.c();
            }
            if (bdVar.F()) {
                cpVar.a(bd.f7108w);
                cpVar.a(bdVar.f7120j);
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

    public static class c extends da<bd> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cx
        public void a(cp cpVar, bd bdVar) throws bw {
            cv cvVar = (cv) cpVar;
            cvVar.a(bdVar.f7112a);
            cvVar.a(bdVar.f7113b);
            cvVar.a(bdVar.f7114c);
            cvVar.a(bdVar.f7115d);
            cvVar.a(bdVar.f7116e);
            cvVar.a(bdVar.f);
            cvVar.a(bdVar.f7117g);
            cvVar.a(bdVar.f7118h);
            cvVar.a(bdVar.f7119i);
            BitSet bitSet = new BitSet();
            if (bdVar.F()) {
                bitSet.set(0);
            }
            cvVar.a(bitSet, 1);
            if (bdVar.F()) {
                cvVar.a(bdVar.f7120j);
            }
        }

        @Override // com.umeng.analytics.pro.cx
        public void b(cp cpVar, bd bdVar) throws bw {
            cv cvVar = (cv) cpVar;
            bdVar.f7112a = cvVar.z();
            bdVar.a(true);
            bdVar.f7113b = cvVar.z();
            bdVar.b(true);
            bdVar.f7114c = cvVar.z();
            bdVar.c(true);
            bdVar.f7115d = cvVar.w();
            bdVar.d(true);
            bdVar.f7116e = cvVar.w();
            bdVar.e(true);
            bdVar.f = cvVar.w();
            bdVar.f(true);
            bdVar.f7117g = cvVar.A();
            bdVar.g(true);
            bdVar.f7118h = cvVar.z();
            bdVar.h(true);
            bdVar.f7119i = cvVar.z();
            bdVar.i(true);
            if (cvVar.b(1).get(0)) {
                bdVar.f7120j = cvVar.w();
                bdVar.j(true);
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
        f7109x = map;
        map.put(cz.class, new b());
        map.put(da.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.VERSION, new cc("version", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.ADDRESS, new cc("address", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.SIGNATURE, new cc(com.umeng.ccg.a.f7641x, (byte) 1, new cd((byte) 11)));
        enumMap.put(e.SERIAL_NUM, new cc("serial_num", (byte) 1, new cd((byte) 8)));
        enumMap.put(e.TS_SECS, new cc("ts_secs", (byte) 1, new cd((byte) 8)));
        enumMap.put(e.LENGTH, new cc("length", (byte) 1, new cd((byte) 8)));
        enumMap.put(e.ENTITY, new cc("entity", (byte) 1, new cd((byte) 11, true)));
        enumMap.put(e.GUID, new cc("guid", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.CHECKSUM, new cc("checksum", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.CODEX, new cc("codex", (byte) 2, new cd((byte) 8)));
        Map<e, cc> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f7097k = mapUnmodifiableMap;
        cc.a(bd.class, mapUnmodifiableMap);
    }

    public bd() {
        this.C = (byte) 0;
        this.D = new e[]{e.CODEX};
    }

    public String A() {
        return this.f7119i;
    }

    public void B() {
        this.f7119i = null;
    }

    public boolean C() {
        return this.f7119i != null;
    }

    public int D() {
        return this.f7120j;
    }

    public void E() {
        this.C = bn.b(this.C, 3);
    }

    public boolean F() {
        return bn.a(this.C, 3);
    }

    public void G() throws bw {
        if (this.f7112a == null) {
            throw new cq("Required field 'version' was not present! Struct: " + toString());
        }
        if (this.f7113b == null) {
            throw new cq("Required field 'address' was not present! Struct: " + toString());
        }
        if (this.f7114c == null) {
            throw new cq("Required field 'signature' was not present! Struct: " + toString());
        }
        if (this.f7117g == null) {
            throw new cq("Required field 'entity' was not present! Struct: " + toString());
        }
        if (this.f7118h == null) {
            throw new cq("Required field 'guid' was not present! Struct: " + toString());
        }
        if (this.f7119i != null) {
            return;
        }
        throw new cq("Required field 'checksum' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public bd deepCopy() {
        return new bd(this);
    }

    public String b() {
        return this.f7112a;
    }

    public void c() {
        this.f7112a = null;
    }

    @Override // com.umeng.analytics.pro.bq
    public void clear() {
        this.f7112a = null;
        this.f7113b = null;
        this.f7114c = null;
        d(false);
        this.f7115d = 0;
        e(false);
        this.f7116e = 0;
        f(false);
        this.f = 0;
        this.f7117g = null;
        this.f7118h = null;
        this.f7119i = null;
        j(false);
        this.f7120j = 0;
    }

    public boolean d() {
        return this.f7112a != null;
    }

    public String e() {
        return this.f7113b;
    }

    public void f() {
        this.f7113b = null;
    }

    public boolean g() {
        return this.f7113b != null;
    }

    public String h() {
        return this.f7114c;
    }

    public void i() {
        this.f7114c = null;
    }

    public boolean j() {
        return this.f7114c != null;
    }

    public int k() {
        return this.f7115d;
    }

    public void l() {
        this.C = bn.b(this.C, 0);
    }

    public boolean m() {
        return bn.a(this.C, 0);
    }

    public int n() {
        return this.f7116e;
    }

    public void o() {
        this.C = bn.b(this.C, 1);
    }

    public boolean p() {
        return bn.a(this.C, 1);
    }

    public int q() {
        return this.f;
    }

    public void r() {
        this.C = bn.b(this.C, 2);
    }

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f7109x.get(cpVar.D()).b().b(cpVar, this);
    }

    public boolean s() {
        return bn.a(this.C, 2);
    }

    public byte[] t() {
        a(br.c(this.f7117g));
        ByteBuffer byteBuffer = this.f7117g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.f7112a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f7113b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.f7114c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.f7115d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.f7116e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.f7117g;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            br.a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.f7118h;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.f7119i;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.f7120j);
        }
        sb.append(")");
        return sb.toString();
    }

    public ByteBuffer u() {
        return this.f7117g;
    }

    public void v() {
        this.f7117g = null;
    }

    public boolean w() {
        return this.f7117g != null;
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f7109x.get(cpVar.D()).b().a(cpVar, this);
    }

    public String x() {
        return this.f7118h;
    }

    public void y() {
        this.f7118h = null;
    }

    public boolean z() {
        return this.f7118h != null;
    }

    public bd a(String str) {
        this.f7112a = str;
        return this;
    }

    public bd b(String str) {
        this.f7113b = str;
        return this;
    }

    public bd c(String str) {
        this.f7114c = str;
        return this;
    }

    public void d(boolean z4) {
        this.C = bn.a(this.C, 0, z4);
    }

    public void e(boolean z4) {
        this.C = bn.a(this.C, 1, z4);
    }

    public void f(boolean z4) {
        this.C = bn.a(this.C, 2, z4);
    }

    public void g(boolean z4) {
        if (z4) {
            return;
        }
        this.f7117g = null;
    }

    public void h(boolean z4) {
        if (z4) {
            return;
        }
        this.f7118h = null;
    }

    public void i(boolean z4) {
        if (z4) {
            return;
        }
        this.f7119i = null;
    }

    public void j(boolean z4) {
        this.C = bn.a(this.C, 3, z4);
    }

    public void a(boolean z4) {
        if (z4) {
            return;
        }
        this.f7112a = null;
    }

    public void b(boolean z4) {
        if (z4) {
            return;
        }
        this.f7113b = null;
    }

    public void c(boolean z4) {
        if (z4) {
            return;
        }
        this.f7114c = null;
    }

    public bd d(String str) {
        this.f7118h = str;
        return this;
    }

    public bd e(String str) {
        this.f7119i = str;
        return this;
    }

    public bd(String str, String str2, String str3, int i3, int i6, int i7, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f7112a = str;
        this.f7113b = str2;
        this.f7114c = str3;
        this.f7115d = i3;
        d(true);
        this.f7116e = i6;
        e(true);
        this.f = i7;
        f(true);
        this.f7117g = byteBuffer;
        this.f7118h = str4;
        this.f7119i = str5;
    }

    public bd a(int i3) {
        this.f7115d = i3;
        d(true);
        return this;
    }

    public bd b(int i3) {
        this.f7116e = i3;
        e(true);
        return this;
    }

    public bd c(int i3) {
        this.f = i3;
        f(true);
        return this;
    }

    public bd d(int i3) {
        this.f7120j = i3;
        j(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i3) {
        return e.a(i3);
    }

    public bd a(byte[] bArr) {
        a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    public bd a(ByteBuffer byteBuffer) {
        this.f7117g = byteBuffer;
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cj(new db(objectOutputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }

    public enum e implements bx {
        VERSION(1, "version"),
        ADDRESS(2, "address"),
        SIGNATURE(3, com.umeng.ccg.a.f7641x),
        SERIAL_NUM(4, "serial_num"),
        TS_SECS(5, "ts_secs"),
        LENGTH(6, "length"),
        ENTITY(7, "entity"),
        GUID(8, "guid"),
        CHECKSUM(9, "checksum"),
        CODEX(10, "codex");


        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final Map<String, e> f7130k = new HashMap();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final short f7132l;
        private final String m;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f7130k.put(eVar.b(), eVar);
            }
        }

        e(short s4, String str) {
            this.f7132l = s4;
            this.m = str;
        }

        public static e a(int i3) {
            switch (i3) {
                case 1:
                    return VERSION;
                case 2:
                    return ADDRESS;
                case 3:
                    return SIGNATURE;
                case 4:
                    return SERIAL_NUM;
                case 5:
                    return TS_SECS;
                case 6:
                    return LENGTH;
                case 7:
                    return ENTITY;
                case 8:
                    return GUID;
                case 9:
                    return CHECKSUM;
                case 10:
                    return CODEX;
                default:
                    return null;
            }
        }

        public static e b(int i3) {
            e eVarA = a(i3);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException(a3.n.f(i3, "Field ", " doesn't exist!"));
        }

        @Override // com.umeng.analytics.pro.bx
        public String b() {
            return this.m;
        }

        public static e a(String str) {
            return f7130k.get(str);
        }

        @Override // com.umeng.analytics.pro.bx
        public short a() {
            return this.f7132l;
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.C = (byte) 0;
            read(new cj(new db(objectInputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }

    public bd(bd bdVar) {
        this.C = (byte) 0;
        this.D = new e[]{e.CODEX};
        this.C = bdVar.C;
        if (bdVar.d()) {
            this.f7112a = bdVar.f7112a;
        }
        if (bdVar.g()) {
            this.f7113b = bdVar.f7113b;
        }
        if (bdVar.j()) {
            this.f7114c = bdVar.f7114c;
        }
        this.f7115d = bdVar.f7115d;
        this.f7116e = bdVar.f7116e;
        this.f = bdVar.f;
        if (bdVar.w()) {
            this.f7117g = br.d(bdVar.f7117g);
        }
        if (bdVar.z()) {
            this.f7118h = bdVar.f7118h;
        }
        if (bdVar.C()) {
            this.f7119i = bdVar.f7119i;
        }
        this.f7120j = bdVar.f7120j;
    }
}
