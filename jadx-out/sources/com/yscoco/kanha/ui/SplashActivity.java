package com.yscoco.kanha.ui;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.o0;
import com.umeng.commonsdk.UMConfigure;
import com.yscoco.kanha.R;
import com.yscoco.kanha.constant.Constant;
import com.yscoco.kanha.databinding.ActivitySplashBinding;
import com.yscoco.kanha.ui.base.BaseActivity;
import com.yscoco.lib.constant.SpConstant;
import com.yscoco.lib.util.LogUtil;
import com.yscoco.lib.util.MultiLanguageUtils;
import com.yscoco.lib.util.SpUtil;
import com.yscoco.lib.util.ThemeUtil;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"CustomSplashScreen"})
public class SplashActivity extends BaseActivity<ActivitySplashBinding> {
    private static final long DELAY_TIME = 1000;
    private final Handler handler = new Handler();
    private final Runnable jumpTask = new a0.a(19, this);
    private final androidx.activity.result.b requestPermissionLauncher = registerForActivityResult(new o0(1), new com.google.android.material.search.a(5, this));

    private void agreePolicy() {
        SpUtil.getInstance().putBoolean("is_agree_policy", true);
        UMConfigure.preInit(this, "688b2d686c255c7728125078", "Umeng");
        UMConfigure.init(this, "688b2d686c255c7728125078", "Umeng", 1, "");
    }

    private boolean isAgreePolicy() {
        return SpUtil.getInstance().getBoolean("is_agree_policy", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jumpHomePage() {
        startActivity(new Intent(this, (Class<?>) HomeActivity.class));
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Map map) {
        boolean z4 = true;
        for (Map.Entry entry : map.entrySet()) {
            LogUtil.info(this.TAG, "permission = " + ((String) entry.getKey()) + " isGranted = " + entry.getValue());
            if (!((Boolean) entry.getValue()).booleanValue()) {
                z4 = false;
            }
        }
        if (z4) {
            this.handler.post(this.jumpTask);
        } else {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPolicyDialog$1(View view) {
        startActivity(new Intent(this, (Class<?>) HomeActivity.class));
        finish();
        agreePolicy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPolicyDialog$2(AlertDialog alertDialog, View view) {
        alertDialog.dismiss();
        finish();
    }

    private void loadSetting() {
        ThemeUtil.changeNightMode(SpUtil.getInstance().getInt(SpConstant.NIGHT_MODE_SP_KEY, -1));
    }

    private void requestPermissions() {
        HashSet hashSet = new HashSet();
        for (String str : Build.VERSION.SDK_INT > 30 ? Constant.PERMISSIONS_V31 : Constant.PERMISSIONS) {
            if (c0.e.a(this, str) != 0) {
                hashSet.add(str);
            }
        }
        if (hashSet.size() > 0) {
            this.requestPermissionLauncher.a((String[]) hashSet.toArray(new String[0]));
        } else {
            this.handler.postDelayed(this.jumpTask, 1000L);
        }
    }

    private void showPolicyDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.custom_dialog, (ViewGroup) null);
        builder.setView(viewInflate);
        builder.setCancelable(false);
        builder.create();
        AlertDialog alertDialogShow = builder.show();
        alertDialogShow.getWindow().getDecorView().setBackground(null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_dialog_splash);
        String string = textView.getText().toString();
        SpannableString spannableString = new SpannableString(string);
        Log.i("123 ", string);
        if (MultiLanguageUtils.ishi(this)) {
            spannableString.setSpan(new ClickableSpan() { // from class: com.yscoco.kanha.ui.SplashActivity.1
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    SplashActivity.this.startUserTern();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.setUnderlineText(false);
                }
            }, string.indexOf("उपयोगकर्ता अनुबंध"), string.indexOf("और") + 17, 0);
            Log.i("999888", spannableString.toString());
            spannableString.setSpan(new ClickableSpan() { // from class: com.yscoco.kanha.ui.SplashActivity.2
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    SplashActivity.this.startPrivacyPolicy();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.setUnderlineText(false);
                }
            }, string.indexOf("गोपनीयता नीति"), string.indexOf("गोपनीयता नीति") + 13, 0);
            Log.i("999888", spannableString.toString());
            StyleSpan styleSpan = new StyleSpan(1);
            spannableString.setSpan(styleSpan, string.indexOf("उपयोगकर्ता अनुबंध"), string.indexOf("उपयोगकर्ता अनुबंध") + 17, 0);
            spannableString.setSpan(CharacterStyle.wrap(styleSpan), string.indexOf("गोपनीयता नीति"), string.indexOf("गोपनीयता नीति") + 13, 0);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (MultiLanguageUtils.isne(this)) {
            spannableString.setSpan(new ClickableSpan() { // from class: com.yscoco.kanha.ui.SplashActivity.3
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    SplashActivity.this.startUserTern();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.setUnderlineText(false);
                }
            }, string.indexOf("प्रयोगकर्ता सम्झौता"), string.indexOf("प्रयोगकर्ता सम्झौता") + 19, 0);
            spannableString.setSpan(new ClickableSpan() { // from class: com.yscoco.kanha.ui.SplashActivity.4
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    SplashActivity.this.startPrivacyPolicy();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.setUnderlineText(false);
                }
            }, string.indexOf("प्राइभेसि पोलिसी"), string.indexOf("प्राइभेसि पोलिसी") + 16, 0);
            StyleSpan styleSpan2 = new StyleSpan(1);
            spannableString.setSpan(styleSpan2, string.indexOf("प्रयोगकर्ता सम्झौता"), string.indexOf("प्रयोगकर्ता सम्झौता") + 19, 0);
            spannableString.setSpan(CharacterStyle.wrap(styleSpan2), string.indexOf("प्राइभेसि पोलिसी"), string.indexOf("प्राइभेसि पोलिसी") + 16, 0);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        } else {
            spannableString.setSpan(new ClickableSpan() { // from class: com.yscoco.kanha.ui.SplashActivity.5
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    SplashActivity.this.startUserTern();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.setUnderlineText(false);
                }
            }, string.indexOf("\"User Agreement\""), string.indexOf("and"), 0);
            spannableString.setSpan(new ClickableSpan() { // from class: com.yscoco.kanha.ui.SplashActivity.6
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    SplashActivity.this.startPrivacyPolicy();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.setUnderlineText(false);
                }
            }, string.indexOf("\"Privacy Policy\""), string.indexOf("of") + 16, 0);
            StyleSpan styleSpan3 = new StyleSpan(1);
            spannableString.setSpan(styleSpan3, string.indexOf("\"User Agreement\""), string.indexOf("and"), 0);
            spannableString.setSpan(CharacterStyle.wrap(styleSpan3), string.indexOf("\"Privacy Policy\""), string.indexOf("of"), 0);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        Log.i("123 ", String.valueOf(string.indexOf("\"User Agreement\"")));
        Button button = (Button) viewInflate.findViewById(R.id.btn_dialog_custom_ok);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.btn_dialog_no);
        button.setOnClickListener(new com.google.android.material.textfield.a(5, this));
        textView2.setOnClickListener(new k(0, this, alertDialogShow));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPrivacyPolicy() {
        startActivity(new Intent(this, (Class<?>) PrivacyActivity.class));
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startUserTern() {
        startActivity(new Intent(this, (Class<?>) UserTernActivity.class));
        finish();
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        loadSetting();
        if (isAgreePolicy()) {
            requestPermissions();
        } else {
            showPolicyDialog();
        }
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        this.handler.removeCallbacks(this.jumpTask);
        finish();
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivitySplashBinding getViewBinding() {
        return ActivitySplashBinding.inflate(getLayoutInflater());
    }
}
