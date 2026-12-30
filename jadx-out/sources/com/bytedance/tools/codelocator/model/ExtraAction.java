package com.bytedance.tools.codelocator.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ExtraAction implements Serializable {

    @SerializedName("cw")
    private int mActionType = 0;

    @SerializedName("cx")
    private String mDisplayText;

    @SerializedName("cy")
    private String mDisplayTitle;

    @SerializedName("cq")
    private JumpInfo mJumpInfo;

    public ExtraAction(String str, String str2) {
        this.mDisplayText = str;
        this.mDisplayTitle = str2;
    }
}
