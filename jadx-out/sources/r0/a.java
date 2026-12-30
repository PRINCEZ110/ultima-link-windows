package r0;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
import androidx.appcompat.widget.j3;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j3 f9960a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(j3 j3Var) {
        super(new Handler());
        this.f9960a = j3Var;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return true;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z4) {
        Cursor cursor;
        j3 j3Var = this.f9960a;
        if (!j3Var.f9962b || (cursor = j3Var.f9963c) == null || cursor.isClosed()) {
            return;
        }
        j3Var.f9961a = j3Var.f9963c.requery();
    }
}
