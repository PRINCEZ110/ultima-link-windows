package com.jieli.bluetooth.bean.device.alarm;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AlarmListInfo {
    private List<AlarmBean> alarmBeans;
    private int version;

    public AlarmListInfo(List<AlarmBean> list) {
        setAlarmBeans(list);
    }

    public List<AlarmBean> getAlarmBeans() {
        return this.alarmBeans;
    }

    public int getVersion() {
        return this.version;
    }

    public void setAlarmBeans(List<AlarmBean> list) {
        this.alarmBeans = list;
    }

    public void setVersion(int i3) {
        this.version = i3;
    }

    public AlarmListInfo(int i3, List<AlarmBean> list) {
        this.version = i3;
        this.alarmBeans = list;
    }
}
