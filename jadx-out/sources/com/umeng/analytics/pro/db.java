package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class db extends dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected InputStream f7315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected OutputStream f7316b;

    public db() {
        this.f7315a = null;
        this.f7316b = null;
    }

    @Override // com.umeng.analytics.pro.dd
    public boolean a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.dd
    public void b() throws de {
    }

    @Override // com.umeng.analytics.pro.dd
    public void c() {
        InputStream inputStream = this.f7315a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            this.f7315a = null;
        }
        OutputStream outputStream = this.f7316b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            this.f7316b = null;
        }
    }

    @Override // com.umeng.analytics.pro.dd
    public void d() throws de {
        OutputStream outputStream = this.f7316b;
        if (outputStream == null) {
            throw new de(1, "Cannot flush null outputStream");
        }
        try {
            outputStream.flush();
        } catch (IOException e7) {
            throw new de(0, e7);
        }
    }

    @Override // com.umeng.analytics.pro.dd
    public int a(byte[] bArr, int i3, int i6) throws de {
        InputStream inputStream = this.f7315a;
        if (inputStream == null) {
            throw new de(1, "Cannot read from null inputStream");
        }
        try {
            int i7 = inputStream.read(bArr, i3, i6);
            if (i7 >= 0) {
                return i7;
            }
            throw new de(4);
        } catch (IOException e7) {
            throw new de(0, e7);
        }
    }

    @Override // com.umeng.analytics.pro.dd
    public void b(byte[] bArr, int i3, int i6) throws de {
        OutputStream outputStream = this.f7316b;
        if (outputStream == null) {
            throw new de(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i3, i6);
        } catch (IOException e7) {
            throw new de(0, e7);
        }
    }

    public db(InputStream inputStream) {
        this.f7316b = null;
        this.f7315a = inputStream;
    }

    public db(OutputStream outputStream) {
        this.f7315a = null;
        this.f7316b = outputStream;
    }

    public db(InputStream inputStream, OutputStream outputStream) {
        this.f7315a = inputStream;
        this.f7316b = outputStream;
    }
}
