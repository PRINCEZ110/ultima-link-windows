package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1807a;

    public /* synthetic */ o0(int i3) {
        this.f1807a = i3;
    }

    @Override // d.b
    public final Intent a(Context context, Object obj) {
        Bundle bundleExtra;
        switch (this.f1807a) {
            case 0:
                IntentSenderRequest intentSenderRequest = (IntentSenderRequest) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = intentSenderRequest.f252b;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        intentSenderRequest = new IntentSenderRequest(intentSenderRequest.f251a, null, intentSenderRequest.f253c, intentSenderRequest.f254d);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
                if (s0.B(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
            case 1:
                String[] strArr = (String[]) obj;
                s5.d.e(strArr, "input");
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                s5.d.d(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return intentPutExtra;
            default:
                Intent intent3 = (Intent) obj;
                s5.d.e(intent3, "input");
                return intent3;
        }
    }

    @Override // d.b
    public d.a b(Context context, Object obj) {
        switch (this.f1807a) {
            case 1:
                String[] strArr = (String[]) obj;
                s5.d.e(strArr, "input");
                if (strArr.length == 0) {
                    return new d.a(kotlin.collections.a.Y());
                }
                for (String str : strArr) {
                    if (c0.e.a(context, str) != 0) {
                        return null;
                    }
                }
                int iZ = kotlin.collections.a.Z(strArr.length);
                if (iZ < 16) {
                    iZ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iZ);
                for (String str2 : strArr) {
                    Pair pair = new Pair(str2, Boolean.TRUE);
                    linkedHashMap.put(pair.c(), pair.d());
                }
                return new d.a(linkedHashMap);
            default:
                return super.b(context, obj);
        }
    }

    @Override // d.b
    public final Object c(Intent intent, int i3) {
        switch (this.f1807a) {
            case 0:
                return new ActivityResult(intent, i3);
            case 1:
                if (i3 != -1) {
                    return kotlin.collections.a.Y();
                }
                if (intent == null) {
                    return kotlin.collections.a.Y();
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return kotlin.collections.a.Y();
                }
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i6 : intArrayExtra) {
                    arrayList.add(Boolean.valueOf(i6 == 0));
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : stringArrayExtra) {
                    if (str != null) {
                        arrayList2.add(str);
                    }
                }
                Iterator it = arrayList2.iterator();
                Iterator it2 = arrayList.iterator();
                ArrayList arrayList3 = new ArrayList(Math.min(arrayList2.size(), arrayList.size()));
                while (it.hasNext() && it2.hasNext()) {
                    arrayList3.add(new Pair(it.next(), it2.next()));
                }
                return kotlin.collections.a.a0(arrayList3);
            default:
                return new ActivityResult(intent, i3);
        }
    }
}
