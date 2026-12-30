package org.extra.tools;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.material.datepicker.c;
import com.jieli.bluetooth.constant.BluetoothConstant;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.HttpsURLConnection;
import o3.e;
import org.json.JSONObject;
import org.libpag.PAG;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {
    /* JADX WARN: Code duplicated, block: B:48:0x01bd A[Catch: all -> 0x01f7, TryCatch #1 {all -> 0x01f7, blocks: (B:46:0x016d, B:48:0x01bd, B:49:0x01d0, B:51:0x01d6, B:52:0x01da), top: B:67:0x016d }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01d6 A[Catch: all -> 0x01f7, LOOP:0: B:49:0x01d0->B:51:0x01d6, LOOP_END, TryCatch #1 {all -> 0x01f7, blocks: (B:46:0x016d, B:48:0x01bd, B:49:0x01d0, B:51:0x01d6, B:52:0x01da), top: B:67:0x016d }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:61:0x0214  */
    /* JADX WARN: Code duplicated, block: B:71:0x01da A[EDGE_INSN: B:71:0x01da->B:52:0x01da BREAK  A[LOOP:0: B:49:0x01d0->B:51:0x01d6], SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences sharedPreferences;
        boolean z4;
        boolean z6;
        HttpsURLConnection httpsURLConnection;
        StringBuilder sb;
        BufferedReader bufferedReader;
        String line;
        AtomicReference atomicReference = b.f9675a;
        Context context = e.f9412c;
        b.c cVar = b.c.f9676a;
        if (context == null) {
            atomicReference.set(cVar);
            return;
        }
        String strSDKVersion = PAG.SDKVersion();
        if (TextUtils.isEmpty(strSDKVersion)) {
            atomicReference.set(cVar);
            return;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("pag_reporter", 0);
        String string = "";
        String string2 = sharedPreferences2.getString("last_pag_version", "");
        String string3 = sharedPreferences2.getString("pag_report_time", "");
        String str = new SimpleDateFormat("yyyy-MM").format(new Date());
        boolean zEquals = strSDKVersion.equals(string2);
        b.c cVar2 = b.c.f9678c;
        if (zEquals && str.equals(string3)) {
            atomicReference.set(cVar2);
            return;
        }
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            atomicReference.set(cVar);
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            string = packageManager.getPackageInfo(packageName, 0).applicationInfo.loadLabel(packageManager).toString();
        } catch (Throwable unused) {
        }
        if (packageManager.checkPermission("android.permission.INTERNET", packageName) != 0) {
            atomicReference.set(cVar);
            return;
        }
        c cVar3 = new c();
        cVar3.f4285c = packageName;
        cVar3.f4284b = string;
        cVar3.f4283a = strSDKVersion;
        cVar3.f4286d = string2;
        cVar3.f4287e = Build.VERSION.RELEASE;
        cVar3.f = Build.MODEL;
        HashMap map = new HashMap();
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        try {
            try {
                if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                    sharedPreferences = sharedPreferences2;
                    int[] iArr = new int[2];
                    if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                        EGLConfig[] eGLConfigArr = new EGLConfig[1];
                        if (EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                            z4 = false;
                            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                            if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
                                EGL14.eglTerminate(eGLDisplayEglGetDisplay);
                                cVar = cVar;
                            } else {
                                cVar = cVar;
                                z4 = false;
                                EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344}, 0);
                                if (eGLSurfaceEglCreatePbufferSurface == EGL14.EGL_NO_SURFACE) {
                                    EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                    EGL14.eglTerminate(eGLDisplayEglGetDisplay);
                                } else if (EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
                                    String strGlGetString = GLES20.glGetString(7938);
                                    String strGlGetString2 = GLES20.glGetString(7936);
                                    map.put("gpuVersion", strGlGetString);
                                    map.put("gpuVendor", strGlGetString2);
                                    EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                                    EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                                    EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                    EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                    EGL14.eglTerminate(eGLDisplayEglGetDisplay);
                                } else {
                                    EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                    EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                    EGL14.eglTerminate(eGLDisplayEglGetDisplay);
                                }
                            }
                        } else {
                            EGL14.eglTerminate(eGLDisplayEglGetDisplay);
                            cVar = cVar;
                            z4 = false;
                        }
                    } else {
                        EGL14.eglTerminate(eGLDisplayEglGetDisplay);
                    }
                    cVar3.f4288g = (String) map.get("gpuVersion");
                    cVar3.f4289h = (String) map.get("gpuVendor");
                    httpsURLConnection = (HttpsURLConnection) new URL("https://otheve.beacon.qq.com/analytics/v2_upload").openConnection();
                    httpsURLConnection.setConnectTimeout(2000);
                    httpsURLConnection.setReadTimeout(BluetoothConstant.FAST_BOND_LIMIT_TIME);
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection.getOutputStream(), "UTF-8");
                    BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
                    bufferedWriter.write(b.a(cVar3));
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    outputStreamWriter.close();
                    httpsURLConnection.connect();
                    if (httpsURLConnection.getResponseCode() == 200) {
                        sb = new StringBuilder();
                        InputStreamReader inputStreamReader = new InputStreamReader(httpsURLConnection.getInputStream(), "UTF-8");
                        bufferedReader = new BufferedReader(inputStreamReader);
                        while (true) {
                            line = bufferedReader.readLine();
                            if (line != null) {
                                break;
                            } else {
                                sb.append(line);
                            }
                        }
                        bufferedReader.close();
                        inputStreamReader.close();
                        z6 = new JSONObject(sb.toString()).optInt("result") != 200 ? z4 : true;
                    }
                    httpsURLConnection.disconnect();
                    if (z6) {
                        atomicReference.set(cVar);
                        return;
                    }
                    sharedPreferences.edit().putString("last_pag_version", strSDKVersion).apply();
                    sharedPreferences.edit().putString("pag_report_time", str).apply();
                    atomicReference.set(cVar2);
                }
                sharedPreferences = sharedPreferences2;
                httpsURLConnection.disconnect();
            } catch (Throwable unused2) {
            }
            httpsURLConnection = (HttpsURLConnection) new URL("https://otheve.beacon.qq.com/analytics/v2_upload").openConnection();
            httpsURLConnection.setConnectTimeout(2000);
            httpsURLConnection.setReadTimeout(BluetoothConstant.FAST_BOND_LIMIT_TIME);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(httpsURLConnection.getOutputStream(), "UTF-8");
            BufferedWriter bufferedWriter2 = new BufferedWriter(outputStreamWriter2);
            bufferedWriter2.write(b.a(cVar3));
            bufferedWriter2.flush();
            bufferedWriter2.close();
            outputStreamWriter2.close();
            httpsURLConnection.connect();
            if (httpsURLConnection.getResponseCode() == 200) {
                sb = new StringBuilder();
                InputStreamReader inputStreamReader2 = new InputStreamReader(httpsURLConnection.getInputStream(), "UTF-8");
                bufferedReader = new BufferedReader(inputStreamReader2);
                while (true) {
                    line = bufferedReader.readLine();
                    if (line != null) {
                        break;
                        break;
                    }
                    sb.append(line);
                }
                bufferedReader.close();
                inputStreamReader2.close();
                if (new JSONObject(sb.toString()).optInt("result") != 200) {
                }
            }
        } catch (Throwable unused3) {
            z6 = z4;
        }
        z4 = false;
        cVar3.f4288g = (String) map.get("gpuVersion");
        cVar3.f4289h = (String) map.get("gpuVendor");
        if (z6) {
            atomicReference.set(cVar);
            return;
        }
        sharedPreferences.edit().putString("last_pag_version", strSDKVersion).apply();
        sharedPreferences.edit().putString("pag_report_time", str).apply();
        atomicReference.set(cVar2);
    }
}
