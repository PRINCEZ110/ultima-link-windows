package com.yscoco.kanha.ui;

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.yscoco.kanha.databinding.TermsOfUseBinding;
import com.yscoco.kanha.ui.base.BaseActivity;

/* JADX INFO: loaded from: classes.dex */
public class UserTernActivity extends BaseActivity<TermsOfUseBinding> {
    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        ((TermsOfUseBinding) this.binding).webView.loadUrl("https://ultima.com.np/terms-of-service/");
        ((TermsOfUseBinding) this.binding).webView.setWebViewClient(new WebViewClient() { // from class: com.yscoco.kanha.ui.UserTernActivity.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                webView.loadUrl(str);
                return true;
            }
        });
        ((TermsOfUseBinding) this.binding).webView.setOnKeyListener(new View.OnKeyListener() { // from class: com.yscoco.kanha.ui.UserTernActivity.2
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i3, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 0 || i3 != 4 || !((TermsOfUseBinding) ((BaseActivity) UserTernActivity.this).binding).webView.canGoBack()) {
                    return false;
                }
                ((TermsOfUseBinding) ((BaseActivity) UserTernActivity.this).binding).webView.goBack();
                return true;
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        ((TermsOfUseBinding) this.binding).ivArrow.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.UserTernActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UserTernActivity.this.onBackPressed();
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
        ((TermsOfUseBinding) this.binding).webView.getSettings().setJavaScriptEnabled(true);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public TermsOfUseBinding getViewBinding() {
        return TermsOfUseBinding.inflate(getLayoutInflater());
    }
}
