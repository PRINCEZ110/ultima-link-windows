package y4;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z[] f10980a = new z[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f10981b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f10982c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f10983d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f10984e = new Path();
    public final Path f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z f10985g = new z();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f10986h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f10987i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f10988j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f10989k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f10990l = true;

    public r() {
        for (int i3 = 0; i3 < 4; i3++) {
            this.f10980a[i3] = new z();
            this.f10981b[i3] = new Matrix();
            this.f10982c[i3] = new Matrix();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(p pVar, float f, RectF rectF, y0.h hVar, Path path) {
        Matrix[] matrixArr;
        float[] fArr;
        int i3;
        z[] zVarArr;
        char c2;
        Matrix[] matrixArr2;
        f fVar;
        char c7;
        d dVar;
        m2.a aVar;
        path.rewind();
        Path path2 = this.f10984e;
        path2.rewind();
        Path path3 = this.f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i6 = 0;
        while (true) {
            matrixArr = this.f10982c;
            fArr = this.f10986h;
            zVarArr = this.f10980a;
            c2 = 0;
            matrixArr2 = this.f10981b;
            if (i6 >= 4) {
                break;
            }
            if (i6 == 1) {
                dVar = pVar.f10973g;
            } else if (i6 != 2) {
                dVar = i6 != 3 ? pVar.f : pVar.f10972e;
            } else {
                dVar = pVar.f10974h;
            }
            if (i6 == 1) {
                aVar = pVar.f10970c;
            } else if (i6 != 2) {
                aVar = i6 != 3 ? pVar.f10969b : pVar.f10968a;
            } else {
                aVar = pVar.f10971d;
            }
            z zVar = zVarArr[i6];
            aVar.getClass();
            aVar.u(zVar, f, dVar.a(rectF));
            int i7 = i6 + 1;
            float f3 = (i7 % 4) * 90;
            matrixArr2[i6].reset();
            PointF pointF = this.f10983d;
            if (i6 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i6 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i6 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i6].setTranslate(pointF.x, pointF.y);
            matrixArr2[i6].preRotate(f3);
            z zVar2 = zVarArr[i6];
            fArr[0] = zVar2.f11010c;
            fArr[1] = zVar2.f11011d;
            matrixArr2[i6].mapPoints(fArr);
            matrixArr[i6].reset();
            matrixArr[i6].setTranslate(fArr[0], fArr[1]);
            matrixArr[i6].preRotate(f3);
            i6 = i7;
        }
        char c8 = 1;
        int i8 = 0;
        for (i3 = 4; i8 < i3; i3 = 4) {
            z zVar3 = zVarArr[i8];
            fArr[c2] = zVar3.f11008a;
            fArr[c8] = zVar3.f11009b;
            matrixArr2[i8].mapPoints(fArr);
            if (i8 == 0) {
                path.moveTo(fArr[c2], fArr[c8]);
            } else {
                path.lineTo(fArr[c2], fArr[c8]);
            }
            zVarArr[i8].c(matrixArr2[i8], path);
            if (hVar != null) {
                z zVar4 = zVarArr[i8];
                Matrix matrix = matrixArr2[i8];
                j jVar = (j) hVar.f10817a;
                BitSet bitSet = jVar.f10937d;
                zVar4.getClass();
                bitSet.set(i8, (boolean) c2);
                y[] yVarArr = jVar.f10935b;
                zVar4.b(zVar4.f);
                yVarArr[i8] = new s(new ArrayList(zVar4.f11014h), new Matrix(matrix));
            }
            int i9 = i8 + 1;
            int i10 = i9 % 4;
            z zVar5 = zVarArr[i8];
            fArr[0] = zVar5.f11010c;
            fArr[1] = zVar5.f11011d;
            matrixArr2[i8].mapPoints(fArr);
            z zVar6 = zVarArr[i10];
            float f7 = zVar6.f11008a;
            float[] fArr2 = this.f10987i;
            fArr2[0] = f7;
            fArr2[1] = zVar6.f11009b;
            matrixArr2[i10].mapPoints(fArr2);
            z[] zVarArr2 = zVarArr;
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            z zVar7 = zVarArr2[i8];
            fArr[0] = zVar7.f11010c;
            fArr[1] = zVar7.f11011d;
            matrixArr2[i8].mapPoints(fArr);
            float fAbs = (i8 == 1 || i8 == 3) ? Math.abs(rectF.centerX() - fArr[0]) : Math.abs(rectF.centerY() - fArr[1]);
            z zVar8 = this.f10985g;
            zVar8.e(0.0f, 0.0f, 270.0f, 0.0f);
            if (i8 == 1) {
                fVar = pVar.f10977k;
            } else if (i8 != 2) {
                fVar = i8 != 3 ? pVar.f10976j : pVar.f10975i;
            } else {
                fVar = pVar.f10978l;
            }
            fVar.l(fMax, fAbs, f, zVar8);
            Path path4 = this.f10988j;
            path4.reset();
            zVar8.c(matrixArr[i8], path4);
            if (this.f10990l && (fVar.k() || b(path4, i8) || b(path4, i10))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = zVar8.f11008a;
                c8 = 1;
                fArr[1] = zVar8.f11009b;
                matrixArr[i8].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                zVar8.c(matrixArr[i8], path2);
            } else {
                c8 = 1;
                zVar8.c(matrixArr[i8], path);
            }
            if (hVar != null) {
                Matrix matrix2 = matrixArr[i8];
                j jVar2 = (j) hVar.f10817a;
                c7 = 0;
                jVar2.f10937d.set(i8 + 4, false);
                y[] yVarArr2 = jVar2.f10936c;
                zVar8.b(zVar8.f);
                yVarArr2[i8] = new s(new ArrayList(zVar8.f11014h), new Matrix(matrix2));
            } else {
                c7 = 0;
            }
            c2 = c7;
            zVarArr = zVarArr2;
            i8 = i9;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean b(Path path, int i3) {
        Path path2 = this.f10989k;
        path2.reset();
        this.f10980a[i3].c(this.f10981b[i3], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
