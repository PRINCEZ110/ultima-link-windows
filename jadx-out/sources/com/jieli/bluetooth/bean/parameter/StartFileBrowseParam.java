package com.jieli.bluetooth.bean.parameter;

import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.filebrowse.bean.PathData;

/* JADX INFO: loaded from: classes.dex */
public class StartFileBrowseParam extends BaseParameter {
    private final PathData pathData;

    public StartFileBrowseParam(PathData pathData) {
        this.pathData = pathData;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        PathData pathData = this.pathData;
        return pathData == null ? new byte[0] : pathData.toData();
    }

    public PathData getPathData() {
        return this.pathData;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return "StartFileBrowseParam{pathData=" + this.pathData + "} ";
    }
}
