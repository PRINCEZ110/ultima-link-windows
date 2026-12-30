package com.bytedance.tools.codelocator.model;

import com.google.gson.annotations.SerializedName;
import com.umeng.analytics.pro.ay;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WApplication implements Serializable {

    @SerializedName("b7")
    private WActivity mActivity;

    @SerializedName("by")
    private int mAndroidVersion;

    @SerializedName("bb")
    private HashMap<String, String> mAppInfo;

    @SerializedName("ag")
    private String mClassName;

    @SerializedName("ba")
    private List<Object> mColorInfo;

    @SerializedName("bj")
    private float mDensity;

    @SerializedName("bk")
    private int mDensityDpi;

    @SerializedName("bz")
    private String mDeviceInfo;

    @SerializedName("c0")
    private String mFetchUrl;

    @SerializedName("b8")
    private WFile mFile;

    @SerializedName("bi")
    private long mGrabTime;

    @SerializedName("b6")
    private String mHClassName;

    @SerializedName("b5")
    private boolean mIsMainThread;

    @SerializedName("bp")
    private String mMinPluginVersion;

    @SerializedName("bm")
    private int mNavigationBarHeight;

    @SerializedName("bn")
    private int mOrientation;

    @SerializedName("bv")
    private int mOverrideScreenHeight;

    @SerializedName("bu")
    private int mOverrideScreenWidth;

    @SerializedName("bd")
    private String mPackageName;

    @SerializedName("bx")
    private int mPhysicalHeight;

    @SerializedName("bw")
    private int mPhysicalWidth;

    @SerializedName("be")
    private String mProjectName;

    @SerializedName("bt")
    private int mRealHeight;

    @SerializedName("bs")
    private int mRealWidth;

    @SerializedName("bc")
    private List<Object> mSchemaInfos;

    @SerializedName("br")
    private int mScreenHeight;

    @SerializedName("bq")
    private int mScreenWidth;

    @SerializedName("bo")
    private String mSdkVersion;

    @SerializedName("b9")
    private List<Object> mShowInfos;

    @SerializedName(ay.f7056t)
    private int mStatusBarHeight;

    @SerializedName("bf")
    private boolean mIsDebug = true;

    @SerializedName("bg")
    private boolean mFromSdk = true;

    @SerializedName("bh")
    private boolean mHasSDK = true;

    public final WActivity a() {
        return this.mActivity;
    }

    public final HashMap b() {
        return this.mAppInfo;
    }

    public final boolean c() {
        return this.mIsDebug;
    }

    public final void d(WActivity wActivity) {
        this.mActivity = wActivity;
    }

    public final void e(int i3) {
        this.mAndroidVersion = i3;
    }

    public final void f(HashMap map) {
        this.mAppInfo = map;
    }

    public final void g(String str) {
        this.mClassName = str;
    }

    public final void h(List list) {
        this.mColorInfo = list;
    }

    public final void i(float f) {
        this.mDensity = f;
    }

    public final void j(int i3) {
        this.mDensityDpi = i3;
    }

    public final void k(String str) {
        this.mDeviceInfo = str;
    }

    public final void l(String str) {
        this.mFetchUrl = str;
    }

    public final void m(long j2) {
        this.mGrabTime = j2;
    }

    public final void n(String str) {
        this.mHClassName = str;
    }

    public final void o(boolean z4) {
        this.mIsDebug = z4;
    }

    public final void p(boolean z4) {
        this.mIsMainThread = z4;
    }

    public final void q() {
        this.mMinPluginVersion = "2.0.0";
    }

    public final void r(int i3) {
        this.mNavigationBarHeight = i3;
    }

    public final void s(int i3) {
        this.mOrientation = i3;
    }

    public final void t(String str) {
        this.mPackageName = str;
    }

    public final void u(int i3) {
        this.mRealHeight = i3;
    }

    public final void v(int i3) {
        this.mRealWidth = i3;
    }

    public final void w() {
        this.mSdkVersion = "2.0.4";
    }

    public final void x(List list) {
        this.mShowInfos = list;
    }

    public final void y(int i3) {
        this.mStatusBarHeight = i3;
    }
}
