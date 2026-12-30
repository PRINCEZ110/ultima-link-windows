package y4;

import android.content.Context;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.n0;
import androidx.lifecycle.q0;
import com.google.android.gms.internal.location.zzee;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.material.internal.f0;
import com.google.android.material.internal.g0;
import com.yscoco.ysappsystemlib.model.HttpCallback;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.WeakHashMap;
import n0.a1;
import n0.g2;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public class f implements HttpCallback, androidx.databinding.e, q0, a3.h, d1.d, f0, g5.f, v2.c, u1.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ f f10913b = new f(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10914a;

    public /* synthetic */ f(int i3) {
        this.f10914a = i3;
    }

    public static String i(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    public static a2.a j(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new a2.a(httpURLConnection);
    }

    public static Path n(float f, float f3, float f7, float f8) {
        Path path = new Path();
        path.moveTo(f, f3);
        path.lineTo(f7, f8);
        return path;
    }

    public static boolean p(y0.b bVar, Editable editable, int i3, int i6, boolean z4) {
        int iMin;
        if (editable != null && i3 >= 0 && i6 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z4) {
                    int iMax = Math.max(i3, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z6 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z6) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z6) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z6 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i6, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z7 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z7) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z7) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z7 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i3, 0);
                    iMin = Math.min(selectionEnd + i6, editable.length());
                }
                androidx.emoji2.text.x[] xVarArr = (androidx.emoji2.text.x[]) editable.getSpans(selectionStart, iMin, androidx.emoji2.text.x.class);
                if (xVarArr != null && xVarArr.length > 0) {
                    for (androidx.emoji2.text.x xVar : xVarArr) {
                        int spanStart = editable.getSpanStart(xVar);
                        int spanEnd = editable.getSpanEnd(xVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    bVar.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    bVar.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.lifecycle.q0
    public n0 a(Class cls) {
        return new c1.b();
    }

    @Override // a3.h
    public void accept(Object obj, Object obj2) {
        y3.c cVar = (y3.c) obj2;
        com.google.android.gms.internal.location.g gVar = (com.google.android.gms.internal.location.g) obj;
        LastLocationRequest lastLocationRequest = new LastLocationRequest(Long.MAX_VALUE, 0, false, null);
        if (gVar.v(s3.b.f10130b)) {
            com.google.android.gms.internal.location.l lVar = (com.google.android.gms.internal.location.l) gVar.o();
            zzee zzeeVar = new zzee(4, null, new com.google.android.gms.internal.location.f(cVar), null, null);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(lVar.f3564c);
            int i3 = com.google.android.gms.internal.location.e.f3568a;
            parcelObtain.writeInt(1);
            lastLocationRequest.writeToParcel(parcelObtain, 0);
            parcelObtain.writeInt(1);
            zzeeVar.writeToParcel(parcelObtain, 0);
            lVar.g(parcelObtain, 90);
            return;
        }
        if (gVar.v(s3.b.f10129a)) {
            com.google.android.gms.internal.location.l lVar2 = (com.google.android.gms.internal.location.l) gVar.o();
            com.google.android.gms.internal.location.f fVar = new com.google.android.gms.internal.location.f(cVar);
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain2.writeInterfaceToken(lVar2.f3564c);
            int i6 = com.google.android.gms.internal.location.e.f3568a;
            parcelObtain2.writeInt(1);
            lastLocationRequest.writeToParcel(parcelObtain2, 0);
            parcelObtain2.writeStrongBinder(fVar);
            lVar2.g(parcelObtain2, 82);
            return;
        }
        com.google.android.gms.internal.location.l lVar3 = (com.google.android.gms.internal.location.l) gVar.o();
        Parcel parcelObtain3 = Parcel.obtain();
        parcelObtain3.writeInterfaceToken(lVar3.f3564c);
        Parcel parcelObtain4 = Parcel.obtain();
        try {
            try {
                lVar3.f3563b.transact(7, parcelObtain3, parcelObtain4, 0);
                parcelObtain4.readException();
                parcelObtain3.recycle();
                Parcelable.Creator creator = Location.CREATOR;
                int i7 = com.google.android.gms.internal.location.e.f3568a;
                Parcelable parcelable = parcelObtain4.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcelObtain4);
                parcelObtain4.recycle();
                cVar.f10894a.e((Location) parcelable);
            } catch (RuntimeException e7) {
                parcelObtain4.recycle();
                throw e7;
            }
        } catch (Throwable th) {
            parcelObtain3.recycle();
            throw th;
        }
    }

    @Override // androidx.databinding.e
    public androidx.databinding.y b(androidx.databinding.x xVar, int i3, ReferenceQueue referenceQueue) {
        switch (this.f10914a) {
            case 5:
                return (androidx.databinding.y) new a2.b(xVar, i3, referenceQueue).f65b;
            default:
                return (androidx.databinding.y) new a0.u(xVar, i3, referenceQueue).f38b;
        }
    }

    @Override // u1.b
    public float c() {
        return 1.0f;
    }

    @Override // u1.b
    public boolean e(float f) {
        throw new IllegalStateException("not implemented");
    }

    @Override // u1.b
    public float f() {
        return 0.0f;
    }

    @Override // u1.b
    public e2.a g() {
        throw new IllegalStateException("not implemented");
    }

    @Override // u1.b
    public boolean h(float f) {
        return false;
    }

    @Override // u1.b
    public boolean isEmpty() {
        return true;
    }

    public boolean k() {
        return this instanceof g;
    }

    public void l(float f, float f3, float f7, z zVar) {
        zVar.d(f, 0.0f);
    }

    @Override // v2.c
    public String m(Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        return a3.n.e(iIntValue, iIntValue < 10 ? "0" : "");
    }

    @Override // d1.d
    public void o() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // com.yscoco.ysappsystemlib.model.HttpCallback
    public void onFailure(int i3, String str) {
        if (i3 == 2004) {
            com.blankj.utilcode.util.p.f3196a.post(new a.a(0));
        }
    }

    @Override // com.yscoco.ysappsystemlib.model.HttpCallback
    public void onSuccess(Object obj) {
        int i3 = com.blankj.utilcode.util.s.f3200a;
        com.blankj.utilcode.util.l.a("ysapp").f3192a.edit().putLong("appCheckTime", System.currentTimeMillis()).apply();
    }

    @Override // d1.d
    public void q(int i3, Object obj) {
        String str;
        switch (i3) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    public boolean r(CharSequence charSequence) {
        return false;
    }

    public o3.c s(Context context, String str, o3.b bVar) {
        o3.c cVar = new o3.c();
        cVar.f9396a = 0;
        cVar.f9397b = 0;
        cVar.f9398c = 0;
        int iD = bVar.d(context, str, true);
        cVar.f9397b = iD;
        if (iD != 0) {
            cVar.f9398c = 1;
            return cVar;
        }
        int iC = bVar.c(context, str);
        cVar.f9396a = iC;
        if (iC != 0) {
            cVar.f9398c = -1;
        }
        return cVar;
    }

    @Override // com.google.android.material.internal.f0
    public g2 t(View view, g2 g2Var, g0 g0Var) {
        g0Var.f4512d = g2Var.a() + g0Var.f4512d;
        WeakHashMap weakHashMap = a1.f9068a;
        boolean z4 = j0.d(view) == 1;
        int iB = g2Var.b();
        int iC = g2Var.c();
        int i3 = g0Var.f4509a + (z4 ? iC : iB);
        g0Var.f4509a = i3;
        int i6 = g0Var.f4511c;
        if (!z4) {
            iB = iC;
        }
        int i7 = i6 + iB;
        g0Var.f4511c = i7;
        j0.k(view, i3, g0Var.f4510b, i7, g0Var.f4512d);
        return g2Var;
    }

    public void u(float f, a0.u uVar) {
        o.a aVar = (o.a) ((Drawable) uVar.f38b);
        CardView cardView = (CardView) uVar.f39c;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f != aVar.f9353e || aVar.f != useCompatPadding || aVar.f9354g != preventCornerOverlap) {
            aVar.f9353e = f;
            aVar.f = useCompatPadding;
            aVar.f9354g = preventCornerOverlap;
            aVar.b(null);
            aVar.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            uVar.y(0, 0, 0, 0);
            return;
        }
        o.a aVar2 = (o.a) ((Drawable) uVar.f38b);
        float f3 = aVar2.f9353e;
        float f7 = aVar2.f9349a;
        int iCeil = (int) Math.ceil(o.b.a(f3, f7, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(o.b.b(f3, f7, cardView.getPreventCornerOverlap()));
        uVar.y(iCeil, iCeil2, iCeil, iCeil2);
    }

    public f(r2.j jVar) {
        this.f10914a = 22;
    }
}
