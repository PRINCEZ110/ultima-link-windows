package g2;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Appendable f8481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8482b = true;

    public a(Appendable appendable) {
        this.f8481a = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c2) throws IOException {
        boolean z4 = this.f8482b;
        Appendable appendable = this.f8481a;
        if (z4) {
            this.f8482b = false;
            appendable.append("  ");
        }
        this.f8482b = c2 == '\n';
        appendable.append(c2);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i3, int i6) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z4 = this.f8482b;
        Appendable appendable = this.f8481a;
        boolean z6 = false;
        if (z4) {
            this.f8482b = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i6 - 1) == '\n') {
            z6 = true;
        }
        this.f8482b = z6;
        appendable.append(charSequence, i3, i6);
        return this;
    }
}
