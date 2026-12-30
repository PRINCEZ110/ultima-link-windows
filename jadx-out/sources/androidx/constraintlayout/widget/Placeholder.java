package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.jieli.bluetooth.constant.Command;

/* JADX INFO: loaded from: classes.dex */
public class Placeholder extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f1245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1246c;

    public Placeholder(Context context) {
        super(context);
        this.f1244a = -1;
        this.f1245b = null;
        this.f1246c = 4;
        a(null);
    }

    public final void a(AttributeSet attributeSet) {
        super.setVisibility(this.f1246c);
        this.f1244a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f1393c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 0) {
                    this.f1244a = typedArrayObtainStyledAttributes.getResourceId(index, this.f1244a);
                } else if (index == 1) {
                    this.f1246c = typedArrayObtainStyledAttributes.getInt(index, this.f1246c);
                }
            }
        }
    }

    public View getContent() {
        return this.f1245b;
    }

    public int getEmptyVisibility() {
        return this.f1246c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, Command.CMD_RECEIVE_SPEECH_CANCEL, Command.CMD_RECEIVE_SPEECH_CANCEL, Command.CMD_RECEIVE_SPEECH_CANCEL);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i3) {
        View viewFindViewById;
        if (this.f1244a == i3) {
            return;
        }
        View view = this.f1245b;
        if (view != null) {
            view.setVisibility(0);
            ((c) this.f1245b.getLayoutParams()).f1257a0 = false;
            this.f1245b = null;
        }
        this.f1244a = i3;
        if (i3 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i3)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i3) {
        this.f1246c = i3;
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1244a = -1;
        this.f1245b = null;
        this.f1246c = 4;
        a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f1244a = -1;
        this.f1245b = null;
        this.f1246c = 4;
        a(attributeSet);
    }
}
