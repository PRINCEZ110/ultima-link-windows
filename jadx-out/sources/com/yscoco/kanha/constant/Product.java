package com.yscoco.kanha.constant;

import com.yscoco.kanha.R;
import com.yscoco.kanha.constant.protocol.UiAction;
import com.yscoco.kanha.constant.protocol.UiFunction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public abstract class Product {
    public static final Product TW_538 = new AnonymousClass1();
    public static final Product BOOM_141 = new AnonymousClass2();
    public static final Product BOOM_311 = new AnonymousClass3();
    public static final Product BOOM_181 = new AnonymousClass4();
    public static final Product N1 = new AnonymousClass5();

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final Product f8169x2 = new AnonymousClass6();
    public static final Product AK = new AnonymousClass7();
    public static final Product XH68 = new AnonymousClass8();
    public static final Product BOOM_211 = new AnonymousClass9();
    public static final Product X1 = new AnonymousClass10();
    public static final Product HNC69MB = new AnonymousClass11();
    public static final Product YT06_PRO = new AnonymousClass12();
    public static final Product GL06 = new AnonymousClass13();
    public static final Product ABC = new AnonymousClass14();
    private static final /* synthetic */ Product[] $VALUES = $values();

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$1, reason: invalid class name */
    public final enum AnonymousClass1 extends Product {
        public /* synthetic */ AnonymousClass1() {
            this("TW_538", 0);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.JL;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.TWS;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.mipmap.earphone;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 1;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.mipmap.earphone;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "Ultima Prime1";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK};
            ArrayList arrayList = new ArrayList(3);
            for (int i3 = 0; i3 < 3; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportSignatureBalanceEq() {
            return true;
        }

        private AnonymousClass1(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$10, reason: invalid class name */
    public final enum AnonymousClass10 extends Product {
        public /* synthetic */ AnonymousClass10() {
            this("X1", 9);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.JL;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.TWS;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.drawable.iv_earphone_x1;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 11;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.drawable.iv_earphone_x1;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "X1";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK};
            ArrayList arrayList = new ArrayList(3);
            for (int i3 = 0; i3 < 3; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportSignatureBalanceEq() {
            return true;
        }

        private AnonymousClass10(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$11, reason: invalid class name */
    public final enum AnonymousClass11 extends Product {
        public /* synthetic */ AnonymousClass11() {
            this("HNC69MB", 10);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.JL;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.HEAD_MOUNTED;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.drawable.iv_earphone_hnc69mb;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 12;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.drawable.iv_earphone_hnc69mb;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "HNC69MB";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK};
            ArrayList arrayList = new ArrayList(3);
            for (int i3 = 0; i3 < 3; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return false;
        }

        private AnonymousClass11(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$12, reason: invalid class name */
    public final enum AnonymousClass12 extends Product {
        public /* synthetic */ AnonymousClass12() {
            this("YT06_PRO", 11);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.BT;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.TWS;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.drawable.iv_earphone_yt06_pro;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 13;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.drawable.iv_earphone_yt06_pro;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "YT06 Pro";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK};
            ArrayList arrayList = new ArrayList(3);
            for (int i3 = 0; i3 < 3; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return false;
        }

        private AnonymousClass12(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$13, reason: invalid class name */
    public final enum AnonymousClass13 extends Product {
        public /* synthetic */ AnonymousClass13() {
            this("GL06", 12);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.JL;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.SPEAKER;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.drawable.iv_earphone_gl06;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 15;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.drawable.iv_earphone_gl06;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "Melody";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK};
            ArrayList arrayList = new ArrayList(3);
            for (int i3 = 0; i3 < 3; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportDualConnect() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportGameMode() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportLdac() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportSpatialAudio() {
            return false;
        }

        private AnonymousClass13(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$14, reason: invalid class name */
    public final enum AnonymousClass14 extends Product {
        public /* synthetic */ AnonymousClass14() {
            this("ABC", 13);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.BT;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.TWS;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.drawable.iv_earphone_abc;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 14;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.drawable.iv_earphone_abc;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "Mega 7";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK};
            ArrayList arrayList = new ArrayList(3);
            for (int i3 = 0; i3 < 3; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportDualConnect() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportGameMode() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportLdac() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportSignatureBalanceEq() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportSpatialAudio() {
            return false;
        }

        private AnonymousClass14(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$2, reason: invalid class name */
    public final enum AnonymousClass2 extends Product {
        public /* synthetic */ AnonymousClass2() {
            this("BOOM_141", 1);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.JL;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.TWS;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.drawable.earphone2;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 2;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.drawable.earphone2;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "BOOM_141";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK, UiAction.TRIPLE_HIT};
            ArrayList arrayList = new ArrayList(4);
            for (int i3 = 0; i3 < 4; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return true;
        }

        private AnonymousClass2(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$3, reason: invalid class name */
    public final enum AnonymousClass3 extends Product {
        public /* synthetic */ AnonymousClass3() {
            this("BOOM_311", 2);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.JL;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.TWS;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.mipmap.iv_earphone_311;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 3;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.mipmap.iv_earphone_311;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "BOOM_311";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK, UiAction.TRIPLE_HIT, UiAction.LONG_PRESS};
            ArrayList arrayList = new ArrayList(5);
            for (int i3 = 0; i3 < 5; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportSignatureBalanceEq() {
            return true;
        }

        private AnonymousClass3(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$4, reason: invalid class name */
    public final enum AnonymousClass4 extends Product {
        public /* synthetic */ AnonymousClass4() {
            this("BOOM_181", 3);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.JL;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.TWS;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.mipmap.earphone6;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 4;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.mipmap.earphone6;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "BOOM_181";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK};
            ArrayList arrayList = new ArrayList(3);
            for (int i3 = 0; i3 < 3; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return true;
        }

        private AnonymousClass4(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$5, reason: invalid class name */
    public final enum AnonymousClass5 extends Product {
        public /* synthetic */ AnonymousClass5() {
            this("N1", 4);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.JL;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.TWS;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.mipmap.iv_earphone_n1;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 6;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.mipmap.iv_earphone_n1;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "BOOM_181";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK};
            ArrayList arrayList = new ArrayList(3);
            for (int i3 = 0; i3 < 3; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return true;
        }

        private AnonymousClass5(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$6, reason: invalid class name */
    public final enum AnonymousClass6 extends Product {
        public /* synthetic */ AnonymousClass6() {
            this("x2", 5);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.JL;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.TWS;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.mipmap.earphone_x2;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 8;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.mipmap.earphone_x2;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "BOOM_181";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK};
            ArrayList arrayList = new ArrayList(3);
            for (int i3 = 0; i3 < 3; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return true;
        }

        private AnonymousClass6(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$7, reason: invalid class name */
    public final enum AnonymousClass7 extends Product {
        public /* synthetic */ AnonymousClass7() {
            this("AK", 6);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.JL;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.TWS;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.mipmap.earphone_ak;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 9;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.mipmap.earphone_ak;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "BOOM_181";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK};
            ArrayList arrayList = new ArrayList(3);
            for (int i3 = 0; i3 < 3; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return true;
        }

        private AnonymousClass7(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$8, reason: invalid class name */
    public final enum AnonymousClass8 extends Product {
        public /* synthetic */ AnonymousClass8() {
            this("XH68", 7);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.BT;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.TWS;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.mipmap.earphone_xh68;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 10;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.mipmap.earphone_xh68;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "XH-68B ANC";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK, UiAction.TRIPLE_HIT, UiAction.LONG_PRESS};
            ArrayList arrayList = new ArrayList(5);
            for (int i3 = 0; i3 < 5; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportDualConnect() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportLdac() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportSpatialAudio() {
            return true;
        }

        private AnonymousClass8(String str, int i3) {
            super(str, i3, 0);
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.constant.Product$9, reason: invalid class name */
    public final enum AnonymousClass9 extends Product {
        public /* synthetic */ AnonymousClass9() {
            this("BOOM_211", 8);
        }

        @Override // com.yscoco.kanha.constant.Product
        public DeviceChip getDeviceChip() {
            return DeviceChip.BT;
        }

        @Override // com.yscoco.kanha.constant.Product
        public HeadsetDeviceType getHeadsetDeviceType() {
            return HeadsetDeviceType.TWS;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductIcon() {
            return R.mipmap.earphone5;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductId() {
            return 5;
        }

        @Override // com.yscoco.kanha.constant.Product
        public int getProductImage() {
            return R.mipmap.earphone5;
        }

        @Override // com.yscoco.kanha.constant.Product
        public String getProductName() {
            return "BOOM_211";
        }

        @Override // com.yscoco.kanha.constant.Product
        public List<UiAction> getUiActions() {
            Object[] objArr = {UiAction.NONE, UiAction.CLICK, UiAction.DOUBLE_CLICK, UiAction.TRIPLE_HIT};
            ArrayList arrayList = new ArrayList(4);
            for (int i3 = 0; i3 < 4; i3++) {
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isCaseKeySetting() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupport() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportAnc() {
            return false;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportOta() {
            return true;
        }

        @Override // com.yscoco.kanha.constant.Product
        public boolean isSupportSignatureBalanceEq() {
            return true;
        }

        private AnonymousClass9(String str, int i3) {
            super(str, i3, 0);
        }
    }

    public enum HeadsetDeviceType {
        TWS,
        HEAD_MOUNTED,
        SPEAKER
    }

    private static /* synthetic */ Product[] $values() {
        return new Product[]{TW_538, BOOM_141, BOOM_311, BOOM_181, N1, f8169x2, AK, XH68, BOOM_211, X1, HNC69MB, YT06_PRO, GL06, ABC};
    }

    public /* synthetic */ Product(String str, int i3, int i6) {
        this(str, i3);
    }

    public static Product getProductById(int i3) {
        for (Product product : values()) {
            if (product.getProductId() == i3) {
                return product;
            }
        }
        return null;
    }

    public static boolean isSupportDevice(int i3) {
        for (Product product : values()) {
            if (product.getProductId() == i3) {
                return true;
            }
        }
        return false;
    }

    public static Product valueOf(String str) {
        return (Product) Enum.valueOf(Product.class, str);
    }

    public static Product[] values() {
        return (Product[]) $VALUES.clone();
    }

    public abstract DeviceChip getDeviceChip();

    public abstract HeadsetDeviceType getHeadsetDeviceType();

    public abstract int getProductIcon();

    public abstract int getProductId();

    public abstract int getProductImage();

    public abstract String getProductName();

    public List<UiAction> getUiActions() {
        UiAction[] uiActionArrValues = UiAction.values();
        ArrayList arrayList = new ArrayList(uiActionArrValues.length);
        for (UiAction uiAction : uiActionArrValues) {
            Objects.requireNonNull(uiAction);
            arrayList.add(uiAction);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public List<UiFunction> getUiFunction() {
        UiFunction[] uiFunctionArrValues = UiFunction.values();
        ArrayList arrayList = new ArrayList(uiFunctionArrValues.length);
        for (UiFunction uiFunction : uiFunctionArrValues) {
            Objects.requireNonNull(uiFunction);
            arrayList.add(uiFunction);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public abstract boolean isCaseKeySetting();

    public abstract boolean isSupport();

    public boolean isSupportAnc() {
        return false;
    }

    public boolean isSupportDualConnect() {
        return false;
    }

    public boolean isSupportGameMode() {
        return true;
    }

    public boolean isSupportLdac() {
        return false;
    }

    public boolean isSupportOta() {
        return false;
    }

    public boolean isSupportSignatureBalanceEq() {
        return false;
    }

    public boolean isSupportSpatialAudio() {
        return false;
    }

    private Product(String str, int i3) {
        super(str, i3);
    }
}
