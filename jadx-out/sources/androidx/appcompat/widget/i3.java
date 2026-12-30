package androidx.appcompat.widget;

import android.R;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f834e;

    public i3(View view) {
        this.f830a = (TextView) view.findViewById(R.id.text1);
        this.f831b = (TextView) view.findViewById(R.id.text2);
        this.f832c = (ImageView) view.findViewById(R.id.icon1);
        this.f833d = (ImageView) view.findViewById(R.id.icon2);
        this.f834e = (ImageView) view.findViewById(com.yscoco.kanha.R.id.edit_query);
    }
}
