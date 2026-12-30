package okhttp3;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f9487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f9488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9489d;

    public i(boolean z4) {
        this.f9486a = z4;
    }

    public final void a(String... strArr) {
        if (!this.f9486a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        this.f9487b = (String[]) strArr.clone();
    }

    public final void b(h... hVarArr) {
        if (!this.f9486a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        String[] strArr = new String[hVarArr.length];
        for (int i3 = 0; i3 < hVarArr.length; i3++) {
            strArr[i3] = hVarArr[i3].f9485a;
        }
        a(strArr);
    }

    public final void c(String... strArr) {
        if (!this.f9486a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        this.f9488c = (String[]) strArr.clone();
    }

    public final void d(TlsVersion... tlsVersionArr) {
        if (!this.f9486a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        String[] strArr = new String[tlsVersionArr.length];
        for (int i3 = 0; i3 < tlsVersionArr.length; i3++) {
            strArr[i3] = tlsVersionArr[i3].javaName;
        }
        c(strArr);
    }
}
