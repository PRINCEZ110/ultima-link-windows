package com.jieli.bluetooth.interfaces.rcsp.translation;

import com.jieli.bluetooth.bean.translation.TranslationResult;

/* JADX INFO: loaded from: classes.dex */
public interface AITranslationCallback {
    void onStart();

    void onStop(int i3, String str);

    void onTranslateError(long j2, int i3, String str);

    void onTranslateResult(TranslationResult translationResult);
}
