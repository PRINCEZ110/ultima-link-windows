package com.jieli.bluetooth.bean.device.alarm;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class DefaultAlarmBell {
    private int index;
    private String name;
    private boolean selected;

    public DefaultAlarmBell() {
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setIndex(int i3) {
        this.index = i3;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSelected(boolean z4) {
        this.selected = z4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DefaultAlarmBell{name='");
        sb.append(this.name);
        sb.append("', index=");
        sb.append(this.index);
        sb.append(", selected=");
        return n.n(sb, this.selected, '}');
    }

    public DefaultAlarmBell(int i3, String str, boolean z4) {
        this.name = str;
        this.index = i3;
        this.selected = z4;
    }
}
