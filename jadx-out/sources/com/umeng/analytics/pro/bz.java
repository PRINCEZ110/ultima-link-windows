package com.umeng.analytics.pro;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class bz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f7201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final db f7202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cp f7203c;

    public bz() {
        this(new cj.a());
    }

    public byte[] a(bq bqVar) throws bw {
        this.f7201a.reset();
        bqVar.write(this.f7203c);
        return this.f7201a.toByteArray();
    }

    public String b(bq bqVar) throws bw {
        return new String(a(bqVar));
    }

    public bz(cr crVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f7201a = byteArrayOutputStream;
        db dbVar = new db(byteArrayOutputStream);
        this.f7202b = dbVar;
        this.f7203c = crVar.a(dbVar);
    }

    public String a(bq bqVar, String str) throws bw {
        try {
            return new String(a(bqVar), str);
        } catch (UnsupportedEncodingException unused) {
            throw new bw(a3.n.h("JVM DOES NOT SUPPORT ENCODING: ", str));
        }
    }
}
