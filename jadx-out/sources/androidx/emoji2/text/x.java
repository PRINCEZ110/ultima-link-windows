package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class x extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f1634b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f1633a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1635c = 1.0f;

    public x(p pVar) {
        no.nordicsemi.android.support.v18.scanner.b.h(pVar, "metadata cannot be null");
        this.f1634b = pVar;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i6, float f, int i7, int i8, int i9, Paint paint) {
        k.a().getClass();
        p pVar = this.f1634b;
        u uVar = pVar.f1607b;
        Typeface typeface = (Typeface) uVar.f1628d;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        canvas.drawText((char[]) uVar.f1626b, pVar.f1606a * 2, 2, f, i8, paint);
        paint.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i3, int i6, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f1633a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        p pVar = this.f1634b;
        x0.a aVarB = pVar.b();
        int iA = aVarB.a(14);
        this.f1635c = fAbs / (iA != 0 ? ((ByteBuffer) aVarB.f9094d).getShort(iA + aVarB.f9091a) : (short) 0);
        x0.a aVarB2 = pVar.b();
        int iA2 = aVarB2.a(14);
        if (iA2 != 0) {
            ((ByteBuffer) aVarB2.f9094d).getShort(iA2 + aVarB2.f9091a);
        }
        x0.a aVarB3 = pVar.b();
        int iA3 = aVarB3.a(12);
        short s4 = (short) ((iA3 != 0 ? ((ByteBuffer) aVarB3.f9094d).getShort(iA3 + aVarB3.f9091a) : (short) 0) * this.f1635c);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s4;
    }
}
