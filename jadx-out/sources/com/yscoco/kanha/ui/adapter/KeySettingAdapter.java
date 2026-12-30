package com.yscoco.kanha.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.l0;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.s1;
import com.yscoco.kanha.R;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.constant.protocol.UiAction;
import com.yscoco.kanha.constant.protocol.UiFunction;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.data.KeySettingItem;
import com.yscoco.kanha.data.UiInfo;
import com.yscoco.kanha.databinding.ItemKeySettingBinding;
import com.yscoco.kanha.manager.DeviceManager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class KeySettingAdapter extends l0 {
    private OnItemClickListener onItemClickListener;
    private int side;

    /* JADX INFO: renamed from: com.yscoco.kanha.ui.adapter.KeySettingAdapter$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction;

        static {
            int[] iArr = new int[UiFunction.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction = iArr;
            try {
                iArr[UiFunction.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.PREVIOUS_SONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.NEXT_SONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.INCREASE_VOLUME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.DECREASE_VOLUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.PLAY_OR_PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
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
        void onClick(DeviceSide deviceSide, UiAction uiAction, UiFunction uiFunction);
    }

    public KeySettingAdapter() {
        super(new s() { // from class: com.yscoco.kanha.ui.adapter.KeySettingAdapter.1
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

    private int getUiFunctionString(UiFunction uiFunction) {
        if (uiFunction == null) {
            return R.string.none;
        }
        switch (AnonymousClass2.$SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[uiFunction.ordinal()]) {
            case 1:
                return R.string.none;
            case 2:
                return R.string.previous_song;
            case 3:
                return R.string.next_song;
            case 4:
                return R.string.increase_volume;
            case 5:
                return R.string.decrease_volume;
            case 6:
                return R.string.play_or_pause;
            default:
                throw new IncompatibleClassChangeError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(UiInfo uiInfo, View view) {
        onItemClick(DeviceSide.LEFT, UiAction.CLICK, uiInfo.getLeftOneClickFunction());
        setSide(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$1(UiInfo uiInfo, View view) {
        onItemClick(DeviceSide.LEFT, UiAction.DOUBLE_CLICK, uiInfo.getLeftTwoClickFunction());
        setSide(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$10(UiInfo uiInfo, View view) {
        onItemClick(DeviceSide.RIGHT, UiAction.TRIPLE_HIT, uiInfo.getRightThreeClickFunction());
        setSide(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$11(UiInfo uiInfo, View view) {
        onItemClick(DeviceSide.RIGHT, UiAction.LONG_PRESS, uiInfo.getRightLongClickFunction());
        setSide(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$2(UiInfo uiInfo, View view) {
        onItemClick(DeviceSide.LEFT, UiAction.TRIPLE_HIT, uiInfo.getLeftThreeClickFunction());
        setSide(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$3(UiInfo uiInfo, View view) {
        onItemClick(DeviceSide.LEFT, UiAction.LONG_PRESS, uiInfo.getLeftLongClickFunction());
        setSide(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$4(UiInfo uiInfo, View view) {
        onItemClick(DeviceSide.CASE, UiAction.CLICK, uiInfo.getCaseOneClickFunction());
        setSide(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$5(UiInfo uiInfo, View view) {
        onItemClick(DeviceSide.CASE, UiAction.DOUBLE_CLICK, uiInfo.getCaseTwoClickFunction());
        setSide(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$6(UiInfo uiInfo, View view) {
        onItemClick(DeviceSide.CASE, UiAction.TRIPLE_HIT, uiInfo.getCaseThreeClickFunction());
        setSide(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$7(UiInfo uiInfo, View view) {
        onItemClick(DeviceSide.CASE, UiAction.LONG_PRESS, uiInfo.getCaseLongClickFunction());
        setSide(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$8(UiInfo uiInfo, View view) {
        onItemClick(DeviceSide.RIGHT, UiAction.CLICK, uiInfo.getRightOneClickFunction());
        setSide(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$9(UiInfo uiInfo, View view) {
        onItemClick(DeviceSide.RIGHT, UiAction.DOUBLE_CLICK, uiInfo.getRightTwoClickFunction());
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
        itemKeySettingBinding.ivKeySide.setBackgroundResource(currentDeviceInfo.getImageResId());
        List<UiAction> uiActions = Product.getProductById(currentDeviceInfo.getProductId()).getUiActions();
        DeviceSide deviceSide = keySettingItem.getDeviceSide();
        DeviceSide deviceSide2 = DeviceSide.CASE;
        if (deviceSide != deviceSide2) {
            if (!uiActions.contains(UiAction.LONG_PRESS)) {
                itemKeySettingBinding.keySettingForthClick.setVisibility(8);
            }
            if (!uiActions.contains(UiAction.TRIPLE_HIT)) {
                itemKeySettingBinding.keySettingTripleClick.setVisibility(8);
            }
        }
        final UiInfo uiInfo = keySettingItem.getUiInfo();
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
            itemKeySettingBinding.tvClickFun.setText(getUiFunctionString(uiInfo.getLeftOneClickFunction()));
            itemKeySettingBinding.tvDoubleClickFun.setText(getUiFunctionString(uiInfo.getLeftTwoClickFunction()));
            itemKeySettingBinding.tvTripleClickFun.setText(getUiFunctionString(uiInfo.getLeftThreeClickFunction()));
            itemKeySettingBinding.tvLongPressFun.setText(getUiFunctionString(uiInfo.getLeftLongClickFunction()));
            final int i6 = 0;
            itemKeySettingBinding.keySettingOneClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingAdapter f8198b;

                {
                    this.f8198b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i6) {
                        case 0:
                            this.f8198b.lambda$onBindViewHolder$0(uiInfo, view);
                            break;
                        case 1:
                            this.f8198b.lambda$onBindViewHolder$8(uiInfo, view);
                            break;
                        case 2:
                            this.f8198b.lambda$onBindViewHolder$9(uiInfo, view);
                            break;
                        case 3:
                            this.f8198b.lambda$onBindViewHolder$10(uiInfo, view);
                            break;
                        case 4:
                            this.f8198b.lambda$onBindViewHolder$11(uiInfo, view);
                            break;
                        case 5:
                            this.f8198b.lambda$onBindViewHolder$1(uiInfo, view);
                            break;
                        case 6:
                            this.f8198b.lambda$onBindViewHolder$2(uiInfo, view);
                            break;
                        case 7:
                            this.f8198b.lambda$onBindViewHolder$3(uiInfo, view);
                            break;
                        case 8:
                            this.f8198b.lambda$onBindViewHolder$4(uiInfo, view);
                            break;
                        case 9:
                            this.f8198b.lambda$onBindViewHolder$5(uiInfo, view);
                            break;
                        case 10:
                            this.f8198b.lambda$onBindViewHolder$6(uiInfo, view);
                            break;
                        default:
                            this.f8198b.lambda$onBindViewHolder$7(uiInfo, view);
                            break;
                    }
                }
            });
            final int i7 = 5;
            itemKeySettingBinding.keySettingDoubleClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingAdapter f8198b;

                {
                    this.f8198b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i7) {
                        case 0:
                            this.f8198b.lambda$onBindViewHolder$0(uiInfo, view);
                            break;
                        case 1:
                            this.f8198b.lambda$onBindViewHolder$8(uiInfo, view);
                            break;
                        case 2:
                            this.f8198b.lambda$onBindViewHolder$9(uiInfo, view);
                            break;
                        case 3:
                            this.f8198b.lambda$onBindViewHolder$10(uiInfo, view);
                            break;
                        case 4:
                            this.f8198b.lambda$onBindViewHolder$11(uiInfo, view);
                            break;
                        case 5:
                            this.f8198b.lambda$onBindViewHolder$1(uiInfo, view);
                            break;
                        case 6:
                            this.f8198b.lambda$onBindViewHolder$2(uiInfo, view);
                            break;
                        case 7:
                            this.f8198b.lambda$onBindViewHolder$3(uiInfo, view);
                            break;
                        case 8:
                            this.f8198b.lambda$onBindViewHolder$4(uiInfo, view);
                            break;
                        case 9:
                            this.f8198b.lambda$onBindViewHolder$5(uiInfo, view);
                            break;
                        case 10:
                            this.f8198b.lambda$onBindViewHolder$6(uiInfo, view);
                            break;
                        default:
                            this.f8198b.lambda$onBindViewHolder$7(uiInfo, view);
                            break;
                    }
                }
            });
            final int i8 = 6;
            itemKeySettingBinding.keySettingTripleClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingAdapter f8198b;

                {
                    this.f8198b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i8) {
                        case 0:
                            this.f8198b.lambda$onBindViewHolder$0(uiInfo, view);
                            break;
                        case 1:
                            this.f8198b.lambda$onBindViewHolder$8(uiInfo, view);
                            break;
                        case 2:
                            this.f8198b.lambda$onBindViewHolder$9(uiInfo, view);
                            break;
                        case 3:
                            this.f8198b.lambda$onBindViewHolder$10(uiInfo, view);
                            break;
                        case 4:
                            this.f8198b.lambda$onBindViewHolder$11(uiInfo, view);
                            break;
                        case 5:
                            this.f8198b.lambda$onBindViewHolder$1(uiInfo, view);
                            break;
                        case 6:
                            this.f8198b.lambda$onBindViewHolder$2(uiInfo, view);
                            break;
                        case 7:
                            this.f8198b.lambda$onBindViewHolder$3(uiInfo, view);
                            break;
                        case 8:
                            this.f8198b.lambda$onBindViewHolder$4(uiInfo, view);
                            break;
                        case 9:
                            this.f8198b.lambda$onBindViewHolder$5(uiInfo, view);
                            break;
                        case 10:
                            this.f8198b.lambda$onBindViewHolder$6(uiInfo, view);
                            break;
                        default:
                            this.f8198b.lambda$onBindViewHolder$7(uiInfo, view);
                            break;
                    }
                }
            });
            final int i9 = 7;
            itemKeySettingBinding.keySettingForthClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingAdapter f8198b;

                {
                    this.f8198b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i9) {
                        case 0:
                            this.f8198b.lambda$onBindViewHolder$0(uiInfo, view);
                            break;
                        case 1:
                            this.f8198b.lambda$onBindViewHolder$8(uiInfo, view);
                            break;
                        case 2:
                            this.f8198b.lambda$onBindViewHolder$9(uiInfo, view);
                            break;
                        case 3:
                            this.f8198b.lambda$onBindViewHolder$10(uiInfo, view);
                            break;
                        case 4:
                            this.f8198b.lambda$onBindViewHolder$11(uiInfo, view);
                            break;
                        case 5:
                            this.f8198b.lambda$onBindViewHolder$1(uiInfo, view);
                            break;
                        case 6:
                            this.f8198b.lambda$onBindViewHolder$2(uiInfo, view);
                            break;
                        case 7:
                            this.f8198b.lambda$onBindViewHolder$3(uiInfo, view);
                            break;
                        case 8:
                            this.f8198b.lambda$onBindViewHolder$4(uiInfo, view);
                            break;
                        case 9:
                            this.f8198b.lambda$onBindViewHolder$5(uiInfo, view);
                            break;
                        case 10:
                            this.f8198b.lambda$onBindViewHolder$6(uiInfo, view);
                            break;
                        default:
                            this.f8198b.lambda$onBindViewHolder$7(uiInfo, view);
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
            itemKeySettingBinding.tvClickFun.setText(getUiFunctionString(uiInfo.getCaseOneClickFunction()));
            itemKeySettingBinding.tvDoubleClickFun.setText(getUiFunctionString(uiInfo.getCaseTwoClickFunction()));
            itemKeySettingBinding.tvTripleClickFun.setText(getUiFunctionString(uiInfo.getCaseThreeClickFunction()));
            itemKeySettingBinding.tvLongPressFun.setText(getUiFunctionString(uiInfo.getCaseLongClickFunction()));
            final int i10 = 8;
            itemKeySettingBinding.keySettingOneClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingAdapter f8198b;

                {
                    this.f8198b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            this.f8198b.lambda$onBindViewHolder$0(uiInfo, view);
                            break;
                        case 1:
                            this.f8198b.lambda$onBindViewHolder$8(uiInfo, view);
                            break;
                        case 2:
                            this.f8198b.lambda$onBindViewHolder$9(uiInfo, view);
                            break;
                        case 3:
                            this.f8198b.lambda$onBindViewHolder$10(uiInfo, view);
                            break;
                        case 4:
                            this.f8198b.lambda$onBindViewHolder$11(uiInfo, view);
                            break;
                        case 5:
                            this.f8198b.lambda$onBindViewHolder$1(uiInfo, view);
                            break;
                        case 6:
                            this.f8198b.lambda$onBindViewHolder$2(uiInfo, view);
                            break;
                        case 7:
                            this.f8198b.lambda$onBindViewHolder$3(uiInfo, view);
                            break;
                        case 8:
                            this.f8198b.lambda$onBindViewHolder$4(uiInfo, view);
                            break;
                        case 9:
                            this.f8198b.lambda$onBindViewHolder$5(uiInfo, view);
                            break;
                        case 10:
                            this.f8198b.lambda$onBindViewHolder$6(uiInfo, view);
                            break;
                        default:
                            this.f8198b.lambda$onBindViewHolder$7(uiInfo, view);
                            break;
                    }
                }
            });
            final int i11 = 9;
            itemKeySettingBinding.keySettingDoubleClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingAdapter f8198b;

                {
                    this.f8198b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i11) {
                        case 0:
                            this.f8198b.lambda$onBindViewHolder$0(uiInfo, view);
                            break;
                        case 1:
                            this.f8198b.lambda$onBindViewHolder$8(uiInfo, view);
                            break;
                        case 2:
                            this.f8198b.lambda$onBindViewHolder$9(uiInfo, view);
                            break;
                        case 3:
                            this.f8198b.lambda$onBindViewHolder$10(uiInfo, view);
                            break;
                        case 4:
                            this.f8198b.lambda$onBindViewHolder$11(uiInfo, view);
                            break;
                        case 5:
                            this.f8198b.lambda$onBindViewHolder$1(uiInfo, view);
                            break;
                        case 6:
                            this.f8198b.lambda$onBindViewHolder$2(uiInfo, view);
                            break;
                        case 7:
                            this.f8198b.lambda$onBindViewHolder$3(uiInfo, view);
                            break;
                        case 8:
                            this.f8198b.lambda$onBindViewHolder$4(uiInfo, view);
                            break;
                        case 9:
                            this.f8198b.lambda$onBindViewHolder$5(uiInfo, view);
                            break;
                        case 10:
                            this.f8198b.lambda$onBindViewHolder$6(uiInfo, view);
                            break;
                        default:
                            this.f8198b.lambda$onBindViewHolder$7(uiInfo, view);
                            break;
                    }
                }
            });
            final int i12 = 10;
            itemKeySettingBinding.keySettingTripleClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingAdapter f8198b;

                {
                    this.f8198b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i12) {
                        case 0:
                            this.f8198b.lambda$onBindViewHolder$0(uiInfo, view);
                            break;
                        case 1:
                            this.f8198b.lambda$onBindViewHolder$8(uiInfo, view);
                            break;
                        case 2:
                            this.f8198b.lambda$onBindViewHolder$9(uiInfo, view);
                            break;
                        case 3:
                            this.f8198b.lambda$onBindViewHolder$10(uiInfo, view);
                            break;
                        case 4:
                            this.f8198b.lambda$onBindViewHolder$11(uiInfo, view);
                            break;
                        case 5:
                            this.f8198b.lambda$onBindViewHolder$1(uiInfo, view);
                            break;
                        case 6:
                            this.f8198b.lambda$onBindViewHolder$2(uiInfo, view);
                            break;
                        case 7:
                            this.f8198b.lambda$onBindViewHolder$3(uiInfo, view);
                            break;
                        case 8:
                            this.f8198b.lambda$onBindViewHolder$4(uiInfo, view);
                            break;
                        case 9:
                            this.f8198b.lambda$onBindViewHolder$5(uiInfo, view);
                            break;
                        case 10:
                            this.f8198b.lambda$onBindViewHolder$6(uiInfo, view);
                            break;
                        default:
                            this.f8198b.lambda$onBindViewHolder$7(uiInfo, view);
                            break;
                    }
                }
            });
            final int i13 = 11;
            itemKeySettingBinding.keySettingForthClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ KeySettingAdapter f8198b;

                {
                    this.f8198b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i13) {
                        case 0:
                            this.f8198b.lambda$onBindViewHolder$0(uiInfo, view);
                            break;
                        case 1:
                            this.f8198b.lambda$onBindViewHolder$8(uiInfo, view);
                            break;
                        case 2:
                            this.f8198b.lambda$onBindViewHolder$9(uiInfo, view);
                            break;
                        case 3:
                            this.f8198b.lambda$onBindViewHolder$10(uiInfo, view);
                            break;
                        case 4:
                            this.f8198b.lambda$onBindViewHolder$11(uiInfo, view);
                            break;
                        case 5:
                            this.f8198b.lambda$onBindViewHolder$1(uiInfo, view);
                            break;
                        case 6:
                            this.f8198b.lambda$onBindViewHolder$2(uiInfo, view);
                            break;
                        case 7:
                            this.f8198b.lambda$onBindViewHolder$3(uiInfo, view);
                            break;
                        case 8:
                            this.f8198b.lambda$onBindViewHolder$4(uiInfo, view);
                            break;
                        case 9:
                            this.f8198b.lambda$onBindViewHolder$5(uiInfo, view);
                            break;
                        case 10:
                            this.f8198b.lambda$onBindViewHolder$6(uiInfo, view);
                            break;
                        default:
                            this.f8198b.lambda$onBindViewHolder$7(uiInfo, view);
                            break;
                    }
                }
            });
            return;
        }
        if (currentDeviceInfo.getSide() == 1) {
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
        itemKeySettingBinding.btChangeEarphone.setText(R.string.right_ear);
        itemKeySettingBinding.tvClickFun.setText(getUiFunctionString(uiInfo.getRightOneClickFunction()));
        itemKeySettingBinding.tvDoubleClickFun.setText(getUiFunctionString(uiInfo.getRightTwoClickFunction()));
        itemKeySettingBinding.tvTripleClickFun.setText(getUiFunctionString(uiInfo.getRightThreeClickFunction()));
        itemKeySettingBinding.tvLongPressFun.setText(getUiFunctionString(uiInfo.getRightLongClickFunction()));
        final int i14 = 1;
        itemKeySettingBinding.keySettingOneClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ KeySettingAdapter f8198b;

            {
                this.f8198b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i14) {
                    case 0:
                        this.f8198b.lambda$onBindViewHolder$0(uiInfo, view);
                        break;
                    case 1:
                        this.f8198b.lambda$onBindViewHolder$8(uiInfo, view);
                        break;
                    case 2:
                        this.f8198b.lambda$onBindViewHolder$9(uiInfo, view);
                        break;
                    case 3:
                        this.f8198b.lambda$onBindViewHolder$10(uiInfo, view);
                        break;
                    case 4:
                        this.f8198b.lambda$onBindViewHolder$11(uiInfo, view);
                        break;
                    case 5:
                        this.f8198b.lambda$onBindViewHolder$1(uiInfo, view);
                        break;
                    case 6:
                        this.f8198b.lambda$onBindViewHolder$2(uiInfo, view);
                        break;
                    case 7:
                        this.f8198b.lambda$onBindViewHolder$3(uiInfo, view);
                        break;
                    case 8:
                        this.f8198b.lambda$onBindViewHolder$4(uiInfo, view);
                        break;
                    case 9:
                        this.f8198b.lambda$onBindViewHolder$5(uiInfo, view);
                        break;
                    case 10:
                        this.f8198b.lambda$onBindViewHolder$6(uiInfo, view);
                        break;
                    default:
                        this.f8198b.lambda$onBindViewHolder$7(uiInfo, view);
                        break;
                }
            }
        });
        final int i15 = 2;
        itemKeySettingBinding.keySettingDoubleClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ KeySettingAdapter f8198b;

            {
                this.f8198b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i15) {
                    case 0:
                        this.f8198b.lambda$onBindViewHolder$0(uiInfo, view);
                        break;
                    case 1:
                        this.f8198b.lambda$onBindViewHolder$8(uiInfo, view);
                        break;
                    case 2:
                        this.f8198b.lambda$onBindViewHolder$9(uiInfo, view);
                        break;
                    case 3:
                        this.f8198b.lambda$onBindViewHolder$10(uiInfo, view);
                        break;
                    case 4:
                        this.f8198b.lambda$onBindViewHolder$11(uiInfo, view);
                        break;
                    case 5:
                        this.f8198b.lambda$onBindViewHolder$1(uiInfo, view);
                        break;
                    case 6:
                        this.f8198b.lambda$onBindViewHolder$2(uiInfo, view);
                        break;
                    case 7:
                        this.f8198b.lambda$onBindViewHolder$3(uiInfo, view);
                        break;
                    case 8:
                        this.f8198b.lambda$onBindViewHolder$4(uiInfo, view);
                        break;
                    case 9:
                        this.f8198b.lambda$onBindViewHolder$5(uiInfo, view);
                        break;
                    case 10:
                        this.f8198b.lambda$onBindViewHolder$6(uiInfo, view);
                        break;
                    default:
                        this.f8198b.lambda$onBindViewHolder$7(uiInfo, view);
                        break;
                }
            }
        });
        final int i16 = 3;
        itemKeySettingBinding.keySettingTripleClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ KeySettingAdapter f8198b;

            {
                this.f8198b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i16) {
                    case 0:
                        this.f8198b.lambda$onBindViewHolder$0(uiInfo, view);
                        break;
                    case 1:
                        this.f8198b.lambda$onBindViewHolder$8(uiInfo, view);
                        break;
                    case 2:
                        this.f8198b.lambda$onBindViewHolder$9(uiInfo, view);
                        break;
                    case 3:
                        this.f8198b.lambda$onBindViewHolder$10(uiInfo, view);
                        break;
                    case 4:
                        this.f8198b.lambda$onBindViewHolder$11(uiInfo, view);
                        break;
                    case 5:
                        this.f8198b.lambda$onBindViewHolder$1(uiInfo, view);
                        break;
                    case 6:
                        this.f8198b.lambda$onBindViewHolder$2(uiInfo, view);
                        break;
                    case 7:
                        this.f8198b.lambda$onBindViewHolder$3(uiInfo, view);
                        break;
                    case 8:
                        this.f8198b.lambda$onBindViewHolder$4(uiInfo, view);
                        break;
                    case 9:
                        this.f8198b.lambda$onBindViewHolder$5(uiInfo, view);
                        break;
                    case 10:
                        this.f8198b.lambda$onBindViewHolder$6(uiInfo, view);
                        break;
                    default:
                        this.f8198b.lambda$onBindViewHolder$7(uiInfo, view);
                        break;
                }
            }
        });
        final int i17 = 4;
        itemKeySettingBinding.keySettingForthClick.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.adapter.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ KeySettingAdapter f8198b;

            {
                this.f8198b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i17) {
                    case 0:
                        this.f8198b.lambda$onBindViewHolder$0(uiInfo, view);
                        break;
                    case 1:
                        this.f8198b.lambda$onBindViewHolder$8(uiInfo, view);
                        break;
                    case 2:
                        this.f8198b.lambda$onBindViewHolder$9(uiInfo, view);
                        break;
                    case 3:
                        this.f8198b.lambda$onBindViewHolder$10(uiInfo, view);
                        break;
                    case 4:
                        this.f8198b.lambda$onBindViewHolder$11(uiInfo, view);
                        break;
                    case 5:
                        this.f8198b.lambda$onBindViewHolder$1(uiInfo, view);
                        break;
                    case 6:
                        this.f8198b.lambda$onBindViewHolder$2(uiInfo, view);
                        break;
                    case 7:
                        this.f8198b.lambda$onBindViewHolder$3(uiInfo, view);
                        break;
                    case 8:
                        this.f8198b.lambda$onBindViewHolder$4(uiInfo, view);
                        break;
                    case 9:
                        this.f8198b.lambda$onBindViewHolder$5(uiInfo, view);
                        break;
                    case 10:
                        this.f8198b.lambda$onBindViewHolder$6(uiInfo, view);
                        break;
                    default:
                        this.f8198b.lambda$onBindViewHolder$7(uiInfo, view);
                        break;
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.t0
    public s1 onCreateViewHolder(ViewGroup viewGroup, int i3) {
        return new ItemViewHolder(ItemKeySettingBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void onItemClick(DeviceSide deviceSide, UiAction uiAction, UiFunction uiFunction) {
        OnItemClickListener onItemClickListener = this.onItemClickListener;
        if (onItemClickListener == null) {
            return;
        }
        onItemClickListener.onClick(deviceSide, uiAction, uiFunction);
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }
}
