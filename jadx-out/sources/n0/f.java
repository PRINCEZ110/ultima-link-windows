package n0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class f implements g, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9088a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9089b;

    public f(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.f9089b = contentInfo;
    }

    @Override // n0.i
    public ClipData a() {
        return ((ContentInfo) this.f9089b).getClip();
    }

    @Override // n0.i
    public int b() {
        return ((ContentInfo) this.f9089b).getFlags();
    }

    @Override // n0.g
    public j build() {
        return new j(new f(((ContentInfo.Builder) this.f9089b).build()));
    }

    @Override // n0.i
    public ContentInfo c() {
        return (ContentInfo) this.f9089b;
    }

    @Override // n0.g
    public void d(Uri uri) {
        ((ContentInfo.Builder) this.f9089b).setLinkUri(uri);
    }

    @Override // n0.i
    public int e() {
        return ((ContentInfo) this.f9089b).getSource();
    }

    @Override // n0.g
    public void f(int i3) {
        ((ContentInfo.Builder) this.f9089b).setFlags(i3);
    }

    @Override // n0.g
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f9089b).setExtras(bundle);
    }

    public String toString() {
        switch (this.f9088a) {
            case 1:
                return "ContentInfoCompat{" + ((ContentInfo) this.f9089b) + "}";
            default:
                return super.toString();
        }
    }

    public f(ClipData clipData, int i3) {
        this.f9089b = e.a(clipData, i3);
    }
}
