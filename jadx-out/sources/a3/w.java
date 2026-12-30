package a3;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.signin.internal.zai;
import com.google.android.gms.signin.internal.zak;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class w extends com.google.android.gms.internal.location.b implements com.google.android.gms.common.api.f, com.google.android.gms.common.api.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.android.gms.internal.location.c f155i = w3.b.f10734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.internal.location.c f158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f159e;
    public final androidx.appcompat.widget.z f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x3.a f160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q f161h;

    public w(Context context, p3.e eVar, androidx.appcompat.widget.z zVar) {
        super(3);
        attachInterface(this, "com.google.android.gms.signin.internal.ISignInCallbacks");
        this.f156b = context;
        this.f157c = eVar;
        this.f = zVar;
        this.f159e = (Set) zVar.f1003a;
        this.f158d = f155i;
    }

    @Override // com.google.android.gms.common.api.f
    public final void a(int i3) {
        q qVar = this.f161h;
        o oVar = (o) ((c) qVar.f).f96j.get((a) qVar.f139c);
        if (oVar != null) {
            if (oVar.f131i) {
                oVar.o(new ConnectionResult(17));
            } else {
                oVar.a(i3);
            }
        }
    }

    @Override // com.google.android.gms.common.api.g
    public final void b(ConnectionResult connectionResult) {
        this.f161h.b(connectionResult);
    }

    @Override // com.google.android.gms.common.api.f
    public final void onConnected() {
        GoogleSignInAccount googleSignInAccountR;
        x3.a aVar = this.f160g;
        aVar.getClass();
        boolean z4 = false;
        try {
            aVar.f10772z.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                Context context = aVar.f2814c;
                ReentrantLock reentrantLock = x2.a.f10767c;
                c3.m.d(context);
                ReentrantLock reentrantLock2 = x2.a.f10767c;
                reentrantLock2.lock();
                try {
                    if (x2.a.f10768d == null) {
                        x2.a.f10768d = new x2.a(context.getApplicationContext());
                    }
                    x2.a aVar2 = x2.a.f10768d;
                    reentrantLock2.unlock();
                    String strA = aVar2.a("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(strA)) {
                        String strA2 = aVar2.a("googleSignInAccount:" + strA);
                        if (strA2 != null) {
                            try {
                                googleSignInAccountR = GoogleSignInAccount.R(strA2);
                            } catch (JSONException unused) {
                                googleSignInAccountR = null;
                            }
                        }
                    }
                    googleSignInAccountR = null;
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            } else {
                googleSignInAccountR = null;
            }
            Integer num = aVar.B;
            c3.m.d(num);
            zat zatVar = new zat(2, account, num.intValue(), googleSignInAccountR);
            x3.b bVar = (x3.b) aVar.o();
            zai zaiVar = new zai(1, zatVar);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(bVar.f3564c);
            int i3 = p3.a.f9800a;
            parcelObtain.writeInt(1);
            zaiVar.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(this);
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                bVar.f3563b.transact(12, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (RemoteException e7) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.f157c.post(new a0.g(4, this, new zak(1, new ConnectionResult(8, null), null), z4));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e7);
            }
        }
    }
}
