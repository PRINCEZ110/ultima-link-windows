package androidx.databinding;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements k {
    private transient r mCallbacks;

    @Override // androidx.databinding.k
    public void addOnPropertyChangedCallback(j jVar) {
        synchronized (this) {
            try {
                if (this.mCallbacks == null) {
                    this.mCallbacks = new r(r.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mCallbacks.a(jVar);
    }

    public void notifyChange() {
        synchronized (this) {
            try {
                r rVar = this.mCallbacks;
                if (rVar == null) {
                    return;
                }
                rVar.c(this, 0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void notifyPropertyChanged(int i3) {
        synchronized (this) {
            try {
                r rVar = this.mCallbacks;
                if (rVar == null) {
                    return;
                }
                rVar.c(this, i3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.k
    public void removeOnPropertyChangedCallback(j jVar) {
        synchronized (this) {
            try {
                r rVar = this.mCallbacks;
                if (rVar == null) {
                    return;
                }
                rVar.f(jVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
