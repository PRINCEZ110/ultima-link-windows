package g5;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static Intent a(Intent intent) {
        Intent intentB = b(intent);
        return intentB != null ? a(intentB) : intent;
    }

    public static Intent b(Intent intent) {
        return h.i() ? (Intent) intent.getParcelableExtra("sub_intent_key", Intent.class) : (Intent) intent.getParcelableExtra("sub_intent_key");
    }

    public static boolean c(com.airbnb.lottie.c cVar, Intent intent) {
        try {
            cVar.d(intent);
            return true;
        } catch (Exception e7) {
            e7.printStackTrace();
            Intent intentB = b(intent);
            if (intentB == null) {
                return false;
            }
            return c(cVar, intentB);
        }
    }

    public static boolean d(v vVar, Intent intent, int i3) {
        try {
            vVar.startActivityForResult(intent, i3);
            return true;
        } catch (Exception e7) {
            e7.printStackTrace();
            Intent intentB = b(intent);
            if (intentB == null) {
                return false;
            }
            return d(vVar, intentB, i3);
        }
    }
}
