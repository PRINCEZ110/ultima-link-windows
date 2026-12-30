package org.extra.tools;

import a3.n;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f9675a = new AtomicReference(c.f9676a);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f9676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f9677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f9678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ c[] f9679d;

        static {
            c cVar = new c("Unreported", 0);
            f9676a = cVar;
            c cVar2 = new c("Reporting", 1);
            f9677b = cVar2;
            c cVar3 = new c("Reported", 2);
            f9678c = cVar3;
            f9679d = new c[]{cVar, cVar2, cVar3};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f9679d.clone();
        }
    }

    public static String a(com.google.android.material.datepicker.c cVar) {
        StringBuilder sb = new StringBuilder("{\"appVersion\":\"\",\"sdkId\":\"\",\"sdkVersion\":\"");
        sb.append((String) cVar.f4283a);
        sb.append("\",\"mainAppKey\":\"0DOU0K0WD05SLYU3\",\"platformId\":\"\",\"common\":{\"A2\":\"pag_sdk_report\"},\"events\":[{\"eventCode\":\"pag_sdk_report\",\"eventTime\":\"");
        sb.append(System.currentTimeMillis());
        sb.append("\",\"mapValue\":{\"appName\":\"");
        sb.append((String) cVar.f4284b);
        sb.append("\",\"appID\":\"");
        sb.append((String) cVar.f4285c);
        sb.append("\",\"appPlatform\":\"Android\",\"systemVersion\":\"");
        sb.append((String) cVar.f4287e);
        sb.append("\",\"deviceName\":\"");
        sb.append((String) cVar.f);
        sb.append("\",\"gpuVersion\":\"");
        sb.append((String) cVar.f4288g);
        sb.append("\",\"gpuVendor\":\"");
        sb.append((String) cVar.f4289h);
        sb.append("\",\"previousSDKVersion\":\"");
        return n.m(sb, (String) cVar.f4286d, "\"}}]}");
    }

    public static void b() {
        AtomicReference atomicReference = f9675a;
        if (atomicReference.get() != c.f9676a) {
            return;
        }
        atomicReference.set(c.f9677b);
        ThreadPoolExecutor threadPoolExecutor = null;
        try {
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(2, 4, 1L, TimeUnit.SECONDS, new ArrayBlockingQueue(2));
            try {
                threadPoolExecutor2.execute(new a());
                threadPoolExecutor2.shutdown();
            } catch (Throwable th) {
                th = th;
                threadPoolExecutor = threadPoolExecutor2;
                try {
                    th.printStackTrace();
                } finally {
                    threadPoolExecutor.shutdown();
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
