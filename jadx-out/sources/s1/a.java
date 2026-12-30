package s1;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import d2.f;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Paint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10127a;

    @Override // android.graphics.Paint
    public void setAlpha(int i3) {
        switch (this.f10127a) {
            case 0:
                if (Build.VERSION.SDK_INT >= 30) {
                    PointF pointF = f.f8336a;
                    super.setAlpha(Math.max(0, Math.min(255, i3)));
                } else {
                    int color = getColor();
                    PointF pointF2 = f.f8336a;
                    setColor((Math.max(0, Math.min(255, i3)) << 24) | (color & 16777215));
                }
                break;
            default:
                super.setAlpha(i3);
                break;
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
        switch (this.f10127a) {
            case 0:
                break;
            default:
                super.setTextLocales(localeList);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i3, int i6) {
        super(i3);
        this.f10127a = i6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(PorterDuff.Mode mode) {
        super(1);
        this.f10127a = 0;
        setXfermode(new PorterDuffXfermode(mode));
    }

    private final void a(LocaleList localeList) {
    }
}
