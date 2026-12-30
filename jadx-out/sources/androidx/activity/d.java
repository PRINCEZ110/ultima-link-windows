package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.u0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f229d;

    public /* synthetic */ d(e eVar, int i3, Object obj, int i6) {
        this.f226a = i6;
        this.f228c = eVar;
        this.f227b = i3;
        this.f229d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        androidx.activity.result.a aVar;
        int i3 = this.f226a;
        boolean zIsFile = false;
        int i6 = this.f227b;
        Object obj = this.f229d;
        Object obj2 = this.f228c;
        switch (i3) {
            case 0:
                e eVar = (e) obj2;
                Object obj3 = ((d.a) obj).f8249a;
                String str = (String) eVar.f264b.get(Integer.valueOf(i6));
                if (str != null) {
                    androidx.activity.result.d dVar = (androidx.activity.result.d) eVar.f.get(str);
                    if (dVar == null || (aVar = dVar.f259a) == null) {
                        eVar.f269h.remove(str);
                        eVar.f268g.put(str, obj3);
                    } else if (eVar.f267e.remove(str)) {
                        aVar.a(obj3);
                    }
                    break;
                }
                break;
            case 1:
                ((e) obj2).a(i6, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            case 2:
                ((TextView) obj).setTypeface((Typeface) obj2, i6);
                break;
            case 3:
                u0 u0Var = (u0) obj;
                String str2 = (String) u0Var.f422b;
                String str3 = ((String) u0Var.f424d) + ((String) obj2);
                Date date = new Date();
                if (com.blankj.utilcode.util.e.f3182d == null) {
                    com.blankj.utilcode.util.e.f3182d = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
                }
                String str4 = com.blankj.utilcode.util.e.f3182d.format(date);
                String strSubstring = str4.substring(0, 10);
                if (com.blankj.utilcode.util.e.f3182d == null) {
                    com.blankj.utilcode.util.e.f3182d = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
                }
                String strSubstring2 = com.blankj.utilcode.util.e.f3182d.format(date).substring(0, 10);
                StringBuilder sb = new StringBuilder();
                androidx.room.g gVar = com.blankj.utilcode.util.e.f3181c;
                sb.append((String) gVar.f2372c);
                sb.append("util_");
                sb.append(strSubstring2);
                sb.append("_");
                String str5 = (String) gVar.f2373d;
                String strM = a3.n.m(sb, str5 == null ? "" : str5.replace(":", "_"), ".txt");
                File file = new File(strM);
                if (file.exists()) {
                    zIsFile = file.isFile();
                } else {
                    File parentFile = file.getParentFile();
                    int i7 = com.blankj.utilcode.util.c.f3177a;
                    if (parentFile != null && (!parentFile.exists() ? parentFile.mkdirs() : parentFile.isDirectory())) {
                        try {
                            gVar.getClass();
                            boolean zCreateNewFile = file.createNewFile();
                            if (zCreateNewFile) {
                                com.blankj.utilcode.util.e.i(strM, strSubstring);
                            }
                            zIsFile = zCreateNewFile;
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                }
                if (!zIsFile) {
                    Log.e("LogUtils", "create " + strM + " failed!");
                } else {
                    StringBuilder sbQ = a3.n.q(str4.substring(11));
                    sbQ.append(com.blankj.utilcode.util.e.f3179a[i6 - 2]);
                    sbQ.append("/");
                    sbQ.append(str2);
                    sbQ.append(str3);
                    sbQ.append(com.blankj.utilcode.util.e.f3180b);
                    com.blankj.utilcode.util.e.f(strM, sbQ.toString());
                }
                break;
            default:
                ((BottomSheetBehavior) obj2).F((View) obj, i6, false);
                break;
        }
    }

    public d(int i3, u0 u0Var, String str) {
        this.f226a = 3;
        this.f227b = i3;
        this.f229d = u0Var;
        this.f228c = str;
    }

    public d(TextView textView, Typeface typeface, int i3) {
        this.f226a = 2;
        this.f229d = textView;
        this.f228c = typeface;
        this.f227b = i3;
    }

    public d(BottomSheetBehavior bottomSheetBehavior, View view, int i3) {
        this.f226a = 4;
        this.f228c = bottomSheetBehavior;
        this.f229d = view;
        this.f227b = i3;
    }
}
