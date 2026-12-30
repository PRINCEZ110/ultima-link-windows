package a0;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.ProgressBar;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.zabx;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Set;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7c;

    public /* synthetic */ g(int i3, Object obj, Object obj2) {
        this.f5a = i3;
        this.f6b = obj;
        this.f7c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v19, types: [a3.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13, types: [a3.e, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        c3.d dVar;
        int i3 = 4;
        c3.d wVar = null;
        switch (this.f5a) {
            case 0:
                ((h) this.f6b).f8a = this.f7c;
                return;
            case 1:
                ((Application) this.f7c).unregisterActivityLifecycleCallbacks((h) this.f6b);
                return;
            case 2:
                Object obj = this.f6b;
                Object obj2 = this.f7c;
                try {
                    Method method = i.f16d;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        i.f17e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e7) {
                    if (e7.getClass() == RuntimeException.class && e7.getMessage() != null && e7.getMessage().startsWith("Unable to stop")) {
                        throw e7;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case 3:
                ConnectionResult connectionResult = (ConnectionResult) this.f6b;
                a3.q qVar = (a3.q) this.f7c;
                com.google.android.gms.common.api.c cVar = (com.google.android.gms.common.api.c) qVar.f138b;
                a3.o oVar = (a3.o) ((a3.c) qVar.f).f96j.get((a3.a) qVar.f139c);
                if (oVar == null) {
                    return;
                }
                if (connectionResult.f3386b != 0) {
                    oVar.n(connectionResult, null);
                    return;
                }
                qVar.f137a = true;
                if (cVar.k()) {
                    if (!qVar.f137a || (dVar = (c3.d) qVar.f140d) == null) {
                        return;
                    }
                    cVar.g(dVar, (Set) qVar.f141e);
                    return;
                }
                try {
                    cVar.g(null, cVar.c());
                    return;
                } catch (SecurityException e8) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
                    cVar.d("Failed to get service from broker.");
                    oVar.n(new ConnectionResult(10), null);
                    return;
                }
            case 4:
                a3.w wVar2 = (a3.w) this.f7c;
                zak zakVar = (zak) this.f6b;
                ConnectionResult connectionResult2 = zakVar.f3913b;
                if (connectionResult2.f3386b == 0) {
                    zav zavVar = zakVar.f3914c;
                    c3.m.d(zavVar);
                    ConnectionResult connectionResult3 = zavVar.f3474c;
                    if (connectionResult3.f3386b != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(connectionResult3)), new Exception());
                        wVar2.f161h.b(connectionResult3);
                        wVar2.f160g.disconnect();
                        return;
                    }
                    a3.q qVar2 = wVar2.f161h;
                    IBinder iBinder = zavVar.f3473b;
                    if (iBinder != null) {
                        int i6 = c3.a.f2810b;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        wVar = iInterfaceQueryLocalInterface instanceof c3.d ? (c3.d) iInterfaceQueryLocalInterface : new c3.w(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 3);
                    }
                    Set set = wVar2.f159e;
                    qVar2.getClass();
                    if (wVar == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        qVar2.b(new ConnectionResult(4));
                    } else {
                        qVar2.f140d = wVar;
                        qVar2.f141e = set;
                        if (qVar2.f137a) {
                            ((com.google.android.gms.common.api.c) qVar2.f138b).g(wVar, set);
                        }
                    }
                } else {
                    wVar2.f161h.b(connectionResult2);
                }
                wVar2.f160g.disconnect();
                return;
            case 5:
                if (((a3.i) this.f7c).f111b) {
                    ConnectionResult connectionResult4 = ((a3.a0) this.f6b).f74b;
                    if (connectionResult4.f3386b != 0 && connectionResult4.f3387c != null) {
                        a3.i iVar = (a3.i) this.f7c;
                        ?? r3 = iVar.f3413a;
                        Activity activityA = iVar.a();
                        PendingIntent pendingIntent = connectionResult4.f3387c;
                        c3.m.d(pendingIntent);
                        int i7 = ((a3.a0) this.f6b).f73a;
                        int i8 = GoogleApiActivity.f3396b;
                        Intent intent = new Intent(activityA, (Class<?>) GoogleApiActivity.class);
                        intent.putExtra("pending_intent", pendingIntent);
                        intent.putExtra("failing_client_id", i7);
                        intent.putExtra("notify_manager", false);
                        r3.startActivityForResult(intent, 1);
                        return;
                    }
                    a3.i iVar2 = (a3.i) this.f7c;
                    if (iVar2.f114e.a(iVar2.a(), connectionResult4.f3386b, null) != null) {
                        a3.i iVar3 = (a3.i) this.f7c;
                        iVar3.f114e.g(iVar3.a(), iVar3.f3413a, connectionResult4.f3386b, (a3.i) this.f7c);
                        return;
                    }
                    if (connectionResult4.f3386b != 18) {
                        a3.i iVar4 = (a3.i) this.f7c;
                        int i9 = ((a3.a0) this.f6b).f73a;
                        iVar4.f112c.set(null);
                        iVar4.f115g.h(connectionResult4, i9);
                        return;
                    }
                    a3.i iVar5 = (a3.i) this.f7c;
                    z2.b bVar = iVar5.f114e;
                    Activity activityA2 = iVar5.a();
                    bVar.getClass();
                    ProgressBar progressBar = new ProgressBar(activityA2, null, R.attr.progressBarStyleLarge);
                    progressBar.setIndeterminate(true);
                    progressBar.setVisibility(0);
                    AlertDialog.Builder builder = new AlertDialog.Builder(activityA2);
                    builder.setView(progressBar);
                    builder.setMessage(c3.g.c(activityA2, 18));
                    builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
                    AlertDialog alertDialogCreate = builder.create();
                    z2.b.e(activityA2, alertDialogCreate, "GooglePlayServicesUpdatingDialog", iVar5);
                    a3.i iVar6 = (a3.i) this.f7c;
                    Context applicationContext = iVar6.a().getApplicationContext();
                    u uVar = new u(i3, this, alertDialogCreate);
                    iVar6.f114e.getClass();
                    IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addDataScheme("package");
                    zabx zabxVar = new zabx(uVar);
                    p3.c.d(applicationContext, zabxVar, intentFilter);
                    zabxVar.f3414a = applicationContext;
                    if (z2.d.b(applicationContext)) {
                        return;
                    }
                    a3.i iVar7 = (a3.i) this.f7c;
                    iVar7.f112c.set(null);
                    p3.e eVar = iVar7.f115g.f99n;
                    eVar.sendMessage(eVar.obtainMessage(3));
                    if (alertDialogCreate.isShowing()) {
                        alertDialogCreate.dismiss();
                    }
                    synchronized (zabxVar) {
                        try {
                            Context context = zabxVar.f3414a;
                            if (context != null) {
                                context.unregisterReceiver(zabxVar);
                            }
                            zabxVar.f3414a = null;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
                return;
            case 6:
                try {
                    Window window = ((Activity) this.f6b).getWindow();
                    if (window != null) {
                        window.setSoftInputMode(((Integer) this.f7c).intValue());
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                s0.d dVar2 = ((SwipeDismissBehavior) this.f7c).f4016a;
                if (dVar2 == null || !dVar2.g()) {
                    return;
                }
                View view = (View) this.f6b;
                WeakHashMap weakHashMap = a1.f9068a;
                i0.m(view, this);
                return;
            case 8:
                a2.b bVar2 = (a2.b) this.f6b;
                Typeface typeface = (Typeface) this.f7c;
                d0.b bVar3 = (d0.b) bVar2.f65b;
                if (bVar3 != null) {
                    bVar3.h(typeface);
                    return;
                }
                return;
            case 9:
                ((k0.d) this.f6b).accept(this.f7c);
                return;
            case 10:
                no.nordicsemi.android.support.v18.scanner.a aVar = (no.nordicsemi.android.support.v18.scanner.a) this.f7c;
                boolean z4 = aVar.f9309e;
                if (z4) {
                    return;
                }
                if (aVar.f9307c && !z4) {
                    synchronized (aVar.f9305a) {
                        aVar.f9311h.onBatchScanResults(new ArrayList(aVar.f9313j));
                        aVar.f9313j.clear();
                        aVar.f9314k.clear();
                        break;
                    }
                }
                ((Handler) this.f6b).postDelayed(this, ((no.nordicsemi.android.support.v18.scanner.a) this.f7c).f9310g.f9294e);
                return;
            case 11:
                throw null;
            case 12:
                if (((y3.j) ((y3.b) this.f6b)).f10907d) {
                    y3.j jVar = ((y3.e) this.f7c).f10896a;
                    synchronized (jVar.f10904a) {
                        try {
                            if (!jVar.f10906c) {
                                jVar.f10906c = true;
                                jVar.f10907d = true;
                                jVar.f10905b.b(jVar);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    return;
                }
                try {
                    ((y3.e) this.f7c).f10896a.e(null);
                    return;
                } catch (RuntimeExecutionException e9) {
                    if (e9.getCause() instanceof Exception) {
                        ((y3.e) this.f7c).f10896a.d((Exception) e9.getCause());
                        return;
                    } else {
                        ((y3.e) this.f7c).f10896a.d(e9);
                        return;
                    }
                } catch (Exception e10) {
                    ((y3.e) this.f7c).f10896a.d(e10);
                    return;
                }
            default:
                synchronized (((y3.f) this.f7c).f10898b) {
                    try {
                        y3.a aVar2 = ((y3.f) this.f7c).f10899c;
                        if (aVar2 != null) {
                            aVar2.a((y3.b) this.f6b);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
        }
    }

    public /* synthetic */ g(int i3, Object obj, Object obj2, boolean z4) {
        this.f5a = i3;
        this.f7c = obj;
        this.f6b = obj2;
    }

    public g(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z4) {
        this.f5a = 7;
        this.f7c = swipeDismissBehavior;
        this.f6b = view;
    }
}
