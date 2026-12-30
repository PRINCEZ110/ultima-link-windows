package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.result.IntentSenderRequest;

/* JADX INFO: loaded from: classes.dex */
public final class e extends androidx.activity.result.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f230i;

    public e(ComponentActivity componentActivity) {
        this.f230i = componentActivity;
    }

    @Override // androidx.activity.result.f
    public final void b(int i3, d.b bVar, Object obj) {
        Bundle bundleExtra;
        int i6;
        ComponentActivity componentActivity = this.f230i;
        d.a aVarB = bVar.b(componentActivity, obj);
        if (aVarB != null) {
            new Handler(Looper.getMainLooper()).post(new d(this, i3, aVarB, 0));
            return;
        }
        Intent intentA = bVar.a(componentActivity, obj);
        if (intentA.getExtras() != null && intentA.getExtras().getClassLoader() == null) {
            intentA.setExtrasClassLoader(componentActivity.getClassLoader());
        }
        if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
            String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            a0.f.d(componentActivity, stringArrayExtra, i3);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
            a0.b.b(componentActivity, intentA, i3, bundle);
            return;
        }
        IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            i6 = i3;
            try {
                a0.b.c(componentActivity, intentSenderRequest.f251a, i6, intentSenderRequest.f252b, intentSenderRequest.f253c, intentSenderRequest.f254d, 0, bundle);
            } catch (IntentSender.SendIntentException e7) {
                e = e7;
                new Handler(Looper.getMainLooper()).post(new d(this, i6, e, 1));
            }
        } catch (IntentSender.SendIntentException e8) {
            e = e8;
            i6 = i3;
        }
    }
}
