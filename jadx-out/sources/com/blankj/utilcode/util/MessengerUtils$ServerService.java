package com.blankj.utilcode.util;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class MessengerUtils$ServerService extends Service {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f3138d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f3139a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.app.f f3140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Messenger f3141c;

    public MessengerUtils$ServerService() {
        androidx.appcompat.app.f fVar = new androidx.appcompat.app.f(this);
        this.f3140b = fVar;
        this.f3141c = new Messenger(fVar);
    }

    public final void a(Message message) {
        Message messageObtain = Message.obtain(message);
        for (Messenger messenger : this.f3139a.values()) {
            if (messenger != null) {
                try {
                    messenger.send(Message.obtain(messageObtain));
                } catch (RemoteException e7) {
                    e7.printStackTrace();
                }
            }
        }
        messageObtain.recycle();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f3141c.getBinder();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i3, int i6) {
        Bundle extras;
        String string;
        if (Build.VERSION.SDK_INT >= 26) {
            startForeground(1, j.a(i.f3186b));
        }
        if (intent != null && (extras = intent.getExtras()) != null) {
            Message messageObtain = Message.obtain(this.f3140b, 2);
            messageObtain.replyTo = this.f3141c;
            messageObtain.setData(extras);
            a(messageObtain);
            Bundle data = messageObtain.getData();
            if (data != null && (string = data.getString("MESSENGER_UTILS")) != null && f.f3184a.get(string) != null) {
                throw new ClassCastException();
            }
        }
        return 2;
    }
}
