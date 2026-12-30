package com.yscoco.kanha;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.f;
import androidx.databinding.g;
import androidx.databinding.x;
import com.yscoco.kanha.databinding.ItemDeviceBindingImpl;
import com.yscoco.kanha.databinding.ItemDeviceScannedBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends f {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ITEMDEVICE = 1;
    private static final int LAYOUT_ITEMDEVICESCANNED = 2;

    public static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            sKeys = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "deviceInfo");
        }

        private InnerBrLookup() {
        }
    }

    public static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        static {
            HashMap<String, Integer> map = new HashMap<>(2);
            sKeys = map;
            map.put("layout/item_device_0", Integer.valueOf(R.layout.item_device));
            map.put("layout/item_device_scanned_0", Integer.valueOf(R.layout.item_device_scanned));
        }

        private InnerLayoutIdLookup() {
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.item_device, 1);
        sparseIntArray.put(R.layout.item_device_scanned, 2);
    }

    @Override // androidx.databinding.f
    public List<f> collectDependencies() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    public String convertBrIdToString(int i3) {
        return InnerBrLookup.sKeys.get(i3);
    }

    @Override // androidx.databinding.f
    public x getDataBinder(g gVar, View view, int i3) {
        int i6 = INTERNAL_LAYOUT_ID_LOOKUP.get(i3);
        if (i6 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        if (i6 == 1) {
            if ("layout/item_device_0".equals(tag)) {
                return new ItemDeviceBindingImpl(gVar, view);
            }
            throw new IllegalArgumentException("The tag for item_device is invalid. Received: " + tag);
        }
        if (i6 != 2) {
            return null;
        }
        if ("layout/item_device_scanned_0".equals(tag)) {
            return new ItemDeviceScannedBindingImpl(gVar, view);
        }
        throw new IllegalArgumentException("The tag for item_device_scanned is invalid. Received: " + tag);
    }

    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = InnerLayoutIdLookup.sKeys.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.f
    public x getDataBinder(g gVar, View[] viewArr, int i3) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i3) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
