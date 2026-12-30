package n1;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f9195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f9196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9199e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Matrix f9203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f9204k;

    public j() {
        this.f9195a = new Matrix();
        this.f9196b = new ArrayList();
        this.f9197c = 0.0f;
        this.f9198d = 0.0f;
        this.f9199e = 0.0f;
        this.f = 1.0f;
        this.f9200g = 1.0f;
        this.f9201h = 0.0f;
        this.f9202i = 0.0f;
        this.f9203j = new Matrix();
        this.f9204k = null;
    }

    @Override // n1.k
    public final boolean a() {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f9196b;
            if (i3 >= arrayList.size()) {
                return false;
            }
            if (((k) arrayList.get(i3)).a()) {
                return true;
            }
            i3++;
        }
    }

    @Override // n1.k
    public final boolean b(int[] iArr) {
        int i3 = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.f9196b;
            if (i3 >= arrayList.size()) {
                return zB;
            }
            zB |= ((k) arrayList.get(i3)).b(iArr);
            i3++;
        }
    }

    public final void c() {
        Matrix matrix = this.f9203j;
        matrix.reset();
        matrix.postTranslate(-this.f9198d, -this.f9199e);
        matrix.postScale(this.f, this.f9200g);
        matrix.postRotate(this.f9197c, 0.0f, 0.0f);
        matrix.postTranslate(this.f9201h + this.f9198d, this.f9202i + this.f9199e);
    }

    public String getGroupName() {
        return this.f9204k;
    }

    public Matrix getLocalMatrix() {
        return this.f9203j;
    }

    public float getPivotX() {
        return this.f9198d;
    }

    public float getPivotY() {
        return this.f9199e;
    }

    public float getRotation() {
        return this.f9197c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.f9200g;
    }

    public float getTranslateX() {
        return this.f9201h;
    }

    public float getTranslateY() {
        return this.f9202i;
    }

    public void setPivotX(float f) {
        if (f != this.f9198d) {
            this.f9198d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.f9199e) {
            this.f9199e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.f9197c) {
            this.f9197c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.f9200g) {
            this.f9200g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.f9201h) {
            this.f9201h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.f9202i) {
            this.f9202i = f;
            c();
        }
    }

    public j(j jVar, p.b bVar) {
        l hVar;
        this.f9195a = new Matrix();
        this.f9196b = new ArrayList();
        this.f9197c = 0.0f;
        this.f9198d = 0.0f;
        this.f9199e = 0.0f;
        this.f = 1.0f;
        this.f9200g = 1.0f;
        this.f9201h = 0.0f;
        this.f9202i = 0.0f;
        Matrix matrix = new Matrix();
        this.f9203j = matrix;
        this.f9204k = null;
        this.f9197c = jVar.f9197c;
        this.f9198d = jVar.f9198d;
        this.f9199e = jVar.f9199e;
        this.f = jVar.f;
        this.f9200g = jVar.f9200g;
        this.f9201h = jVar.f9201h;
        this.f9202i = jVar.f9202i;
        String str = jVar.f9204k;
        this.f9204k = str;
        if (str != null) {
            bVar.put(str, this);
        }
        matrix.set(jVar.f9203j);
        ArrayList arrayList = jVar.f9196b;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Object obj = arrayList.get(i3);
            if (obj instanceof j) {
                this.f9196b.add(new j((j) obj, bVar));
            } else {
                if (obj instanceof i) {
                    i iVar = (i) obj;
                    i iVar2 = new i(iVar);
                    iVar2.f9187e = 0.0f;
                    iVar2.f9188g = 1.0f;
                    iVar2.f9189h = 1.0f;
                    iVar2.f9190i = 0.0f;
                    iVar2.f9191j = 1.0f;
                    iVar2.f9192k = 0.0f;
                    iVar2.f9193l = Paint.Cap.BUTT;
                    iVar2.m = Paint.Join.MITER;
                    iVar2.f9194n = 4.0f;
                    iVar2.f9186d = iVar.f9186d;
                    iVar2.f9187e = iVar.f9187e;
                    iVar2.f9188g = iVar.f9188g;
                    iVar2.f = iVar.f;
                    iVar2.f9207c = iVar.f9207c;
                    iVar2.f9189h = iVar.f9189h;
                    iVar2.f9190i = iVar.f9190i;
                    iVar2.f9191j = iVar.f9191j;
                    iVar2.f9192k = iVar.f9192k;
                    iVar2.f9193l = iVar.f9193l;
                    iVar2.m = iVar.m;
                    iVar2.f9194n = iVar.f9194n;
                    hVar = iVar2;
                } else if (obj instanceof h) {
                    hVar = new h((h) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f9196b.add(hVar);
                Object obj2 = hVar.f9206b;
                if (obj2 != null) {
                    bVar.put(obj2, hVar);
                }
            }
        }
    }
}
