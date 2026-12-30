package com.bluetrum.devicemanager;

import com.bluetrum.devicemanager.cmd.Request;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return (Request) ((Map.Entry) obj).getKey();
    }
}
