package a0;

import android.graphics.Rect;
import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.app.g0;
import androidx.cardview.widget.CardView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.internal.f0;
import java.io.EOFException;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import n0.a1;
import n0.g2;
import n0.h1;
import n0.m0;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public class u implements y3.a, i.a, androidx.lifecycle.z, androidx.databinding.o, n0.y, i1.d, p4.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f38b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f39c;

    public /* synthetic */ u(int i3, Object obj, Object obj2) {
        this.f37a = i3;
        this.f39c = obj;
        this.f38b = obj2;
    }

    public static boolean q(Editable editable, KeyEvent keyEvent, boolean z4) {
        androidx.emoji2.text.x[] xVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (xVarArr = (androidx.emoji2.text.x[]) editable.getSpans(selectionStart, selectionEnd, androidx.emoji2.text.x.class)) != null && xVarArr.length > 0) {
                for (androidx.emoji2.text.x xVar : xVarArr) {
                    int spanStart = editable.getSpanStart(xVar);
                    int spanEnd = editable.getSpanEnd(xVar);
                    if ((z4 && spanStart == selectionStart) || ((!z4 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x007e, TryCatch #1 {IOException -> 0x007e, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0046, B:19:0x003a, B:20:0x003d, B:23:0x004b, B:24:0x004e, B:25:0x0056, B:26:0x005c, B:28:0x0065, B:29:0x006a, B:30:0x006b), top: B:37:0x0000, inners: #0 }] */
    public static u w(String... strArr) {
        String str;
        try {
            ByteString[] byteStringArr = new ByteString[strArr.length];
            okio.d dVar = new okio.d();
            for (int i3 = 0; i3 < strArr.length; i3++) {
                String str2 = strArr[i3];
                String[] strArr2 = com.airbnb.lottie.parser.moshi.a.f3059e;
                dVar.R(34);
                int length = str2.length();
                int i6 = 0;
                for (int i7 = 0; i7 < length; i7++) {
                    char cCharAt = str2.charAt(i7);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i6 < i7) {
                                dVar.V(i6, i7, str2);
                            }
                            dVar.V(0, str.length(), str);
                            i6 = i7 + 1;
                        }
                    } else {
                        if (cCharAt == 8232) {
                            str = "\\u2028";
                        } else if (cCharAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i6 < i7) {
                            dVar.V(i6, i7, str2);
                        }
                        dVar.V(0, str.length(), str);
                        i6 = i7 + 1;
                    }
                }
                if (i6 < length) {
                    dVar.V(i6, length, str2);
                }
                dVar.R(34);
                dVar.readByte();
                try {
                    byteStringArr[i3] = new ByteString(dVar.t(dVar.f9635b));
                } catch (EOFException e7) {
                    throw new AssertionError(e7);
                }
            }
            return new u(10, (String[]) strArr.clone(), okio.k.b(byteStringArr), false);
        } catch (IOException e8) {
            throw new AssertionError(e8);
        }
    }

    @Override // y3.a
    public void a(y3.b bVar) {
        ((Map) ((u) this.f39c).f39c).remove((y3.c) this.f38b);
    }

    @Override // i.a
    public boolean b(i.b bVar, MenuItem menuItem) {
        return ((i.a) this.f38b).b(bVar, menuItem);
    }

    @Override // p4.f
    public int c() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) ((a2.b) this.f38b).f65b;
        ExtendedFloatingActionButton extendedFloatingActionButton2 = (ExtendedFloatingActionButton) this.f39c;
        int i3 = extendedFloatingActionButton2.E;
        if (i3 != -1) {
            return (i3 == 0 || i3 == -2) ? extendedFloatingActionButton.getMeasuredHeight() : i3;
        }
        if (!(extendedFloatingActionButton2.getParent() instanceof View)) {
            return extendedFloatingActionButton.getMeasuredHeight();
        }
        View view = (View) extendedFloatingActionButton2.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.height != -2) {
            return (view.getHeight() - ((!(extendedFloatingActionButton2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton2.getLayoutParams()) == null) ? 0 : marginLayoutParams.topMargin + marginLayoutParams.bottomMargin)) - (view.getPaddingBottom() + view.getPaddingTop());
        }
        return extendedFloatingActionButton.getMeasuredHeight();
    }

    @Override // i1.d
    public void d(i1.c cVar) {
        Object[] objArr = (Object[]) this.f39c;
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i3 = 0;
        while (i3 < length) {
            Object obj = objArr[i3];
            i3++;
            if (obj == null) {
                cVar.s(i3);
            } else if (obj instanceof byte[]) {
                cVar.G(i3, (byte[]) obj);
            } else if (obj instanceof Float) {
                cVar.o(((Number) obj).floatValue(), i3);
            } else if (obj instanceof Double) {
                cVar.o(((Number) obj).doubleValue(), i3);
            } else if (obj instanceof Long) {
                cVar.D(i3, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                cVar.D(i3, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                cVar.D(i3, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                cVar.D(i3, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                cVar.c(i3, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i3 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                cVar.D(i3, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.appcompat.app.m, java.lang.Object] */
    @Override // i.a
    public void e(i.b bVar) {
        ((i.a) this.f38b).e(bVar);
        g0 g0Var = (g0) this.f39c;
        if (g0Var.f335w != null) {
            g0Var.f325l.getDecorView().removeCallbacks(g0Var.f336x);
        }
        if (g0Var.f334v != null) {
            h1 h1Var = g0Var.f337y;
            if (h1Var != null) {
                h1Var.b();
            }
            h1 h1VarA = a1.a(g0Var.f334v);
            h1VarA.a(0.0f);
            g0Var.f337y = h1VarA;
            h1VarA.d(new androidx.appcompat.app.u(2, this));
        }
        g0Var.f326n.onSupportActionModeFinished(g0Var.f333u);
        g0Var.f333u = null;
        ViewGroup viewGroup = g0Var.A;
        WeakHashMap weakHashMap = a1.f9068a;
        m0.c(viewGroup);
        g0Var.K();
    }

    @Override // p4.f
    public int f() {
        return ((ExtendedFloatingActionButton) this.f39c).f4379x;
    }

    @Override // n0.y
    public g2 g(View view, g2 g2Var) {
        switch (this.f37a) {
            case 14:
                f0 f0Var = (f0) this.f38b;
                com.google.android.material.internal.g0 g0Var = (com.google.android.material.internal.g0) this.f39c;
                com.google.android.material.internal.g0 g0Var2 = new com.google.android.material.internal.g0();
                g0Var2.f4509a = g0Var.f4509a;
                g0Var2.f4510b = g0Var.f4510b;
                g0Var2.f4511c = g0Var.f4511c;
                g0Var2.f4512d = g0Var.f4512d;
                return f0Var.t(view, g2Var, g0Var2);
            default:
                ViewPager viewPager = (ViewPager) this.f39c;
                g2 g2VarJ = a1.j(view, g2Var);
                if (g2VarJ.f9096a.m()) {
                    return g2VarJ;
                }
                Rect rect = (Rect) this.f38b;
                rect.left = g2VarJ.b();
                rect.top = g2VarJ.d();
                rect.right = g2VarJ.c();
                rect.bottom = g2VarJ.a();
                int childCount = viewPager.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    g2 g2VarB = a1.b(viewPager.getChildAt(i3), g2VarJ);
                    rect.left = Math.min(g2VarB.b(), rect.left);
                    rect.top = Math.min(g2VarB.d(), rect.top);
                    rect.right = Math.min(g2VarB.c(), rect.right);
                    rect.bottom = Math.min(g2VarB.a(), rect.bottom);
                }
                return g2VarJ.f(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // p4.f
    public int h() {
        return ((ExtendedFloatingActionButton) this.f39c).f4378w;
    }

    @Override // androidx.databinding.o
    public void i(Object obj) {
        ((androidx.lifecycle.x) obj).j(this);
    }

    @Override // i.a
    public boolean j(i.b bVar, Menu menu) {
        ViewGroup viewGroup = ((g0) this.f39c).A;
        WeakHashMap weakHashMap = a1.f9068a;
        m0.c(viewGroup);
        return ((i.a) this.f38b).j(bVar, menu);
    }

    @Override // i.a
    public boolean k(i.b bVar, Menu menu) {
        return ((i.a) this.f38b).k(bVar, menu);
    }

    public void l(Object obj, String str) {
        ((ArrayList) this.f38b).add(str + "=" + String.valueOf(obj));
    }

    @Override // i1.d
    public String m() {
        return (String) this.f38b;
    }

    @Override // androidx.databinding.o
    public void n(Object obj) {
        androidx.lifecycle.x xVar = (androidx.lifecycle.x) obj;
        WeakReference weakReference = (WeakReference) this.f39c;
        androidx.lifecycle.r rVar = weakReference == null ? null : (androidx.lifecycle.r) weakReference.get();
        if (rVar != null) {
            xVar.e(rVar, this);
        }
    }

    public void o(String str, String str2) {
        if (str2 == null) {
            throw new NullPointerException("value == null");
        }
        ((ArrayList) this.f38b).add(okhttp3.q.a(str, 0, str.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true));
        ((ArrayList) this.f39c).add(okhttp3.q.a(str2, 0, str2.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.z
    public void onChanged(Object obj) {
        androidx.databinding.y yVar = (androidx.databinding.y) this.f38b;
        androidx.databinding.x xVar = (androidx.databinding.x) yVar.get();
        if (xVar == null) {
            yVar.a();
        }
        if (xVar != null) {
            xVar.handleFieldChange(yVar.f1547b, yVar.f1548c, 0);
        }
    }

    @Override // p4.f
    public int p() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        a2.b bVar = (a2.b) this.f38b;
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f39c;
        if (!(extendedFloatingActionButton.getParent() instanceof View)) {
            return bVar.p();
        }
        View view = (View) extendedFloatingActionButton.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.width != -2) {
            return (view.getWidth() - ((!(extendedFloatingActionButton.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton.getLayoutParams()) == null) ? 0 : marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) - (view.getPaddingRight() + view.getPaddingLeft());
        }
        return bVar.p();
    }

    @Override // p4.f
    public ViewGroup.LayoutParams r() {
        int i3 = ((ExtendedFloatingActionButton) this.f39c).E;
        if (i3 == 0) {
            i3 = -2;
        }
        return new ViewGroup.LayoutParams(-1, i3);
    }

    @Override // androidx.databinding.o
    public void s(androidx.lifecycle.r rVar) {
        WeakReference weakReference = (WeakReference) this.f39c;
        androidx.lifecycle.r rVar2 = weakReference == null ? null : (androidx.lifecycle.r) weakReference.get();
        androidx.lifecycle.x xVar = (androidx.lifecycle.x) ((androidx.databinding.y) this.f38b).f1548c;
        if (xVar != null) {
            if (rVar2 != null) {
                xVar.j(this);
            }
            if (rVar != null) {
                xVar.e(rVar, this);
            }
        }
        if (rVar != null) {
            this.f39c = new WeakReference(rVar);
        }
    }

    public Object t(e2.b bVar) {
        return (com.airbnb.lottie.f0) this.f39c;
    }

    public String toString() {
        switch (this.f37a) {
            case 11:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f39c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.f38b;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    sb.append((String) arrayList.get(i3));
                    if (i3 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            case 22:
                return "Bounds{lower=" + ((e0.c) this.f38b) + " upper=" + ((e0.c) this.f39c) + "}";
            default:
                return super.toString();
        }
    }

    public Object u(float f, float f3, Object obj, Object obj2, float f7, float f8, float f9) {
        e2.b bVar = (e2.b) this.f38b;
        bVar.f8412a = f;
        bVar.f8413b = f3;
        bVar.f8414c = obj;
        bVar.f8415d = obj2;
        bVar.f8416e = f7;
        bVar.f = f8;
        bVar.f8417g = f9;
        return t(bVar);
    }

    public boolean v(CharSequence charSequence, int i3, int i6, androidx.emoji2.text.p pVar) {
        if (pVar.f1608c == 0) {
            androidx.emoji2.text.h hVar = (androidx.emoji2.text.h) this.f39c;
            x0.a aVarB = pVar.b();
            int iA = aVarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) aVarB.f9094d).getShort(iA + aVarB.f9091a);
            }
            androidx.emoji2.text.d dVar = (androidx.emoji2.text.d) hVar;
            dVar.getClass();
            ThreadLocal threadLocal = androidx.emoji2.text.d.f1579b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i3 < i6) {
                sb.append(charSequence.charAt(i3));
                i3++;
            }
            TextPaint textPaint = dVar.f1580a;
            String string = sb.toString();
            int i7 = e0.e.f8377a;
            pVar.f1608c = e0.d.a(textPaint, string) ? 2 : 1;
        }
        return pVar.f1608c == 2;
    }

    public void x(k0.e eVar) {
        Handler handler = (Handler) this.f39c;
        a2.b bVar = (a2.b) this.f38b;
        int i3 = eVar.f8869b;
        if (i3 != 0) {
            handler.post(new a3.m(i3, 6, bVar));
        } else {
            handler.post(new g(8, bVar, eVar.f8868a));
        }
    }

    public void y(int i3, int i6, int i7, int i8) {
        CardView cardView = (CardView) this.f39c;
        cardView.f1039d.set(i3, i6, i7, i8);
        Rect rect = cardView.f1038c;
        super/*android.view.View*/.setPadding(i3 + rect.left, i6 + rect.top, i7 + rect.right, i8 + rect.bottom);
    }

    public void z(boolean z4, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.f38b)) {
            map = new HashMap((Map) this.f38b);
        }
        synchronized (((Map) this.f39c)) {
            map2 = new HashMap((Map) this.f39c);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z4 || ((Boolean) entry.getValue()).booleanValue()) {
                entry.getKey().getClass();
                throw new ClassCastException();
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z4 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((y3.c) entry2.getKey()).a(new ApiException(status));
            }
        }
    }

    public /* synthetic */ u(int i3, Object obj, Object obj2, boolean z4) {
        this.f37a = i3;
        this.f38b = obj;
        this.f39c = obj2;
    }

    public /* synthetic */ u(int i3, boolean z4) {
        this.f37a = i3;
    }

    public u(int i3) {
        this.f37a = i3;
        switch (i3) {
            case 9:
                this.f38b = new Rect();
                this.f39c = new Rect();
                break;
            case 12:
                z2.b bVar = z2.b.f11136d;
                this.f38b = new SparseIntArray();
                this.f39c = bVar;
                break;
            case 16:
                this.f38b = new e2.b();
                this.f39c = null;
                break;
            case 24:
                this.f38b = new ArrayList();
                this.f39c = new ArrayList();
                break;
            default:
                this.f38b = Collections.synchronizedMap(new WeakHashMap());
                this.f39c = Collections.synchronizedMap(new WeakHashMap());
                break;
        }
    }

    public /* synthetic */ u(Object obj) {
        this.f37a = 11;
        c3.m.d(obj);
        this.f39c = obj;
        this.f38b = new ArrayList();
    }

    public u(String str, no.nordicsemi.android.support.v18.scanner.b bVar, z2.e eVar) {
        this.f37a = 13;
        this.f39c = str;
        this.f38b = bVar;
    }

    public u(String str, Object[] objArr) {
        this.f37a = 20;
        s5.d.e(str, "query");
        this.f38b = str;
        this.f39c = objArr;
    }

    public u(androidx.room.p pVar) {
        this.f37a = 8;
        this.f38b = pVar;
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        s5.d.d(setNewSetFromMap, "newSetFromMap(IdentityHashMap())");
        this.f39c = setNewSetFromMap;
    }

    public u(com.airbnb.lottie.f0 f0Var) {
        this.f37a = 16;
        this.f38b = new e2.b();
        this.f39c = f0Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(String str) {
        this(str, (Object[]) null);
        this.f37a = 20;
        s5.d.e(str, "query");
    }

    public u(androidx.emoji2.text.u uVar, y4.f fVar, androidx.emoji2.text.d dVar) {
        this.f37a = 7;
        this.f38b = uVar;
        this.f39c = dVar;
    }

    public u(ArrayList arrayList, ArrayList arrayList2) {
        this.f37a = 15;
        int size = arrayList.size();
        this.f38b = new int[size];
        this.f39c = new float[size];
        for (int i3 = 0; i3 < size; i3++) {
            ((int[]) this.f38b)[i3] = ((Integer) arrayList.get(i3)).intValue();
            ((float[]) this.f39c)[i3] = ((Float) arrayList2.get(i3)).floatValue();
        }
    }

    public u(int i3, int i6) {
        this.f37a = 15;
        this.f38b = new int[]{i3, i6};
        this.f39c = new float[]{0.0f, 1.0f};
    }

    public u(EditText editText) {
        this.f37a = 29;
        this.f38b = editText;
        y0.i iVar = new y0.i(editText);
        this.f39c = iVar;
        editText.addTextChangedListener(iVar);
        if (y0.a.f10803b == null) {
            synchronized (y0.a.f10802a) {
                try {
                    if (y0.a.f10803b == null) {
                        y0.a aVar = new y0.a();
                        try {
                            y0.a.f10804c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, y0.a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        y0.a.f10803b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(y0.a.f10803b);
    }

    public u(int i3, int i6, int i7) {
        this.f37a = 15;
        this.f38b = new int[]{i3, i6, i7};
        this.f39c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public u(ViewPager viewPager) {
        this.f37a = 27;
        this.f39c = viewPager;
        this.f38b = new Rect();
    }

    public u(CardView cardView) {
        this.f37a = 23;
        this.f39c = cardView;
    }

    public u(h4.d dVar, h4.d dVar2) {
        this.f37a = 19;
        if (dVar.f8554a <= dVar2.f8554a) {
            this.f38b = dVar;
            this.f39c = dVar2;
            return;
        }
        throw new IllegalArgumentException();
    }

    public u(androidx.databinding.x xVar, int i3, ReferenceQueue referenceQueue) {
        this.f37a = 6;
        this.f39c = null;
        this.f38b = new androidx.databinding.y(xVar, i3, this, referenceQueue);
    }
}
