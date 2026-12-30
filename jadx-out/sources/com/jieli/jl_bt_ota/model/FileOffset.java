package com.jieli.jl_bt_ota.model;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class FileOffset {
    private final int len;
    private final int offset;

    public FileOffset(int i3, int i6) {
        this.offset = i3;
        this.len = i6;
    }

    public int getLen() {
        return this.len;
    }

    public int getOffset() {
        return this.offset;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FileOffset{offset=");
        sb.append(this.offset);
        sb.append(", len=");
        return n.k(sb, this.len, '}');
    }
}
