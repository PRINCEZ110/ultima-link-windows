package com.yscoco.kanha.ui;

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.yscoco.kanha.databinding.ActivityAboutUltimaBinding;
import com.yscoco.kanha.ui.base.BaseActivity;

/* JADX INFO: loaded from: classes.dex */
public class AboutUltimaActivity extends BaseActivity<ActivityAboutUltimaBinding> {
    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        ((ActivityAboutUltimaBinding) this.binding).webView.loadUrl("https://ultima.com.np/about");
        ((ActivityAboutUltimaBinding) this.binding).webView.setWebViewClient(new WebViewClient() { // from class: com.yscoco.kanha.ui.AboutUltimaActivity.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                webView.loadUrl(str);
                return true;
            }
        });
        ((ActivityAboutUltimaBinding) this.binding).webView.setOnKeyListener(new View.OnKeyListener() { // from class: com.yscoco.kanha.ui.AboutUltimaActivity.2
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i3, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 0 || i3 != 4 || !((ActivityAboutUltimaBinding) ((BaseActivity) AboutUltimaActivity.this).binding).webView.canGoBack()) {
                    return false;
                }
                ((ActivityAboutUltimaBinding) ((BaseActivity) AboutUltimaActivity.this).binding).webView.goBack();
                return true;
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        ((ActivityAboutUltimaBinding) this.binding).ivArrow.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.AboutUltimaActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AboutUltimaActivity.this.onBackPressed();
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
        ((ActivityAboutUltimaBinding) this.binding).webView.getSettings().setJavaScriptEnabled(true);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivityAboutUltimaBinding getViewBinding() {
        return ActivityAboutUltimaBinding.inflate(getLayoutInflater());
    }
}
