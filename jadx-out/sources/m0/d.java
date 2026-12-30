package m0;

import com.jieli.bluetooth.constant.GattError;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f8953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8954c;

    public d(int i3) {
        this.f8952a = 0;
        if (i3 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f8953b = new Object[i3];
    }

    public Object a() {
        switch (this.f8952a) {
            case 0:
                int i3 = this.f8954c;
                if (i3 <= 0) {
                    return null;
                }
                int i6 = i3 - 1;
                Object[] objArr = this.f8953b;
                Object obj = objArr[i6];
                objArr[i6] = null;
                this.f8954c = i3 - 1;
                return obj;
            default:
                int i7 = this.f8954c;
                if (i7 <= 0) {
                    return null;
                }
                int i8 = i7 - 1;
                Object[] objArr2 = this.f8953b;
                Object obj2 = objArr2[i8];
                objArr2[i8] = null;
                this.f8954c = i7 - 1;
                return obj2;
        }
    }

    public void b(t.c cVar) {
        int i3 = this.f8954c;
        Object[] objArr = this.f8953b;
        if (i3 < objArr.length) {
            objArr[i3] = cVar;
            this.f8954c = i3 + 1;
        }
    }

    public boolean c(Object obj) {
        int i3 = 0;
        while (true) {
            int i6 = this.f8954c;
            Object[] objArr = this.f8953b;
            if (i3 >= i6) {
                if (i6 >= objArr.length) {
                    return false;
                }
                objArr[i6] = obj;
                this.f8954c = i6 + 1;
                return true;
            }
            if (objArr[i3] == obj) {
                throw new IllegalStateException("Already in the pool!");
            }
            i3++;
        }
    }

    public d() {
        this.f8952a = 1;
        this.f8953b = new Object[GattError.GATT_CONN_CANCEL];
    }
}
