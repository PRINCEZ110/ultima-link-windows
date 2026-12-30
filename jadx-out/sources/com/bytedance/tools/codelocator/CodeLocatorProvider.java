package com.bytedance.tools.codelocator;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.bytedance.tools.codelocator.config.a;
import i2.c;
import o3.e;
import y4.f;

/* JADX INFO: loaded from: classes.dex */
public class CodeLocatorProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        Application application = (Application) context;
        a aVar = c.f8641e;
        if (aVar != null) {
            c.g(application, aVar);
        } else {
            c.g(application, new a(new f(10)));
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"CodeLocatorVersion", "AsyncBroadcast", "AsyncResult"});
        String str3 = e.f9413d;
        e.f9413d = null;
        if (str3 != null) {
            matrixCursor.addRow(new String[]{"2.0.4", "" + e.q(getContext()), str3});
            return matrixCursor;
        }
        matrixCursor.addRow(new String[]{"2.0.4", "" + e.q(getContext()), ""});
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
