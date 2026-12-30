package com.yscoco.kanha.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.l0;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.s1;
import com.blankj.utilcode.util.e;
import com.yscoco.kanha.R;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.constant.protocol.UiActionBT;
import com.yscoco.kanha.constant.protocol.UiFunctionBT;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.data.KeySettingItem;
import com.yscoco.kanha.data.UiInfoBT;
import com.yscoco.kanha.databinding.ItemKeySettingBinding;
import com.yscoco.kanha.manager.DeviceManager;

/* JADX INFO: loaded from: classes.dex */
public class KeySettingBtAdapter extends l0 {
    private OnItemClickListener onItemClickListener;
    private int side;

    /* JADX INFO: renamed from: com.yscoco.kanha.ui.adapter.KeySettingBtAdapter$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT;

        static {
            int[] iArr = new int[UiFunctionBT.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT = iArr;
            try {
                iArr[UiFunctionBT.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.RECALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.VOICE_ASSISTANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.PREVIOUS_SONG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.NEXT_SONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.INCREASE_VOLUME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.DECREASE_VOLUME.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.PLAY_OR_PAUSE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.GAME_MODE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.ANC_SETTING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.SPACE_MODE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public static class ItemViewHolder extends s1 {
        ItemKeySettingBinding binding;

        public ItemViewHolder(ItemKeySettingBinding itemKeySettingBinding) {
            super(itemKeySettingBinding.getRoot());
            this.binding = itemKeySettingBinding;
        }
    }

    public interface OnItemClickListener {
        void onClick(DeviceSide deviceSide, UiActionBT uiActionBT, UiFunctionBT uiFunctionBT);
    }

    public KeySettingBtAdapter() {
        super(new s() { // from class: com.yscoco.kanha.ui.adapter.KeySettingBtAdapter.1
            @Override // androidx.recyclerview.widget.s
            public boolean areContentsTheSame(KeySettingItem keySettingItem, KeySettingItem keySettingItem2) {
                return false;
            }

            @Override // androidx.recyclerview.widget.s
            public boolean areItemsTheSame(KeySettingItem keySettingItem, KeySettingItem keySettingItem2) {
                return keySettingItem.getDeviceSide() == keySettingItem2.getDeviceSide();
            }
        });
    }

    private int getUiFunctionStringbt(UiFunctionBT uiFunctionBT) {
        if (uiFunctionBT == null) {
            return R.string.none;
        }
        switch (AnonymousClass2.$SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[uiFunctionBT.ordinal()]) {
            case 1:
                return R.string.none;
            case 2:
                return R.string.callback;
            case 3:
                return R.string.voice_assistant;
            case 4:
                return R.string.previous_song;
            case 5:
                return R.string.next_song;
            case 6:
                return R.string.increase_volume;
            case 7:
                return R.string.decrease_volume;
            case 8:
                return R.string.play_or_pause;
            case 9:
                return R.string.game_mode;
            case 10:
                return R.string.anc;
            case 11:
                return R.string.space_mode;
            default:
                throw new IncompatibleClassChangeError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(UiInfoBT uiInfoBT, View view) {
        onItemClick(DeviceSide.LEFT, UiActionBT.LEFT_CLICK, uiInfoBT.getLeftOneClickFunction());
        setSide(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$1(UiInfoBT uiInfoBT, View view) {
        onItemClick(DeviceSide.LEFT, UiActionBT.LEFT_DOUBLE_CLICK, uiInfoBT.getLeftTwoClickFunction());
        setSide(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$10(UiInfoBT uiInfoBT, View view) {
        onItemClick(DeviceSide.RIGHT, UiActionBT.RIGHT_TRIPLE_HIT, uiInfoBT.getRightThreeClickFunction());
        setSide(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$11(UiInfoBT uiInfoBT, View view) {
        onItemClick(DeviceSide.RIGHT, UiActionBT.RIGHT_LONG_PRESS, uiInfoBT.getRightLongClickFunction());
        setSide(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$2(UiInfoBT uiInfoBT, View view) {
        onItemClick(DeviceSide.LEFT, UiActionBT.LEFT_TRIPLE_HIT, uiInfoBT.getLeftThreeClickFunction());
        setSide(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$3(UiInfoBT uiInfoBT, View view) {
        onItemClick(DeviceSide.LEFT, UiActionBT.LEFT_LONG_PRESS, uiInfoBT.getLeftLongClickFunction());
        setSide(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$4(UiInfoBT uiInfoBT, View view) {
        onItemClick(DeviceSide.CASE, UiActionBT.CASE_CLICK, uiInfoBT.getCaseOneClickFunction());
        setSide(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$5(UiInfoBT uiInfoBT, View view) {
        onItemClick(DeviceSide.CASE, UiActionBT.CASE_DOUBLE_CLICK, uiInfoBT.getCaseTwoClickFunction());
        setSide(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$6(UiInfoBT uiInfoBT, View view) {
        onItemClick(DeviceSide.CASE, UiActionBT.CASE_TRIPLE_HIT, uiInfoBT.getCaseThreeClickFunction());
        setSide(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$7(UiInfoBT uiInfoBT, View view) {
        onItemClick(DeviceSide.CASE, UiActionBT.CASE_LONG_PRESS, uiInfoBT.getCaseLongClickFunction());
        setSide(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$8(UiInfoBT uiInfoBT, View view) {
        onItemClick(DeviceSide.RIGHT, UiActionBT.RIGHT_CLICK, uiInfoBT.getRightOneClickFunction());
        setSide(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$9(UiInfoBT uiInfoBT, View view) {
        onItemClick(DeviceSide.RIGHT, UiActionBT.RIGHT_DOUBLE_CLICK, uiInfoBT.getRightTwoClickFunction());
        setSide(1);
    }

    private void setSide(int i3) {
        this.side = i3;
    }

    public int getSide() {
        return this.side;
    }

    @Override // androidx.recyclerview.widget.t0
    public void onBindViewHolder(s1 s1Var, int i3) {
        KeySettingItem keySettingItem = (KeySettingItem) getItem(i3);
        ItemKeySettingBinding itemKeySettingBinding = ((ItemViewHolder) s1Var).binding;
        DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        Product productById = Product.getProductById(currentDeviceInfo.getProductId());
        int imageResId = currentDeviceInfo.getImageResId();
        DeviceSide deviceSide = keySettingItem.getDeviceSide();
        DeviceSide deviceSide2 = DeviceSide.CASE;
        if (deviceSide != deviceSide2) {
            itemKeySettingBinding.ivKeySide.setBackgroundResource(imageResId);
        } else if (productById == Product.XH68) {
            itemKeySettingBinding.ivKeySide.setBackgroundResource(R.mipmap.earphone_xh68_case);
        }
        boolean z4 = productById == Product.XH68;
        boolean z6 = productById == Product.YT06_PRO;
        if (keySettingItem.getDeviceSide() != deviceSide2) {
            if (z4 || z6) {
                itemKeySettingBinding.keySettingForthClick.setVisibility(0);
                itemKeySettingBinding.keySettingTripleClick.setVisibility(0);
            } else {
                itemKeySettingBinding.keySettingForthClick.setVisibility(8);
                itemKeySettingBinding.keySettingTripleClick.setVisibility(0);
            }
        }
        final UiInfoBT uiInfoBT = keySettingItem.getUiInfoBT();
        if (keySettingItem.getDeviceSide() == DeviceSide.LEFT) {
            if (currentDeviceInfo.getSide() == 0) {
                itemKeySettingBinding.keySettingOneClick.setEnabled(false);
                itemKeySettingBinding.keySettingDoubleClick.setEnabled(false);
                itemKeySettingBinding.keySettingTripleClick.setEnabled(false);
                itemKeySettingBinding.keySettingForthClick.setEnabled(false);
                itemKeySettingBinding.keySettingOneClick.setBackgroundResource(R.drawable.bg_home_key_setting2);
                itemKeySettingBinding.keySettingOneClick.setAlpha(0.6f);
                itemKeySettingBinding.keySettingDoubleClick.setAlpha(0.6f);
                itemKeySettingBinding.keySettingTripleClick.setAlpha(0.6f);
                itemKeySettingBinding.keySettingForthClick.setAlpha(0.6f);
                itemKeySettingBinding.keySettingDoubleClick.setBackgroundResource(R.drawable.bg_home_key_setting2);
                itemKeySettingBinding.keySettingTripleClick.setBackgroundResource(R.drawable.bg_home_key_setting2);
                itemKeySettingBinding.keySettingForthClick.setBackgroundResource(R.drawable.bg_home_key_setting2);
            } else {
                itemKeySettingBinding.keySettingOneClick.setEnabled(true);
                itemKeySettingBinding.keySettingDoubleClick.setEnabled(true);
                itemKeySettingBinding.keySettingTripleClick.setEnabled(true);
                itemKeySettingBinding.keySettingForthClick.setEnabled(true);
                itemKeySettingBinding.keySettingOneClick.setAlpha(1.0f);
                itemKeySettingBinding.keySettingDoubleClick.setAlpha(1.0f);
                itemKeySettingBinding.keySettingTripleClick.setAlpha(1.0f);
                itemKeySettingBinding.keySettingForthClick.setAlpha(1.0f);
                itemKeySettingBinding.keySettingOneClick.setBackgroundResource(R.drawable.bg_home_eq_setting);
                itemKeySettingBinding.keySettingDoubleClick.setBackgroundResource(R.drawable.bg_home_eq_setting);
                itemKeySettingBinding.keySettingTripleClick.setBackgroundResource(R.drawable.bg_home_eq_setting);
                itemKeySettingBinding.keySettingForthClick.setBackgroundResource(R.drawable.bg_home_eq_setting);
            }
            itemKeySettingBinding.btChangeEarphone.setText(R.string.left_ear);
            itemKeySettingBinding.tvClickFun.setText(getUiFunctionStringbt(uiInfoBT.getLeftOneClickFunction()));
            itemKeySettingBinding.tvDoubleClickFun.setText(getUiFunctionStringbt(uiInfoBT.getLeftTwoClickFunction()));
            itemKeySettingBinding.tvTripleClickFun.setText(getUiFunctionStringbt(uiInfoBT.getLeftThreeClickFunction()));
            itemKeySettingBinding.tvLongPressFun.setText(getUiFunctionStringbt(uiInfoBT.getLeftLongClickFunction()));
            final int i6 = 0;
            itemKeySettingBinding.keySettingOneClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingBtAdapter f8201b;

                {
                    this.f8201b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i6) {
                        case 0:
                            this.f8201b.lambda$onBindViewHolder$0(uiInfoBT, view);
                            break;
                        case 1:
                            this.f8201b.lambda$onBindViewHolder$8(uiInfoBT, view);
                            break;
                        case 2:
                            this.f8201b.lambda$onBindViewHolder$9(uiInfoBT, view);
                            break;
                        case 3:
                            this.f8201b.lambda$onBindViewHolder$10(uiInfoBT, view);
                            break;
                        case 4:
                            this.f8201b.lambda$onBindViewHolder$11(uiInfoBT, view);
                            break;
                        case 5:
                            this.f8201b.lambda$onBindViewHolder$1(uiInfoBT, view);
                            break;
                        case 6:
                            this.f8201b.lambda$onBindViewHolder$2(uiInfoBT, view);
                            break;
                        case 7:
                            this.f8201b.lambda$onBindViewHolder$3(uiInfoBT, view);
                            break;
                        case 8:
                            this.f8201b.lambda$onBindViewHolder$4(uiInfoBT, view);
                            break;
                        case 9:
                            this.f8201b.lambda$onBindViewHolder$5(uiInfoBT, view);
                            break;
                        case 10:
                            this.f8201b.lambda$onBindViewHolder$6(uiInfoBT, view);
                            break;
                        default:
                            this.f8201b.lambda$onBindViewHolder$7(uiInfoBT, view);
                            break;
                    }
                }
            });
            final int i7 = 5;
            itemKeySettingBinding.keySettingDoubleClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingBtAdapter f8201b;

                {
                    this.f8201b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i7) {
                        case 0:
                            this.f8201b.lambda$onBindViewHolder$0(uiInfoBT, view);
                            break;
                        case 1:
                            this.f8201b.lambda$onBindViewHolder$8(uiInfoBT, view);
                            break;
                        case 2:
                            this.f8201b.lambda$onBindViewHolder$9(uiInfoBT, view);
                            break;
                        case 3:
                            this.f8201b.lambda$onBindViewHolder$10(uiInfoBT, view);
                            break;
                        case 4:
                            this.f8201b.lambda$onBindViewHolder$11(uiInfoBT, view);
                            break;
                        case 5:
                            this.f8201b.lambda$onBindViewHolder$1(uiInfoBT, view);
                            break;
                        case 6:
                            this.f8201b.lambda$onBindViewHolder$2(uiInfoBT, view);
                            break;
                        case 7:
                            this.f8201b.lambda$onBindViewHolder$3(uiInfoBT, view);
                            break;
                        case 8:
                            this.f8201b.lambda$onBindViewHolder$4(uiInfoBT, view);
                            break;
                        case 9:
                            this.f8201b.lambda$onBindViewHolder$5(uiInfoBT, view);
                            break;
                        case 10:
                            this.f8201b.lambda$onBindViewHolder$6(uiInfoBT, view);
                            break;
                        default:
                            this.f8201b.lambda$onBindViewHolder$7(uiInfoBT, view);
                            break;
                    }
                }
            });
            final int i8 = 6;
            itemKeySettingBinding.keySettingTripleClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingBtAdapter f8201b;

                {
                    this.f8201b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i8) {
                        case 0:
                            this.f8201b.lambda$onBindViewHolder$0(uiInfoBT, view);
                            break;
                        case 1:
                            this.f8201b.lambda$onBindViewHolder$8(uiInfoBT, view);
                            break;
                        case 2:
                            this.f8201b.lambda$onBindViewHolder$9(uiInfoBT, view);
                            break;
                        case 3:
                            this.f8201b.lambda$onBindViewHolder$10(uiInfoBT, view);
                            break;
                        case 4:
                            this.f8201b.lambda$onBindViewHolder$11(uiInfoBT, view);
                            break;
                        case 5:
                            this.f8201b.lambda$onBindViewHolder$1(uiInfoBT, view);
                            break;
                        case 6:
                            this.f8201b.lambda$onBindViewHolder$2(uiInfoBT, view);
                            break;
                        case 7:
                            this.f8201b.lambda$onBindViewHolder$3(uiInfoBT, view);
                            break;
                        case 8:
                            this.f8201b.lambda$onBindViewHolder$4(uiInfoBT, view);
                            break;
                        case 9:
                            this.f8201b.lambda$onBindViewHolder$5(uiInfoBT, view);
                            break;
                        case 10:
                            this.f8201b.lambda$onBindViewHolder$6(uiInfoBT, view);
                            break;
                        default:
                            this.f8201b.lambda$onBindViewHolder$7(uiInfoBT, view);
                            break;
                    }
                }
            });
            final int i9 = 7;
            itemKeySettingBinding.keySettingForthClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingBtAdapter f8201b;

                {
                    this.f8201b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i9) {
                        case 0:
                            this.f8201b.lambda$onBindViewHolder$0(uiInfoBT, view);
                            break;
                        case 1:
                            this.f8201b.lambda$onBindViewHolder$8(uiInfoBT, view);
                            break;
                        case 2:
                            this.f8201b.lambda$onBindViewHolder$9(uiInfoBT, view);
                            break;
                        case 3:
                            this.f8201b.lambda$onBindViewHolder$10(uiInfoBT, view);
                            break;
                        case 4:
                            this.f8201b.lambda$onBindViewHolder$11(uiInfoBT, view);
                            break;
                        case 5:
                            this.f8201b.lambda$onBindViewHolder$1(uiInfoBT, view);
                            break;
                        case 6:
                            this.f8201b.lambda$onBindViewHolder$2(uiInfoBT, view);
                            break;
                        case 7:
                            this.f8201b.lambda$onBindViewHolder$3(uiInfoBT, view);
                            break;
                        case 8:
                            this.f8201b.lambda$onBindViewHolder$4(uiInfoBT, view);
                            break;
                        case 9:
                            this.f8201b.lambda$onBindViewHolder$5(uiInfoBT, view);
                            break;
                        case 10:
                            this.f8201b.lambda$onBindViewHolder$6(uiInfoBT, view);
                            break;
                        default:
                            this.f8201b.lambda$onBindViewHolder$7(uiInfoBT, view);
                            break;
                    }
                }
            });
            return;
        }
        if (keySettingItem.getDeviceSide() == deviceSide2) {
            itemKeySettingBinding.keySettingTripleClick.setVisibility(0);
            itemKeySettingBinding.keySettingForthClick.setVisibility(0);
            itemKeySettingBinding.btChangeEarphone.setText("Case");
            itemKeySettingBinding.tvClickFun.setText(getUiFunctionStringbt(uiInfoBT.getCaseOneClickFunction()));
            itemKeySettingBinding.tvDoubleClickFun.setText(getUiFunctionStringbt(uiInfoBT.getCaseTwoClickFunction()));
            itemKeySettingBinding.tvTripleClickFun.setText(getUiFunctionStringbt(uiInfoBT.getCaseThreeClickFunction()));
            itemKeySettingBinding.tvLongPressFun.setText(getUiFunctionStringbt(uiInfoBT.getCaseLongClickFunction()));
            final int i10 = 8;
            itemKeySettingBinding.keySettingOneClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingBtAdapter f8201b;

                {
                    this.f8201b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            this.f8201b.lambda$onBindViewHolder$0(uiInfoBT, view);
                            break;
                        case 1:
                            this.f8201b.lambda$onBindViewHolder$8(uiInfoBT, view);
                            break;
                        case 2:
                            this.f8201b.lambda$onBindViewHolder$9(uiInfoBT, view);
                            break;
                        case 3:
                            this.f8201b.lambda$onBindViewHolder$10(uiInfoBT, view);
                            break;
                        case 4:
                            this.f8201b.lambda$onBindViewHolder$11(uiInfoBT, view);
                            break;
                        case 5:
                            this.f8201b.lambda$onBindViewHolder$1(uiInfoBT, view);
                            break;
                        case 6:
                            this.f8201b.lambda$onBindViewHolder$2(uiInfoBT, view);
                            break;
                        case 7:
                            this.f8201b.lambda$onBindViewHolder$3(uiInfoBT, view);
                            break;
                        case 8:
                            this.f8201b.lambda$onBindViewHolder$4(uiInfoBT, view);
                            break;
                        case 9:
                            this.f8201b.lambda$onBindViewHolder$5(uiInfoBT, view);
                            break;
                        case 10:
                            this.f8201b.lambda$onBindViewHolder$6(uiInfoBT, view);
                            break;
                        default:
                            this.f8201b.lambda$onBindViewHolder$7(uiInfoBT, view);
                            break;
                    }
                }
            });
            final int i11 = 9;
            itemKeySettingBinding.keySettingDoubleClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingBtAdapter f8201b;

                {
                    this.f8201b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i11) {
                        case 0:
                            this.f8201b.lambda$onBindViewHolder$0(uiInfoBT, view);
                            break;
                        case 1:
                            this.f8201b.lambda$onBindViewHolder$8(uiInfoBT, view);
                            break;
                        case 2:
                            this.f8201b.lambda$onBindViewHolder$9(uiInfoBT, view);
                            break;
                        case 3:
                            this.f8201b.lambda$onBindViewHolder$10(uiInfoBT, view);
                            break;
                        case 4:
                            this.f8201b.lambda$onBindViewHolder$11(uiInfoBT, view);
                            break;
                        case 5:
                            this.f8201b.lambda$onBindViewHolder$1(uiInfoBT, view);
                            break;
                        case 6:
                            this.f8201b.lambda$onBindViewHolder$2(uiInfoBT, view);
                            break;
                        case 7:
                            this.f8201b.lambda$onBindViewHolder$3(uiInfoBT, view);
                            break;
                        case 8:
                            this.f8201b.lambda$onBindViewHolder$4(uiInfoBT, view);
                            break;
                        case 9:
                            this.f8201b.lambda$onBindViewHolder$5(uiInfoBT, view);
                            break;
                        case 10:
                            this.f8201b.lambda$onBindViewHolder$6(uiInfoBT, view);
                            break;
                        default:
                            this.f8201b.lambda$onBindViewHolder$7(uiInfoBT, view);
                            break;
                    }
                }
            });
            final int i12 = 10;
            itemKeySettingBinding.keySettingTripleClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingBtAdapter f8201b;

                {
                    this.f8201b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i12) {
                        case 0:
                            this.f8201b.lambda$onBindViewHolder$0(uiInfoBT, view);
                            break;
                        case 1:
                            this.f8201b.lambda$onBindViewHolder$8(uiInfoBT, view);
                            break;
                        case 2:
                            this.f8201b.lambda$onBindViewHolder$9(uiInfoBT, view);
                            break;
                        case 3:
                            this.f8201b.lambda$onBindViewHolder$10(uiInfoBT, view);
                            break;
                        case 4:
                            this.f8201b.lambda$onBindViewHolder$11(uiInfoBT, view);
                            break;
                        case 5:
                            this.f8201b.lambda$onBindViewHolder$1(uiInfoBT, view);
                            break;
                        case 6:
                            this.f8201b.lambda$onBindViewHolder$2(uiInfoBT, view);
                            break;
                        case 7:
                            this.f8201b.lambda$onBindViewHolder$3(uiInfoBT, view);
                            break;
                        case 8:
                            this.f8201b.lambda$onBindViewHolder$4(uiInfoBT, view);
                            break;
                        case 9:
                            this.f8201b.lambda$onBindViewHolder$5(uiInfoBT, view);
                            break;
                        case 10:
                            this.f8201b.lambda$onBindViewHolder$6(uiInfoBT, view);
                            break;
                        default:
                            this.f8201b.lambda$onBindViewHolder$7(uiInfoBT, view);
                            break;
                    }
                }
            });
            final int i13 = 11;
            itemKeySettingBinding.keySettingForthClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingBtAdapter f8201b;

                {
                    this.f8201b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i13) {
                        case 0:
                            this.f8201b.lambda$onBindViewHolder$0(uiInfoBT, view);
                            break;
                        case 1:
                            this.f8201b.lambda$onBindViewHolder$8(uiInfoBT, view);
                            break;
                        case 2:
                            this.f8201b.lambda$onBindViewHolder$9(uiInfoBT, view);
                            break;
                        case 3:
                            this.f8201b.lambda$onBindViewHolder$10(uiInfoBT, view);
                            break;
                        case 4:
                            this.f8201b.lambda$onBindViewHolder$11(uiInfoBT, view);
                            break;
                        case 5:
                            this.f8201b.lambda$onBindViewHolder$1(uiInfoBT, view);
                            break;
                        case 6:
                            this.f8201b.lambda$onBindViewHolder$2(uiInfoBT, view);
                            break;
                        case 7:
                            this.f8201b.lambda$onBindViewHolder$3(uiInfoBT, view);
                            break;
                        case 8:
                            this.f8201b.lambda$onBindViewHolder$4(uiInfoBT, view);
                            break;
                        case 9:
                            this.f8201b.lambda$onBindViewHolder$5(uiInfoBT, view);
                            break;
                        case 10:
                            this.f8201b.lambda$onBindViewHolder$6(uiInfoBT, view);
                            break;
                        default:
                            this.f8201b.lambda$onBindViewHolder$7(uiInfoBT, view);
                            break;
                    }
                }
            });
            return;
        }
        if (currentDeviceInfo.getSide() == 1) {
            itemKeySettingBinding.keySettingOneClick.setEnabled(false);
            itemKeySettingBinding.keySettingOneClick.setAlpha(0.6f);
            e.e("setAlpha");
            itemKeySettingBinding.keySettingDoubleClick.setAlpha(0.6f);
            itemKeySettingBinding.keySettingTripleClick.setAlpha(0.6f);
            itemKeySettingBinding.keySettingForthClick.setAlpha(0.6f);
            itemKeySettingBinding.keySettingDoubleClick.setEnabled(false);
            itemKeySettingBinding.keySettingTripleClick.setEnabled(false);
            itemKeySettingBinding.keySettingForthClick.setEnabled(false);
            itemKeySettingBinding.keySettingOneClick.setBackgroundResource(R.drawable.bg_home_key_setting2);
            itemKeySettingBinding.keySettingDoubleClick.setBackgroundResource(R.drawable.bg_home_key_setting2);
            itemKeySettingBinding.keySettingTripleClick.setBackgroundResource(R.drawable.bg_home_key_setting2);
            itemKeySettingBinding.keySettingForthClick.setBackgroundResource(R.drawable.bg_home_key_setting2);
        } else {
            itemKeySettingBinding.keySettingOneClick.setEnabled(true);
            itemKeySettingBinding.keySettingDoubleClick.setEnabled(true);
            itemKeySettingBinding.keySettingTripleClick.setEnabled(true);
            itemKeySettingBinding.keySettingForthClick.setEnabled(true);
            itemKeySettingBinding.keySettingOneClick.setAlpha(1.0f);
            e.e("setAlpha2");
            itemKeySettingBinding.keySettingDoubleClick.setAlpha(1.0f);
            itemKeySettingBinding.keySettingTripleClick.setAlpha(1.0f);
            itemKeySettingBinding.keySettingForthClick.setAlpha(1.0f);
            itemKeySettingBinding.keySettingOneClick.setBackgroundResource(R.drawable.bg_home_eq_setting);
            itemKeySettingBinding.keySettingDoubleClick.setBackgroundResource(R.drawable.bg_home_eq_setting);
            itemKeySettingBinding.keySettingTripleClick.setBackgroundResource(R.drawable.bg_home_eq_setting);
            itemKeySettingBinding.keySettingForthClick.setBackgroundResource(R.drawable.bg_home_eq_setting);
        }
        itemKeySettingBinding.btChangeEarphone.setText(R.string.right_ear);
        itemKeySettingBinding.tvClickFun.setText(getUiFunctionStringbt(uiInfoBT.getRightOneClickFunction()));
        itemKeySettingBinding.tvDoubleClickFun.setText(getUiFunctionStringbt(uiInfoBT.getRightTwoClickFunction()));
        itemKeySettingBinding.tvTripleClickFun.setText(getUiFunctionStringbt(uiInfoBT.getRightThreeClickFunction()));
        itemKeySettingBinding.tvLongPressFun.setText(getUiFunctionStringbt(uiInfoBT.getRightLongClickFunction()));
        final int i14 = 1;
        itemKeySettingBinding.keySettingOneClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ KeySettingBtAdapter f8201b;

            {
                this.f8201b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i14) {
                    case 0:
                        this.f8201b.lambda$onBindViewHolder$0(uiInfoBT, view);
                        break;
                    case 1:
                        this.f8201b.lambda$onBindViewHolder$8(uiInfoBT, view);
                        break;
                    case 2:
                        this.f8201b.lambda$onBindViewHolder$9(uiInfoBT, view);
                        break;
                    case 3:
                        this.f8201b.lambda$onBindViewHolder$10(uiInfoBT, view);
                        break;
                    case 4:
                        this.f8201b.lambda$onBindViewHolder$11(uiInfoBT, view);
                        break;
                    case 5:
                        this.f8201b.lambda$onBindViewHolder$1(uiInfoBT, view);
                        break;
                    case 6:
                        this.f8201b.lambda$onBindViewHolder$2(uiInfoBT, view);
                        break;
                    case 7:
                        this.f8201b.lambda$onBindViewHolder$3(uiInfoBT, view);
                        break;
                    case 8:
                        this.f8201b.lambda$onBindViewHolder$4(uiInfoBT, view);
                        break;
                    case 9:
                        this.f8201b.lambda$onBindViewHolder$5(uiInfoBT, view);
                        break;
                    case 10:
                        this.f8201b.lambda$onBindViewHolder$6(uiInfoBT, view);
                        break;
                    default:
                        this.f8201b.lambda$onBindViewHolder$7(uiInfoBT, view);
                        break;
                }
            }
        });
        final int i15 = 2;
        itemKeySettingBinding.keySettingDoubleClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ KeySettingBtAdapter f8201b;

            {
                this.f8201b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i15) {
                    case 0:
                        this.f8201b.lambda$onBindViewHolder$0(uiInfoBT, view);
                        break;
                    case 1:
                        this.f8201b.lambda$onBindViewHolder$8(uiInfoBT, view);
                        break;
                    case 2:
                        this.f8201b.lambda$onBindViewHolder$9(uiInfoBT, view);
                        break;
                    case 3:
                        this.f8201b.lambda$onBindViewHolder$10(uiInfoBT, view);
                        break;
                    case 4:
                        this.f8201b.lambda$onBindViewHolder$11(uiInfoBT, view);
                        break;
                    case 5:
                        this.f8201b.lambda$onBindViewHolder$1(uiInfoBT, view);
                        break;
                    case 6:
                        this.f8201b.lambda$onBindViewHolder$2(uiInfoBT, view);
                        break;
                    case 7:
                        this.f8201b.lambda$onBindViewHolder$3(uiInfoBT, view);
                        break;
                    case 8:
                        this.f8201b.lambda$onBindViewHolder$4(uiInfoBT, view);
                        break;
                    case 9:
                        this.f8201b.lambda$onBindViewHolder$5(uiInfoBT, view);
                        break;
                    case 10:
                        this.f8201b.lambda$onBindViewHolder$6(uiInfoBT, view);
                        break;
                    default:
                        this.f8201b.lambda$onBindViewHolder$7(uiInfoBT, view);
                        break;
                }
            }
        });
        final int i16 = 3;
        itemKeySettingBinding.keySettingTripleClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ KeySettingBtAdapter f8201b;

            {
                this.f8201b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i16) {
                    case 0:
                        this.f8201b.lambda$onBindViewHolder$0(uiInfoBT, view);
                        break;
                    case 1:
                        this.f8201b.lambda$onBindViewHolder$8(uiInfoBT, view);
                        break;
                    case 2:
                        this.f8201b.lambda$onBindViewHolder$9(uiInfoBT, view);
                        break;
                    case 3:
                        this.f8201b.lambda$onBindViewHolder$10(uiInfoBT, view);
                        break;
                    case 4:
                        this.f8201b.lambda$onBindViewHolder$11(uiInfoBT, view);
                        break;
                    case 5:
                        this.f8201b.lambda$onBindViewHolder$1(uiInfoBT, view);
                        break;
                    case 6:
                        this.f8201b.lambda$onBindViewHolder$2(uiInfoBT, view);
                        break;
                    case 7:
                        this.f8201b.lambda$onBindViewHolder$3(uiInfoBT, view);
                        break;
                    case 8:
                        this.f8201b.lambda$onBindViewHolder$4(uiInfoBT, view);
                        break;
                    case 9:
                        this.f8201b.lambda$onBindViewHolder$5(uiInfoBT, view);
                        break;
                    case 10:
                        this.f8201b.lambda$onBindViewHolder$6(uiInfoBT, view);
                        break;
                    default:
                        this.f8201b.lambda$onBindViewHolder$7(uiInfoBT, view);
                        break;
                }
            }
        });
        final int i17 = 4;
        itemKeySettingBinding.keySettingForthClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ KeySettingBtAdapter f8201b;

            {
                this.f8201b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i17) {
                    case 0:
                        this.f8201b.lambda$onBindViewHolder$0(uiInfoBT, view);
                        break;
                    case 1:
                        this.f8201b.lambda$onBindViewHolder$8(uiInfoBT, view);
                        break;
                    case 2:
                        this.f8201b.lambda$onBindViewHolder$9(uiInfoBT, view);
                        break;
                    case 3:
                        this.f8201b.lambda$onBindViewHolder$10(uiInfoBT, view);
                        break;
                    case 4:
                        this.f8201b.lambda$onBindViewHolder$11(uiInfoBT, view);
                        break;
                    case 5:
                        this.f8201b.lambda$onBindViewHolder$1(uiInfoBT, view);
                        break;
                    case 6:
                        this.f8201b.lambda$onBindViewHolder$2(uiInfoBT, view);
                        break;
                    case 7:
                        this.f8201b.lambda$onBindViewHolder$3(uiInfoBT, view);
                        break;
                    case 8:
                        this.f8201b.lambda$onBindViewHolder$4(uiInfoBT, view);
                        break;
                    case 9:
                        this.f8201b.lambda$onBindViewHolder$5(uiInfoBT, view);
                        break;
                    case 10:
                        this.f8201b.lambda$onBindViewHolder$6(uiInfoBT, view);
                        break;
                    default:
                        this.f8201b.lambda$onBindViewHolder$7(uiInfoBT, view);
                        break;
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.t0
    public s1 onCreateViewHolder(ViewGroup viewGroup, int i3) {
        return new ItemViewHolder(ItemKeySettingBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void onItemClick(DeviceSide deviceSide, UiActionBT uiActionBT, UiFunctionBT uiFunctionBT) {
        OnItemClickListener onItemClickListener = this.onItemClickListener;
        if (onItemClickListener == null) {
            return;
        }
        onItemClickListener.onClick(deviceSide, uiActionBT, uiFunctionBT);
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }
}
