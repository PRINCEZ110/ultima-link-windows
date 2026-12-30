package com.jieli.bluetooth.interfaces;

import com.jieli.bluetooth.bean.base.BaseError;

/* JADX INFO: loaded from: classes.dex */
public interface IActionCallback<T> {
    void onError(BaseError baseError);

    void onSuccess(T t6);
}
