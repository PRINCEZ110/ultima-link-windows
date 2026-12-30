package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static byte[] f6748k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Map<String, String> f6749l = null;
    private static /* synthetic */ boolean m = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f6754e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, String> f6757i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<String, String> f6758j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short f6750a = 0;
    private byte f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6755g = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6751b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6752c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6753d = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6756h = 0;

    @Override // com.tencent.bugly.proguard.j
    public final void a(i iVar) {
        iVar.a(this.f6750a, 1);
        iVar.a(this.f, 2);
        iVar.a(this.f6755g, 3);
        iVar.a(this.f6751b, 4);
        iVar.a(this.f6752c, 5);
        iVar.a(this.f6753d, 6);
        iVar.a(this.f6754e, 7);
        iVar.a(this.f6756h, 8);
        iVar.a((Map) this.f6757i, 9);
        iVar.a((Map) this.f6758j, 10);
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (m) {
                return null;
            }
            throw new AssertionError();
        }
    }

    public final boolean equals(Object obj) {
        f fVar = (f) obj;
        return k.a(1, (int) fVar.f6750a) && k.a(1, (int) fVar.f) && k.a(1, fVar.f6755g) && k.a(1, fVar.f6751b) && k.a((Object) 1, (Object) fVar.f6752c) && k.a((Object) 1, (Object) fVar.f6753d) && k.a((Object) 1, (Object) fVar.f6754e) && k.a(1, fVar.f6756h) && k.a((Object) 1, (Object) fVar.f6757i) && k.a((Object) 1, (Object) fVar.f6758j);
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(h hVar) {
        try {
            this.f6750a = hVar.a(this.f6750a, 1, true);
            this.f = hVar.a(this.f, 2, true);
            this.f6755g = hVar.a(this.f6755g, 3, true);
            this.f6751b = hVar.a(this.f6751b, 4, true);
            this.f6752c = hVar.b(5, true);
            this.f6753d = hVar.b(6, true);
            if (f6748k == null) {
                f6748k = new byte[]{0};
            }
            this.f6754e = hVar.c(7, true);
            this.f6756h = hVar.a(this.f6756h, 8, true);
            if (f6749l == null) {
                HashMap map = new HashMap();
                f6749l = map;
                map.put("", "");
            }
            this.f6757i = (Map) hVar.a(f6749l, 9, true);
            if (f6749l == null) {
                HashMap map2 = new HashMap();
                f6749l = map2;
                map2.put("", "");
            }
            this.f6758j = (Map) hVar.a(f6749l, 10, true);
        } catch (Exception e7) {
            e7.printStackTrace();
            System.out.println("RequestPacket decode error " + e.a(this.f6754e));
            throw new RuntimeException(e7);
        }
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(StringBuilder sb, int i3) {
        com.tencent.bugly.crashreport.crash.jni.b bVar = new com.tencent.bugly.crashreport.crash.jni.b(sb, i3);
        bVar.a(this.f6750a, "iVersion");
        bVar.a(this.f, "cPacketType");
        bVar.a(this.f6755g, "iMessageType");
        bVar.a(this.f6751b, "iRequestId");
        bVar.b(this.f6752c, "sServantName");
        bVar.b(this.f6753d, "sFuncName");
        bVar.a(this.f6754e, "sBuffer");
        bVar.a(this.f6756h, "iTimeout");
        bVar.a((Map) this.f6757i, com.umeng.analytics.pro.f.X);
        bVar.a((Map) this.f6758j, "status");
    }
}
