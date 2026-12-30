package com.yscoco.kanha.ui;

import android.content.Intent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import com.yscoco.kanha.constant.BundleConstant;
import com.yscoco.kanha.databinding.ActivityWebBinding;
import com.yscoco.kanha.ui.base.BaseActivity;
import com.yscoco.lib.util.StringUtil;

/* JADX INFO: loaded from: classes.dex */
public class WebActivity extends BaseActivity<ActivityWebBinding> {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$0(View view) {
        finish();
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra(BundleConstant.TITLE);
        if (!StringUtil.isNullOrEmpty(stringExtra)) {
            ((ActivityWebBinding) this.binding).tvTitle.setText(stringExtra);
        }
        String stringExtra2 = intent.getStringExtra(BundleConstant.URL);
        if (StringUtil.isNullOrEmpty(stringExtra2)) {
            return;
        }
        ((ActivityWebBinding) this.binding).webView.loadUrl(stringExtra2);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        ((ActivityWebBinding) this.binding).ivArrow.setOnClickListener(new com.google.android.material.textfield.a(6, this));
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
        ((ActivityWebBinding) this.binding).webView.setWebChromeClient(new WebChromeClient());
        ((ActivityWebBinding) this.binding).webView.setWebViewClient(new WebViewClient());
        ((ActivityWebBinding) this.binding).webView.getSettings().setJavaScriptEnabled(true);
        ((ActivityWebBinding) this.binding).webView.getSettings().setDomStorageEnabled(true);
        ((ActivityWebBinding) this.binding).webView.getSettings().setAllowFileAccess(true);
        ((ActivityWebBinding) this.binding).webView.getSettings().setAllowFileAccessFromFileURLs(true);
        ((ActivityWebBinding) this.binding).webView.getSettings().setAllowUniversalAccessFromFileURLs(true);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivityWebBinding getViewBinding() {
        return ActivityWebBinding.inflate(getLayoutInflater());
    }
}
