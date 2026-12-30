package d1;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f8290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f8291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f8292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f8293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8294e;
    public boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b[] f8295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f8296h;

    public a(AssetManager assetManager, Executor executor, d dVar, String str, File file) {
        this.f8290a = executor;
        this.f8291b = dVar;
        this.f8294e = str;
        this.f8293d = file;
        int i3 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i3 <= 33) {
            switch (i3) {
                case 24:
                case 25:
                    bArr = e.f;
                    break;
                case 26:
                    bArr = e.f8310e;
                    break;
                case 27:
                    bArr = e.f8309d;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = e.f8308c;
                    break;
                case 31:
                case 32:
                case 33:
                    bArr = e.f8307b;
                    break;
            }
        }
        this.f8292c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e7) {
            String message = e7.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.f8291b.o();
            return null;
        }
    }

    public final void b(int i3, Serializable serializable) {
        this.f8290a.execute(new com.jieli.bluetooth.impl.rcsp.task.d(this, i3, serializable, 3));
    }
}
