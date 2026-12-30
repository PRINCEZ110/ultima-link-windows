package kotlinx.coroutines;

import a3.n;
import java.util.concurrent.CancellationException;
import s5.d;

/* JADX INFO: loaded from: classes.dex */
public final class JobCancellationException extends CancellationException {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof JobCancellationException)) {
            return false;
        }
        JobCancellationException jobCancellationException = (JobCancellationException) obj;
        return d.a(jobCancellationException.getMessage(), getMessage()) && d.a(jobCancellationException.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        d.b(getMessage());
        throw null;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return n.m(new StringBuilder(), super.toString(), "; job=null");
    }
}
