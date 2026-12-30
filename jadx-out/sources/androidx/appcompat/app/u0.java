package androidx.appcompat.app;

import android.animation.ValueAnimator;
import android.content.ClipDescription;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleService;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.s1;
import com.bluetrum.fota.OtaConstants;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.jieli.bluetooth.constant.GattError;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class u0 implements p4.f, q0.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static u0 f420e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f424d;

    public /* synthetic */ u0(int i3, boolean z4) {
        this.f421a = i3;
    }

    public static u0 I(Context context, AttributeSet attributeSet, int[] iArr) {
        return new u0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static u0 J(Context context, AttributeSet attributeSet, int[] iArr, int i3) {
        return new u0(context, context.obtainStyledAttributes(attributeSet, iArr, i3, 0));
    }

    public static void i(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }

    public Typeface A(int i3, int i6, androidx.appcompat.widget.u0 u0Var) {
        int resourceId = ((TypedArray) this.f423c).getResourceId(i3, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f424d) == null) {
            this.f424d = new TypedValue();
        }
        Context context = (Context) this.f422b;
        TypedValue typedValue = (TypedValue) this.f424d;
        ThreadLocal threadLocal = d0.n.f8277a;
        if (context.isRestricted()) {
            return null;
        }
        return d0.n.b(context, resourceId, typedValue, i6, u0Var, true, false);
    }

    public int B(int i3) {
        androidx.recyclerview.widget.i iVar = (androidx.recyclerview.widget.i) this.f423c;
        if (i3 < 0) {
            return -1;
        }
        int childCount = ((androidx.recyclerview.widget.s0) this.f422b).f2287a.getChildCount();
        int i6 = i3;
        while (i6 < childCount) {
            int iB = i3 - (i6 - iVar.b(i6));
            if (iB == 0) {
                while (iVar.d(i6)) {
                    i6++;
                }
                return i6;
            }
            i6 += iB;
        }
        return -1;
    }

    public double C(double d3) {
        if (d3 < 0.0d) {
            d3 = 0.0d;
        } else if (d3 > 1.0d) {
            d3 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch((double[]) this.f423c, d3);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i3 = -iBinarySearch;
        int i6 = i3 - 1;
        float[] fArr = (float[]) this.f422b;
        float f = fArr[i6];
        int i7 = i3 - 2;
        float f3 = fArr[i7];
        double[] dArr = (double[]) this.f423c;
        double d7 = dArr[i6];
        double d8 = dArr[i7];
        double d9 = ((double) (f - f3)) / (d7 - d8);
        return ((((d3 * d3) - (d8 * d8)) * d9) / 2.0d) + ((d3 - d8) * (((double) f3) - (d9 * d8))) + ((double[]) this.f424d)[i7];
    }

    public View D(int i3) {
        return ((androidx.recyclerview.widget.s0) this.f422b).f2287a.getChildAt(i3);
    }

    public int E() {
        return ((androidx.recyclerview.widget.s0) this.f422b).f2287a.getChildCount();
    }

    public double F(double d3) {
        return Math.sin(C(d3) * 6.283185307179586d);
    }

    public void G(View view) {
        ((ArrayList) this.f424d).add(view);
        androidx.recyclerview.widget.s0 s0Var = (androidx.recyclerview.widget.s0) this.f422b;
        s1 s1VarJ = RecyclerView.J(view);
        if (s1VarJ != null) {
            s1VarJ.onEnteredHiddenState(s0Var.f2287a);
        }
    }

    public boolean H(androidx.constraintlayout.widget.d dVar, u.d dVar2, boolean z4) {
        v.b bVar = (v.b) this.f423c;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = dVar2.J;
        int[] iArr = dVar2.f10402l;
        bVar.f10605a = constraintWidget$DimensionBehaviourArr[0];
        bVar.f10606b = constraintWidget$DimensionBehaviourArr[1];
        bVar.f10607c = dVar2.m();
        bVar.f10608d = dVar2.j();
        bVar.f10612i = false;
        bVar.f10613j = z4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = bVar.f10605a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1158c;
        boolean z6 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2;
        boolean z7 = bVar.f10606b == constraintWidget$DimensionBehaviour2;
        boolean z8 = z6 && dVar2.N > 0.0f;
        boolean z9 = z7 && dVar2.N > 0.0f;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.f1156a;
        if (z8 && iArr[0] == 4) {
            bVar.f10605a = constraintWidget$DimensionBehaviour3;
        }
        if (z9 && iArr[1] == 4) {
            bVar.f10606b = constraintWidget$DimensionBehaviour3;
        }
        dVar.a(dVar2, bVar);
        dVar2.z(bVar.f10609e);
        dVar2.w(bVar.f);
        dVar2.f10412w = bVar.f10611h;
        int i3 = bVar.f10610g;
        dVar2.R = i3;
        dVar2.f10412w = i3 > 0;
        bVar.f10613j = false;
        return bVar.f10612i;
    }

    public void K(Lifecycle$Event lifecycle$Event) {
        androidx.fragment.app.g gVar = (androidx.fragment.app.g) this.f424d;
        if (gVar != null) {
            gVar.run();
        }
        androidx.fragment.app.g gVar2 = new androidx.fragment.app.g((androidx.lifecycle.t) this.f422b, lifecycle$Event);
        this.f424d = gVar2;
        ((Handler) this.f423c).postAtFrontOfQueue(gVar2);
    }

    public void L() {
        ((TypedArray) this.f423c).recycle();
    }

    public void M(u.e eVar, int i3, int i6) {
        int i7 = eVar.S;
        int i8 = eVar.T;
        eVar.S = 0;
        eVar.T = 0;
        eVar.z(i3);
        eVar.w(i6);
        if (i7 < 0) {
            eVar.S = 0;
        } else {
            eVar.S = i7;
        }
        if (i8 < 0) {
            eVar.T = 0;
        } else {
            eVar.T = i8;
        }
        ((u.e) this.f424d).F();
    }

    public void N(View view) {
        if (((ArrayList) this.f424d).remove(view)) {
            androidx.recyclerview.widget.s0 s0Var = (androidx.recyclerview.widget.s0) this.f422b;
            s1 s1VarJ = RecyclerView.J(view);
            if (s1VarJ != null) {
                s1VarJ.onLeftHiddenState(s0Var.f2287a);
            }
        }
    }

    @Override // q0.f
    public ClipDescription a() {
        return (ClipDescription) this.f423c;
    }

    @Override // q0.f
    public Object b() {
        return null;
    }

    @Override // p4.f
    public int c() {
        int i3 = ((ExtendedFloatingActionButton) this.f424d).E;
        if (i3 == -1) {
            return ((a0.u) this.f422b).c();
        }
        return (i3 == 0 || i3 == -2) ? ((ExtendedFloatingActionButton) ((a2.b) this.f423c).f65b).getMeasuredHeight() : i3;
    }

    @Override // q0.f
    public Uri d() {
        return (Uri) this.f422b;
    }

    @Override // p4.f
    public int f() {
        return ((ExtendedFloatingActionButton) this.f424d).f4379x;
    }

    @Override // q0.f
    public Uri g() {
        return (Uri) this.f424d;
    }

    @Override // p4.f
    public int h() {
        return ((ExtendedFloatingActionButton) this.f424d).f4378w;
    }

    public void j(double d3, float f) {
        int length = ((float[]) this.f422b).length + 1;
        int iBinarySearch = Arrays.binarySearch((double[]) this.f423c, d3);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f423c = Arrays.copyOf((double[]) this.f423c, length);
        this.f422b = Arrays.copyOf((float[]) this.f422b, length);
        this.f424d = new double[length];
        double[] dArr = (double[]) this.f423c;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        ((double[]) this.f423c)[iBinarySearch] = d3;
        ((float[]) this.f422b)[iBinarySearch] = f;
    }

    public void k(int[] iArr, ValueAnimator valueAnimator) {
        z2.e eVar = new z2.e(iArr, valueAnimator);
        valueAnimator.addListener((androidx.appcompat.widget.c) this.f424d);
        ((ArrayList) this.f422b).add(eVar);
    }

    public void l(View view, int i3, boolean z4) {
        RecyclerView recyclerView = ((androidx.recyclerview.widget.s0) this.f422b).f2287a;
        int childCount = i3 < 0 ? recyclerView.getChildCount() : B(i3);
        ((androidx.recyclerview.widget.i) this.f423c).e(childCount, z4);
        if (z4) {
            G(view);
        }
        recyclerView.addView(view, childCount);
        s1 s1VarJ = RecyclerView.J(view);
        androidx.recyclerview.widget.t0 t0Var = recyclerView.f2020l;
        if (t0Var != null && s1VarJ != null) {
            t0Var.onViewAttachedToWindow(s1VarJ);
        }
        ArrayList arrayList = recyclerView.A;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((androidx.viewpager2.widget.i) recyclerView.A.get(size)).getClass();
                e1 e1Var = (e1) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) e1Var).width != -1 || ((ViewGroup.MarginLayoutParams) e1Var).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        }
    }

    public void m(View view, int i3, ViewGroup.LayoutParams layoutParams, boolean z4) {
        RecyclerView recyclerView = ((androidx.recyclerview.widget.s0) this.f422b).f2287a;
        int childCount = i3 < 0 ? recyclerView.getChildCount() : B(i3);
        ((androidx.recyclerview.widget.i) this.f423c).e(childCount, z4);
        if (z4) {
            G(view);
        }
        s1 s1VarJ = RecyclerView.J(view);
        if (s1VarJ != null) {
            if (!s1VarJ.isTmpDetached() && !s1VarJ.shouldIgnore()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + s1VarJ + recyclerView.z());
            }
            s1VarJ.clearTmpDetachFlag();
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public File n(Context context, String str) {
        ((y4.f) this.f423c).getClass();
        return new File(context.getDir("lib", 0), y4.f.i(str));
    }

    public void o(Context context, String str) throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        y4.f fVar = (y4.f) this.f423c;
        HashSet hashSet = (HashSet) this.f422b;
        if (hashSet.contains(str)) {
            i("%s already loaded previously!", str);
            return;
        }
        a0.u uVar = null;
        try {
            fVar.getClass();
            System.loadLibrary(str);
            hashSet.add(str);
            i("%s (%s) was loaded normally!", str, null);
        } catch (UnsatisfiedLinkError e7) {
            i("Loading the library normally failed: %s", Log.getStackTraceString(e7));
            i("%s (%s) was not loaded normally, re-linking...", str, null);
            File fileN = n(context, str);
            if (!fileN.exists()) {
                File dir = context.getDir("lib", 0);
                File fileN2 = n(context, str);
                fVar.getClass();
                File[] fileArrListFiles = dir.listFiles(new f6.a(y4.f.i(str)));
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (!file.getAbsolutePath().equals(fileN2.getAbsolutePath())) {
                            try {
                                file.delete();
                            } catch (SecurityException e8) {
                                e8.printStackTrace();
                            }
                        }
                    }
                }
                z2.e eVar = (z2.e) this.f424d;
                String[] strArr = Build.SUPPORTED_ABIS;
                if (strArr.length <= 0) {
                    String str2 = Build.CPU_ABI2;
                    strArr = (str2 == null || str2.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str2};
                }
                String strI = y4.f.i(str);
                eVar.getClass();
                try {
                    a0.u uVarA = z2.e.a(context, strArr, strI);
                    try {
                        if (uVarA == null) {
                            throw new org.extra.relinker.b(strI);
                        }
                        ZipFile zipFile = (ZipFile) uVarA.f38b;
                        int i3 = 0;
                        while (true) {
                            int i6 = i3 + 1;
                            try {
                                if (i3 >= 5) {
                                    zipFile.close();
                                    break;
                                }
                                i("Found %s! Extracting...", strI);
                                try {
                                    if (fileN.exists() || fileN.createNewFile()) {
                                        try {
                                            inputStream = zipFile.getInputStream((ZipEntry) uVarA.f39c);
                                            try {
                                                fileOutputStream2 = new FileOutputStream(fileN);
                                                try {
                                                    byte[] bArr = new byte[OtaConstants.DEFAULT_BLOCK_SIZE];
                                                    long j2 = 0;
                                                    while (true) {
                                                        int i7 = inputStream.read(bArr);
                                                        if (i7 == -1) {
                                                            break;
                                                        }
                                                        fileOutputStream2.write(bArr, 0, i7);
                                                        j2 += (long) i7;
                                                        inputStream = inputStream;
                                                    }
                                                    fileOutputStream2.flush();
                                                    fileOutputStream2.getFD().sync();
                                                    if (j2 == fileN.length()) {
                                                        z2.e.e(inputStream);
                                                        z2.e.e(fileOutputStream2);
                                                        fileN.setReadable(true, false);
                                                        fileN.setExecutable(true, false);
                                                        fileN.setWritable(true);
                                                        zipFile.close();
                                                        break;
                                                    }
                                                    z2.e.e(inputStream);
                                                    z2.e.e(fileOutputStream2);
                                                } catch (FileNotFoundException unused) {
                                                    inputStream3 = inputStream;
                                                    z2.e.e(inputStream3);
                                                    z2.e.e(fileOutputStream2);
                                                    i3 = i6;
                                                } catch (IOException unused2) {
                                                    inputStream2 = inputStream;
                                                    z2.e.e(inputStream2);
                                                    z2.e.e(fileOutputStream2);
                                                    i3 = i6;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    inputStream = inputStream;
                                                    fileOutputStream = fileOutputStream2;
                                                    z2.e.e(inputStream);
                                                    z2.e.e(fileOutputStream);
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException unused3) {
                                                inputStream3 = inputStream;
                                                fileOutputStream2 = null;
                                                z2.e.e(inputStream3);
                                                z2.e.e(fileOutputStream2);
                                                i3 = i6;
                                            } catch (IOException unused4) {
                                                inputStream2 = inputStream;
                                                fileOutputStream2 = null;
                                                z2.e.e(inputStream2);
                                                z2.e.e(fileOutputStream2);
                                                i3 = i6;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                fileOutputStream = null;
                                                z2.e.e(inputStream);
                                                z2.e.e(fileOutputStream);
                                                throw th;
                                            }
                                        } catch (FileNotFoundException unused5) {
                                            inputStream3 = null;
                                        } catch (IOException unused6) {
                                            inputStream2 = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            inputStream = null;
                                        }
                                    }
                                } catch (IOException unused7) {
                                }
                                i3 = i6;
                            } catch (IOException unused8) {
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        uVar = uVarA;
                        if (uVar != null) {
                            try {
                                ((ZipFile) uVar.f38b).close();
                            } catch (IOException unused9) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
            String absolutePath = fileN.getAbsolutePath();
            fVar.getClass();
            System.load(absolutePath);
            hashSet.add(str);
            i("%s (%s) was re-linked!", str, null);
        }
    }

    @Override // p4.f
    public int p() {
        int i3 = ((ExtendedFloatingActionButton) this.f424d).D;
        if (i3 == -1) {
            return ((a0.u) this.f422b).p();
        }
        return (i3 == 0 || i3 == -2) ? ((a2.b) this.f423c).p() : i3;
    }

    public void q(int i3) {
        s1 s1VarJ;
        int iB = B(i3);
        ((androidx.recyclerview.widget.i) this.f423c).f(iB);
        RecyclerView recyclerView = ((androidx.recyclerview.widget.s0) this.f422b).f2287a;
        View childAt = recyclerView.getChildAt(iB);
        if (childAt != null && (s1VarJ = RecyclerView.J(childAt)) != null) {
            if (s1VarJ.isTmpDetached() && !s1VarJ.shouldIgnore()) {
                throw new IllegalArgumentException("called detach on an already detached child " + s1VarJ + recyclerView.z());
            }
            s1VarJ.addFlags(GattError.GATT_CONN_CANCEL);
        }
        recyclerView.detachViewFromParent(iB);
    }

    @Override // p4.f
    public ViewGroup.LayoutParams r() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f424d;
        int i3 = extendedFloatingActionButton.D;
        if (i3 == 0) {
            i3 = -2;
        }
        int i6 = extendedFloatingActionButton.E;
        return new ViewGroup.LayoutParams(i3, i6 != 0 ? i6 : -2);
    }

    public androidx.lifecycle.n0 s(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return t(cls, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public androidx.lifecycle.n0 t(Class cls, String str) {
        androidx.lifecycle.n0 n0VarA;
        androidx.lifecycle.q0 q0Var = (androidx.lifecycle.q0) this.f423c;
        s5.d.e(str, "key");
        androidx.lifecycle.r0 r0Var = (androidx.lifecycle.r0) this.f422b;
        r0Var.getClass();
        LinkedHashMap linkedHashMap = r0Var.f1948a;
        androidx.lifecycle.n0 n0Var = (androidx.lifecycle.n0) linkedHashMap.get(str);
        if (!cls.isInstance(n0Var)) {
            b1.c cVar = new b1.c((b1.b) this.f424d);
            cVar.f2581a.put(androidx.lifecycle.o0.f1944b, str);
            try {
                n0VarA = q0Var.d(cls, cVar);
            } catch (AbstractMethodError unused) {
                n0VarA = q0Var.a(cls);
            }
            s5.d.e(n0VarA, "viewModel");
            androidx.lifecycle.n0 n0Var2 = (androidx.lifecycle.n0) linkedHashMap.put(str, n0VarA);
            if (n0Var2 != null) {
                n0Var2.onCleared();
            }
            return n0VarA;
        }
        androidx.lifecycle.l0 l0Var = q0Var instanceof androidx.lifecycle.l0 ? (androidx.lifecycle.l0) q0Var : null;
        if (l0Var != null) {
            s5.d.b(n0Var);
            androidx.lifecycle.m mVar = l0Var.f1938d;
            if (mVar != null) {
                h1.d dVar = l0Var.f1939e;
                s5.d.b(dVar);
                androidx.lifecycle.i0.a(n0Var, dVar, mVar);
            }
        }
        s5.d.c(n0Var, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return n0Var;
    }

    public String toString() {
        String lowerCase;
        switch (this.f421a) {
            case 4:
                return ((androidx.recyclerview.widget.i) this.f423c).toString() + ", hidden list:" + ((ArrayList) this.f424d).size();
            case 8:
                StringBuilder sb = new StringBuilder();
                String str = "************* " + ((String) this.f422b) + " Head ****************\n";
                sb.append(str);
                for (Map.Entry entry : ((LinkedHashMap) this.f423c).entrySet()) {
                    sb.append((String) entry.getKey());
                    sb.append(": ");
                    sb.append((String) entry.getValue());
                    sb.append("\n");
                }
                sb.append("Rom Info           : ");
                String lowerCase2 = "unknown";
                com.blankj.utilcode.util.k kVar = com.blankj.utilcode.util.b.f3174v;
                if (kVar == null) {
                    com.blankj.utilcode.util.b.f3174v = new com.blankj.utilcode.util.k(0);
                    try {
                        String str2 = Build.BRAND;
                        lowerCase = !TextUtils.isEmpty(str2) ? str2.toLowerCase() : "unknown";
                        break;
                    } catch (Throwable unused) {
                    }
                    try {
                        String str3 = Build.MANUFACTURER;
                        if (!TextUtils.isEmpty(str3)) {
                            lowerCase2 = str3.toLowerCase();
                        }
                        break;
                    } catch (Throwable unused2) {
                    }
                    String[] strArr = com.blankj.utilcode.util.b.f3156b;
                    if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr)) {
                        com.blankj.utilcode.util.b.f3174v.f3189b = strArr[0];
                        String strF = com.blankj.utilcode.util.b.f("ro.build.version.emui");
                        String[] strArrSplit = strF.split("_");
                        if (strArrSplit.length > 1) {
                            com.blankj.utilcode.util.b.f3174v.f3190c = strArrSplit[1];
                        } else {
                            com.blankj.utilcode.util.b.f3174v.f3190c = strF;
                        }
                        kVar = com.blankj.utilcode.util.b.f3174v;
                    } else {
                        String[] strArr2 = com.blankj.utilcode.util.b.f3157c;
                        if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr2)) {
                            com.blankj.utilcode.util.k kVar2 = com.blankj.utilcode.util.b.f3174v;
                            kVar2.f3189b = strArr2[0];
                            kVar2.f3190c = com.blankj.utilcode.util.b.f("ro.vivo.os.build.display.id");
                            kVar = com.blankj.utilcode.util.b.f3174v;
                        } else {
                            String[] strArr3 = com.blankj.utilcode.util.b.f3158d;
                            if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr3)) {
                                com.blankj.utilcode.util.k kVar3 = com.blankj.utilcode.util.b.f3174v;
                                kVar3.f3189b = strArr3[0];
                                kVar3.f3190c = com.blankj.utilcode.util.b.f("ro.build.version.incremental");
                                kVar = com.blankj.utilcode.util.b.f3174v;
                            } else {
                                String[] strArr4 = com.blankj.utilcode.util.b.f3159e;
                                if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr4)) {
                                    com.blankj.utilcode.util.k kVar4 = com.blankj.utilcode.util.b.f3174v;
                                    kVar4.f3189b = strArr4[0];
                                    kVar4.f3190c = com.blankj.utilcode.util.b.f("ro.build.version.opporom");
                                    kVar = com.blankj.utilcode.util.b.f3174v;
                                } else {
                                    String[] strArr5 = com.blankj.utilcode.util.b.f;
                                    if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr5)) {
                                        com.blankj.utilcode.util.k kVar5 = com.blankj.utilcode.util.b.f3174v;
                                        kVar5.f3189b = strArr5[0];
                                        kVar5.f3190c = com.blankj.utilcode.util.b.f("ro.letv.release.version");
                                        kVar = com.blankj.utilcode.util.b.f3174v;
                                    } else {
                                        String[] strArr6 = com.blankj.utilcode.util.b.f3160g;
                                        if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr6)) {
                                            com.blankj.utilcode.util.k kVar6 = com.blankj.utilcode.util.b.f3174v;
                                            kVar6.f3189b = strArr6[0];
                                            kVar6.f3190c = com.blankj.utilcode.util.b.f("ro.build.uiversion");
                                            kVar = com.blankj.utilcode.util.b.f3174v;
                                        } else {
                                            String[] strArr7 = com.blankj.utilcode.util.b.f3161h;
                                            if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr7)) {
                                                com.blankj.utilcode.util.k kVar7 = com.blankj.utilcode.util.b.f3174v;
                                                kVar7.f3189b = strArr7[0];
                                                kVar7.f3190c = com.blankj.utilcode.util.b.f("ro.build.MiFavor_version");
                                                kVar = com.blankj.utilcode.util.b.f3174v;
                                            } else {
                                                String[] strArr8 = com.blankj.utilcode.util.b.f3162i;
                                                if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr8)) {
                                                    com.blankj.utilcode.util.k kVar8 = com.blankj.utilcode.util.b.f3174v;
                                                    kVar8.f3189b = strArr8[0];
                                                    kVar8.f3190c = com.blankj.utilcode.util.b.f("ro.rom.version");
                                                    kVar = com.blankj.utilcode.util.b.f3174v;
                                                } else {
                                                    String[] strArr9 = com.blankj.utilcode.util.b.f3163j;
                                                    if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr9)) {
                                                        com.blankj.utilcode.util.k kVar9 = com.blankj.utilcode.util.b.f3174v;
                                                        kVar9.f3189b = strArr9[0];
                                                        kVar9.f3190c = com.blankj.utilcode.util.b.f("ro.build.rom.id");
                                                        kVar = com.blankj.utilcode.util.b.f3174v;
                                                    } else {
                                                        String[] strArr10 = com.blankj.utilcode.util.b.f3164k;
                                                        if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr10)) {
                                                            com.blankj.utilcode.util.b.f3174v.f3189b = strArr10[0];
                                                        } else {
                                                            String[] strArr11 = com.blankj.utilcode.util.b.f3165l;
                                                            if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr11)) {
                                                                com.blankj.utilcode.util.b.f3174v.f3189b = strArr11[0];
                                                            } else {
                                                                String[] strArr12 = com.blankj.utilcode.util.b.m;
                                                                if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr12)) {
                                                                    com.blankj.utilcode.util.b.f3174v.f3189b = strArr12[0];
                                                                } else {
                                                                    String[] strArr13 = com.blankj.utilcode.util.b.f3166n;
                                                                    if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr13)) {
                                                                        com.blankj.utilcode.util.b.f3174v.f3189b = strArr13[0];
                                                                    } else {
                                                                        String[] strArr14 = com.blankj.utilcode.util.b.f3167o;
                                                                        if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr14)) {
                                                                            com.blankj.utilcode.util.b.f3174v.f3189b = strArr14[0];
                                                                        } else {
                                                                            String[] strArr15 = com.blankj.utilcode.util.b.f3168p;
                                                                            if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr15)) {
                                                                                com.blankj.utilcode.util.b.f3174v.f3189b = strArr15[0];
                                                                            } else {
                                                                                String[] strArr16 = com.blankj.utilcode.util.b.f3169q;
                                                                                if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr16)) {
                                                                                    com.blankj.utilcode.util.b.f3174v.f3189b = strArr16[0];
                                                                                } else {
                                                                                    String[] strArr17 = com.blankj.utilcode.util.b.f3170r;
                                                                                    if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr17)) {
                                                                                        com.blankj.utilcode.util.b.f3174v.f3189b = strArr17[0];
                                                                                    } else {
                                                                                        String[] strArr18 = com.blankj.utilcode.util.b.f3171s;
                                                                                        if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr18)) {
                                                                                            com.blankj.utilcode.util.b.f3174v.f3189b = strArr18[0];
                                                                                        } else {
                                                                                            String[] strArr19 = com.blankj.utilcode.util.b.f3172t;
                                                                                            if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr19)) {
                                                                                                com.blankj.utilcode.util.b.f3174v.f3189b = strArr19[0];
                                                                                            } else {
                                                                                                String[] strArr20 = com.blankj.utilcode.util.b.f3173u;
                                                                                                if (com.blankj.utilcode.util.b.i(lowerCase, lowerCase2, strArr20)) {
                                                                                                    com.blankj.utilcode.util.b.f3174v.f3189b = strArr20[0];
                                                                                                } else {
                                                                                                    com.blankj.utilcode.util.b.f3174v.f3189b = lowerCase2;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        com.blankj.utilcode.util.b.f3174v.f3190c = com.blankj.utilcode.util.b.f("");
                                                        kVar = com.blankj.utilcode.util.b.f3174v;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                sb.append(kVar);
                sb.append("\nDevice Manufacturer: ");
                sb.append(Build.MANUFACTURER);
                sb.append("\nDevice Model       : ");
                sb.append(Build.MODEL);
                sb.append("\nAndroid Version    : ");
                sb.append(Build.VERSION.RELEASE);
                sb.append("\nAndroid SDK        : ");
                sb.append(Build.VERSION.SDK_INT);
                sb.append("\nApp VersionName    : ");
                sb.append(com.blankj.utilcode.util.b.d());
                sb.append("\nApp VersionCode    : ");
                String packageName = com.blankj.utilcode.util.b.c().getPackageName();
                int i3 = -1;
                if (!com.blankj.utilcode.util.b.j(packageName)) {
                    try {
                        PackageInfo packageInfo = com.blankj.utilcode.util.b.c().getPackageManager().getPackageInfo(packageName, 0);
                        if (packageInfo != null) {
                            i3 = packageInfo.versionCode;
                            break;
                        }
                    } catch (PackageManager.NameNotFoundException e7) {
                        e7.printStackTrace();
                    }
                }
                sb.append(i3);
                sb.append("\n");
                sb.append(u());
                sb.append(str);
                sb.append("\n");
                return sb.toString();
            case 14:
                return "pos =" + Arrays.toString((double[]) this.f423c) + " period=" + Arrays.toString((float[]) this.f422b);
            default:
                return super.toString();
        }
    }

    public String u() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : ((LinkedHashMap) this.f424d).entrySet()) {
            sb.append((String) entry.getKey());
            sb.append(": ");
            sb.append((String) entry.getValue());
            sb.append("\n");
        }
        return sb.toString();
    }

    public View v(int i3) {
        return ((androidx.recyclerview.widget.s0) this.f422b).f2287a.getChildAt(B(i3));
    }

    public int w() {
        return ((androidx.recyclerview.widget.s0) this.f422b).f2287a.getChildCount() - ((ArrayList) this.f424d).size();
    }

    public ColorStateList x(int i3) {
        int resourceId;
        ColorStateList colorStateListC;
        TypedArray typedArray = (TypedArray) this.f423c;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0 || (colorStateListC = c0.e.c((Context) this.f422b, resourceId)) == null) ? typedArray.getColorStateList(i3) : colorStateListC;
    }

    public Drawable y(int i3) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f423c;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0) ? typedArray.getDrawable(i3) : u3.f.t((Context) this.f422b, resourceId);
    }

    public Drawable z(int i3) {
        int resourceId;
        Drawable drawableD;
        if (!((TypedArray) this.f423c).hasValue(i3) || (resourceId = ((TypedArray) this.f423c).getResourceId(i3, 0)) == 0) {
            return null;
        }
        androidx.appcompat.widget.a0 a0VarA = androidx.appcompat.widget.a0.a();
        Context context = (Context) this.f422b;
        synchronized (a0VarA) {
            drawableD = a0VarA.f728a.d(context, resourceId, true);
        }
        return drawableD;
    }

    public /* synthetic */ u0(Comparable comparable, Object obj, Comparable comparable2, int i3) {
        this.f421a = i3;
        this.f422b = comparable;
        this.f423c = obj;
        this.f424d = comparable2;
    }

    public /* synthetic */ u0(Object obj, Object obj2, Object obj3, int i3) {
        this.f421a = i3;
        this.f424d = obj;
        this.f422b = obj2;
        this.f423c = obj3;
    }

    public u0(List list) {
        this.f421a = 15;
        this.f424d = list;
        this.f422b = new ArrayList(list.size());
        this.f423c = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((ArrayList) this.f422b).add(new u1.n(((y1.f) list.get(i3)).f10848b.f10766a));
            ((ArrayList) this.f423c).add(((y1.f) list.get(i3)).f10849c.a());
        }
    }

    public u0(LifecycleService lifecycleService) {
        this.f421a = 2;
        this.f422b = new androidx.lifecycle.t(lifecycleService);
        this.f423c = new Handler();
    }

    public u0(int i3) {
        this.f421a = i3;
        switch (i3) {
            case 10:
                y4.f fVar = new y4.f(16);
                z2.e eVar = new z2.e(15);
                this.f422b = new HashSet();
                this.f423c = fVar;
                this.f424d = eVar;
                break;
            default:
                this.f422b = new ArrayList();
                this.f423c = null;
                this.f424d = new androidx.appcompat.widget.c(1, this);
                break;
        }
    }

    @Override // q0.f
    public void e() {
    }

    public u0(androidx.lifecycle.r0 r0Var, androidx.lifecycle.q0 q0Var, b1.b bVar) {
        this.f421a = 3;
        s5.d.e(r0Var, "store");
        s5.d.e(q0Var, "factory");
        s5.d.e(bVar, "defaultCreationExtras");
        this.f422b = r0Var;
        this.f423c = q0Var;
        this.f424d = bVar;
    }

    public u0(androidx.recyclerview.widget.s0 s0Var) {
        this.f421a = 4;
        this.f422b = s0Var;
        this.f423c = new androidx.recyclerview.widget.i();
        this.f424d = new ArrayList();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u0(androidx.lifecycle.r0 r0Var, androidx.lifecycle.q0 q0Var) {
        this(r0Var, q0Var, b1.a.f2580b);
        this.f421a = 3;
        s5.d.e(r0Var, "store");
    }

    public u0(Context context, TypedArray typedArray) {
        this.f421a = 1;
        this.f422b = context;
        this.f423c = typedArray;
    }

    public u0(Context context, LocationManager locationManager) {
        this.f421a = 0;
        this.f424d = new t0();
        this.f422b = context;
        this.f423c = locationManager;
    }

    public u0(u.e eVar) {
        this.f421a = 16;
        this.f422b = new ArrayList();
        this.f423c = new v.b();
        this.f424d = eVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u0(androidx.lifecycle.s0 s0Var) {
        androidx.lifecycle.q0 defaultViewModelProviderFactory;
        b1.b defaultViewModelCreationExtras;
        this.f421a = 3;
        s5.d.e(s0Var, "owner");
        androidx.lifecycle.r0 viewModelStore = s0Var.getViewModelStore();
        boolean z4 = s0Var instanceof androidx.lifecycle.i;
        if (z4) {
            defaultViewModelProviderFactory = ((androidx.lifecycle.i) s0Var).getDefaultViewModelProviderFactory();
        } else {
            if (androidx.lifecycle.o0.f1945c == null) {
                androidx.lifecycle.o0.f1945c = new androidx.lifecycle.o0();
            }
            defaultViewModelProviderFactory = androidx.lifecycle.o0.f1945c;
            s5.d.b(defaultViewModelProviderFactory);
        }
        if (z4) {
            defaultViewModelCreationExtras = ((androidx.lifecycle.i) s0Var).getDefaultViewModelCreationExtras();
        } else {
            defaultViewModelCreationExtras = b1.a.f2580b;
        }
        this(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
    }

    public u0(a2.c cVar) {
        this.f421a = 17;
        this.f421a = 17;
        this.f422b = cVar;
        this.f423c = Choreographer.getInstance();
        this.f424d = new androidx.databinding.t(1, this);
    }

    public u0(Context context, String str, androidx.room.s sVar) {
        this.f421a = 11;
        s5.d.e(context, com.umeng.analytics.pro.f.X);
        s5.d.e(sVar, "callback");
        this.f422b = context;
        this.f423c = str;
        this.f424d = sVar;
    }
}
