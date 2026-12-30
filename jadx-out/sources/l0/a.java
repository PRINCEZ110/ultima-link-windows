package l0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f8909e = new byte[1792];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f8910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f8913d;

    static {
        for (int i3 = 0; i3 < 1792; i3++) {
            f8909e[i3] = Character.getDirectionality(i3);
        }
    }

    public a(CharSequence charSequence) {
        this.f8910a = charSequence;
        this.f8911b = charSequence.length();
    }

    public final byte a() {
        int i3 = this.f8912c - 1;
        CharSequence charSequence = this.f8910a;
        char cCharAt = charSequence.charAt(i3);
        this.f8913d = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(charSequence, this.f8912c);
            this.f8912c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.f8912c--;
        char c2 = this.f8913d;
        return c2 < 1792 ? f8909e[c2] : Character.getDirectionality(c2);
    }
}
