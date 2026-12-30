package z2;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends com.google.android.gms.internal.location.b implements c3.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f11152c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11153b;

    public i(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 2);
        if (bArr.length != 25) {
            throw new IllegalArgumentException();
        }
        this.f11153b = Arrays.hashCode(bArr);
    }

    public static byte[] g(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }

    @Override // c3.k
    public final int d() {
        return this.f11153b;
    }

    @Override // c3.k
    public final n3.b e() {
        return new n3.d(h());
    }

    public final boolean equals(Object obj) {
        n3.b bVarE;
        if (obj != null && (obj instanceof c3.k)) {
            try {
                c3.k kVar = (c3.k) obj;
                if (kVar.d() == this.f11153b && (bVarE = kVar.e()) != null) {
                    return Arrays.equals(h(), (byte[]) n3.d.h(bVarE));
                }
            } catch (RemoteException e7) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e7);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.location.b
    public final boolean f(int i3, Parcel parcel, Parcel parcel2) {
        if (i3 == 1) {
            n3.b bVarE = e();
            parcel2.writeNoException();
            q3.a.c(parcel2, bVarE);
            return true;
        }
        if (i3 != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f11153b);
        return true;
    }

    public abstract byte[] h();

    public final int hashCode() {
        return this.f11153b;
    }
}
