package n0;

import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f9105a;

    public j(i iVar) {
        this.f9105a = iVar;
    }

    public final ContentInfo a() {
        ContentInfo contentInfoC = this.f9105a.c();
        Objects.requireNonNull(contentInfoC);
        return contentInfoC;
    }

    public final String toString() {
        return this.f9105a.toString();
    }
}
