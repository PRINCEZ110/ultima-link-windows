package y0;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import androidx.emoji2.text.k;

/* JADX INFO: loaded from: classes.dex */
public final class g extends u3.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final f f10816n;

    public g(TextView textView) {
        this.f10816n = new f(textView);
    }

    @Override // u3.f
    public final boolean F() {
        return this.f10816n.f10815p;
    }

    @Override // u3.f
    public final void P(boolean z4) {
        if (k.f1589j != null) {
            this.f10816n.P(z4);
        }
    }

    @Override // u3.f
    public final void Q(boolean z4) {
        f fVar = this.f10816n;
        if (k.f1589j != null) {
            fVar.Q(z4);
        } else {
            fVar.f10815p = z4;
        }
    }

    @Override // u3.f
    public final TransformationMethod Y(TransformationMethod transformationMethod) {
        return !(k.f1589j != null) ? transformationMethod : this.f10816n.Y(transformationMethod);
    }

    @Override // u3.f
    public final InputFilter[] v(InputFilter[] inputFilterArr) {
        return !(k.f1589j != null) ? inputFilterArr : this.f10816n.v(inputFilterArr);
    }
}
