package com.bytedance.tools.codelocator.model;

import com.google.gson.annotations.SerializedName;
import com.umeng.analytics.pro.bc;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class WView implements Serializable {

    @SerializedName("ao")
    private String mAdapterTag;

    @SerializedName("ae")
    private float mAlpha;

    @SerializedName("ap")
    private String mBackgroundColor;

    @SerializedName("g")
    private int mBottom;

    @SerializedName("a9")
    private boolean mCanProviderData;

    @SerializedName(bc.aB)
    private List<WView> mChildren;

    @SerializedName("ag")
    private String mClassName;

    @SerializedName("ah")
    private String mClickTag;

    @SerializedName("o")
    private int mDrawBottom;

    @SerializedName(bc.aD)
    private int mDrawLeft;

    @SerializedName("q")
    private int mDrawRight;

    @SerializedName("n")
    private int mDrawTop;

    @SerializedName("al")
    private String mDrawableTag;

    @SerializedName("b0")
    private List<ExtraInfo> mExtraInfos;

    @SerializedName("aj")
    private String mFindViewByIdTag;

    @SerializedName("a8")
    private int mFlags;

    @SerializedName(bc.aC)
    private int mId;

    @SerializedName("ac")
    private String mIdStr;

    @SerializedName("a1")
    private boolean mIsClickable;

    @SerializedName("a7")
    private boolean mIsEnabled;

    @SerializedName("a3")
    private boolean mIsFocusable;

    @SerializedName("a6")
    private boolean mIsFocused;

    @SerializedName("a2")
    private boolean mIsLongClickable;

    @SerializedName("a4")
    private boolean mIsPressed;

    @SerializedName("a5")
    private boolean mIsSelected;

    @SerializedName("a0")
    private int mLayoutHeight;

    @SerializedName("do")
    private boolean mLayoutRequested;

    @SerializedName(bc.aJ)
    private int mLayoutWidth;

    @SerializedName("d")
    private int mLeft;

    @SerializedName(bc.aL)
    private int mLeftOffset;

    @SerializedName("av")
    private int mLineHeight;

    @SerializedName("w")
    private int mMarginBottom;

    @SerializedName("x")
    private int mMarginLeft;

    @SerializedName("y")
    private int mMarginRight;

    @SerializedName(bc.aK)
    private int mMarginTop;

    @SerializedName("af")
    private String mMemAddr;

    @SerializedName(bc.aH)
    private int mPaddingBottom;

    @SerializedName(bc.aO)
    private int mPaddingLeft;

    @SerializedName(bc.aN)
    private int mPaddingRight;

    @SerializedName("r")
    private int mPaddingTop;

    @SerializedName("df")
    private float mPivotX;

    @SerializedName("dg")
    private float mPivotY;

    @SerializedName("e")
    private int mRight;

    @SerializedName("am")
    private int mScaleType;

    @SerializedName("j")
    private float mScaleX;

    @SerializedName("k")
    private float mScaleY;

    @SerializedName(bc.aM)
    private int mScrollX;

    @SerializedName(bc.aI)
    private int mScrollY;

    @SerializedName("b4")
    private String mShadowColor;

    @SerializedName("dn")
    private int mSlopBoundBottom;

    @SerializedName(bc.bx)
    private int mSlopBoundLeft;

    @SerializedName("dl")
    private int mSlopBoundRight;

    @SerializedName("dm")
    private int mSlopBoundUp;

    @SerializedName("au")
    private float mSpacingAdd;

    @SerializedName("ar")
    private String mSpan;

    @SerializedName("aq")
    private String mText;

    @SerializedName("aw")
    private int mTextAlignment;

    @SerializedName("as")
    private String mTextColor;

    @SerializedName("at")
    private float mTextSize;

    @SerializedName("f")
    private int mTop;

    @SerializedName("b")
    private int mTopOffset;

    @SerializedName("ai")
    private String mTouchTag;

    @SerializedName("l")
    private float mTranslationX;

    @SerializedName("m")
    private float mTranslationY;

    @SerializedName("an")
    private String mViewHolderTag;

    @SerializedName("ab")
    private char mVisibility;

    @SerializedName("ay")
    private JumpInfo mXmlJumpInfo;

    @SerializedName("ak")
    private String mXmlTag;

    @SerializedName("aa")
    private int mType = 0;

    @SerializedName("ax")
    private String mZIndex = "001";

    @SerializedName("az")
    private String mImagePath = null;

    @SerializedName("b1")
    private float mShadowDx = 0.0f;

    @SerializedName("b2")
    private float mShadowDy = 0.0f;

    @SerializedName("b3")
    private float mShadowRadius = 0.0f;

    public WView() {
        List list = Collections.EMPTY_LIST;
    }

    public final void A(int i3) {
        this.mMarginBottom = i3;
    }

    public final void B(int i3) {
        this.mMarginLeft = i3;
    }

    public final void C(int i3) {
        this.mMarginRight = i3;
    }

    public final void D(int i3) {
        this.mMarginTop = i3;
    }

    public final void E(String str) {
        this.mMemAddr = e.h(str);
    }

    public final void F(int i3) {
        this.mPaddingBottom = i3;
    }

    public final void G(int i3) {
        this.mPaddingLeft = i3;
    }

    public final void H(int i3) {
        this.mPaddingRight = i3;
    }

    public final void I(int i3) {
        this.mPaddingTop = i3;
    }

    public final void J(float f) {
        this.mPivotX = f;
    }

    public final void K(float f) {
        this.mPivotY = f;
    }

    public final void L(boolean z4) {
        this.mIsPressed = z4;
    }

    public final void M(int i3) {
        this.mRight = i3;
    }

    public final void N(int i3) {
        this.mScaleType = i3;
    }

    public final void O(float f) {
        this.mScaleX = f;
    }

    public final void P(float f) {
        this.mScaleY = f;
    }

    public final void Q(int i3) {
        this.mScrollX = i3;
    }

    public final void R(int i3) {
        this.mScrollY = i3;
    }

    public final void S(boolean z4) {
        this.mIsSelected = z4;
    }

    public final void T(String str) {
        this.mShadowColor = str;
    }

    public final void U(float f) {
        this.mShadowDx = f;
    }

    public final void V(float f) {
        this.mShadowDy = f;
    }

    public final void W(float f) {
        this.mShadowRadius = f;
    }

    public final void X(int i3) {
        this.mSlopBoundBottom = i3;
    }

    public final void Y(int i3) {
        this.mSlopBoundLeft = i3;
    }

    public final void Z(int i3) {
        this.mSlopBoundRight = i3;
    }

    public final WView a(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals(this.mMemAddr)) {
            return this;
        }
        int i3 = 0;
        while (true) {
            List<WView> list = this.mChildren;
            if (i3 >= (list == null ? 0 : list.size())) {
                return null;
            }
            List<WView> list2 = this.mChildren;
            WView wViewA = ((list2 != null && i3 < list2.size()) ? this.mChildren.get(i3) : null).a(str);
            if (wViewA != null) {
                return wViewA;
            }
            i3++;
        }
    }

    public final void a0(int i3) {
        this.mSlopBoundUp = i3;
    }

    public final String b() {
        return this.mBackgroundColor;
    }

    public final void b0(float f) {
        this.mSpacingAdd = f;
    }

    public final String c() {
        return this.mClickTag;
    }

    public final void c0(String str) {
        this.mSpan = str;
    }

    public final void d(String str) {
        this.mAdapterTag = str;
    }

    public final void d0(String str) {
        this.mText = str;
    }

    public final void e(float f) {
        this.mAlpha = f;
    }

    public final void e0(int i3) {
        this.mTextAlignment = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return e.f(this.mMemAddr, ((WView) obj).mMemAddr);
    }

    public final void f(String str) {
        this.mBackgroundColor = str;
    }

    public final void f0(String str) {
        this.mTextColor = str;
    }

    public final void g(int i3) {
        this.mBottom = i3;
    }

    public final void g0(float f) {
        this.mTextSize = f;
    }

    public final void h(boolean z4) {
        this.mCanProviderData = z4;
    }

    public final void h0(int i3) {
        this.mTop = i3;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.mMemAddr});
    }

    public final void i(ArrayList arrayList) {
        this.mChildren = arrayList;
    }

    public final void i0(String str) {
        this.mTouchTag = str;
    }

    public final void j(String str) {
        this.mClassName = str;
    }

    public final void j0(float f) {
        this.mTranslationX = f;
    }

    public final void k(String str) {
        this.mClickTag = str;
    }

    public final void k0(float f) {
        this.mTranslationY = f;
    }

    public final void l(boolean z4) {
        this.mIsClickable = z4;
    }

    public final void l0(int i3) {
        this.mType = i3;
    }

    public final void m(String str) {
        this.mDrawableTag = str;
    }

    public final void m0(String str) {
        this.mViewHolderTag = str;
    }

    public final void n(boolean z4) {
        this.mIsEnabled = z4;
    }

    public final void n0(char c2) {
        this.mVisibility = c2;
    }

    public final void o(String str) {
        this.mFindViewByIdTag = str;
    }

    public final void o0(String str) {
        this.mXmlTag = str;
    }

    public final void p(int i3) {
        this.mFlags = i3;
    }

    public final void q(boolean z4) {
        this.mIsFocusable = z4;
    }

    public final void r(boolean z4) {
        this.mIsFocused = z4;
    }

    public final void s(int i3) {
        this.mId = i3;
    }

    public final void t(String str) {
        this.mIdStr = str;
    }

    public final void u(int i3) {
        this.mLayoutHeight = i3;
    }

    public final void v(boolean z4) {
        this.mLayoutRequested = z4;
    }

    public final void w(int i3) {
        this.mLayoutWidth = i3;
    }

    public final void x(int i3) {
        this.mLeft = i3;
    }

    public final void y(int i3) {
        this.mLineHeight = i3;
    }

    public final void z(boolean z4) {
        this.mIsLongClickable = z4;
    }
}
