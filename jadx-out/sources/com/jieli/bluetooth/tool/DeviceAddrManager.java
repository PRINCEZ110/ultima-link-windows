package com.jieli.bluetooth.tool;

import a3.n;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.history.HistoryBluetoothDevice;
import com.jieli.bluetooth.bean.history.HistoryBtDeviceList;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.constant.DeviceFlag;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.bluetooth.utils.PreferencesHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class DeviceAddrManager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f5805d = "DeviceAddrManager";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile DeviceAddrManager f5806e = null;

    @SuppressLint({"StaticFieldLeak"})
    public static Context f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f5807g = "history_ble_device";
    public static final Gson gson = new GsonBuilder().create();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f5808h = "cache_ble_device";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f5809i = "_sdk_type";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DeviceStatusManager f5810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HistoryBtDeviceList f5811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, Integer> f5812c = new ConcurrentHashMap();

    public static class SaveAddrResult {
        public static final int RESULT_OP_CHANGE_BLE = 2;
        public static final int RESULT_OP_FAILED = 0;
        public static final int RESULT_OP_SUCCESS = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f5814b;

        public String getReplaceBleAddr() {
            return this.f5814b;
        }

        public int getResult() {
            return this.f5813a;
        }

        public void setReplaceBleAddr(String str) {
            this.f5814b = str;
        }

        public void setResult(int i3) {
            this.f5813a = i3;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SaveAddrResult{result=");
            sb.append(this.f5813a);
            sb.append(", replaceBleAddr='");
            return n.m(sb, this.f5814b, "'}");
        }
    }

    public DeviceAddrManager(Context context) {
        Context context2 = (Context) CommonUtil.checkNotNull(context);
        f = context2;
        this.f5811b = a(PreferencesHelper.getSharedPreferences(context2).getString(f5807g, ""));
        this.f5810a = DeviceStatusManager.getInstance();
    }

    public static DeviceAddrManager getInstance() {
        if (f5806e == null) {
            synchronized (DeviceAddrManager.class) {
                try {
                    if (f5806e == null) {
                        if (!isInit()) {
                            init(CommonUtil.getMainContext());
                        }
                        f5806e = new DeviceAddrManager(f);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5806e;
    }

    public static void init(Context context) {
        f = context;
    }

    public static boolean isInit() {
        return f != null;
    }

    public final void a(HistoryBluetoothDevice historyBluetoothDevice) {
        if (historyBluetoothDevice == null) {
            return;
        }
        JL_Log.d(f5805d, "saveHistoryListRecord", "" + historyBluetoothDevice);
        List<HistoryBluetoothDevice> historyBtDeviceList = getHistoryBtDeviceList();
        int iIsContains = isContains(historyBtDeviceList, historyBluetoothDevice.getAddress());
        if (iIsContains != -1) {
            HistoryBluetoothDevice historyBluetoothDeviceRemove = historyBtDeviceList.remove(iIsContains);
            if (historyBluetoothDeviceRemove != null) {
                historyBluetoothDevice.updateLeftDevGpsInfo(historyBluetoothDeviceRemove.getLeftDevLatitude(), historyBluetoothDeviceRemove.getLeftDevLongitude(), historyBluetoothDeviceRemove.getLeftDevUpdateTime());
                historyBluetoothDevice.updateRightDevGpsInfo(historyBluetoothDeviceRemove.getRightDevLatitude(), historyBluetoothDeviceRemove.getRightDevLongitude(), historyBluetoothDeviceRemove.getRightDevUpdateTime());
            }
        } else if (historyBtDeviceList.size() >= 10) {
            historyBtDeviceList.remove(historyBtDeviceList.size() - 1);
        }
        historyBtDeviceList.add(historyBluetoothDevice);
        this.f5811b.setList(new ArrayList(historyBtDeviceList));
        b(this.f5811b);
    }

    public final void b(HistoryBtDeviceList historyBtDeviceList) {
        if (historyBtDeviceList == null) {
            return;
        }
        HistoryBtDeviceList historyBtDeviceList2 = new HistoryBtDeviceList();
        historyBtDeviceList2.setList(new ArrayList(historyBtDeviceList.getList()));
        String strA = a(historyBtDeviceList2);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        PreferencesHelper.putStringValue(f, f5807g, strA);
    }

    public void clearHistoryDeviceList() {
        PreferencesHelper.remove(f, f5807g);
    }

    public void finalize() throws Throwable {
        release();
        super.finalize();
    }

    public HistoryBluetoothDevice findHistoryBluetoothDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return findHistoryBluetoothDevice(bluetoothDevice.getAddress());
    }

    public String getCacheBleDeviceAddr() {
        return PreferencesHelper.getSharedPreferences(f).getString(f5808h, "");
    }

    public int getCacheBtDeviceSdkType(String str) {
        if (!b(str)) {
            return -1;
        }
        return PreferencesHelper.getSharedPreferences(f).getInt(n.y(str, f5809i), -1);
    }

    public String getDeviceAddr(String str) {
        return PreferencesHelper.getSharedPreferences(f).getString(str, "");
    }

    public int getDeviceConnectWay(String str) {
        if (!b(str)) {
            return -1;
        }
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice = findHistoryBluetoothDevice(str);
        if (historyBluetoothDeviceFindHistoryBluetoothDevice == null) {
            Integer num = this.f5812c.get(str);
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
        int type = historyBluetoothDeviceFindHistoryBluetoothDevice.getType();
        if (historyBluetoothDeviceFindHistoryBluetoothDevice.getChipType() == 12 || historyBluetoothDeviceFindHistoryBluetoothDevice.getChipType() == 3) {
            return 0;
        }
        return type;
    }

    public List<HistoryBluetoothDevice> getHistoryBtDeviceList() {
        return new ArrayList(this.f5811b.getList());
    }

    public int isContains(List<HistoryBluetoothDevice> list, String str) {
        if (list != null && !list.isEmpty() && b(str)) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                HistoryBluetoothDevice historyBluetoothDevice = list.get(i3);
                if (historyBluetoothDevice != null && isMatchDevice(str, historyBluetoothDevice.getAddress())) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public boolean isMatchDevice(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
        return (bluetoothDevice == null || bluetoothDevice2 == null || !isMatchDevice(bluetoothDevice.getAddress(), bluetoothDevice2.getAddress())) ? false : true;
    }

    public SaveAddrResult putDeviceAddr(String str, String str2) {
        SaveAddrResult saveAddrResult = new SaveAddrResult();
        saveAddrResult.setResult(0);
        if (b(str) && b(str2)) {
            String deviceAddr = getDeviceAddr(str2);
            if (!b(deviceAddr) || deviceAddr.equals(str)) {
                saveAddrResult.setResult(1);
            } else {
                saveAddrResult.setResult(2);
                saveAddrResult.setReplaceBleAddr(deviceAddr);
                a(deviceAddr, str);
                PreferencesHelper.remove(f, str2);
            }
            PreferencesHelper.putStringValue(f, str, str2);
            PreferencesHelper.putStringValue(f, str2, str);
        }
        return saveAddrResult;
    }

    public void release() {
        this.f5812c.clear();
        f = null;
        f5806e = null;
    }

    public void removeCacheBluetoothDeviceAddr() {
        String cacheBleDeviceAddr = getCacheBleDeviceAddr();
        if (b(cacheBleDeviceAddr)) {
            removeDeviceAddr(cacheBleDeviceAddr);
            removeHistoryBluetoothDevice();
        }
        PreferencesHelper.remove(f, f5808h);
    }

    public void removeDeviceAddr(String str) {
        if (b(str)) {
            String deviceAddr = getDeviceAddr(str);
            if (b(deviceAddr)) {
                this.f5810a.removeDeviceStatus(deviceAddr);
                PreferencesHelper.remove(f, deviceAddr);
            }
            JL_Log.d(f5805d, "removeDeviceAddr", "address : " + str + ", mapped : " + deviceAddr);
            this.f5810a.removeDeviceStatus(str);
            PreferencesHelper.remove(f, str);
        }
    }

    public HistoryBluetoothDevice removeHistoryBluetoothDevice() {
        return removeHistoryBluetoothDevice(getCacheBleDeviceAddr());
    }

    public void saveBleAddress(String str) {
        PreferencesHelper.putStringValue(f, f5808h, str);
    }

    public void saveBluetoothDeviceAddr(BluetoothDevice bluetoothDevice, int i3) {
        saveBluetoothDeviceAddr(bluetoothDevice, i3, "");
    }

    public void saveCacheBleDeviceAddr(BluetoothDevice bluetoothDevice) {
        String deviceAddr;
        BluetoothDevice remoteDevice;
        if (bluetoothDevice == null || !CommonUtil.checkHasConnectPermission(f)) {
            return;
        }
        String address = bluetoothDevice.getAddress();
        if (bluetoothDevice.getType() != 2 && (remoteDevice = BluetoothUtil.getRemoteDevice((deviceAddr = getDeviceAddr(bluetoothDevice.getAddress())))) != null && remoteDevice.getType() != 1) {
            address = deviceAddr;
        }
        saveBleAddress(address);
        DeviceInfo deviceInfo = this.f5810a.getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null) {
            a(address, deviceInfo.getSdkType());
        }
    }

    public void saveDeviceConnectWay(BluetoothDevice bluetoothDevice, int i3) {
        if (bluetoothDevice == null) {
            return;
        }
        saveDeviceConnectWay(bluetoothDevice.getAddress(), i3);
    }

    public void syncHistoryBluetoothDeviceRecord(List<HistoryBluetoothDevice> list) {
        if (list == null) {
            return;
        }
        this.f5811b.setList(new ArrayList(list));
        b(this.f5811b);
    }

    public void updateHistoryBtDeviceInfo(BluetoothDevice bluetoothDevice, int i3, int i6, int i7) {
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice = findHistoryBluetoothDevice(bluetoothDevice);
        if (historyBluetoothDeviceFindHistoryBluetoothDevice == null) {
            return;
        }
        if (i3 == historyBluetoothDeviceFindHistoryBluetoothDevice.getVid() && i6 == historyBluetoothDeviceFindHistoryBluetoothDevice.getUid() && i7 == historyBluetoothDeviceFindHistoryBluetoothDevice.getPid()) {
            return;
        }
        historyBluetoothDeviceFindHistoryBluetoothDevice.setVid(i3).setUid(i6).setPid(i7);
        syncHistoryBluetoothDeviceRecord(getHistoryBtDeviceList());
    }

    public void updateHistoryByInfo(BluetoothDevice bluetoothDevice, DeviceInfo deviceInfo) {
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice;
        if (bluetoothDevice == null || deviceInfo == null || (historyBluetoothDeviceFindHistoryBluetoothDevice = findHistoryBluetoothDevice(bluetoothDevice)) == null) {
            return;
        }
        historyBluetoothDeviceFindHistoryBluetoothDevice.setChipType(deviceInfo.getSdkType()).setVid(deviceInfo.getVid()).setPid(deviceInfo.getPid()).setUid(deviceInfo.getUid()).setSupportLeAudio(deviceInfo.isSupportLeAudio());
        a(historyBluetoothDeviceFindHistoryBluetoothDevice);
    }

    public void updateHistoryOtaAddress(String str, String str2) {
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice;
        if (!b(str) || !b(str2) || (historyBluetoothDeviceFindHistoryBluetoothDevice = findHistoryBluetoothDevice(str)) == null || str2.equals(historyBluetoothDeviceFindHistoryBluetoothDevice.getOtaAddress())) {
            return;
        }
        historyBluetoothDeviceFindHistoryBluetoothDevice.setOtaAddress(str2);
        a(historyBluetoothDeviceFindHistoryBluetoothDevice);
    }

    public HistoryBluetoothDevice findHistoryBluetoothDevice(String str) {
        if (!b(str)) {
            return null;
        }
        for (HistoryBluetoothDevice historyBluetoothDevice : getHistoryBtDeviceList()) {
            if (historyBluetoothDevice != null && (isMatchDevice(historyBluetoothDevice.getAddress(), str) || str.equals(historyBluetoothDevice.getOtaAddress()))) {
                return historyBluetoothDevice;
            }
        }
        return null;
    }

    public boolean isMatchDevice(String str, String str2) {
        if (b(str) && b(str2)) {
            if (str.equals(str2)) {
                return true;
            }
            String deviceAddr = getDeviceAddr(str);
            String deviceAddr2 = getDeviceAddr(str2);
            if (b(deviceAddr) && (deviceAddr.equals(str2) || deviceAddr.equals(deviceAddr2))) {
                return true;
            }
            if (b(deviceAddr2) && (deviceAddr2.equals(str) || deviceAddr2.equals(deviceAddr))) {
                return true;
            }
        }
        return false;
    }

    public HistoryBluetoothDevice removeHistoryBluetoothDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return removeHistoryBluetoothDevice(bluetoothDevice.getAddress());
    }

    public void saveBluetoothDeviceAddr(BluetoothDevice bluetoothDevice, int i3, String str) {
        if (bluetoothDevice == null) {
            return;
        }
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice = findHistoryBluetoothDevice(bluetoothDevice);
        if (historyBluetoothDeviceFindHistoryBluetoothDevice == null) {
            historyBluetoothDeviceFindHistoryBluetoothDevice = new HistoryBluetoothDevice();
        }
        historyBluetoothDeviceFindHistoryBluetoothDevice.setName(BluetoothUtil.getDeviceName(f, bluetoothDevice)).setType(i3).setAddress(bluetoothDevice.getAddress());
        if (b(str) && !str.equals(historyBluetoothDeviceFindHistoryBluetoothDevice.getMappedAddress())) {
            historyBluetoothDeviceFindHistoryBluetoothDevice.setMappedAddress(str);
        }
        DeviceInfo deviceInfo = this.f5810a.getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null) {
            historyBluetoothDeviceFindHistoryBluetoothDevice.setChipType(deviceInfo.getSdkType()).setVid(deviceInfo.getVid()).setPid(deviceInfo.getPid()).setUid(deviceInfo.getUid()).setSupportLeAudio(deviceInfo.isSupportLeAudio());
        }
        JL_Log.d(f5805d, "saveBluetoothDeviceAddr", "device : " + BluetoothUtil.printBtDeviceInfo(f, bluetoothDevice) + ", protocolType = " + BluetoothConstant.printProtocolType(i3) + ", " + historyBluetoothDeviceFindHistoryBluetoothDevice);
        this.f5812c.remove(bluetoothDevice.getAddress());
        a(historyBluetoothDeviceFindHistoryBluetoothDevice);
    }

    public void saveDeviceConnectWay(String str, int i3) {
        if (b(str)) {
            this.f5812c.put(str, Integer.valueOf(i3));
        }
    }

    public HistoryBluetoothDevice removeHistoryBluetoothDevice(String str) {
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice = findHistoryBluetoothDevice(str);
        if (historyBluetoothDeviceFindHistoryBluetoothDevice == null) {
            return null;
        }
        List<HistoryBluetoothDevice> historyBtDeviceList = getHistoryBtDeviceList();
        if (historyBtDeviceList != null && historyBtDeviceList.remove(historyBluetoothDeviceFindHistoryBluetoothDevice)) {
            syncHistoryBluetoothDeviceRecord(historyBtDeviceList);
        }
        return historyBluetoothDeviceFindHistoryBluetoothDevice;
    }

    public boolean updateHistoryBtDeviceInfo(BluetoothDevice bluetoothDevice, DeviceFlag deviceFlag, double d3, double d7, long j2) {
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice = findHistoryBluetoothDevice(bluetoothDevice);
        boolean z4 = false;
        if (historyBluetoothDeviceFindHistoryBluetoothDevice == null) {
            return false;
        }
        DeviceFlag deviceFlag2 = DeviceFlag.DEVICE_FLAG_SUB;
        double rightDevLatitude = deviceFlag == deviceFlag2 ? historyBluetoothDeviceFindHistoryBluetoothDevice.getRightDevLatitude() : historyBluetoothDeviceFindHistoryBluetoothDevice.getLeftDevLatitude();
        double rightDevLongitude = deviceFlag == deviceFlag2 ? historyBluetoothDeviceFindHistoryBluetoothDevice.getRightDevLongitude() : historyBluetoothDeviceFindHistoryBluetoothDevice.getLeftDevLongitude();
        long rightDevUpdateTime = deviceFlag == deviceFlag2 ? historyBluetoothDeviceFindHistoryBluetoothDevice.getRightDevUpdateTime() : historyBluetoothDeviceFindHistoryBluetoothDevice.getLeftDevUpdateTime();
        if (d3 != 0.0d && d7 != 0.0d && (d3 != rightDevLatitude || d7 != rightDevLongitude || j2 > rightDevUpdateTime)) {
            if (deviceFlag == DeviceFlag.DEVICE_FLAG_MAIN) {
                historyBluetoothDeviceFindHistoryBluetoothDevice.updateLeftDevGpsInfo(d3, d7, j2);
            } else {
                historyBluetoothDeviceFindHistoryBluetoothDevice.updateRightDevGpsInfo(d3, d7, j2);
            }
            z4 = true;
        }
        if (z4) {
            syncHistoryBluetoothDeviceRecord(getHistoryBtDeviceList());
        }
        return z4;
    }

    public final boolean b(String str) {
        return CHexConver.checkBluetoothAddress(str);
    }

    public final void a(String str, int i3) {
        PreferencesHelper.putIntValue(f, n.y(str, f5809i), i3);
    }

    public void updateHistoryBtDeviceInfo(BluetoothDevice bluetoothDevice, int i3, String str) {
        boolean z4;
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice = findHistoryBluetoothDevice(bluetoothDevice);
        if (historyBluetoothDeviceFindHistoryBluetoothDevice == null) {
            saveBluetoothDeviceAddr(bluetoothDevice, i3);
            return;
        }
        boolean z6 = true;
        if (i3 != historyBluetoothDeviceFindHistoryBluetoothDevice.getType()) {
            JL_Log.d(f5805d, "updateHistoryBtDeviceInfo", "device : " + BluetoothUtil.printBtDeviceInfo(f, bluetoothDevice) + ", type = " + i3);
            historyBluetoothDeviceFindHistoryBluetoothDevice.setType(i3);
            z4 = true;
        } else {
            z4 = false;
        }
        if (!b(str) || str.equals(historyBluetoothDeviceFindHistoryBluetoothDevice.getAddress())) {
            z6 = z4;
        } else {
            historyBluetoothDeviceFindHistoryBluetoothDevice.setAddress(str);
            String deviceAddr = getDeviceAddr(str);
            if (b(deviceAddr) && deviceAddr.equals(historyBluetoothDeviceFindHistoryBluetoothDevice.getMappedAddress())) {
                historyBluetoothDeviceFindHistoryBluetoothDevice.setMappedAddress(deviceAddr);
            }
        }
        if (z6) {
            syncHistoryBluetoothDeviceRecord(getHistoryBtDeviceList());
        }
    }

    public final HistoryBtDeviceList a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HistoryBtDeviceList();
        }
        try {
            return (HistoryBtDeviceList) gson.fromJson(str, HistoryBtDeviceList.class);
        } catch (JsonSyntaxException unused) {
            return new HistoryBtDeviceList();
        }
    }

    public final String a(HistoryBtDeviceList historyBtDeviceList) {
        if (historyBtDeviceList == null) {
            return "";
        }
        return historyBtDeviceList.toString();
    }

    public void updateHistoryBtDeviceInfo(BluetoothDevice bluetoothDevice, int i3, int i6) {
        boolean z4;
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice = findHistoryBluetoothDevice(bluetoothDevice);
        if (historyBluetoothDeviceFindHistoryBluetoothDevice == null) {
            return;
        }
        boolean z6 = true;
        if (i3 != historyBluetoothDeviceFindHistoryBluetoothDevice.getAdvVersion()) {
            historyBluetoothDeviceFindHistoryBluetoothDevice.setAdvVersion(i3);
            z4 = true;
        } else {
            z4 = false;
        }
        if (i6 != historyBluetoothDeviceFindHistoryBluetoothDevice.getDeviceType()) {
            historyBluetoothDeviceFindHistoryBluetoothDevice.setDeviceType(i6);
        } else {
            z6 = z4;
        }
        if (z6) {
            syncHistoryBluetoothDeviceRecord(getHistoryBtDeviceList());
        }
    }

    public final void a(String str, String str2) {
        List<HistoryBluetoothDevice> historyBtDeviceList;
        if (!b(str) || !b(str2) || (historyBtDeviceList = getHistoryBtDeviceList()) == null || historyBtDeviceList.isEmpty()) {
            return;
        }
        for (HistoryBluetoothDevice historyBluetoothDevice : historyBtDeviceList) {
            if (historyBluetoothDevice != null && str.equals(historyBluetoothDevice.getAddress())) {
                historyBluetoothDevice.setAddress(str2);
                return;
            }
        }
    }
}
