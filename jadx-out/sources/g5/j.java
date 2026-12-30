package g5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends h {
    @Override // g5.h
    public Intent e(Context context, String str) {
        d dVar;
        if (!u.f(str, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")) {
            return super.e(context, str);
        }
        Intent intent = null;
        if (h.h()) {
            b2.i iVarH = u.h(context);
            if (iVarH == null) {
                dVar = null;
                break;
            }
            ArrayList arrayList = (ArrayList) iVarH.f;
            int size = arrayList.size();
            int i3 = 0;
            dVar = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                d dVar2 = (d) obj;
                if (TextUtils.equals(dVar2.f8513b, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")) {
                    if (dVar != null) {
                        dVar = null;
                        break;
                    }
                    dVar = dVar2;
                }
            }
            if (dVar != null) {
                Intent intent2 = new Intent("android.settings.NOTIFICATION_LISTENER_DETAIL_SETTINGS");
                intent2.putExtra("android.provider.extra.NOTIFICATION_LISTENER_COMPONENT_NAME", new ComponentName(context, dVar.f8512a).flattenToString());
                if (u.a(context, intent2)) {
                    intent = intent2;
                }
            }
        }
        if (intent == null) {
            intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
        }
        return !u.a(context, intent) ? h.b(context) : intent;
    }

    @Override // g5.h
    public boolean k(Context context, String str) {
        if (!u.f(str, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")) {
            return super.k(context, str);
        }
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        for (String str2 : string.split(":")) {
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str2);
            if (TextUtils.equals(componentNameUnflattenFromString.getPackageName(), context.getPackageName())) {
                try {
                    Class.forName(componentNameUnflattenFromString.getClassName());
                    return true;
                } catch (ClassNotFoundException e7) {
                    e7.printStackTrace();
                }
            }
        }
        return false;
    }
}
