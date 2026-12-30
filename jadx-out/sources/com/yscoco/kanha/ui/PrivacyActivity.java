package com.yscoco.kanha.ui;

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.yscoco.kanha.databinding.PrivacyActivityBinding;
import com.yscoco.kanha.ui.base.BaseActivity;

/* JADX INFO: loaded from: classes.dex */
public class PrivacyActivity extends BaseActivity<PrivacyActivityBinding> {
    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        ((PrivacyActivityBinding) this.binding).webView.loadUrl("https://ultima.com.np/privacy-policy");
        ((PrivacyActivityBinding) this.binding).webView.setWebViewClient(new WebViewClient() { // from class: com.yscoco.kanha.ui.PrivacyActivity.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                webView.loadUrl(str);
                return true;
            }
        });
        ((PrivacyActivityBinding) this.binding).webView.setOnKeyListener(new View.OnKeyListener() { // from class: com.yscoco.kanha.ui.PrivacyActivity.2
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i3, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 0 || i3 != 4 || !((PrivacyActivityBinding) ((BaseActivity) PrivacyActivity.this).binding).webView.canGoBack()) {
                    return false;
                }
                ((PrivacyActivityBinding) ((BaseActivity) PrivacyActivity.this).binding).webView.goBack();
                return true;
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        ((PrivacyActivityBinding) this.binding).ivArrow.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.PrivacyActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PrivacyActivity.this.onBackPressed();
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
        ((PrivacyActivityBinding) this.binding).webView.getSettings().setJavaScriptEnabled(true);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public PrivacyActivityBinding getViewBinding() {
        return PrivacyActivityBinding.inflate(getLayoutInflater());
    }
}
