package c3;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes.dex */
public final class h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f2841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2842c;

    public /* synthetic */ h(Intent intent, Object obj, int i3) {
        this.f2840a = i3;
        this.f2841b = intent;
        this.f2842c = obj;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [a3.e, java.lang.Object] */
    public final void a() {
        switch (this.f2840a) {
            case 0:
                Intent intent = this.f2841b;
                if (intent != null) {
                    ((GoogleApiActivity) this.f2842c).startActivityForResult(intent, 2);
                }
                break;
            default:
                Intent intent2 = this.f2841b;
                if (intent2 != null) {
                    this.f2842c.startActivityForResult(intent2, 2);
                }
                break;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        try {
            try {
                a();
            } catch (ActivityNotFoundException e7) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e7);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
