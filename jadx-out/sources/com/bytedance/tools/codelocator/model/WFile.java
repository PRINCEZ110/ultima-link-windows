package com.bytedance.tools.codelocator.model;

import com.google.gson.annotations.SerializedName;
import com.umeng.analytics.pro.bc;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class WFile implements Serializable {

    @SerializedName("c7")
    private String mAbsoluteFilePath;

    @SerializedName(bc.aB)
    private List<WFile> mChildren;

    @SerializedName("c8")
    private String mCustomTag;

    @SerializedName("c2")
    private boolean mDirectory;

    @SerializedName("c9")
    private boolean mEditable;

    @SerializedName("c4")
    private boolean mInSDCard;

    @SerializedName("c3")
    private boolean mIsExists;

    @SerializedName("ca")
    private boolean mIsJson;

    @SerializedName("c5")
    private long mLastModified;

    @SerializedName("c1")
    private long mLength;

    @SerializedName("c6")
    private String mName;

    public final String a() {
        return this.mAbsoluteFilePath;
    }

    public final List b() {
        return this.mChildren;
    }

    public final String c() {
        return this.mName;
    }

    public final void d(String str) {
        this.mAbsoluteFilePath = str;
    }

    public final void e(ArrayList arrayList) {
        this.mChildren = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return e.f(this.mAbsoluteFilePath, ((WFile) obj).mAbsoluteFilePath);
    }

    public final void f(boolean z4) {
        this.mDirectory = z4;
    }

    public final void g(boolean z4) {
        this.mIsExists = z4;
    }

    public final void h(boolean z4) {
        this.mInSDCard = z4;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.mAbsoluteFilePath});
    }

    public final void i(long j2) {
        this.mLastModified = j2;
    }

    public final void j(long j2) {
        this.mLength = j2;
    }

    public final void k(String str) {
        this.mName = str;
    }
}
