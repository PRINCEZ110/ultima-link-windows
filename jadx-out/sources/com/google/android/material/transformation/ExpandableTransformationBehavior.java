package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.c;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AnimatorSet f5077b;

    public ExpandableTransformationBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    public void s(View view, View view2, boolean z4, boolean z6) {
        AnimatorSet animatorSet = this.f5077b;
        boolean z7 = animatorSet != null;
        if (z7) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetT = t(view, view2, z4, z7);
        this.f5077b = animatorSetT;
        animatorSetT.addListener(new c(5, this));
        this.f5077b.start();
        if (z6) {
            return;
        }
        this.f5077b.end();
    }

    public abstract AnimatorSet t(View view, View view2, boolean z4, boolean z6);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
