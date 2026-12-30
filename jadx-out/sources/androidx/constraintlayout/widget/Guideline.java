package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {
    public Guideline(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int i3) {
        c cVar = (c) getLayoutParams();
        cVar.f1256a = i3;
        setLayoutParams(cVar);
    }

    public void setGuidelineEnd(int i3) {
        c cVar = (c) getLayoutParams();
        cVar.f1258b = i3;
        setLayoutParams(cVar);
    }

    public void setGuidelinePercent(float f) {
        c cVar = (c) getLayoutParams();
        cVar.f1260c = f;
        setLayoutParams(cVar);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        super.setVisibility(8);
    }
}
