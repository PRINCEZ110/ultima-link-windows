package com.yscoco.kanha.ui.fragment;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.yscoco.kanha.databinding.FragmentMeBinding;
import com.yscoco.kanha.ui.AboutUltimaActivity;
import com.yscoco.kanha.ui.HomeActivity;
import com.yscoco.kanha.ui.PrivacyActivity;
import com.yscoco.kanha.ui.UserTernActivity;
import com.yscoco.kanha.ui.WarrantyPolicyActivity;
import com.yscoco.kanha.ui.base.BaseFragment;
import com.yscoco.lib.util.ThemeUtil;

/* JADX INFO: loaded from: classes.dex */
public class MeFragment extends BaseFragment<FragmentMeBinding> {
    /* JADX INFO: Access modifiers changed from: private */
    public void jumpMarket() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + c().getPackageName()));
        intent.addFlags(268435456);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$0(View view) {
        startActivity(new Intent(c(), (Class<?>) WarrantyPolicyActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$1(View view) {
        startActivity(new Intent(c(), (Class<?>) AboutUltimaActivity.class));
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment, androidx.lifecycle.i
    public b1.b getDefaultViewModelCreationExtras() {
        return b1.a.f2580b;
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initData() {
        ((FragmentMeBinding) this.binding).tvVersion2.setText(com.blankj.utilcode.util.b.d());
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initListener() {
        ((FragmentMeBinding) this.binding).ivArrow.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.MeFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FragmentActivity fragmentActivityC = MeFragment.this.c();
                if (fragmentActivityC instanceof HomeActivity) {
                    ((HomeActivity) fragmentActivityC).changeFragment(0);
                }
            }
        });
        ((FragmentMeBinding) this.binding).mePrivacy.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.MeFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MeFragment.this.startActivity(new Intent(MeFragment.this.c(), (Class<?>) PrivacyActivity.class));
            }
        });
        ((FragmentMeBinding) this.binding).meUserAgreement.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.MeFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MeFragment.this.startActivity(new Intent(MeFragment.this.c(), (Class<?>) UserTernActivity.class));
            }
        });
        final int i3 = 0;
        ((FragmentMeBinding) this.binding).meWarrantyPolicy.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.fragment.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MeFragment f8227b;

            {
                this.f8227b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        this.f8227b.lambda$initListener$0(view);
                        break;
                    default:
                        this.f8227b.lambda$initListener$1(view);
                        break;
                }
            }
        });
        ((FragmentMeBinding) this.binding).meRating.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.MeFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MeFragment.this.jumpMarket();
            }
        });
        ((FragmentMeBinding) this.binding).meVersion.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.MeFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.yscoco.kanha"));
                    MeFragment.this.startActivity(intent);
                } catch (ActivityNotFoundException unused) {
                    Toast.makeText(MeFragment.this.requireContext(), "no google player in your phone", 0).show();
                }
            }
        });
        final int i6 = 1;
        ((FragmentMeBinding) this.binding).meAboutUltima.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.fragment.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MeFragment f8227b;

            {
                this.f8227b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i6) {
                    case 0:
                        this.f8227b.lambda$initListener$0(view);
                        break;
                    default:
                        this.f8227b.lambda$initListener$1(view);
                        break;
                }
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initView() {
        ((FragmentMeBinding) this.binding).getRoot().setPadding(0, ThemeUtil.getStatusBarHeight(requireContext()), 0, 0);
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public FragmentMeBinding getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return FragmentMeBinding.inflate(getLayoutInflater());
    }
}
