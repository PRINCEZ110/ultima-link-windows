package com.airbnb.lottie;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class LottieDrawable$OnVisibleAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LottieDrawable$OnVisibleAction f2958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LottieDrawable$OnVisibleAction f2959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LottieDrawable$OnVisibleAction f2960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ LottieDrawable$OnVisibleAction[] f2961d;

    static {
        LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = new LottieDrawable$OnVisibleAction("NONE", 0);
        f2958a = lottieDrawable$OnVisibleAction;
        LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction2 = new LottieDrawable$OnVisibleAction("PLAY", 1);
        f2959b = lottieDrawable$OnVisibleAction2;
        LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction3 = new LottieDrawable$OnVisibleAction("RESUME", 2);
        f2960c = lottieDrawable$OnVisibleAction3;
        f2961d = new LottieDrawable$OnVisibleAction[]{lottieDrawable$OnVisibleAction, lottieDrawable$OnVisibleAction2, lottieDrawable$OnVisibleAction3};
    }

    public static LottieDrawable$OnVisibleAction valueOf(String str) {
        return (LottieDrawable$OnVisibleAction) Enum.valueOf(LottieDrawable$OnVisibleAction.class, str);
    }

    public static LottieDrawable$OnVisibleAction[] values() {
        return (LottieDrawable$OnVisibleAction[]) f2961d.clone();
    }
}
