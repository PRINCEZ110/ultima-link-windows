package g1;

import android.database.Cursor;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.f;
import java.io.IOException;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f8479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f8480d;

    public e(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        s5.d.e(abstractSet, "foreignKeys");
        this.f8477a = str;
        this.f8478b = map;
        this.f8479c = abstractSet;
        this.f8480d = abstractSet2;
    }

    public static final e a(i1.a aVar, String str) throws IOException {
        Map mapG;
        s5.d.e(aVar, "database");
        Cursor cursorM = aVar.M("PRAGMA table_info(`" + str + "`)");
        try {
            if (cursorM.getColumnCount() <= 0) {
                mapG = kotlin.collections.a.Y();
                cursorM.close();
            } else {
                int columnIndex = cursorM.getColumnIndex("name");
                int columnIndex2 = cursorM.getColumnIndex(f.f7349y);
                int columnIndex3 = cursorM.getColumnIndex("notnull");
                int columnIndex4 = cursorM.getColumnIndex(f.S);
                int columnIndex5 = cursorM.getColumnIndex("dflt_value");
                MapBuilder mapBuilder = new MapBuilder();
                while (cursorM.moveToNext()) {
                    String string = cursorM.getString(columnIndex);
                    String string2 = cursorM.getString(columnIndex2);
                    boolean z4 = cursorM.getInt(columnIndex3) != 0;
                    int i3 = cursorM.getInt(columnIndex4);
                    String string3 = cursorM.getString(columnIndex5);
                    s5.d.d(string, "name");
                    s5.d.d(string2, f.f7349y);
                    mapBuilder.put(string, new a(string, string2, z4, i3, string3, 2));
                }
                mapG = mapBuilder.g();
                cursorM.close();
            }
            Cursor cursorM2 = aVar.M("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = cursorM2.getColumnIndex("id");
                int columnIndex7 = cursorM2.getColumnIndex("seq");
                int columnIndex8 = cursorM2.getColumnIndex("table");
                int columnIndex9 = cursorM2.getColumnIndex("on_delete");
                int columnIndex10 = cursorM2.getColumnIndex("on_update");
                List listY = no.nordicsemi.android.support.v18.scanner.b.Y(cursorM2);
                cursorM2.moveToPosition(-1);
                SetBuilder setBuilder = new SetBuilder();
                while (cursorM2.moveToNext()) {
                    if (cursorM2.getInt(columnIndex7) == 0) {
                        int i6 = cursorM2.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i7 = columnIndex6;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listY) {
                            int i8 = columnIndex7;
                            List list = listY;
                            if (((c) obj).f8469a == i6) {
                                arrayList3.add(obj);
                            }
                            columnIndex7 = i8;
                            listY = list;
                        }
                        int i9 = columnIndex7;
                        List list2 = listY;
                        int size = arrayList3.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj2 = arrayList3.get(i10);
                            i10++;
                            c cVar = (c) obj2;
                            arrayList.add(cVar.f8471c);
                            arrayList2.add(cVar.f8472d);
                            arrayList3 = arrayList3;
                        }
                        String string4 = cursorM2.getString(columnIndex8);
                        s5.d.d(string4, "cursor.getString(tableColumnIndex)");
                        String string5 = cursorM2.getString(columnIndex9);
                        s5.d.d(string5, "cursor.getString(onDeleteColumnIndex)");
                        String string6 = cursorM2.getString(columnIndex10);
                        s5.d.d(string6, "cursor.getString(onUpdateColumnIndex)");
                        setBuilder.add(new b(string4, string5, string6, arrayList, arrayList2));
                        columnIndex6 = i7;
                        columnIndex7 = i9;
                        listY = list2;
                    }
                }
                SetBuilder setBuilderB = setBuilder.b();
                cursorM2.close();
                Cursor cursorM3 = aVar.M("PRAGMA index_list(`" + str + "`)");
                try {
                    int columnIndex11 = cursorM3.getColumnIndex("name");
                    int columnIndex12 = cursorM3.getColumnIndex("origin");
                    int columnIndex13 = cursorM3.getColumnIndex("unique");
                    SetBuilder setBuilderB2 = null;
                    if (columnIndex11 == -1 || columnIndex12 == -1 || columnIndex13 == -1) {
                        cursorM3.close();
                    } else {
                        SetBuilder setBuilder2 = new SetBuilder();
                        while (cursorM3.moveToNext()) {
                            if (bc.aL.equals(cursorM3.getString(columnIndex12))) {
                                String string7 = cursorM3.getString(columnIndex11);
                                boolean z6 = cursorM3.getInt(columnIndex13) == 1;
                                s5.d.d(string7, "name");
                                d dVarA0 = no.nordicsemi.android.support.v18.scanner.b.a0(aVar, string7, z6);
                                if (dVarA0 == null) {
                                    cursorM3.close();
                                } else {
                                    setBuilder2.add(dVarA0);
                                }
                            }
                        }
                        setBuilderB2 = setBuilder2.b();
                        cursorM3.close();
                    }
                    return new e(str, mapG, setBuilderB, setBuilderB2);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        m2.a.g(cursorM3, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    m2.a.g(cursorM2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                m2.a.g(cursorM, th5);
                throw th6;
            }
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!this.f8477a.equals(eVar.f8477a) || !this.f8478b.equals(eVar.f8478b) || !s5.d.a(this.f8479c, eVar.f8479c)) {
            return false;
        }
        Set set2 = this.f8480d;
        if (set2 == null || (set = eVar.f8480d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.f8479c.hashCode() + ((this.f8478b.hashCode() + (this.f8477a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f8477a + "', columns=" + this.f8478b + ", foreignKeys=" + this.f8479c + ", indices=" + this.f8480d + '}';
    }
}
