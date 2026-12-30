package com.jieli.filebrowse.bean;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RegFile extends File {
    public RegFile(Folder folder) {
        super(folder);
    }

    @Override // com.jieli.filebrowse.bean.File
    public List<Integer> getClusterArray() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(getCluster()));
        return arrayList;
    }

    @Override // com.jieli.filebrowse.bean.File, com.jieli.filebrowse.bean.FileStruct
    public String toString() {
        return "RegFile{parent=" + getParent() + ",\n level=" + getLevel() + ", isUnicode=" + isUnicode() + ", cluster=" + getCluster() + ", devIndex=" + ((int) getDevIndex()) + ", fileNum=" + getFileNum() + ", name=\"" + getName() + "\", path=\"" + getPath() + "\"}";
    }

    public RegFile(Folder folder, FileStruct fileStruct) {
        super(folder, fileStruct);
    }

    public RegFile(Folder folder, boolean z4, int i3, int i6, String str, byte b3) {
        super(folder, true, z4, i3, i6, str, b3);
    }
}
