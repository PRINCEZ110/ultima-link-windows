package com.yscoco.kanha.ui.base;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.yscoco.kanha.util.AnrDebugLog;
import com.yscoco.lib.util.MultiLanguageUtils;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseActivity<T extends a> extends AppCompatActivity {
    protected final String TAG = getClass().getSimpleName();
    protected T binding;
    protected boolean isVisible;

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(MultiLanguageUtils.attachBaseContext(context));
    }

    public abstract T getViewBinding();

    public abstract void initData();

    public abstract void initListener();

    public abstract void initView();

    public boolean isVisible() {
        return this.isVisible;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log(this.TAG, "onCreate start");
        super.onCreate(bundle);
        AnrDebugLog.logWithDuration(this.TAG, "onCreate super.onCreate", jStart);
        setRequestedOrientation(1);
        long jStart2 = AnrDebugLog.start();
        this.binding = (T) getViewBinding();
        AnrDebugLog.logWithDuration(this.TAG, "getViewBinding", jStart2);
        long jStart3 = AnrDebugLog.start();
        setContentView(this.binding.getRoot());
        AnrDebugLog.logWithDuration(this.TAG, "setContentView", jStart3);
        long jStart4 = AnrDebugLog.start();
        initView();
        AnrDebugLog.logWithDuration(this.TAG, "initView", jStart4);
        long jStart5 = AnrDebugLog.start();
        initData();
        AnrDebugLog.logWithDuration(this.TAG, "initData", jStart5);
        long jStart6 = AnrDebugLog.start();
        initListener();
        AnrDebugLog.logWithDuration(this.TAG, "initListener", jStart6);
        AnrDebugLog.logWithDuration(this.TAG, "onCreate end (total)", jStart);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log(this.TAG, "onPause start");
        super.onPause();
        this.isVisible = false;
        AnrDebugLog.logWithDuration(this.TAG, "onPause end", jStart);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log(this.TAG, "onResume start");
        super.onResume();
        this.isVisible = true;
        AnrDebugLog.logWithDuration(this.TAG, "onResume end", jStart);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() throws IllegalAccessException {
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log(this.TAG, "onStart start");
        super.onStart();
        AnrDebugLog.logWithDuration(this.TAG, "onStart end", jStart);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z4) {
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log(this.TAG, "onWindowFocusChanged start hasFocus=" + z4);
        super.onWindowFocusChanged(z4);
        AnrDebugLog.logWithDuration(this.TAG, "onWindowFocusChanged end", jStart);
    }
}
