package h4;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f8546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f8547b;

    public b() {
        Paint paint = new Paint();
        this.f8546a = paint;
        this.f8547b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // androidx.recyclerview.widget.a1
    public final void b(Canvas canvas, RecyclerView recyclerView) {
        float dimension = recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width);
        Paint paint = this.f8546a;
        paint.setStrokeWidth(dimension);
        for (d dVar : this.f8547b) {
            paint.setColor(e0.a.b(-65281, dVar.f8556c, -16776961));
            float f = dVar.f8555b;
            float fD = ((CarouselLayoutManager) recyclerView.getLayoutManager()).D();
            float f3 = dVar.f8555b;
            CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) recyclerView.getLayoutManager();
            canvas.drawLine(f, fD, f3, carouselLayoutManager.f2125o - carouselLayoutManager.A(), paint);
        }
    }
}
