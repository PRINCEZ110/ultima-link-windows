package g1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f8467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f8468e;

    public b(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        this.f8464a = str;
        this.f8465b = str2;
        this.f8466c = str3;
        this.f8467d = arrayList;
        this.f8468e = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f8464a.equals(bVar.f8464a) && this.f8465b.equals(bVar.f8465b) && this.f8466c.equals(bVar.f8466c) && this.f8467d.equals(bVar.f8467d)) {
            return this.f8468e.equals(bVar.f8468e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8468e.hashCode() + ((this.f8467d.hashCode() + ((this.f8466c.hashCode() + ((this.f8465b.hashCode() + (this.f8464a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.f8464a + "', onDelete='" + this.f8465b + " +', onUpdate='" + this.f8466c + "', columnNames=" + this.f8467d + ", referenceColumnNames=" + this.f8468e + '}';
    }
}
