package com.jieli.bluetooth.impl.rcsp.auracast;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.bean.auracast.AuracastRecord;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastRecordListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AuracastRecordHelper implements IAuracastRecorder {
    public static final int OP_ADD = 1;
    public static final int OP_CLEAR = 4;
    public static final int OP_DELETE = 3;
    public static final int OP_MODIFY = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f5379d = "AuracastRecordHelper";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f5380e = "###";
    public static final String f = "record_list";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f5382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<AuracastRecord>> f5383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AuracastRecordCallback f5384c;
    public static final Gson gson = new GsonBuilder().setLenient().create();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile AuracastRecordHelper f5381g = null;

    public static class AuracastRecordCallback extends CbBasicHelper<OnAuracastRecordListener> implements OnAuracastRecordListener {
        public AuracastRecordCallback() {
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastRecordListener
        public void onRecordChange(int i3, AuracastRecord auracastRecord) {
            postCbEvent(new e(i3, auracastRecord, 1));
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RecordOp {
    }

    public AuracastRecordHelper(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("auracast_record.sp", 0);
        this.f5382a = sharedPreferences;
        this.f5383b = new HashMap();
        this.f5384c = new AuracastRecordCallback();
        String strReplace = sharedPreferences.getString(f, "").trim().replace("\\n", "");
        if (!strReplace.isEmpty()) {
            if (strReplace.contains(f5380e)) {
                for (String str : strReplace.split(f5380e)) {
                    if (str != null && !str.isEmpty()) {
                        b(str);
                    }
                }
            } else {
                b(strReplace);
            }
        }
        JL_Log.d(f5379d, "init", CommonUtil.formatString("json : %s, \nsize : %d, clazz : %s", strReplace, Integer.valueOf(this.f5383b.size()), this));
    }

    public static AuracastRecordHelper getInstance() {
        return f5381g;
    }

    public static void init(Context context) {
        if (f5381g == null) {
            synchronized (AuracastRecordHelper.class) {
                try {
                    if (f5381g == null) {
                        f5381g = new AuracastRecordHelper(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static boolean isInit() {
        return f5381g != null;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void addAuracstRecord(AuracastRecord auracastRecord) {
        if (auracastRecord == null) {
            return;
        }
        String mac = auracastRecord.getMac();
        List<AuracastRecord> listA = a(mac);
        int iIndexOf = listA.indexOf(auracastRecord);
        boolean z4 = iIndexOf == -1;
        if (z4) {
            listA.add(auracastRecord);
        } else {
            AuracastRecord auracastRecordRemove = listA.remove(iIndexOf);
            if (auracastRecordRemove != null) {
                AuracastBroadcast broadcast = auracastRecord.getBroadcast();
                AuracastBroadcast broadcast2 = auracastRecordRemove.getBroadcast();
                if (broadcast != null && broadcast2 != null && broadcast.isEncrypted() && broadcast2.isEncrypted()) {
                    byte[] broadcastCode = broadcast.getBroadcastCode();
                    int length = broadcastCode == null ? 0 : broadcastCode.length;
                    byte[] broadcastCode2 = broadcast2.getBroadcastCode();
                    int length2 = broadcastCode2 != null ? broadcastCode2.length : 0;
                    if (length != 16 && length2 == 16) {
                        broadcast.setBroadcastCode(broadcastCode2);
                        auracastRecord = AuracastRecord.buildRecord(mac, broadcast, auracastRecord.getUpdateTime());
                    }
                }
            }
            listA.add(iIndexOf, auracastRecord);
        }
        this.f5383b.put(mac, listA);
        a();
        this.f5384c.onRecordChange(z4 ? 1 : 2, auracastRecord);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void addOnAuracastRecordListener(OnAuracastRecordListener onAuracastRecordListener) {
        this.f5384c.addCallback(onAuracastRecordListener);
    }

    public final void b(String str) {
        AuracastRecord auracastRecord;
        try {
            JL_Log.d(f5379d, "putRecordInCache", str);
            if (str != null && !str.isEmpty() && (auracastRecord = (AuracastRecord) gson.fromJson(str, AuracastRecord.class)) != null) {
                List<AuracastRecord> auracastRecords = getAuracastRecords(auracastRecord.getMac());
                if (auracastRecords.contains(auracastRecord)) {
                    return;
                }
                auracastRecords.add(auracastRecord);
                this.f5383b.put(auracastRecord.getMac(), auracastRecords);
            }
        } catch (JsonSyntaxException e7) {
            e7.printStackTrace();
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void clearRecords() {
        this.f5383b.clear();
        a();
        this.f5384c.onRecordChange(4, null);
    }

    public void destroy() {
        JL_Log.i(f5379d, "destroy", "clazz : " + this);
        this.f5383b.clear();
        this.f5384c.release();
        f5381g = null;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public AuracastRecord findAuracastRecord(String str, AuracastBroadcast auracastBroadcast) {
        if (str != null && auracastBroadcast != null) {
            List<AuracastRecord> auracastRecords = getAuracastRecords(str);
            if (auracastRecords.isEmpty()) {
                return null;
            }
            for (AuracastRecord auracastRecord : auracastRecords) {
                if (auracastBroadcast.equals(auracastRecord.getBroadcast())) {
                    return auracastRecord;
                }
            }
        }
        return null;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public List<AuracastRecord> getAuracastRecords(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            List<AuracastRecord> listA = a(str);
            if (!listA.isEmpty()) {
                arrayList.addAll(listA);
                Collections.sort(arrayList, new g(0));
            }
        }
        return arrayList;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void removeAuracastRecord(AuracastRecord auracastRecord) {
        if (auracastRecord == null) {
            return;
        }
        String mac = auracastRecord.getMac();
        List<AuracastRecord> listA = a(mac);
        if (listA.remove(auracastRecord)) {
            this.f5383b.put(mac, listA);
            a();
            this.f5384c.onRecordChange(3, auracastRecord);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public boolean removeAuracastRecords(String str) {
        List<AuracastRecord> listRemove;
        if (str == null || !this.f5383b.containsKey(str) || (listRemove = this.f5383b.remove(str)) == null) {
            return false;
        }
        a();
        if (listRemove.isEmpty()) {
            return true;
        }
        this.f5384c.onRecordChange(4, listRemove.get(0));
        return true;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void removeOnAuracastRecordListener(OnAuracastRecordListener onAuracastRecordListener) {
        this.f5384c.removeCallback(onAuracastRecordListener);
    }

    public final List<AuracastRecord> a(String str) {
        if (str == null) {
            return new ArrayList();
        }
        List<AuracastRecord> list = this.f5383b.get(str);
        return list == null ? new ArrayList() : list;
    }

    public final void a() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.f5383b.keySet().iterator();
        while (it.hasNext()) {
            List<AuracastRecord> list = this.f5383b.get(it.next());
            if (list != null) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    sb.append(list.get(i3).toString());
                    if (i3 != list.size() - 1) {
                        sb.append("\n###\n");
                    }
                }
            }
        }
        String string = sb.toString();
        JL_Log.d(f5379d, "saveData", string);
        this.f5382a.edit().putString(f, string).apply();
    }
}
