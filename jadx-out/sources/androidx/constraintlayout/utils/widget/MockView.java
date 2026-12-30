package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.q;
import com.yscoco.lib.util.LicenseUtil;

/* JADX INFO: loaded from: classes.dex */
public class MockView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f1211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f1212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f1213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1215e;
    public String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f1216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1218i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1219j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1220k;

    public MockView(Context context) {
        super(context);
        this.f1211a = new Paint();
        this.f1212b = new Paint();
        this.f1213c = new Paint();
        this.f1214d = true;
        this.f1215e = true;
        this.f = null;
        this.f1216g = new Rect();
        this.f1217h = Color.argb(255, 0, 0, 0);
        this.f1218i = Color.argb(255, LicenseUtil.VALIDATE_SUCCESS, LicenseUtil.VALIDATE_SUCCESS, LicenseUtil.VALIDATE_SUCCESS);
        this.f1219j = Color.argb(255, 50, 50, 50);
        this.f1220k = 4;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f1397h);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 1) {
                    this.f = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == 4) {
                    this.f1214d = typedArrayObtainStyledAttributes.getBoolean(index, this.f1214d);
                } else if (index == 0) {
                    this.f1217h = typedArrayObtainStyledAttributes.getColor(index, this.f1217h);
                } else if (index == 2) {
                    this.f1219j = typedArrayObtainStyledAttributes.getColor(index, this.f1219j);
                } else if (index == 3) {
                    this.f1218i = typedArrayObtainStyledAttributes.getColor(index, this.f1218i);
                } else if (index == 5) {
                    this.f1215e = typedArrayObtainStyledAttributes.getBoolean(index, this.f1215e);
                }
            }
        }
        if (this.f == null) {
            try {
                this.f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        int i6 = this.f1217h;
        Paint paint = this.f1211a;
        paint.setColor(i6);
        paint.setAntiAlias(true);
        int i7 = this.f1218i;
        Paint paint2 = this.f1212b;
        paint2.setColor(i7);
        paint2.setAntiAlias(true);
        this.f1213c.setColor(this.f1219j);
        this.f1220k = Math.round((getResources().getDisplayMetrics().xdpi / 160.0f) * this.f1220k);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f1214d) {
            width--;
            height--;
            float f = width;
            float f3 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f, f3, this.f1211a);
            canvas2.drawLine(0.0f, f3, f, 0.0f, this.f1211a);
            canvas2.drawLine(0.0f, 0.0f, f, 0.0f, this.f1211a);
            canvas2.drawLine(f, 0.0f, f, f3, this.f1211a);
            canvas2.drawLine(f, f3, 0.0f, f3, this.f1211a);
            canvas2.drawLine(0.0f, f3, 0.0f, 0.0f, this.f1211a);
        } else {
            canvas2 = canvas;
        }
        String str = this.f;
        if (str == null || !this.f1215e) {
            return;
        }
        int length = str.length();
        Paint paint = this.f1212b;
        Rect rect = this.f1216g;
        paint.getTextBounds(str, 0, length, rect);
        float fWidth = (width - rect.width()) / 2.0f;
        float fHeight = ((height - rect.height()) / 2.0f) + rect.height();
        rect.offset((int) fWidth, (int) fHeight);
        int i3 = rect.left;
        int i6 = this.f1220k;
        rect.set(i3 - i6, rect.top - i6, rect.right + i6, rect.bottom + i6);
        canvas2.drawRect(rect, this.f1213c);
        canvas2.drawText(this.f, fWidth, fHeight, paint);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1211a = new Paint();
        this.f1212b = new Paint();
        this.f1213c = new Paint();
        this.f1214d = true;
        this.f1215e = true;
        this.f = null;
        this.f1216g = new Rect();
        this.f1217h = Color.argb(255, 0, 0, 0);
        this.f1218i = Color.argb(255, LicenseUtil.VALIDATE_SUCCESS, LicenseUtil.VALIDATE_SUCCESS, LicenseUtil.VALIDATE_SUCCESS);
        this.f1219j = Color.argb(255, 50, 50, 50);
        this.f1220k = 4;
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f1211a = new Paint();
        this.f1212b = new Paint();
        this.f1213c = new Paint();
        this.f1214d = true;
        this.f1215e = true;
        this.f = null;
        this.f1216g = new Rect();
        this.f1217h = Color.argb(255, 0, 0, 0);
        this.f1218i = Color.argb(255, LicenseUtil.VALIDATE_SUCCESS, LicenseUtil.VALIDATE_SUCCESS, LicenseUtil.VALIDATE_SUCCESS);
        this.f1219j = Color.argb(255, 50, 50, 50);
        this.f1220k = 4;
        a(context, attributeSet);
    }
}
