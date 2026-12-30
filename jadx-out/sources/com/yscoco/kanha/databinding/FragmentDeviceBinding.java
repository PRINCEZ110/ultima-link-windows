package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentDeviceBinding implements a {
    public final ImageButton btAnc;
    public final AppCompatButton btBl;
    public final ImageButton btOff;
    public final ImageButton btPass;
    public final AppCompatButton btSg;
    public final AppCompatButton button;
    public final ConstraintLayout clAnc;
    public final ConstraintLayout clBattery;
    public final ConstraintLayout clDoubleConnect;
    public final ConstraintLayout clLdac;
    public final ConstraintLayout clSettings1;
    public final ConstraintLayout clSettings2;
    public final ConstraintLayout clSpace;
    public final TextView dateUpdate;
    public final TextView deviceEq;
    public final ImageView eqSetting;
    public final ImageView findDevice;
    public final TextView firmwareDate;
    public final ImageView icDoubleDevice;
    public final ImageView icLanguage;
    public final ImageView ivArrow;
    public final ImageView ivBatteryCase;
    public final ImageView ivBatteryLeft;
    public final ImageView ivBatteryRight;
    public final ImageView ivDeviceImage;
    public final ImageView keySetting;
    public final ConstraintLayout keySettings1;
    public final LinearLayout llDoubleConnect;
    public final LinearLayout llGameMode;
    public final LinearLayout llLdac;
    public final LinearLayout llSpace;
    public final ConstraintLayout meDoubleDevice;
    public final ConstraintLayout meFindDevice;
    public final ConstraintLayout meLanguage;
    public final TextView otterSetting;
    private final ConstraintLayout rootView;
    public final LinearLayout settings;
    public final Switch swDoubleConnect;
    public final Switch swGameMode;
    public final Switch swLdac;
    public final Switch swSpace;
    public final TextView textView;
    public final ConstraintLayout titleBar;
    public final TextView tvAnc;
    public final TextView tvBatteryCase;
    public final TextView tvBatteryLeft;
    public final TextView tvBatteryRight;
    public final TextView tvConnectionState;
    public final TextView tvDoubleConnectDesc;
    public final TextView tvDoubleConnectTitle;
    public final TextView tvEqSetting;
    public final TextView tvFindDevice;
    public final TextView tvFirmwareDate;
    public final TextView tvGameDesc;
    public final TextView tvGameTitle;
    public final TextView tvIcDoubleDevice;
    public final TextView tvIcLanguage;
    public final TextView tvKeySetting;
    public final TextView tvLdacDesc;
    public final TextView tvLdacTitle;
    public final TextView tvLeftEar;
    public final TextView tvOff;
    public final TextView tvPass;
    public final TextView tvRightEar;

    private FragmentDeviceBinding(ConstraintLayout constraintLayout, ImageButton imageButton, AppCompatButton appCompatButton, ImageButton imageButton2, ImageButton imageButton3, AppCompatButton appCompatButton2, AppCompatButton appCompatButton3, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, ConstraintLayout constraintLayout8, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, TextView textView3, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, ImageView imageView9, ImageView imageView10, ConstraintLayout constraintLayout9, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, ConstraintLayout constraintLayout10, ConstraintLayout constraintLayout11, ConstraintLayout constraintLayout12, TextView textView4, LinearLayout linearLayout5, Switch r38, Switch r39, Switch r40, Switch r41, TextView textView5, ConstraintLayout constraintLayout13, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, TextView textView22, TextView textView23, TextView textView24, TextView textView25, TextView textView26) {
        this.rootView = constraintLayout;
        this.btAnc = imageButton;
        this.btBl = appCompatButton;
        this.btOff = imageButton2;
        this.btPass = imageButton3;
        this.btSg = appCompatButton2;
        this.button = appCompatButton3;
        this.clAnc = constraintLayout2;
        this.clBattery = constraintLayout3;
        this.clDoubleConnect = constraintLayout4;
        this.clLdac = constraintLayout5;
        this.clSettings1 = constraintLayout6;
        this.clSettings2 = constraintLayout7;
        this.clSpace = constraintLayout8;
        this.dateUpdate = textView;
        this.deviceEq = textView2;
        this.eqSetting = imageView;
        this.findDevice = imageView2;
        this.firmwareDate = textView3;
        this.icDoubleDevice = imageView3;
        this.icLanguage = imageView4;
        this.ivArrow = imageView5;
        this.ivBatteryCase = imageView6;
        this.ivBatteryLeft = imageView7;
        this.ivBatteryRight = imageView8;
        this.ivDeviceImage = imageView9;
        this.keySetting = imageView10;
        this.keySettings1 = constraintLayout9;
        this.llDoubleConnect = linearLayout;
        this.llGameMode = linearLayout2;
        this.llLdac = linearLayout3;
        this.llSpace = linearLayout4;
        this.meDoubleDevice = constraintLayout10;
        this.meFindDevice = constraintLayout11;
        this.meLanguage = constraintLayout12;
        this.otterSetting = textView4;
        this.settings = linearLayout5;
        this.swDoubleConnect = r38;
        this.swGameMode = r39;
        this.swLdac = r40;
        this.swSpace = r41;
        this.textView = textView5;
        this.titleBar = constraintLayout13;
        this.tvAnc = textView6;
        this.tvBatteryCase = textView7;
        this.tvBatteryLeft = textView8;
        this.tvBatteryRight = textView9;
        this.tvConnectionState = textView10;
        this.tvDoubleConnectDesc = textView11;
        this.tvDoubleConnectTitle = textView12;
        this.tvEqSetting = textView13;
        this.tvFindDevice = textView14;
        this.tvFirmwareDate = textView15;
        this.tvGameDesc = textView16;
        this.tvGameTitle = textView17;
        this.tvIcDoubleDevice = textView18;
        this.tvIcLanguage = textView19;
        this.tvKeySetting = textView20;
        this.tvLdacDesc = textView21;
        this.tvLdacTitle = textView22;
        this.tvLeftEar = textView23;
        this.tvOff = textView24;
        this.tvPass = textView25;
        this.tvRightEar = textView26;
    }

    public static FragmentDeviceBinding bind(View view) {
        int i3 = R.id.bt_anc;
        ImageButton imageButton = (ImageButton) e.g(view, i3);
        if (imageButton != null) {
            i3 = R.id.bt_bl;
            AppCompatButton appCompatButton = (AppCompatButton) e.g(view, i3);
            if (appCompatButton != null) {
                i3 = R.id.bt_off;
                ImageButton imageButton2 = (ImageButton) e.g(view, i3);
                if (imageButton2 != null) {
                    i3 = R.id.bt_pass;
                    ImageButton imageButton3 = (ImageButton) e.g(view, i3);
                    if (imageButton3 != null) {
                        i3 = R.id.bt_sg;
                        AppCompatButton appCompatButton2 = (AppCompatButton) e.g(view, i3);
                        if (appCompatButton2 != null) {
                            i3 = R.id.button;
                            AppCompatButton appCompatButton3 = (AppCompatButton) e.g(view, i3);
                            if (appCompatButton3 != null) {
                                i3 = R.id.cl_anc;
                                ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
                                if (constraintLayout != null) {
                                    i3 = R.id.cl_battery;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) e.g(view, i3);
                                    if (constraintLayout2 != null) {
                                        i3 = R.id.cl_double_connect;
                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) e.g(view, i3);
                                        if (constraintLayout3 != null) {
                                            i3 = R.id.cl_ldac;
                                            ConstraintLayout constraintLayout4 = (ConstraintLayout) e.g(view, i3);
                                            if (constraintLayout4 != null) {
                                                i3 = R.id.cl_settings1;
                                                ConstraintLayout constraintLayout5 = (ConstraintLayout) e.g(view, i3);
                                                if (constraintLayout5 != null) {
                                                    i3 = R.id.cl_settings2;
                                                    ConstraintLayout constraintLayout6 = (ConstraintLayout) e.g(view, i3);
                                                    if (constraintLayout6 != null) {
                                                        i3 = R.id.cl_space;
                                                        ConstraintLayout constraintLayout7 = (ConstraintLayout) e.g(view, i3);
                                                        if (constraintLayout7 != null) {
                                                            i3 = R.id.date_update;
                                                            TextView textView = (TextView) e.g(view, i3);
                                                            if (textView != null) {
                                                                i3 = R.id.device_eq;
                                                                TextView textView2 = (TextView) e.g(view, i3);
                                                                if (textView2 != null) {
                                                                    i3 = R.id.eq_setting;
                                                                    ImageView imageView = (ImageView) e.g(view, i3);
                                                                    if (imageView != null) {
                                                                        i3 = R.id.find_device;
                                                                        ImageView imageView2 = (ImageView) e.g(view, i3);
                                                                        if (imageView2 != null) {
                                                                            i3 = R.id.firmware_date;
                                                                            TextView textView3 = (TextView) e.g(view, i3);
                                                                            if (textView3 != null) {
                                                                                i3 = R.id.ic_doubleDevice;
                                                                                ImageView imageView3 = (ImageView) e.g(view, i3);
                                                                                if (imageView3 != null) {
                                                                                    i3 = R.id.ic_language;
                                                                                    ImageView imageView4 = (ImageView) e.g(view, i3);
                                                                                    if (imageView4 != null) {
                                                                                        i3 = R.id.iv_arrow;
                                                                                        ImageView imageView5 = (ImageView) e.g(view, i3);
                                                                                        if (imageView5 != null) {
                                                                                            i3 = R.id.iv_battery_case;
                                                                                            ImageView imageView6 = (ImageView) e.g(view, i3);
                                                                                            if (imageView6 != null) {
                                                                                                i3 = R.id.iv_battery_left;
                                                                                                ImageView imageView7 = (ImageView) e.g(view, i3);
                                                                                                if (imageView7 != null) {
                                                                                                    i3 = R.id.iv_battery_right;
                                                                                                    ImageView imageView8 = (ImageView) e.g(view, i3);
                                                                                                    if (imageView8 != null) {
                                                                                                        i3 = R.id.iv_device_image;
                                                                                                        ImageView imageView9 = (ImageView) e.g(view, i3);
                                                                                                        if (imageView9 != null) {
                                                                                                            i3 = R.id.key_setting;
                                                                                                            ImageView imageView10 = (ImageView) e.g(view, i3);
                                                                                                            if (imageView10 != null) {
                                                                                                                i3 = R.id.key_settings1;
                                                                                                                ConstraintLayout constraintLayout8 = (ConstraintLayout) e.g(view, i3);
                                                                                                                if (constraintLayout8 != null) {
                                                                                                                    i3 = R.id.ll_double_connect;
                                                                                                                    LinearLayout linearLayout = (LinearLayout) e.g(view, i3);
                                                                                                                    if (linearLayout != null) {
                                                                                                                        i3 = R.id.ll_game_mode;
                                                                                                                        LinearLayout linearLayout2 = (LinearLayout) e.g(view, i3);
                                                                                                                        if (linearLayout2 != null) {
                                                                                                                            i3 = R.id.ll_ldac;
                                                                                                                            LinearLayout linearLayout3 = (LinearLayout) e.g(view, i3);
                                                                                                                            if (linearLayout3 != null) {
                                                                                                                                i3 = R.id.ll_space;
                                                                                                                                LinearLayout linearLayout4 = (LinearLayout) e.g(view, i3);
                                                                                                                                if (linearLayout4 != null) {
                                                                                                                                    i3 = R.id.me_doubleDevice;
                                                                                                                                    ConstraintLayout constraintLayout9 = (ConstraintLayout) e.g(view, i3);
                                                                                                                                    if (constraintLayout9 != null) {
                                                                                                                                        i3 = R.id.me_find_device;
                                                                                                                                        ConstraintLayout constraintLayout10 = (ConstraintLayout) e.g(view, i3);
                                                                                                                                        if (constraintLayout10 != null) {
                                                                                                                                            i3 = R.id.me_language;
                                                                                                                                            ConstraintLayout constraintLayout11 = (ConstraintLayout) e.g(view, i3);
                                                                                                                                            if (constraintLayout11 != null) {
                                                                                                                                                i3 = R.id.otter_setting;
                                                                                                                                                TextView textView4 = (TextView) e.g(view, i3);
                                                                                                                                                if (textView4 != null) {
                                                                                                                                                    i3 = R.id.settings;
                                                                                                                                                    LinearLayout linearLayout5 = (LinearLayout) e.g(view, i3);
                                                                                                                                                    if (linearLayout5 != null) {
                                                                                                                                                        i3 = R.id.sw_double_connect;
                                                                                                                                                        Switch r41 = (Switch) e.g(view, i3);
                                                                                                                                                        if (r41 != null) {
                                                                                                                                                            i3 = R.id.sw_game_mode;
                                                                                                                                                            Switch r42 = (Switch) e.g(view, i3);
                                                                                                                                                            if (r42 != null) {
                                                                                                                                                                i3 = R.id.sw_ldac;
                                                                                                                                                                Switch r43 = (Switch) e.g(view, i3);
                                                                                                                                                                if (r43 != null) {
                                                                                                                                                                    i3 = R.id.sw_space;
                                                                                                                                                                    Switch r44 = (Switch) e.g(view, i3);
                                                                                                                                                                    if (r44 != null) {
                                                                                                                                                                        i3 = R.id.textView;
                                                                                                                                                                        TextView textView5 = (TextView) e.g(view, i3);
                                                                                                                                                                        if (textView5 != null) {
                                                                                                                                                                            i3 = R.id.title_bar;
                                                                                                                                                                            ConstraintLayout constraintLayout12 = (ConstraintLayout) e.g(view, i3);
                                                                                                                                                                            if (constraintLayout12 != null) {
                                                                                                                                                                                i3 = R.id.tv_anc;
                                                                                                                                                                                TextView textView6 = (TextView) e.g(view, i3);
                                                                                                                                                                                if (textView6 != null) {
                                                                                                                                                                                    i3 = R.id.tv_battery_case;
                                                                                                                                                                                    TextView textView7 = (TextView) e.g(view, i3);
                                                                                                                                                                                    if (textView7 != null) {
                                                                                                                                                                                        i3 = R.id.tv_battery_left;
                                                                                                                                                                                        TextView textView8 = (TextView) e.g(view, i3);
                                                                                                                                                                                        if (textView8 != null) {
                                                                                                                                                                                            i3 = R.id.tv_battery_right;
                                                                                                                                                                                            TextView textView9 = (TextView) e.g(view, i3);
                                                                                                                                                                                            if (textView9 != null) {
                                                                                                                                                                                                i3 = R.id.tv_connection_state;
                                                                                                                                                                                                TextView textView10 = (TextView) e.g(view, i3);
                                                                                                                                                                                                if (textView10 != null) {
                                                                                                                                                                                                    i3 = R.id.tv_double_connect_desc;
                                                                                                                                                                                                    TextView textView11 = (TextView) e.g(view, i3);
                                                                                                                                                                                                    if (textView11 != null) {
                                                                                                                                                                                                        i3 = R.id.tv_double_connect_title;
                                                                                                                                                                                                        TextView textView12 = (TextView) e.g(view, i3);
                                                                                                                                                                                                        if (textView12 != null) {
                                                                                                                                                                                                            i3 = R.id.tv_eq_setting;
                                                                                                                                                                                                            TextView textView13 = (TextView) e.g(view, i3);
                                                                                                                                                                                                            if (textView13 != null) {
                                                                                                                                                                                                                i3 = R.id.tv_find_device;
                                                                                                                                                                                                                TextView textView14 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                if (textView14 != null) {
                                                                                                                                                                                                                    i3 = R.id.tv_firmware_date;
                                                                                                                                                                                                                    TextView textView15 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                    if (textView15 != null) {
                                                                                                                                                                                                                        i3 = R.id.tv_game_desc;
                                                                                                                                                                                                                        TextView textView16 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                        if (textView16 != null) {
                                                                                                                                                                                                                            i3 = R.id.tv_game_title;
                                                                                                                                                                                                                            TextView textView17 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                            if (textView17 != null) {
                                                                                                                                                                                                                                i3 = R.id.tv_ic_doubleDevice;
                                                                                                                                                                                                                                TextView textView18 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                                if (textView18 != null) {
                                                                                                                                                                                                                                    i3 = R.id.tv_ic_language;
                                                                                                                                                                                                                                    TextView textView19 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                                    if (textView19 != null) {
                                                                                                                                                                                                                                        i3 = R.id.tv_key_setting;
                                                                                                                                                                                                                                        TextView textView20 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                                        if (textView20 != null) {
                                                                                                                                                                                                                                            i3 = R.id.tv_ldac_desc;
                                                                                                                                                                                                                                            TextView textView21 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                                            if (textView21 != null) {
                                                                                                                                                                                                                                                i3 = R.id.tv_ldac_title;
                                                                                                                                                                                                                                                TextView textView22 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                                                if (textView22 != null) {
                                                                                                                                                                                                                                                    i3 = R.id.tv_left_ear;
                                                                                                                                                                                                                                                    TextView textView23 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                                                    if (textView23 != null) {
                                                                                                                                                                                                                                                        i3 = R.id.tv_off;
                                                                                                                                                                                                                                                        TextView textView24 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                                                        if (textView24 != null) {
                                                                                                                                                                                                                                                            i3 = R.id.tv_pass;
                                                                                                                                                                                                                                                            TextView textView25 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                                                            if (textView25 != null) {
                                                                                                                                                                                                                                                                i3 = R.id.tv_right_ear;
                                                                                                                                                                                                                                                                TextView textView26 = (TextView) e.g(view, i3);
                                                                                                                                                                                                                                                                if (textView26 != null) {
                                                                                                                                                                                                                                                                    return new FragmentDeviceBinding((ConstraintLayout) view, imageButton, appCompatButton, imageButton2, imageButton3, appCompatButton2, appCompatButton3, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, constraintLayout7, textView, textView2, imageView, imageView2, textView3, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, imageView9, imageView10, constraintLayout8, linearLayout, linearLayout2, linearLayout3, linearLayout4, constraintLayout9, constraintLayout10, constraintLayout11, textView4, linearLayout5, r41, r42, r43, r44, textView5, constraintLayout12, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23, textView24, textView25, textView26);
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static FragmentDeviceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentDeviceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_device, viewGroup, false);
        if (z4) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p1.a
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
