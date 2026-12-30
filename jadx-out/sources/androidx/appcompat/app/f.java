package androidx.appcompat.app;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.blankj.utilcode.util.MessengerUtils$ServerService;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f296a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f297b;

    public /* synthetic */ f() {
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        String string;
        switch (this.f296a) {
            case 0:
                int i3 = message.what;
                if (i3 == -3 || i3 == -2 || i3 == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.f297b).get(), message.what);
                    return;
                } else {
                    if (i3 != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            default:
                MessengerUtils$ServerService messengerUtils$ServerService = (MessengerUtils$ServerService) this.f297b;
                ConcurrentHashMap concurrentHashMap = messengerUtils$ServerService.f3139a;
                int i6 = message.what;
                if (i6 == 0) {
                    concurrentHashMap.put(Integer.valueOf(message.arg1), message.replyTo);
                    return;
                }
                if (i6 == 1) {
                    concurrentHashMap.remove(Integer.valueOf(message.arg1));
                    return;
                }
                if (i6 != 2) {
                    super.handleMessage(message);
                    return;
                }
                int i7 = MessengerUtils$ServerService.f3138d;
                messengerUtils$ServerService.a(message);
                Bundle data = message.getData();
                if (data != null && (string = data.getString("MESSENGER_UTILS")) != null && com.blankj.utilcode.util.f.f3184a.get(string) != null) {
                    throw new ClassCastException();
                }
                return;
        }
    }

    public f(MessengerUtils$ServerService messengerUtils$ServerService) {
        this.f297b = messengerUtils$ServerService;
    }
}
