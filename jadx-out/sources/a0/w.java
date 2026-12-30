package a0;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.yscoco.kanha.constant.BundleConstant;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Notification.Builder f54a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f55b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f56c;

    /* JADX WARN: Multi-variable type inference failed */
    public w(v vVar) {
        int i3;
        ArrayList arrayList;
        int i6;
        new ArrayList();
        this.f56c = new Bundle();
        this.f55b = vVar;
        Context context = vVar.f40a;
        ArrayList arrayList2 = vVar.f53p;
        ArrayList arrayList3 = vVar.f42c;
        ArrayList arrayList4 = vVar.f43d;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f54a = new Notification.Builder(context, vVar.m);
        } else {
            this.f54a = new Notification.Builder(context);
        }
        Notification notification = vVar.f52o;
        Context context2 = null;
        this.f54a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(vVar.f44e).setContentText(vVar.f).setContentInfo(null).setContentIntent(vVar.f45g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setLargeIcon((Bitmap) null).setNumber(0).setProgress(0, 0, false);
        this.f54a.setSubText(null).setUsesChronometer(false).setPriority(vVar.f46h);
        ArrayList arrayList5 = vVar.f41b;
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            t tVar = (t) obj;
            if (tVar.f32b == null && (i6 = tVar.f35e) != 0) {
                tVar.f32b = IconCompat.b(i6);
            }
            IconCompat iconCompat = tVar.f32b;
            boolean z4 = tVar.f33c;
            Bundle bundle = tVar.f31a;
            ArrayList arrayList6 = arrayList3;
            Notification.Action.Builder builder = new Notification.Action.Builder(iconCompat != null ? f0.d.c(iconCompat, context2) : context2, tVar.f, tVar.f36g);
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            bundle2.putBoolean("android.support.allowGeneratedReplies", z4);
            int i8 = Build.VERSION.SDK_INT;
            builder.setAllowGeneratedReplies(z4);
            bundle2.putInt("android.support.action.semanticAction", 0);
            if (i8 >= 28) {
                builder.setSemanticAction(0);
            }
            if (i8 >= 29) {
                builder.setContextual(false);
            }
            if (i8 >= 31) {
                builder.setAuthenticationRequired(false);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", tVar.f34d);
            builder.addExtras(bundle2);
            this.f54a.addAction(builder.build());
            arrayList3 = arrayList6;
            context2 = null;
        }
        ArrayList arrayList7 = arrayList3;
        Bundle bundle3 = vVar.f50l;
        if (bundle3 != null) {
            this.f56c.putAll(bundle3);
        }
        int i9 = Build.VERSION.SDK_INT;
        this.f54a.setShowWhen(vVar.f47i);
        this.f54a.setLocalOnly(vVar.f49k).setGroup(null).setGroupSummary(false).setSortKey(null);
        this.f54a.setCategory(null).setColor(0).setVisibility(0).setPublicVersion(null).setSound(notification.sound, notification.audioAttributes);
        if (i9 < 28) {
            if (arrayList7 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList7.size());
                Iterator it = arrayList7.iterator();
                if (it.hasNext()) {
                    throw a3.n.d(it);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    p.c cVar = new p.c(arrayList2.size() + arrayList.size());
                    cVar.addAll(arrayList);
                    cVar.addAll(arrayList2);
                    arrayList2 = new ArrayList(cVar);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                this.f54a.addPerson((String) obj2);
            }
        }
        if (arrayList4.size() > 0) {
            if (vVar.f50l == null) {
                vVar.f50l = new Bundle();
            }
            Bundle bundle4 = vVar.f50l.getBundle("android.car.EXTENSIONS");
            bundle4 = bundle4 == null ? new Bundle() : bundle4;
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                String string = Integer.toString(i11);
                t tVar2 = (t) arrayList4.get(i11);
                Bundle bundle7 = new Bundle();
                if (tVar2.f32b == null && (i3 = tVar2.f35e) != 0) {
                    tVar2.f32b = IconCompat.b(i3);
                }
                IconCompat iconCompat2 = tVar2.f32b;
                Bundle bundle8 = tVar2.f31a;
                bundle7.putInt("icon", iconCompat2 != null ? iconCompat2.c() : 0);
                bundle7.putCharSequence(BundleConstant.TITLE, tVar2.f);
                bundle7.putParcelable("actionIntent", tVar2.f36g);
                Bundle bundle9 = bundle8 != null ? new Bundle(bundle8) : new Bundle();
                bundle9.putBoolean("android.support.allowGeneratedReplies", tVar2.f33c);
                bundle7.putBundle("extras", bundle9);
                bundle7.putParcelableArray("remoteInputs", null);
                bundle7.putBoolean("showsUserInterface", tVar2.f34d);
                bundle7.putInt("semanticAction", 0);
                bundle6.putBundle(string, bundle7);
            }
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            if (vVar.f50l == null) {
                vVar.f50l = new Bundle();
            }
            vVar.f50l.putBundle("android.car.EXTENSIONS", bundle4);
            this.f56c.putBundle("android.car.EXTENSIONS", bundle5);
        }
        int i12 = Build.VERSION.SDK_INT;
        this.f54a.setExtras(vVar.f50l).setRemoteInputHistory(null);
        if (i12 >= 26) {
            this.f54a.setBadgeIconType(0).setSettingsText(null).setShortcutId(null).setTimeoutAfter(0L).setGroupAlertBehavior(0);
            if (!TextUtils.isEmpty(vVar.m)) {
                this.f54a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i12 >= 28) {
            Iterator it2 = arrayList7.iterator();
            if (it2.hasNext()) {
                throw a3.n.d(it2);
            }
        }
        if (i12 >= 29) {
            this.f54a.setAllowSystemGeneratedContextualActions(vVar.f51n);
            this.f54a.setBubbleMetadata(null);
        }
    }
}
