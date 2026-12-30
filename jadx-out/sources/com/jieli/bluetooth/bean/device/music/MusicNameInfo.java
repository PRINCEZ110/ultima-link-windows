package com.jieli.bluetooth.bean.device.music;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class MusicNameInfo {
    private int cluster;
    private String name;

    public MusicNameInfo() {
    }

    public int getCluster() {
        return this.cluster;
    }

    public String getName() {
        return this.name;
    }

    public void setCluster(int i3) {
        this.cluster = i3;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MusicNameInfo{cluster=");
        sb.append(this.cluster);
        sb.append(", name='");
        return n.m(sb, this.name, "'}");
    }

    public MusicNameInfo(int i3, String str) {
        setCluster(i3);
        setName(str);
    }
}
