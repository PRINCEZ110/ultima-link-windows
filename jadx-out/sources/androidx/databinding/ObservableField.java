package androidx.databinding;

import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class ObservableField<T> extends b implements Serializable {
    static final long serialVersionUID = 1;
    private T mValue;

    /* JADX WARN: Multi-variable type inference failed */
    public ObservableField(Parcelable parcelable) {
        this.mValue = parcelable;
    }

    public final Object a() {
        return this.mValue;
    }
}
