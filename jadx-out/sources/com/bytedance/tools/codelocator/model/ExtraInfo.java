package com.bytedance.tools.codelocator.model;

import com.google.gson.annotations.SerializedName;
import com.umeng.analytics.pro.bc;
import com.umeng.ccg.a;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ExtraInfo implements Serializable {

    @SerializedName(bc.aB)
    private List<ExtraInfo> mChildren;

    @SerializedName("cr")
    private ExtraAction mExtraAction;

    @SerializedName("cs")
    private List<ExtraAction> mExtraList;

    @SerializedName("cm")
    private int mShowType;

    @SerializedName(a.f7620a)
    private String mTag;

    public ExtraInfo(String str, ExtraAction extraAction) {
        if (str == null) {
            throw new IllegalArgumentException("Tag must not be null");
        }
        this.mTag = str;
        this.mExtraAction = extraAction;
        this.mShowType = 0;
    }
}
