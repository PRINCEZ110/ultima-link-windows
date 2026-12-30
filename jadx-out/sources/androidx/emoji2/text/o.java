package androidx.emoji2.text;

import android.app.Activity;
import android.content.res.Resources;
import android.util.ArrayMap;
import android.util.DisplayMetrics;
import android.util.Log;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1604a;

    public /* synthetic */ o(int i3) {
        this.f1604a = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DisplayMetrics displayMetrics;
        int i3 = 0;
        switch (this.f1604a) {
            case 0:
                try {
                    int i6 = j0.l.f8841a;
                    j0.k.a("EmojiCompat.EmojiCompatInitializer.run");
                    if ((k.f1589j != null ? 1 : 0) != 0) {
                        k.a().c();
                        break;
                    }
                    return;
                } finally {
                    int i7 = j0.l.f8841a;
                    j0.k.b();
                }
            case 1:
                Resources system = Resources.getSystem();
                float f = Resources.getSystem().getDisplayMetrics().xdpi;
                system.getDisplayMetrics().xdpi = f;
                com.blankj.utilcode.util.b.c().getResources().getDisplayMetrics().xdpi = f;
                ArrayList arrayList = com.blankj.utilcode.util.b.f3175w;
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        try {
                            DisplayMetrics displayMetrics2 = (DisplayMetrics) ((Field) obj).get(system);
                            if (displayMetrics2 != null) {
                                displayMetrics2.xdpi = f;
                            }
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                    }
                    return;
                }
                com.blankj.utilcode.util.b.f3175w = new ArrayList();
                Class<?> superclass = system.getClass();
                Field[] declaredFields = superclass.getDeclaredFields();
                while (declaredFields != null && declaredFields.length > 0) {
                    for (Field field : declaredFields) {
                        if (field.getType().isAssignableFrom(DisplayMetrics.class)) {
                            field.setAccessible(true);
                            try {
                                displayMetrics = (DisplayMetrics) field.get(system);
                            } catch (Exception unused) {
                                displayMetrics = null;
                            }
                            if (displayMetrics != null) {
                                com.blankj.utilcode.util.b.f3175w.add(field);
                                displayMetrics.xdpi = f;
                            }
                            break;
                        }
                    }
                    superclass = superclass.getSuperclass();
                    if (superclass == null) {
                        return;
                    } else {
                        declaredFields = superclass.getDeclaredFields();
                    }
                }
                return;
            case 2:
                i2.c.h(i2.c.f8637a, i2.c.f8641e);
                return;
            default:
                try {
                    Class<?> cls = Class.forName("android.app.ActivityThread");
                    ArrayMap arrayMap = (ArrayMap) com.bytedance.tools.codelocator.utils.a.a(cls, "mActivities").get(com.bytedance.tools.codelocator.utils.a.b(cls, "currentActivityThread", null).invoke(null, null));
                    if (arrayMap.size() >= 1) {
                        int i8 = 0;
                        for (Object obj2 : arrayMap.values()) {
                            Class<?> cls2 = obj2.getClass();
                            Field fieldA = com.bytedance.tools.codelocator.utils.a.a(cls2, "stopped");
                            Field fieldA2 = com.bytedance.tools.codelocator.utils.a.a(cls2, "paused");
                            if (!fieldA.getBoolean(obj2)) {
                                i8++;
                            }
                            if (!fieldA2.getBoolean(obj2) && i2.c.f8638b == null) {
                                i2.c.f8638b = new SoftReference((Activity) com.bytedance.tools.codelocator.utils.a.a(cls2, "activity").get(obj2));
                            }
                            break;
                        }
                        i3 = i8;
                    }
                } catch (Exception e8) {
                    Log.d("CodeLocator", "获取初始Activity数错误 " + Log.getStackTraceString(e8));
                }
                i2.c.f8640d = i3;
                i2.c.f8637a.registerActivityLifecycleCallbacks(new i2.b());
                if (i2.c.f8640d > 0) {
                    i2.c.a();
                }
                if (i2.c.f8641e.h()) {
                    Log.d("CodeLocator", "CodeLocator延迟初始化成功, 初始Activity数 " + i2.c.f8640d);
                    return;
                }
                return;
        }
    }
}
