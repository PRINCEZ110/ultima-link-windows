package com.yscoco.kanha.database.dao;

import com.yscoco.kanha.database.entity.EqInfoEntity;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface EqInfoDao {
    void addEqInfo(EqInfoEntity eqInfoEntity);

    EqInfoEntity getEqInfo(String str, int i3);

    List<EqInfoEntity> getEqInfoList();

    void removeEqInfo(EqInfoEntity eqInfoEntity);
}
