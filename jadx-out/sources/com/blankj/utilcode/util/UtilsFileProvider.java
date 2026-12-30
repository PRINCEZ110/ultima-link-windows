package com.blankj.utilcode.util;

import android.app.Application;
import androidx.core.content.FileProvider;

/* JADX INFO: loaded from: classes.dex */
public class UtilsFileProvider extends FileProvider {
    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public final boolean onCreate() {
        b.g((Application) getContext().getApplicationContext());
        return true;
    }
}
