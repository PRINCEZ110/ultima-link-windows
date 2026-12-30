package com.yscoco.kanha.ui.fragment;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yscoco.kanha.R;
import com.yscoco.kanha.databinding.FragmentServiceBinding;
import com.yscoco.kanha.ui.base.BaseFragment;
import com.yscoco.lib.util.LogUtil;
import com.yscoco.lib.util.StringUtil;
import com.yscoco.lib.util.ThemeUtil;

/* JADX INFO: loaded from: classes.dex */
public class ServiceFragment extends BaseFragment<FragmentServiceBinding> {
    public static void chatInWhatsApp(Context context, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://api.whatsapp.com/send?phone=" + str));
            intent.setPackage("com.whatsapp");
            context.startActivity(intent);
        } catch (Exception unused) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse("https://wa.me/9779820000111 "));
            context.startActivity(intent2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jumpEmail() {
        try {
            startActivity(new Intent("android.intent.action.SENDTO", Uri.parse("mailto:support@ultima.com.np")));
        } catch (ActivityNotFoundException unused) {
            LogUtil.error(this.TAG, "jumpEmail error");
        }
    }

    public static void jumpWebBrowser(Context context, String str) {
        if (StringUtil.isNullOrEmpty(str)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.setData(Uri.parse(str));
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            LogUtil.error("2313123", "jumpWebBrowser Exception");
        }
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment, androidx.lifecycle.i
    public b1.b getDefaultViewModelCreationExtras() {
        return b1.a.f2580b;
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initData() {
        SpannableString spannableString = new SpannableString(getString(R.string.Instagram));
        SpannableString spannableString2 = new SpannableString(getString(R.string.service_facebook));
        spannableString2.setSpan(new UnderlineSpan(), 0, spannableString2.length(), 0);
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
        ((FragmentServiceBinding) this.binding).facebook2.setText(spannableString2);
        ((FragmentServiceBinding) this.binding).Instagram.setText(spannableString);
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initListener() {
        ((FragmentServiceBinding) this.binding).facebook.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.ServiceFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent("android.intent.action.VIEW");
                try {
                    intent.setData(Uri.parse("fb://profile/100063849678399"));
                    ServiceFragment.this.startActivity(intent);
                } catch (Exception unused) {
                    intent.setData(Uri.parse("https://www.facebook.com/ultimanepal "));
                    ServiceFragment.this.startActivity(intent);
                }
            }
        });
        ((FragmentServiceBinding) this.binding).Instagram.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.ServiceFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://instagram.com/ultima_lifestyle/"));
                    intent.setPackage("com.instagram.android");
                    ServiceFragment.this.getContext().startActivity(intent);
                } catch (Exception unused) {
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setData(Uri.parse("https://www.instagram.com/ultima_lifestyle/ "));
                    ServiceFragment.this.startActivity(intent2);
                }
            }
        });
        ((FragmentServiceBinding) this.binding).llServiceChat.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.ServiceFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ServiceFragment.chatInWhatsApp(ServiceFragment.this.getContext(), "9779820000111");
            }
        });
        ((FragmentServiceBinding) this.binding).llServicePhone.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.ServiceFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:  015313291"));
                intent.setFlags(268435456);
                ServiceFragment.this.startActivity(intent);
            }
        });
        ((FragmentServiceBinding) this.binding).llServiceEmail.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.ServiceFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ServiceFragment.this.jumpEmail();
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initView() {
        ((FragmentServiceBinding) this.binding).getRoot().setPadding(0, ThemeUtil.getStatusBarHeight(requireContext()), 0, 0);
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public FragmentServiceBinding getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return FragmentServiceBinding.inflate(getLayoutInflater());
    }
}
