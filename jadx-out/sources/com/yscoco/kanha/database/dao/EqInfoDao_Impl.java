package com.yscoco.kanha.database.dao;

import android.database.Cursor;
import androidx.room.d;
import androidx.room.e;
import androidx.room.p;
import androidx.room.t;
import com.yscoco.kanha.database.Converters;
import com.yscoco.kanha.database.entity.EqInfoEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public final class EqInfoDao_Impl implements EqInfoDao {
    private final p __db;
    private final d __deletionAdapterOfEqInfoEntity;
    private final e __insertionAdapterOfEqInfoEntity;

    public EqInfoDao_Impl(p pVar) {
        this.__db = pVar;
        this.__insertionAdapterOfEqInfoEntity = new e(pVar) { // from class: com.yscoco.kanha.database.dao.EqInfoDao_Impl.1
            @Override // androidx.room.y
            public String createQuery() {
                return "INSERT OR REPLACE INTO `eq_info` (`device_tag`,`name`,`is_custom`,`custom_index`,`freq`,`gain`) VALUES (?,?,?,?,?,?)";
            }

            @Override // androidx.room.e
            public void bind(i1.e eVar, EqInfoEntity eqInfoEntity) {
                if (eqInfoEntity.getDeviceTag() == null) {
                    eVar.s(1);
                } else {
                    eVar.c(1, eqInfoEntity.getDeviceTag());
                }
                if (eqInfoEntity.getName() == null) {
                    eVar.s(2);
                } else {
                    eVar.c(2, eqInfoEntity.getName());
                }
                eVar.D(3, eqInfoEntity.isCustom() ? 1L : 0L);
                eVar.D(4, eqInfoEntity.getCustomIndex());
                String strListIntToStr = Converters.listIntToStr(eqInfoEntity.getFreq());
                if (strListIntToStr == null) {
                    eVar.s(5);
                } else {
                    eVar.c(5, strListIntToStr);
                }
                String strListFloatToStr = Converters.listFloatToStr(eqInfoEntity.getGain());
                if (strListFloatToStr == null) {
                    eVar.s(6);
                } else {
                    eVar.c(6, strListFloatToStr);
                }
            }
        };
        this.__deletionAdapterOfEqInfoEntity = new d(pVar) { // from class: com.yscoco.kanha.database.dao.EqInfoDao_Impl.2
            @Override // androidx.room.y
            public String createQuery() {
                return "DELETE FROM `eq_info` WHERE `device_tag` = ? AND `custom_index` = ?";
            }

            @Override // androidx.room.d
            public void bind(i1.e eVar, EqInfoEntity eqInfoEntity) {
                if (eqInfoEntity.getDeviceTag() == null) {
                    eVar.s(1);
                } else {
                    eVar.c(1, eqInfoEntity.getDeviceTag());
                }
                eVar.D(2, eqInfoEntity.getCustomIndex());
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.yscoco.kanha.database.dao.EqInfoDao
    public void addEqInfo(EqInfoEntity eqInfoEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfEqInfoEntity.insert(eqInfoEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.yscoco.kanha.database.dao.EqInfoDao
    public EqInfoEntity getEqInfo(String str, int i3) {
        t tVarB = t.b(2, "SELECT * FROM eq_info WHERE device_tag = ? and custom_index = ?");
        boolean z4 = true;
        if (str == null) {
            tVarB.s(1);
        } else {
            tVarB.c(1, str);
        }
        tVarB.D(2, i3);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorN = f.N(this.__db, tVarB);
        try {
            int i6 = o3.e.i(cursorN, "device_tag");
            int i7 = o3.e.i(cursorN, "name");
            int i8 = o3.e.i(cursorN, "is_custom");
            int i9 = o3.e.i(cursorN, "custom_index");
            int i10 = o3.e.i(cursorN, "freq");
            int i11 = o3.e.i(cursorN, "gain");
            EqInfoEntity eqInfoEntity = null;
            String string = null;
            if (cursorN.moveToFirst()) {
                EqInfoEntity eqInfoEntity2 = new EqInfoEntity();
                eqInfoEntity2.setDeviceTag(cursorN.isNull(i6) ? null : cursorN.getString(i6));
                eqInfoEntity2.setName(cursorN.isNull(i7) ? null : cursorN.getString(i7));
                if (cursorN.getInt(i8) == 0) {
                    z4 = false;
                }
                eqInfoEntity2.setCustom(z4);
                eqInfoEntity2.setCustomIndex(cursorN.getInt(i9));
                eqInfoEntity2.setFreq(Converters.strToListInt(cursorN.isNull(i10) ? null : cursorN.getString(i10)));
                if (!cursorN.isNull(i11)) {
                    string = cursorN.getString(i11);
                }
                eqInfoEntity2.setGain(Converters.strToListFloat(string));
                eqInfoEntity = eqInfoEntity2;
            }
            return eqInfoEntity;
        } finally {
            cursorN.close();
            tVarB.n();
        }
    }

    @Override // com.yscoco.kanha.database.dao.EqInfoDao
    public List<EqInfoEntity> getEqInfoList() {
        t tVarB = t.b(0, "SELECT * FROM eq_info");
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorN = f.N(this.__db, tVarB);
        try {
            int i3 = o3.e.i(cursorN, "device_tag");
            int i6 = o3.e.i(cursorN, "name");
            int i7 = o3.e.i(cursorN, "is_custom");
            int i8 = o3.e.i(cursorN, "custom_index");
            int i9 = o3.e.i(cursorN, "freq");
            int i10 = o3.e.i(cursorN, "gain");
            ArrayList arrayList = new ArrayList(cursorN.getCount());
            while (cursorN.moveToNext()) {
                EqInfoEntity eqInfoEntity = new EqInfoEntity();
                String string = null;
                eqInfoEntity.setDeviceTag(cursorN.isNull(i3) ? null : cursorN.getString(i3));
                eqInfoEntity.setName(cursorN.isNull(i6) ? null : cursorN.getString(i6));
                eqInfoEntity.setCustom(cursorN.getInt(i7) != 0);
                eqInfoEntity.setCustomIndex(cursorN.getInt(i8));
                eqInfoEntity.setFreq(Converters.strToListInt(cursorN.isNull(i9) ? null : cursorN.getString(i9)));
                if (!cursorN.isNull(i10)) {
                    string = cursorN.getString(i10);
                }
                eqInfoEntity.setGain(Converters.strToListFloat(string));
                arrayList.add(eqInfoEntity);
            }
            return arrayList;
        } finally {
            cursorN.close();
            tVarB.n();
        }
    }

    @Override // com.yscoco.kanha.database.dao.EqInfoDao
    public void removeEqInfo(EqInfoEntity eqInfoEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfEqInfoEntity.handle(eqInfoEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
