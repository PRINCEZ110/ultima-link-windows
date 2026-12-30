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
public class e implements bq<e, EnumC0016e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<EnumC0016e, cc> f8091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f8092e = 7501688097813630241L;
    private static final cu f = new cu("ImprintValue");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ck f8093g = new ck("value", (byte) 11, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ck f8094h = new ck("ts", (byte) 10, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ck f8095i = new ck("guid", (byte) 11, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f8096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f8097k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8100c;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f8101l;
    private EnumC0016e[] m;

    public static class a extends cz<e> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, e eVar) throws bw {
            cpVar.j();
            while (true) {
                ck ckVarL = cpVar.l();
                byte b3 = ckVarL.f7271b;
                if (b3 == 0) {
                    cpVar.k();
                    eVar.k();
                    return;
                }
                short s4 = ckVarL.f7272c;
                if (s4 != 1) {
                    if (s4 != 2) {
                        if (s4 != 3) {
                            cs.a(cpVar, b3);
                        } else if (b3 == 11) {
                            eVar.f8100c = cpVar.z();
                            eVar.c(true);
                        } else {
                            cs.a(cpVar, b3);
                        }
                    } else if (b3 == 10) {
                        eVar.f8099b = cpVar.x();
                        eVar.b(true);
                    } else {
                        cs.a(cpVar, b3);
                    }
                } else if (b3 == 11) {
                    eVar.f8098a = cpVar.z();
                    eVar.a(true);
                } else {
                    cs.a(cpVar, b3);
                }
                cpVar.m();
            }
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, e eVar) throws bw {
            eVar.k();
            cpVar.a(e.f);
            if (eVar.f8098a != null && eVar.d()) {
                cpVar.a(e.f8093g);
                cpVar.a(eVar.f8098a);
                cpVar.c();
            }
            if (eVar.g()) {
                cpVar.a(e.f8094h);
                cpVar.a(eVar.f8099b);
                cpVar.c();
            }
            if (eVar.f8100c != null && eVar.j()) {
                cpVar.a(e.f8095i);
                cpVar.a(eVar.f8100c);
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

    public static class c extends da<e> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cx
        public void a(cp cpVar, e eVar) throws bw {
            cv cvVar = (cv) cpVar;
            BitSet bitSet = new BitSet();
            if (eVar.d()) {
                bitSet.set(0);
            }
            if (eVar.g()) {
                bitSet.set(1);
            }
            if (eVar.j()) {
                bitSet.set(2);
            }
            cvVar.a(bitSet, 3);
            if (eVar.d()) {
                cvVar.a(eVar.f8098a);
            }
            if (eVar.g()) {
                cvVar.a(eVar.f8099b);
            }
            if (eVar.j()) {
                cvVar.a(eVar.f8100c);
            }
        }

        @Override // com.umeng.analytics.pro.cx
        public void b(cp cpVar, e eVar) throws bw {
            cv cvVar = (cv) cpVar;
            BitSet bitSetB = cvVar.b(3);
            if (bitSetB.get(0)) {
                eVar.f8098a = cvVar.z();
                eVar.a(true);
            }
            if (bitSetB.get(1)) {
                eVar.f8099b = cvVar.x();
                eVar.b(true);
            }
            if (bitSetB.get(2)) {
                eVar.f8100c = cvVar.z();
                eVar.c(true);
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
        f8096j = map;
        map.put(cz.class, new b());
        map.put(da.class, new d());
        EnumMap enumMap = new EnumMap(EnumC0016e.class);
        enumMap.put(EnumC0016e.VALUE, new cc("value", (byte) 2, new cd((byte) 11)));
        enumMap.put(EnumC0016e.TS, new cc("ts", (byte) 2, new cd((byte) 10)));
        enumMap.put(EnumC0016e.GUID, new cc("guid", (byte) 2, new cd((byte) 11)));
        Map<EnumC0016e, cc> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f8091d = mapUnmodifiableMap;
        cc.a(e.class, mapUnmodifiableMap);
    }

    public e() {
        this.f8101l = (byte) 0;
        this.m = new EnumC0016e[]{EnumC0016e.VALUE, EnumC0016e.TS, EnumC0016e.GUID};
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e deepCopy() {
        return new e(this);
    }

    public String b() {
        return this.f8098a;
    }

    public void c() {
        this.f8098a = null;
    }

    @Override // com.umeng.analytics.pro.bq
    public void clear() {
        this.f8098a = null;
        b(false);
        this.f8099b = 0L;
        this.f8100c = null;
    }

    public boolean d() {
        return this.f8098a != null;
    }

    public long e() {
        return this.f8099b;
    }

    public void f() {
        this.f8101l = bn.b(this.f8101l, 0);
    }

    public boolean g() {
        return bn.a(this.f8101l, 0);
    }

    public String h() {
        return this.f8100c;
    }

    public void i() {
        this.f8100c = null;
    }

    public boolean j() {
        return this.f8100c != null;
    }

    public void k() throws bw {
    }

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f8096j.get(cpVar.D()).b().b(cpVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (d()) {
            sb.append("value:");
            String str = this.f8098a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            sb.append(", ");
        }
        sb.append("ts:");
        sb.append(this.f8099b);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.f8100c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f8096j.get(cpVar.D()).b().a(cpVar, this);
    }

    public e a(String str) {
        this.f8098a = str;
        return this;
    }

    public void b(boolean z4) {
        this.f8101l = bn.a(this.f8101l, 0, z4);
    }

    public void c(boolean z4) {
        if (z4) {
            return;
        }
        this.f8100c = null;
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.e$e, reason: collision with other inner class name */
    public enum EnumC0016e implements bx {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, EnumC0016e> f8105d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f8107e;
        private final String f;

        static {
            for (EnumC0016e enumC0016e : EnumSet.allOf(EnumC0016e.class)) {
                f8105d.put(enumC0016e.b(), enumC0016e);
            }
        }

        EnumC0016e(short s4, String str) {
            this.f8107e = s4;
            this.f = str;
        }

        public static EnumC0016e a(int i3) {
            if (i3 == 1) {
                return VALUE;
            }
            if (i3 == 2) {
                return TS;
            }
            if (i3 != 3) {
                return null;
            }
            return GUID;
        }

        public static EnumC0016e b(int i3) {
            EnumC0016e enumC0016eA = a(i3);
            if (enumC0016eA != null) {
                return enumC0016eA;
            }
            throw new IllegalArgumentException(n.f(i3, "Field ", " doesn't exist!"));
        }

        public static EnumC0016e a(String str) {
            return f8105d.get(str);
        }

        @Override // com.umeng.analytics.pro.bx
        public short a() {
            return this.f8107e;
        }

        @Override // com.umeng.analytics.pro.bx
        public String b() {
            return this.f;
        }
    }

    public void a(boolean z4) {
        if (z4) {
            return;
        }
        this.f8098a = null;
    }

    public e b(String str) {
        this.f8100c = str;
        return this;
    }

    public e(long j2, String str) {
        this();
        this.f8099b = j2;
        b(true);
        this.f8100c = str;
    }

    public e a(long j2) {
        this.f8099b = j2;
        b(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EnumC0016e fieldForId(int i3) {
        return EnumC0016e.a(i3);
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cj(new db(objectOutputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }

    public e(e eVar) {
        this.f8101l = (byte) 0;
        this.m = new EnumC0016e[]{EnumC0016e.VALUE, EnumC0016e.TS, EnumC0016e.GUID};
        this.f8101l = eVar.f8101l;
        if (eVar.d()) {
            this.f8098a = eVar.f8098a;
        }
        this.f8099b = eVar.f8099b;
        if (eVar.j()) {
            this.f8100c = eVar.f8100c;
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f8101l = (byte) 0;
            read(new cj(new db(objectInputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }
}
