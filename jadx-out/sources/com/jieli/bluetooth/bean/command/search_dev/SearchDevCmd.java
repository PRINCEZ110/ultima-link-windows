package com.jieli.bluetooth.bean.command.search_dev;

import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.parameter.SearchDevParam;
import com.jieli.bluetooth.bean.response.SearchDevResponse;

/* JADX INFO: loaded from: classes.dex */
public class SearchDevCmd extends CommandBase<SearchDevParam, SearchDevResponse> {
    public SearchDevCmd(SearchDevParam searchDevParam) {
        this(2, searchDevParam);
    }

    public SearchDevCmd(int i3, SearchDevParam searchDevParam) {
        super(25, "SearchDevCmd", i3);
        setParam(searchDevParam);
    }
}
