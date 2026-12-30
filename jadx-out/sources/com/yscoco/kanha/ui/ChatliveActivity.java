package com.yscoco.kanha.ui;

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebViewClient;
import com.yscoco.kanha.databinding.ActivityChatliveBinding;
import com.yscoco.kanha.ui.base.BaseActivity;

/* JADX INFO: loaded from: classes.dex */
public class ChatliveActivity extends BaseActivity<ActivityChatliveBinding> {
    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        ((ActivityChatliveBinding) this.binding).webView.loadUrl("https://wa.me/9779820000111");
        ((ActivityChatliveBinding) this.binding).webView.setWebViewClient(new WebViewClient() { // from class: com.yscoco.kanha.ui.ChatliveActivity.1
        });
        ((ActivityChatliveBinding) this.binding).webView.setOnKeyListener(new View.OnKeyListener() { // from class: com.yscoco.kanha.ui.ChatliveActivity.2
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i3, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 0 || i3 != 4 || !((ActivityChatliveBinding) ((BaseActivity) ChatliveActivity.this).binding).webView.canGoBack()) {
                    return false;
                }
                ((ActivityChatliveBinding) ((BaseActivity) ChatliveActivity.this).binding).webView.goBack();
                return true;
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        ((ActivityChatliveBinding) this.binding).ivArrow.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.ChatliveActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ChatliveActivity.this.onBackPressed();
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
        ((ActivityChatliveBinding) this.binding).webView.getSettings().setJavaScriptEnabled(true);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivityChatliveBinding getViewBinding() {
        return ActivityChatliveBinding.inflate(getLayoutInflater());
    }
}
