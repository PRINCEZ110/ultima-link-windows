package com.bytedance.tools.codelocator.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class WActivity implements Serializable {

    @SerializedName("ag")
    private String mClassName;

    @SerializedName("cj")
    private List<WView> mDecorViews;

    @SerializedName("ck")
    private List<WFragment> mFragments;

    @SerializedName("af")
    private String mMemAddr;

    @SerializedName("cl")
    private String mStartInfo;

    public final void a(String str) {
        this.mClassName = str;
    }

    public final void b(ArrayList arrayList) {
        this.mDecorViews = arrayList;
    }

    public final void c(ArrayList arrayList) {
        this.mFragments = arrayList;
    }

    public final void d(String str) {
        this.mMemAddr = str;
    }

    public final void e(String str) {
        this.mStartInfo = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return e.f(this.mMemAddr, ((WActivity) obj).mMemAddr);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.mMemAddr});
    }
}
