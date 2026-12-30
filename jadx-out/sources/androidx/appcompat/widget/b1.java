package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends a2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatTextView f731d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(AppCompatTextView appCompatTextView) {
        super(4, appCompatTextView);
        this.f731d = appCompatTextView;
    }

    @Override // a2.c, androidx.appcompat.widget.a1
    public final void d(int i3) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i3);
    }

    @Override // a2.c, androidx.appcompat.widget.a1
    public final void l(int i3) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i3);
    }
}
