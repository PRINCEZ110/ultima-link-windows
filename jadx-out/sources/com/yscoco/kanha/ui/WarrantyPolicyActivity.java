package com.yscoco.kanha.ui;

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.yscoco.kanha.databinding.ActivityWarrantyPolicyBinding;
import com.yscoco.kanha.ui.base.BaseActivity;

/* JADX INFO: loaded from: classes.dex */
public class WarrantyPolicyActivity extends BaseActivity<ActivityWarrantyPolicyBinding> {
    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        ((ActivityWarrantyPolicyBinding) this.binding).webView.loadUrl("https://ultima.com.np/warranty-policy/");
        ((ActivityWarrantyPolicyBinding) this.binding).webView.setWebViewClient(new WebViewClient() { // from class: com.yscoco.kanha.ui.WarrantyPolicyActivity.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                webView.loadUrl(str);
                return true;
            }
        });
        ((ActivityWarrantyPolicyBinding) this.binding).webView.setOnKeyListener(new View.OnKeyListener() { // from class: com.yscoco.kanha.ui.WarrantyPolicyActivity.2
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i3, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 0 || i3 != 4 || !((ActivityWarrantyPolicyBinding) ((BaseActivity) WarrantyPolicyActivity.this).binding).webView.canGoBack()) {
                    return false;
                }
                ((ActivityWarrantyPolicyBinding) ((BaseActivity) WarrantyPolicyActivity.this).binding).webView.goBack();
                return true;
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        ((ActivityWarrantyPolicyBinding) this.binding).ivArrow.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.WarrantyPolicyActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WarrantyPolicyActivity.this.onBackPressed();
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivityWarrantyPolicyBinding getViewBinding() {
        return ActivityWarrantyPolicyBinding.inflate(getLayoutInflater());
    }
}
