package y0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class f extends u3.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextView f10813n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final d f10814o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10815p = true;

    public f(TextView textView) {
        this.f10813n = textView;
        this.f10814o = new d(textView);
    }

    @Override // u3.f
    public final boolean F() {
        return this.f10815p;
    }

    @Override // u3.f
    public final void P(boolean z4) {
        if (z4) {
            TextView textView = this.f10813n;
            textView.setTransformationMethod(Y(textView.getTransformationMethod()));
        }
    }

    @Override // u3.f
    public final void Q(boolean z4) {
        this.f10815p = z4;
        TextView textView = this.f10813n;
        textView.setTransformationMethod(Y(textView.getTransformationMethod()));
        textView.setFilters(v(textView.getFilters()));
    }

    @Override // u3.f
    public final TransformationMethod Y(TransformationMethod transformationMethod) {
        if (this.f10815p) {
            return ((transformationMethod instanceof j) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new j(transformationMethod);
        }
        return transformationMethod instanceof j ? ((j) transformationMethod).f10821a : transformationMethod;
    }

    @Override // u3.f
    public final InputFilter[] v(InputFilter[] inputFilterArr) {
        if (!this.f10815p) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i3 = 0; i3 < inputFilterArr.length; i3++) {
                InputFilter inputFilter = inputFilterArr[i3];
                if (inputFilter instanceof d) {
                    sparseArray.put(i3, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                if (sparseArray.indexOfKey(i7) < 0) {
                    inputFilterArr2[i6] = inputFilterArr[i7];
                    i6++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i8 = 0;
        while (true) {
            d dVar = this.f10814o;
            if (i8 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = dVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i8] == dVar) {
                return inputFilterArr;
            }
            i8++;
        }
    }
}
