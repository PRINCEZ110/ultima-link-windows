package com.bytedance.tools.codelocator.model;

import com.google.gson.annotations.SerializedName;
import com.umeng.analytics.pro.bc;
import com.umeng.ccg.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class WFragment implements Serializable {

    @SerializedName(bc.aB)
    private List<WFragment> mChildren;

    @SerializedName("ag")
    private String mClassName;

    @SerializedName(bc.aC)
    private int mId;

    @SerializedName("ce")
    private boolean mIsAdded;

    @SerializedName("cd")
    private boolean mIsVisible;

    @SerializedName("af")
    private String mMemAddr;

    @SerializedName(a.f7620a)
    private String mTag;

    @SerializedName("cf")
    private boolean mUserVisibleHint;

    @SerializedName("cb")
    private String mViewMemAddr;

    public final void a(boolean z4) {
        this.mIsAdded = z4;
    }

    public final void b(ArrayList arrayList) {
        this.mChildren = arrayList;
    }

    public final void c(String str) {
        this.mClassName = str;
    }

    public final void d(int i3) {
        this.mId = i3;
    }

    public final void e(String str) {
        this.mMemAddr = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return e.f(this.mMemAddr, ((WFragment) obj).mMemAddr);
    }

    public final void f(String str) {
        this.mTag = str;
    }

    public final void g(boolean z4) {
        this.mUserVisibleHint = z4;
    }

    public final void h(String str) {
        this.mViewMemAddr = e.h(str);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.mMemAddr});
    }

    public final void i(boolean z4) {
        this.mIsVisible = z4;
    }
}
