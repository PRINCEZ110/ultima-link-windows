package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f1466c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f1467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f1468b;

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.f1467a);
        removeCallbacks(this.f1468b);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1467a);
        removeCallbacks(this.f1468b);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.core.widget.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.core.widget.d] */
    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        final int i3 = 0;
        this.f1467a = new Runnable(this) { // from class: androidx.core.widget.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ContentLoadingProgressBar f1503b;

            {
                this.f1503b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i6 = i3;
                ContentLoadingProgressBar contentLoadingProgressBar = this.f1503b;
                switch (i6) {
                    case 0:
                        int i7 = ContentLoadingProgressBar.f1466c;
                        contentLoadingProgressBar.setVisibility(8);
                        break;
                    default:
                        int i8 = ContentLoadingProgressBar.f1466c;
                        contentLoadingProgressBar.getClass();
                        System.currentTimeMillis();
                        contentLoadingProgressBar.setVisibility(0);
                        break;
                }
            }
        };
        final int i6 = 1;
        this.f1468b = new Runnable(this) { // from class: androidx.core.widget.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ContentLoadingProgressBar f1503b;

            {
                this.f1503b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i7 = i6;
                ContentLoadingProgressBar contentLoadingProgressBar = this.f1503b;
                switch (i7) {
                    case 0:
                        int i8 = ContentLoadingProgressBar.f1466c;
                        contentLoadingProgressBar.setVisibility(8);
                        break;
                    default:
                        int i9 = ContentLoadingProgressBar.f1466c;
                        contentLoadingProgressBar.getClass();
                        System.currentTimeMillis();
                        contentLoadingProgressBar.setVisibility(0);
                        break;
                }
            }
        };
    }
}
