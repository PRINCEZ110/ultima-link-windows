package a5;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i3 = message.what;
        if (i3 == 0) {
            message.obj.getClass();
            throw new ClassCastException();
        }
        if (i3 != 1) {
            return false;
        }
        message.obj.getClass();
        throw new ClassCastException();
    }
}
