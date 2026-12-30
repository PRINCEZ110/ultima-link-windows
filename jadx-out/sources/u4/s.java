package u4;

/* JADX INFO: loaded from: classes.dex */
public final class s extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10604i;

    @Override // u4.d
    public final void a() {
        if (this.f10602g == 0) {
            if (this.f10539b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.f10540c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
