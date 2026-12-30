package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a0 f1759e;

    /* JADX WARN: Code duplicated, block: B:64:0x00c9 A[Catch: RuntimeException -> 0x00cf, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x00cf, blocks: (B:62:0x00c3, B:64:0x00c9), top: B:75:0x00c3 }] */
    public final a0 c(Context context) {
        int enterAnim;
        a0 a0Var;
        Animator animatorLoadAnimator;
        int i3;
        if (this.f1758d) {
            return this.f1759e;
        }
        n1 n1Var = this.f1761a;
        Fragment fragment = n1Var.f1802c;
        boolean z4 = n1Var.f1800a == SpecialEffectsController$Operation$State.f1685b;
        boolean z6 = this.f1757c;
        int nextTransition = fragment.getNextTransition();
        if (z6) {
            enterAnim = z4 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim();
        } else {
            enterAnim = z4 ? fragment.getEnterAnim() : fragment.getExitAnim();
        }
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        a0 a0Var2 = null;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            fragment.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z4, enterAnim);
            if (animationOnCreateAnimation != null) {
                a0Var2 = new a0(animationOnCreateAnimation);
            } else {
                Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z4, enterAnim);
                if (animatorOnCreateAnimator != null) {
                    a0Var2 = new a0(animatorOnCreateAnimator);
                } else {
                    if (enterAnim == 0 && nextTransition != 0) {
                        if (nextTransition == 4097) {
                            i3 = z4 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                        } else if (nextTransition == 4099) {
                            i3 = z4 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                        } else if (nextTransition != 8194) {
                            i3 = -1;
                        } else {
                            i3 = z4 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                        }
                        enterAnim = i3;
                    }
                    if (enterAnim != 0) {
                        boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(enterAnim));
                        if (zEquals) {
                            try {
                                Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, enterAnim);
                                if (animationLoadAnimation != null) {
                                    a0Var = new a0(animationLoadAnimation);
                                    a0Var2 = a0Var;
                                }
                            } catch (Resources.NotFoundException e7) {
                                throw e7;
                            } catch (RuntimeException unused) {
                                try {
                                    animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                    if (animatorLoadAnimator != null) {
                                        a0Var = new a0(animatorLoadAnimator);
                                        a0Var2 = a0Var;
                                    }
                                } catch (RuntimeException e8) {
                                    if (zEquals) {
                                        throw e8;
                                    }
                                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, enterAnim);
                                    if (animationLoadAnimation2 != null) {
                                        a0Var2 = new a0(animationLoadAnimation2);
                                    }
                                }
                            }
                        } else {
                            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                            if (animatorLoadAnimator != null) {
                                a0Var = new a0(animatorLoadAnimator);
                                a0Var2 = a0Var;
                            }
                        }
                    }
                }
            }
        }
        this.f1759e = a0Var2;
        this.f1758d = true;
        return a0Var2;
    }
}
