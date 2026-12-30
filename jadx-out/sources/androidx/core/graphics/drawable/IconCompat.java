package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import f0.d;
import f0.f;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f1456k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1458b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f1465j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1457a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f1459c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f1460d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1461e = 0;
    public int f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f1462g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f1463h = f1456k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1464i = null;

    public static Bitmap a(Bitmap bitmap) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f = iMin * 0.5f;
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f, f, 0.9166667f * f, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat b(int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat();
        iconCompat.f1459c = null;
        iconCompat.f1460d = null;
        iconCompat.f = 0;
        iconCompat.f1462g = null;
        iconCompat.f1463h = f1456k;
        iconCompat.f1464i = null;
        iconCompat.f1457a = 2;
        iconCompat.f1461e = i3;
        iconCompat.f1458b = "";
        iconCompat.f1465j = "";
        return iconCompat;
    }

    public final int c() {
        int i3 = this.f1457a;
        if (i3 != -1) {
            if (i3 == 2) {
                return this.f1461e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        int i6 = Build.VERSION.SDK_INT;
        Object obj = this.f1458b;
        if (i6 >= 28) {
            return f.a(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e7) {
            Log.e("IconCompat", "Unable to get icon resource", e7);
            return 0;
        } catch (NoSuchMethodException e8) {
            Log.e("IconCompat", "Unable to get icon resource", e8);
            return 0;
        } catch (InvocationTargetException e9) {
            Log.e("IconCompat", "Unable to get icon resource", e9);
            return 0;
        }
    }

    public final Uri d() {
        int i3 = this.f1457a;
        if (i3 == -1) {
            return d.a(this.f1458b);
        }
        if (i3 == 4 || i3 == 6) {
            return Uri.parse((String) this.f1458b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public final String toString() {
        String str;
        if (this.f1457a == -1) {
            return String.valueOf(this.f1458b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f1457a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f1457a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1458b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f1458b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f1465j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f1461e);
                if (this.f != 0) {
                    sb.append(" off=");
                    sb.append(this.f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f1458b);
                break;
        }
        if (this.f1462g != null) {
            sb.append(" tint=");
            sb.append(this.f1462g);
        }
        if (this.f1463h != f1456k) {
            sb.append(" mode=");
            sb.append(this.f1463h);
        }
        sb.append(")");
        return sb.toString();
    }
}
