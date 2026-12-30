package g5;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class t extends Fragment implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayList f8525g = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f8529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f8530e;
    public int f;

    public static void a(Activity activity, ArrayList arrayList, f fVar, g gVar) {
        int iNextInt;
        Integer numValueOf;
        ArrayList arrayList2;
        t tVar = new t();
        Bundle bundle = new Bundle();
        do {
            iNextInt = new Random().nextInt((int) Math.pow(2.0d, 8.0d));
            numValueOf = Integer.valueOf(iNextInt);
            arrayList2 = f8525g;
        } while (arrayList2.contains(numValueOf));
        arrayList2.add(Integer.valueOf(iNextInt));
        bundle.putInt("request_code", iNextInt);
        bundle.putStringArrayList("request_permissions", arrayList);
        tVar.setArguments(bundle);
        tVar.setRetainInstance(true);
        tVar.f8528c = true;
        tVar.f8529d = gVar;
        tVar.f8530e = fVar;
        activity.getFragmentManager().beginTransaction().add(tVar, tVar.toString()).commitAllowingStateLoss();
    }

    public final void b() {
        Activity activity = getActivity();
        Bundle arguments = getArguments();
        if (activity == null || arguments == null) {
            return;
        }
        int i3 = arguments.getInt("request_code");
        ArrayList<String> stringArrayList = arguments.getStringArrayList("request_permissions");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            return;
        }
        if (h.i() && stringArrayList.size() >= 2 && u.e(stringArrayList, "android.permission.BODY_SENSORS_BACKGROUND")) {
            ArrayList arrayList = new ArrayList(stringArrayList);
            arrayList.remove("android.permission.BODY_SENSORS_BACKGROUND");
            c(activity, stringArrayList, arrayList, i3);
            return;
        }
        if (h.g() && stringArrayList.size() >= 2 && u.e(stringArrayList, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            ArrayList arrayList2 = new ArrayList(stringArrayList);
            arrayList2.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            c(activity, stringArrayList, arrayList2, i3);
        } else {
            if (!h.g() || !u.e(stringArrayList, "android.permission.ACCESS_MEDIA_LOCATION") || !u.e(stringArrayList, "android.permission.READ_EXTERNAL_STORAGE")) {
                requestPermissions((String[]) stringArrayList.toArray(new String[stringArrayList.size() - 1]), i3);
                return;
            }
            ArrayList arrayList3 = new ArrayList(stringArrayList);
            arrayList3.remove("android.permission.ACCESS_MEDIA_LOCATION");
            c(activity, stringArrayList, arrayList3, i3);
        }
    }

    public final void c(Activity activity, ArrayList arrayList, ArrayList arrayList2, int i3) {
        ArrayList arrayList3 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList2.get(i6);
            i6++;
            arrayList3.remove((String) obj);
        }
        a(activity, arrayList2, new z2.e(16), new androidx.room.s(this, activity, arrayList3, arrayList, i3));
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i3, int i6, Intent intent) {
        ArrayList<String> stringArrayList;
        Activity activity = getActivity();
        Bundle arguments = getArguments();
        if (activity == null || arguments == null || this.f8527b || i3 != arguments.getInt("request_code") || (stringArrayList = arguments.getStringArrayList("request_permissions")) == null || stringArrayList.isEmpty()) {
            return;
        }
        this.f8527b = true;
        Handler handler = u.f8531a;
        long j2 = 300;
        long j5 = h.h() ? 200L : 300L;
        if (TextUtils.isEmpty(h.f("ro.build.version.emui")) && !h.l()) {
            j2 = (h.m() && h.h() && u.e(stringArrayList, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS")) ? 1000L : j5;
        } else if (!h.j()) {
            j2 = 500;
        }
        u.f8531a.postDelayed(this, j2);
    }

    @Override // android.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        int requestedOrientation = activity.getRequestedOrientation();
        this.f = requestedOrientation;
        if (requestedOrientation != -1) {
            return;
        }
        Handler handler = u.f8531a;
        try {
            int i3 = activity.getResources().getConfiguration().orientation;
            if (i3 == 1) {
                activity.setRequestedOrientation(u.k(activity) ? 9 : 1);
            } else {
                if (i3 != 2) {
                    return;
                }
                activity.setRequestedOrientation(u.k(activity) ? 8 : 0);
            }
        } catch (IllegalStateException e7) {
            e7.printStackTrace();
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f8529d = null;
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        Activity activity = getActivity();
        if (activity == null || this.f != -1 || activity.getRequestedOrientation() == -1) {
            return;
        }
        activity.setRequestedOrientation(-1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.app.Fragment
    public final void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        boolean z4;
        Object obj;
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        Bundle arguments = getArguments();
        Activity activity = getActivity();
        if (activity == null || arguments == null || this.f8530e == null || i3 != arguments.getInt("request_code")) {
            return;
        }
        g gVar = this.f8529d;
        this.f8529d = null;
        f fVar = this.f8530e;
        this.f8530e = null;
        Handler handler = u.f8531a;
        int i6 = 0;
        while (true) {
            z4 = true;
            if (i6 >= strArr.length) {
                break;
            }
            String str = strArr[i6];
            k kVar = i.f8515a;
            boolean zL = u.l(str);
            if (h.i() && activity.getApplicationInfo().targetSdkVersion >= 33 && u.f(str, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                zL = true;
            }
            if (!h.i() && (u.f(str, "android.permission.POST_NOTIFICATIONS") || u.f(str, "android.permission.NEARBY_WIFI_DEVICES") || u.f(str, "android.permission.BODY_SENSORS_BACKGROUND") || u.f(str, "android.permission.READ_MEDIA_IMAGES") || u.f(str, "android.permission.READ_MEDIA_VIDEO") || u.f(str, "android.permission.READ_MEDIA_AUDIO"))) {
                zL = true;
            }
            int i7 = Build.VERSION.SDK_INT;
            if (i7 < 31 && (u.f(str, "android.permission.BLUETOOTH_SCAN") || u.f(str, "android.permission.BLUETOOTH_CONNECT") || u.f(str, "android.permission.BLUETOOTH_ADVERTISE"))) {
                zL = true;
            }
            if (!h.g() && (u.f(str, "android.permission.ACCESS_BACKGROUND_LOCATION") || u.f(str, "android.permission.ACTIVITY_RECOGNITION") || u.f(str, "android.permission.ACCESS_MEDIA_LOCATION"))) {
                zL = true;
            }
            if (i7 < 28 && u.f(str, "android.permission.ACCEPT_HANDOVER")) {
                zL = true;
            }
            if (!h.j() && (u.f(str, "android.permission.ANSWER_PHONE_CALLS") || u.f(str, "android.permission.READ_PHONE_NUMBERS"))) {
                zL = true;
            }
            if (u.f(str, "com.android.permission.GET_INSTALLED_APPS") ? true : zL) {
                iArr[i6] = i.f8515a.k(activity, str) ? 0 : -1;
            }
            i6++;
        }
        ArrayList arrayListB = u.b(strArr);
        f8525g.remove(Integer.valueOf(i3));
        activity.getFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
        k kVar2 = i.f8515a;
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < iArr.length; i8++) {
            if (iArr[i8] == 0) {
                arrayList.add(arrayListB.get(i8));
            }
        }
        if (arrayList.size() == arrayListB.size()) {
            fVar.getClass();
            if (gVar == null) {
                return;
            }
            gVar.onGranted(arrayList, true);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i9 = 0; i9 < iArr.length; i9++) {
            if (iArr[i9] == -1) {
                arrayList2.add(arrayListB.get(i9));
            }
        }
        int size = arrayList2.size();
        int i10 = 0;
        do {
            if (i10 >= size) {
                z4 = false;
                break;
            } else {
                obj = arrayList2.get(i10);
                i10++;
            }
        } while (!i.f8515a.q(activity, (String) obj));
        fVar.getClass();
        if (gVar != null) {
            gVar.onDenied(arrayList2, z4);
        }
        if (arrayList.isEmpty() || gVar == null) {
            return;
        }
        gVar.onGranted(arrayList, false);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        if (!this.f8528c) {
            getActivity().getFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
            return;
        }
        if (this.f8526a) {
            return;
        }
        this.f8526a = true;
        Bundle arguments = getArguments();
        Activity activity = getActivity();
        if (arguments == null || activity == null) {
            return;
        }
        ArrayList<String> stringArrayList = arguments.getStringArrayList("request_permissions");
        int size = stringArrayList.size();
        boolean z4 = false;
        int i3 = 0;
        while (i3 < size) {
            String str = stringArrayList.get(i3);
            i3++;
            String str2 = str;
            k kVar = i.f8515a;
            if (u.l(str2) && !i.f8515a.k(activity, str2) && (h.h() || !u.f(str2, "android.permission.MANAGE_EXTERNAL_STORAGE"))) {
                w.d(new a2.b(20, this), u.j(activity, u.b(str2)), getArguments().getInt("request_code"));
                z4 = true;
            }
        }
        if (z4) {
            return;
        }
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (isAdded()) {
            b();
        }
    }
}
