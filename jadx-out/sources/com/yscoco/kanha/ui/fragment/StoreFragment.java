package com.yscoco.kanha.ui.fragment;

import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.yscoco.kanha.databinding.FragmentStoreBinding;
import com.yscoco.kanha.ui.base.BaseFragment;

/* JADX INFO: loaded from: classes.dex */
public class StoreFragment extends BaseFragment<FragmentStoreBinding> {
    private static final String STORE_URL = "https://ultima.com.np/";
    private boolean hasLoadedUrl;

    private void loadUrlWhenVisible() {
        T t6;
        if (!getUserVisibleHint() || (t6 = this.binding) == 0 || this.hasLoadedUrl) {
            return;
        }
        this.hasLoadedUrl = true;
        ((FragmentStoreBinding) t6).webView.loadUrl(STORE_URL);
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment, androidx.lifecycle.i
    public b1.b getDefaultViewModelCreationExtras() {
        return b1.a.f2580b;
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initData() {
        ((FragmentStoreBinding) this.binding).webView.setWebViewClient(new WebViewClient() { // from class: com.yscoco.kanha.ui.fragment.StoreFragment.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (!str.startsWith("whatsapp://")) {
                    webView.loadUrl(str);
                    return true;
                }
                try {
                    StoreFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                } catch (Exception unused) {
                    Toast.makeText(StoreFragment.this.getContext(), "未检测到 WhatsApp", 0).show();
                }
                return true;
            }
        });
        ((FragmentStoreBinding) this.binding).webView.setOnKeyListener(new View.OnKeyListener() { // from class: com.yscoco.kanha.ui.fragment.StoreFragment.2
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i3, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 0 || i3 != 4 || !((FragmentStoreBinding) ((BaseFragment) StoreFragment.this).binding).webView.canGoBack()) {
                    return false;
                }
                ((FragmentStoreBinding) ((BaseFragment) StoreFragment.this).binding).webView.goBack();
                return true;
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initListener() {
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initView() {
        ((FragmentStoreBinding) this.binding).webView.setWebChromeClient(new WebChromeClient());
        ((FragmentStoreBinding) this.binding).webView.setWebViewClient(new WebViewClient());
        ((FragmentStoreBinding) this.binding).webView.getSettings().setJavaScriptEnabled(true);
        ((FragmentStoreBinding) this.binding).webView.getSettings().setDomStorageEnabled(true);
        ((FragmentStoreBinding) this.binding).webView.getSettings().setAllowFileAccess(true);
        ((FragmentStoreBinding) this.binding).webView.getSettings().setAllowFileAccessFromFileURLs(true);
        ((FragmentStoreBinding) this.binding).webView.getSettings().setAllowUniversalAccessFromFileURLs(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        loadUrlWhenVisible();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z4) {
        super.setUserVisibleHint(z4);
        loadUrlWhenVisible();
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public FragmentStoreBinding getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return FragmentStoreBinding.inflate(getLayoutInflater());
    }
}
