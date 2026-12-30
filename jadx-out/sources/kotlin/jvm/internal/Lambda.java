package kotlin.jvm.internal;

import java.io.Serializable;
import s5.d;
import s5.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class Lambda<R> implements Serializable {
    private final int arity;

    public Lambda(int i3) {
        this.arity = i3;
    }

    public final String toString() {
        e.f10145a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        d.d(string, "renderLambdaToString(this)");
        return string;
    }
}
