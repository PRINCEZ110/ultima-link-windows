package com.yscoco.kanha.ui;

import android.view.KeyEvent;
import android.view.View;
import com.yscoco.kanha.databinding.ActivityFacebookBinding;
import com.yscoco.kanha.ui.base.BaseActivity;

/* JADX INFO: loaded from: classes.dex */
public class FaceBookActivity extends BaseActivity<ActivityFacebookBinding> {
    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        ((ActivityFacebookBinding) this.binding).webView.loadUrl("https://www.facebook.com/ultimanepal");
        ((ActivityFacebookBinding) this.binding).webView.setOnKeyListener(new View.OnKeyListener() { // from class: com.yscoco.kanha.ui.FaceBookActivity.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i3, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 0 || i3 != 4 || !((ActivityFacebookBinding) ((BaseActivity) FaceBookActivity.this).binding).webView.canGoBack()) {
                    return false;
                }
                ((ActivityFacebookBinding) ((BaseActivity) FaceBookActivity.this).binding).webView.goBack();
                return true;
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        ((ActivityFacebookBinding) this.binding).ivArrow.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.FaceBookActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FaceBookActivity.this.onBackPressed();
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
        ((ActivityFacebookBinding) this.binding).webView.getSettings().setJavaScriptEnabled(true);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivityFacebookBinding getViewBinding() {
        return ActivityFacebookBinding.inflate(getLayoutInflater());
    }
}
