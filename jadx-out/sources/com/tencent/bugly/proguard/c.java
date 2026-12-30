package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected HashMap<String, byte[]> f6743d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap<String, Object> f6744e = new HashMap<>();
    private h f = new h();

    @Override // com.tencent.bugly.proguard.a
    public final /* bridge */ /* synthetic */ void a(String str) {
        super.a(str);
    }

    public final <T> T b(String str, T t6) throws b {
        HashMap<String, byte[]> map = this.f6743d;
        if (map != null) {
            if (!map.containsKey(str)) {
                return null;
            }
            if (this.f6744e.containsKey(str)) {
                return (T) this.f6744e.get(str);
            }
            try {
                this.f.a(this.f6743d.get(str));
                this.f.a(this.f6617b);
                T t7 = (T) this.f.a((Object) t6, 0, true);
                if (t7 == null) {
                    return t7;
                }
                this.f6744e.put(str, t7);
                return t7;
            } catch (Exception e7) {
                throw new b(e7);
            }
        }
        if (!this.f6616a.containsKey(str)) {
            return null;
        }
        if (this.f6744e.containsKey(str)) {
            return (T) this.f6744e.get(str);
        }
        byte[] value = new byte[0];
        Iterator<Map.Entry<String, byte[]>> it = this.f6616a.get(str).entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<String, byte[]> next = it.next();
            next.getKey();
            value = next.getValue();
        }
        try {
            this.f.a(value);
            this.f.a(this.f6617b);
            T t8 = (T) this.f.a((Object) t6, 0, true);
            this.f6744e.put(str, t8);
            return t8;
        } catch (Exception e8) {
            throw new b(e8);
        }
    }

    public void d() {
        this.f6743d = new HashMap<>();
    }

    @Override // com.tencent.bugly.proguard.a
    public <T> void a(String str, T t6) {
        if (this.f6743d == null) {
            super.a(str, t6);
            return;
        }
        if (str == null) {
            throw new IllegalArgumentException("put key can not is null");
        }
        if (t6 == null) {
            throw new IllegalArgumentException("put value can not is null");
        }
        if (t6 instanceof Set) {
            throw new IllegalArgumentException("can not support Set");
        }
        i iVar = new i();
        iVar.a(this.f6617b);
        iVar.a(t6, 0);
        this.f6743d.put(str, k.a(iVar.a()));
    }

    @Override // com.tencent.bugly.proguard.a
    public byte[] a() {
        if (this.f6743d != null) {
            i iVar = new i(0);
            iVar.a(this.f6617b);
            iVar.a((Map) this.f6743d, 0);
            return k.a(iVar.a());
        }
        return super.a();
    }

    @Override // com.tencent.bugly.proguard.a
    public void a(byte[] bArr) {
        try {
            super.a(bArr);
        } catch (Exception unused) {
            this.f.a(bArr);
            this.f.a(this.f6617b);
            HashMap map = new HashMap(1);
            map.put("", new byte[0]);
            this.f6743d = this.f.a((Map) map, 0, false);
        }
    }
}
