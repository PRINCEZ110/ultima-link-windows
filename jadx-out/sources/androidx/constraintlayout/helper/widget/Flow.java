package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.h;
import androidx.constraintlayout.widget.n;
import androidx.constraintlayout.widget.q;
import java.util.ArrayList;
import java.util.Arrays;
import u.c;
import u.d;
import u.e;
import u.f;
import u.g;
import u.i;
import v.b;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f1041j;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f1041j = new g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f1392b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 0) {
                    this.f1041j.L0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    g gVar = this.f1041j;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar.i0 = dimensionPixelSize;
                    gVar.f10445j0 = dimensionPixelSize;
                    gVar.f10446k0 = dimensionPixelSize;
                    gVar.f10447l0 = dimensionPixelSize;
                } else if (index == 11) {
                    g gVar2 = this.f1041j;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar2.f10446k0 = dimensionPixelSize2;
                    gVar2.f10448m0 = dimensionPixelSize2;
                    gVar2.f10449n0 = dimensionPixelSize2;
                } else if (index == 12) {
                    this.f1041j.f10447l0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f1041j.f10448m0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f1041j.i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f1041j.f10449n0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f1041j.f10445j0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 37) {
                    this.f1041j.J0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 27) {
                    this.f1041j.t0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 36) {
                    this.f1041j.f10455u0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 21) {
                    this.f1041j.f10456v0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 29) {
                    this.f1041j.f10458x0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 23) {
                    this.f1041j.f10457w0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 31) {
                    this.f1041j.f10459y0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 25) {
                    this.f1041j.f10460z0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 20) {
                    this.f1041j.B0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 28) {
                    this.f1041j.D0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 22) {
                    this.f1041j.C0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 30) {
                    this.f1041j.E0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 34) {
                    this.f1041j.A0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 24) {
                    this.f1041j.H0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 33) {
                    this.f1041j.I0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 26) {
                    this.f1041j.F0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 35) {
                    this.f1041j.G0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 32) {
                    this.f1041j.K0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
        }
        this.f1240d = this.f1041j;
        l();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void h(h hVar, i iVar, n nVar, SparseArray sparseArray) {
        super.h(hVar, iVar, nVar, sparseArray);
        if (iVar instanceof g) {
            g gVar = (g) iVar;
            int i3 = nVar.R;
            if (i3 != -1) {
                gVar.L0 = i3;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void i(d dVar, boolean z4) {
        g gVar = this.f1041j;
        int i3 = gVar.f10446k0;
        if (i3 > 0 || gVar.f10447l0 > 0) {
            if (z4) {
                gVar.f10448m0 = gVar.f10447l0;
                gVar.f10449n0 = i3;
            } else {
                gVar.f10448m0 = i3;
                gVar.f10449n0 = gVar.f10447l0;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0164  */
    /* JADX WARN: Code duplicated, block: B:101:0x0169  */
    /* JADX WARN: Code duplicated, block: B:103:0x016f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0174  */
    /* JADX WARN: Code duplicated, block: B:107:0x0178  */
    /* JADX WARN: Code duplicated, block: B:111:0x0180  */
    /* JADX WARN: Code duplicated, block: B:114:0x0188  */
    /* JADX WARN: Code duplicated, block: B:117:0x0191  */
    /* JADX WARN: Code duplicated, block: B:120:0x0197  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:131:0x01be  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:152:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:155:0x0208  */
    /* JADX WARN: Code duplicated, block: B:163:0x0222  */
    /* JADX WARN: Code duplicated, block: B:168:0x0236  */
    /* JADX WARN: Code duplicated, block: B:173:0x0254  */
    /* JADX WARN: Code duplicated, block: B:175:0x025a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x025c  */
    /* JADX WARN: Code duplicated, block: B:181:0x026c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0274 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x0276  */
    /* JADX WARN: Code duplicated, block: B:189:0x028a  */
    /* JADX WARN: Code duplicated, block: B:193:0x0293  */
    /* JADX WARN: Code duplicated, block: B:194:0x0295  */
    /* JADX WARN: Code duplicated, block: B:199:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:201:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:202:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:204:0x0313  */
    /* JADX WARN: Code duplicated, block: B:206:0x0319  */
    /* JADX WARN: Code duplicated, block: B:208:0x0329  */
    /* JADX WARN: Code duplicated, block: B:225:0x034c  */
    /* JADX WARN: Code duplicated, block: B:227:0x036c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0375  */
    /* JADX WARN: Code duplicated, block: B:232:0x038d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0397  */
    /* JADX WARN: Code duplicated, block: B:236:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:253:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:255:0x03de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:256:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:265:0x0412  */
    /* JADX WARN: Code duplicated, block: B:270:0x041a  */
    /* JADX WARN: Code duplicated, block: B:272:0x0422  */
    /* JADX WARN: Code duplicated, block: B:273:0x042c  */
    /* JADX WARN: Code duplicated, block: B:277:0x044d  */
    /* JADX WARN: Code duplicated, block: B:279:0x0455  */
    /* JADX WARN: Code duplicated, block: B:281:0x0459  */
    /* JADX WARN: Code duplicated, block: B:282:0x046a  */
    /* JADX WARN: Code duplicated, block: B:285:0x048a  */
    /* JADX WARN: Code duplicated, block: B:287:0x0493  */
    /* JADX WARN: Code duplicated, block: B:289:0x0497  */
    /* JADX WARN: Code duplicated, block: B:290:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:293:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:297:0x04df  */
    /* JADX WARN: Code duplicated, block: B:300:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:302:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:303:0x050d  */
    /* JADX WARN: Code duplicated, block: B:306:0x0551 A[LOOP:14: B:305:0x054f->B:306:0x0551, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:310:0x057b A[PHI: r10
  0x057b: PHI (r10v5 int) = (r10v0 int), (r10v2 int), (r10v3 int) binds: [B:309:0x0579, B:314:0x0587, B:312:0x0580] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:311:0x057e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:312:0x0580  */
    /* JADX WARN: Code duplicated, block: B:313:0x0585 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:314:0x0587  */
    /* JADX WARN: Code duplicated, block: B:315:0x0589  */
    /* JADX WARN: Code duplicated, block: B:317:0x058e  */
    /* JADX WARN: Code duplicated, block: B:318:0x0591 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:319:0x0593  */
    /* JADX WARN: Code duplicated, block: B:320:0x059a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:321:0x059c  */
    /* JADX WARN: Code duplicated, block: B:322:0x059e  */
    /* JADX WARN: Code duplicated, block: B:325:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:326:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:336:0x00ef A[EDGE_INSN: B:336:0x00ef->B:65:0x00ef BREAK  A[LOOP:1: B:59:0x00d8->B:64:0x00ea], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x010c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x0162 A[EDGE_INSN: B:342:0x0162->B:99:0x0162 BREAK  A[LOOP:3: B:87:0x0144->B:98:0x015d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x0162 A[EDGE_INSN: B:343:0x0162->B:99:0x0162 BREAK  A[LOOP:3: B:87:0x0144->B:98:0x015d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x018e A[EDGE_INSN: B:361:0x018e->B:116:0x018e BREAK  A[LOOP:9: B:104:0x0172->B:115:0x018b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:71:0x0108  */
    /* JADX WARN: Code duplicated, block: B:76:0x011e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0121  */
    /* JADX WARN: Code duplicated, block: B:80:0x0124  */
    /* JADX WARN: Code duplicated, block: B:81:0x0132 A[PHI: r30 r31 r32 r33 r34 r36 r37
  0x0132: PHI (r30v2 int) = (r30v0 int), (r30v3 int), (r30v4 int), (r30v6 int) binds: [B:298:0x04f2, B:296:0x04d5, B:201:0x02d0, B:80:0x0124] A[DONT_GENERATE, DONT_INLINE]
  0x0132: PHI (r31v2 int) = (r31v0 int), (r31v3 int), (r31v4 int), (r31v6 int) binds: [B:298:0x04f2, B:296:0x04d5, B:201:0x02d0, B:80:0x0124] A[DONT_GENERATE, DONT_INLINE]
  0x0132: PHI (r32v2 int) = (r32v0 int), (r32v3 int), (r32v4 int), (r32v6 int) binds: [B:298:0x04f2, B:296:0x04d5, B:201:0x02d0, B:80:0x0124] A[DONT_GENERATE, DONT_INLINE]
  0x0132: PHI (r33v2 int[]) = (r33v0 int[]), (r33v3 int[]), (r33v4 int[]), (r33v6 int[]) binds: [B:298:0x04f2, B:296:0x04d5, B:201:0x02d0, B:80:0x0124] A[DONT_GENERATE, DONT_INLINE]
  0x0132: PHI (r34v2 int) = (r34v0 int), (r34v3 int), (r34v4 int), (r34v6 int) binds: [B:298:0x04f2, B:296:0x04d5, B:201:0x02d0, B:80:0x0124] A[DONT_GENERATE, DONT_INLINE]
  0x0132: PHI (r36v2 int) = (r36v0 int), (r36v4 int), (r36v10 int), (r36v12 int) binds: [B:298:0x04f2, B:296:0x04d5, B:201:0x02d0, B:80:0x0124] A[DONT_GENERATE, DONT_INLINE]
  0x0132: PHI (r37v2 int) = (r37v0 int), (r37v4 int), (r37v10 int), (r37v12 int) binds: [B:298:0x04f2, B:296:0x04d5, B:201:0x02d0, B:80:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x0138  */
    /* JADX WARN: Code duplicated, block: B:84:0x013c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0140  */
    /* JADX WARN: Code duplicated, block: B:89:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x014a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0152  */
    /* JADX WARN: Code duplicated, block: B:97:0x015a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.constraintlayout.widget.VirtualLayout
    public final void m(g gVar, int i3, int i6) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        d[] dVarArr;
        int i14;
        int i15;
        int i16;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        d[] dVarArr2;
        int i17;
        int i18;
        int i19;
        int[] iArr2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        f fVar;
        int i26;
        char c2;
        char c7;
        int i27;
        int i28;
        int iMin;
        boolean z4;
        int i29;
        int i30;
        c cVar;
        c cVar2;
        f fVar2;
        f fVar3;
        int i31;
        int i32;
        int i33;
        int i34;
        d dVar;
        int iE;
        boolean z6;
        int i35;
        int size;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr;
        boolean z7;
        c cVar3;
        c cVar4;
        int i36;
        int i37;
        int i38;
        int i39;
        c cVar5;
        c cVar6;
        int i40;
        int iMax;
        int i41;
        f fVar4;
        int iD;
        int iC;
        int i42;
        f fVar5;
        f fVar6;
        int i43;
        int i44;
        d dVar2;
        int iF;
        int i45;
        boolean z8;
        int i46;
        int i47;
        int i48;
        d dVar3;
        int i49;
        int i50;
        int i51;
        int i52;
        int iCeil;
        int iCeil2;
        int i53;
        int i54;
        d dVar4;
        int iE2;
        boolean z9;
        d[] dVarArr3;
        d[] dVarArr4;
        int i55;
        int i56;
        int i57;
        int iF2;
        int i58;
        int iE3;
        d dVar5;
        d dVar6;
        int i59;
        int i60;
        int i61;
        d dVar7;
        int i62;
        d dVar8;
        d dVar9;
        int i63;
        int i64;
        int i65;
        d dVar10;
        int iF3;
        d[] dVarArr5;
        int i66;
        int i67;
        d dVar11;
        d[] dVarArr6;
        int i68;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        int mode = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i6);
        int size3 = View.MeasureSpec.getSize(i6);
        int i69 = 0;
        if (gVar == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        ArrayList arrayList = gVar.M0;
        int i70 = gVar.f10466h0;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.f1158c;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.f1157b;
        if (i70 > 0) {
            b bVar = gVar.f10453r0;
            d dVar12 = gVar.K;
            androidx.constraintlayout.widget.d dVar13 = dVar12 != null ? ((e) dVar12).f10418j0 : null;
            if (dVar13 == null) {
                gVar.f10451p0 = 0;
                gVar.f10452q0 = 0;
                gVar.f10450o0 = false;
            } else {
                int i71 = 0;
                while (i71 < gVar.f10466h0) {
                    d dVar14 = gVar.f10465g0[i71];
                    if (dVar14 == null || (dVar14 instanceof u.h)) {
                        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour5;
                    } else {
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI = dVar14.i(i69);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI2 = dVar14.i(1);
                        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour5;
                        if (constraintWidget$DimensionBehaviourI != constraintWidget$DimensionBehaviour4 || dVar14.f10400j == 1 || constraintWidget$DimensionBehaviourI2 != constraintWidget$DimensionBehaviour4 || dVar14.f10401k == 1) {
                            if (constraintWidget$DimensionBehaviourI == constraintWidget$DimensionBehaviour4) {
                                constraintWidget$DimensionBehaviourI = constraintWidget$DimensionBehaviour3;
                            }
                            if (constraintWidget$DimensionBehaviourI2 == constraintWidget$DimensionBehaviour4) {
                                constraintWidget$DimensionBehaviourI2 = constraintWidget$DimensionBehaviour3;
                            }
                            bVar.f10605a = constraintWidget$DimensionBehaviourI;
                            bVar.f10606b = constraintWidget$DimensionBehaviourI2;
                            bVar.f10607c = dVar14.m();
                            bVar.f10608d = dVar14.j();
                            dVar13.a(dVar14, bVar);
                            dVar14.z(bVar.f10609e);
                            dVar14.w(bVar.f);
                            int i72 = bVar.f10610g;
                            dVar14.R = i72;
                            dVar14.f10412w = i72 > 0;
                        }
                    }
                    i71++;
                    constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour3;
                    i69 = 0;
                }
                constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour5;
                i7 = gVar.f10448m0;
                i8 = gVar.f10449n0;
                i9 = gVar.i0;
                i10 = gVar.f10445j0;
                iArr = new int[2];
                i11 = (size2 - i7) - i8;
                i12 = gVar.L0;
                if (i12 == 1) {
                    i11 = (size3 - i9) - i10;
                }
                if (i12 == 0) {
                    if (gVar.t0 == -1) {
                        i68 = 0;
                        gVar.t0 = 0;
                    } else {
                        i68 = 0;
                    }
                    i13 = i8;
                    if (gVar.f10455u0 == -1) {
                        gVar.f10455u0 = i68;
                    }
                } else {
                    i13 = i8;
                    if (gVar.t0 == -1) {
                        gVar.t0 = 0;
                    }
                    if (gVar.f10455u0 == -1) {
                        gVar.f10455u0 = 0;
                    }
                }
                dVarArr = gVar.f10465g0;
                i14 = 0;
                i15 = 0;
                while (true) {
                    i16 = gVar.f10466h0;
                    constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour4;
                    if (i14 < i16) {
                        break;
                    }
                    if (gVar.f10465g0[i14].X == 8) {
                        i15++;
                    }
                    i14++;
                    constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour2;
                }
                if (i15 > 0) {
                    dVarArr5 = new d[i16 - i15];
                    i66 = 0;
                    i67 = 0;
                    while (i66 < gVar.f10466h0) {
                        dVar11 = gVar.f10465g0[i66];
                        dVarArr6 = dVarArr5;
                        if (dVar11.X != 8) {
                            dVarArr6[i67] = dVar11;
                            i67++;
                        }
                        i66++;
                        dVarArr5 = dVarArr6;
                    }
                    dVarArr = dVarArr5;
                    i16 = i67;
                }
                dVarArr2 = dVarArr;
                gVar.Q0 = dVarArr2;
                gVar.R0 = i16;
                i17 = gVar.J0;
                if (i17 != 0) {
                    if (i17 != 1) {
                        i29 = i16;
                        i30 = gVar.L0;
                        cVar = gVar.B;
                        cVar2 = gVar.A;
                        if (i29 == 0) {
                            iArr2 = iArr;
                            i20 = mode2;
                            i21 = size3;
                            i22 = i7;
                            i19 = i10;
                            i23 = i13;
                            i18 = i9;
                        } else {
                            arrayList.clear();
                            i22 = i7;
                            i19 = i10;
                            i23 = i13;
                            i18 = i9;
                            iArr2 = iArr;
                            fVar2 = new f(gVar, i30, gVar.f10414y, gVar.f10415z, gVar.A, gVar.B, i11);
                            arrayList.add(fVar2);
                            if (i30 == 0) {
                                fVar6 = fVar2;
                                i43 = 0;
                                i34 = 0;
                                i44 = 0;
                                while (i43 < i29) {
                                    dVar2 = dVarArr2[i43];
                                    iF = gVar.F(dVar2, i11);
                                    i45 = i43;
                                    if (dVar2.J[0] == constraintWidget$DimensionBehaviour2) {
                                        i34++;
                                    }
                                    int i73 = i34;
                                    z8 = (i44 != i11 || (gVar.F0 + i44) + iF > i11) && fVar6.f10430b != null;
                                    if (!z8 && i45 > 0 && (i49 = gVar.K0) > 0 && i45 % i49 == 0) {
                                        z8 = true;
                                    }
                                    if (z8) {
                                        i46 = mode2;
                                        i47 = size3;
                                        i48 = i45;
                                        dVar3 = dVar2;
                                        f fVar7 = new f(gVar, i30, gVar.f10414y, gVar.f10415z, gVar.A, gVar.B, i11);
                                        fVar7.f10440n = i48;
                                        arrayList.add(fVar7);
                                        fVar6 = fVar7;
                                    } else {
                                        i46 = mode2;
                                        i47 = size3;
                                        i48 = i45;
                                        dVar3 = dVar2;
                                        if (i48 > 0) {
                                            i44 = gVar.F0 + iF + i44;
                                        }
                                        fVar6.a(dVar3);
                                        i43 = i48 + 1;
                                        i34 = i73;
                                        size3 = i47;
                                        mode2 = i46;
                                    }
                                    i44 = iF;
                                    fVar6.a(dVar3);
                                    i43 = i48 + 1;
                                    i34 = i73;
                                    size3 = i47;
                                    mode2 = i46;
                                }
                                i20 = mode2;
                                i21 = size3;
                            } else {
                                i20 = mode2;
                                i21 = size3;
                                fVar3 = fVar2;
                                i31 = 0;
                                i32 = 0;
                                i33 = 0;
                                while (i33 < i29) {
                                    dVar = dVarArr2[i33];
                                    iE = gVar.E(dVar, i11);
                                    if (dVar.J[1] == constraintWidget$DimensionBehaviour2) {
                                        i31++;
                                    }
                                    int i74 = i31;
                                    z6 = (i32 != i11 || (gVar.G0 + i32) + iE > i11) && fVar3.f10430b != null;
                                    if (!z6 && i33 > 0 && (i35 = gVar.K0) > 0 && i33 % i35 == 0) {
                                        z6 = true;
                                    }
                                    if (z6) {
                                        f fVar8 = new f(gVar, i30, gVar.f10414y, gVar.f10415z, gVar.A, gVar.B, i11);
                                        fVar8.f10440n = i33;
                                        arrayList.add(fVar8);
                                        fVar3 = fVar8;
                                    } else {
                                        if (i33 > 0) {
                                            i32 = gVar.G0 + iE + i32;
                                        }
                                        fVar3.a(dVar);
                                        i33++;
                                        i31 = i74;
                                    }
                                    i32 = iE;
                                    fVar3.a(dVar);
                                    i33++;
                                    i31 = i74;
                                }
                                i34 = i31;
                            }
                            size = arrayList.size();
                            c cVar7 = gVar.f10414y;
                            c cVar8 = gVar.f10415z;
                            int i75 = gVar.f10448m0;
                            int i76 = gVar.i0;
                            int i77 = gVar.f10449n0;
                            int i78 = gVar.f10445j0;
                            constraintWidget$DimensionBehaviourArr = gVar.J;
                            if (constraintWidget$DimensionBehaviourArr[0] != constraintWidget$DimensionBehaviour || constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (i34 > 0 && z7) {
                                for (i42 = 0; i42 < size; i42++) {
                                    fVar5 = (f) arrayList.get(i42);
                                    if (i30 == 0) {
                                        fVar5.e(i11 - fVar5.d());
                                    } else {
                                        fVar5.e(i11 - fVar5.c());
                                    }
                                }
                            }
                            cVar3 = cVar7;
                            cVar4 = cVar8;
                            i36 = i75;
                            i37 = i76;
                            i38 = i77;
                            i39 = i78;
                            cVar5 = cVar;
                            cVar6 = cVar2;
                            iMax = 0;
                            i41 = 0;
                            for (i40 = 0; i40 < size; i40++) {
                                fVar4 = (f) arrayList.get(i40);
                                if (i30 == 0) {
                                    if (i40 < size - 1) {
                                        cVar5 = ((f) arrayList.get(i40 + 1)).f10430b.f10415z;
                                        i39 = 0;
                                    } else {
                                        i39 = gVar.f10445j0;
                                        cVar5 = cVar;
                                    }
                                    c cVar9 = fVar4.f10430b.B;
                                    fVar4.f(i30, cVar3, cVar4, cVar6, cVar5, i36, i37, i38, i39, i11);
                                    iMax = Math.max(iMax, fVar4.d());
                                    iC = fVar4.c() + i41;
                                    if (i40 > 0) {
                                        iC += gVar.G0;
                                    }
                                    i41 = iC;
                                    cVar4 = cVar9;
                                    i37 = 0;
                                } else {
                                    if (i40 < size - 1) {
                                        cVar6 = ((f) arrayList.get(i40 + 1)).f10430b.f10414y;
                                        i38 = 0;
                                    } else {
                                        i38 = gVar.f10449n0;
                                        cVar6 = cVar2;
                                    }
                                    c cVar10 = fVar4.f10430b.A;
                                    fVar4.f(i30, cVar3, cVar4, cVar6, cVar5, i36, i37, i38, i39, i11);
                                    iD = fVar4.d() + iMax;
                                    int iMax2 = Math.max(i41, fVar4.c());
                                    if (i40 > 0) {
                                        iD += gVar.F0;
                                    }
                                    i41 = iMax2;
                                    iMax = iD;
                                    cVar3 = cVar10;
                                    i36 = 0;
                                }
                            }
                            iArr2[0] = iMax;
                            iArr2[1] = i41;
                        }
                    } else if (i17 != 2) {
                        i18 = i9;
                        i19 = i10;
                        iArr2 = iArr;
                        i20 = mode2;
                        i21 = size3;
                        i22 = i7;
                        i23 = i13;
                    } else {
                        i50 = gVar.L0;
                        if (i50 == 0) {
                            i63 = gVar.K0;
                            if (i63 <= 0) {
                                i64 = 0;
                                i65 = 0;
                                iCeil2 = 0;
                                while (true) {
                                    i51 = i9;
                                    if (i64 >= i16) {
                                        break;
                                    }
                                    if (i64 > 0) {
                                        i65 += gVar.F0;
                                    }
                                    dVar10 = dVarArr2[i64];
                                    if (dVar10 != null) {
                                        iF3 = gVar.F(dVar10, i11) + i65;
                                        if (iF3 > i11) {
                                            break;
                                        }
                                        iCeil2++;
                                        i65 = iF3;
                                    }
                                    i64++;
                                    i9 = i51;
                                }
                            } else {
                                i51 = i9;
                                iCeil2 = i63;
                            }
                            iCeil = 0;
                        } else {
                            i51 = i9;
                            i52 = gVar.K0;
                            if (i52 <= 0) {
                                i53 = 0;
                                i54 = 0;
                                iCeil = 0;
                                while (i53 < i16) {
                                    int i79 = i53;
                                    if (i53 > 0) {
                                        i54 += gVar.G0;
                                    }
                                    dVar4 = dVarArr2[i79];
                                    if (dVar4 != null) {
                                        iE2 = gVar.E(dVar4, i11) + i54;
                                        if (iE2 > i11) {
                                            break;
                                        }
                                        iCeil++;
                                        i54 = iE2;
                                    }
                                    i53 = i79 + 1;
                                }
                            } else {
                                iCeil = i52;
                            }
                            iCeil2 = 0;
                        }
                        if (gVar.P0 == null) {
                            gVar.P0 = new int[2];
                        }
                        z9 = (iCeil != 0 && i50 == 1) || (iCeil2 == 0 && i50 == 0);
                        while (!z9) {
                            if (i50 == 0) {
                                iCeil = (int) Math.ceil(i16 / iCeil2);
                            } else {
                                iCeil2 = (int) Math.ceil(i16 / iCeil);
                            }
                            dVarArr3 = gVar.O0;
                            if (dVarArr3 != null || dVarArr3.length < iCeil2) {
                                gVar.O0 = new d[iCeil2];
                            } else {
                                Arrays.fill(dVarArr3, (Object) null);
                            }
                            dVarArr4 = gVar.N0;
                            if (dVarArr4 != null || dVarArr4.length < iCeil) {
                                gVar.N0 = new d[iCeil];
                            } else {
                                Arrays.fill(dVarArr4, (Object) null);
                            }
                            i55 = 0;
                            while (i55 < iCeil2) {
                                i59 = 0;
                                while (i59 < iCeil) {
                                    i60 = (i59 * iCeil2) + i55;
                                    int i80 = i16;
                                    if (i50 == 1) {
                                        i60 = (i55 * iCeil) + i59;
                                    }
                                    i61 = i60;
                                    int i81 = i50;
                                    if (i61 >= dVarArr2.length && (dVar7 = dVarArr2[i61]) != null) {
                                        int iF4 = gVar.F(dVar7, i11);
                                        i62 = i55;
                                        dVar8 = gVar.O0[i62];
                                        if (dVar8 != null || dVar8.m() < iF4) {
                                            gVar.O0[i62] = dVar7;
                                        }
                                        int iE4 = gVar.E(dVar7, i11);
                                        dVar9 = gVar.N0[i59];
                                        if (dVar9 != null || dVar9.j() < iE4) {
                                            gVar.N0[i59] = dVar7;
                                        }
                                    } else {
                                        i62 = i55;
                                    }
                                    i59++;
                                    i50 = i81;
                                    i16 = i80;
                                    i55 = i62;
                                }
                                i55++;
                            }
                            int i82 = i16;
                            i56 = i50;
                            iF2 = 0;
                            for (i57 = 0; i57 < iCeil2; i57++) {
                                dVar6 = gVar.O0[i57];
                                if (dVar6 == null) {
                                    if (i57 > 0) {
                                        iF2 += gVar.F0;
                                    }
                                    iF2 = gVar.F(dVar6, i11) + iF2;
                                }
                            }
                            i58 = 0;
                            iE3 = 0;
                            while (i58 < iCeil) {
                                dVar5 = gVar.N0[i58];
                                int i83 = i58;
                                if (dVar5 == null) {
                                    if (i58 > 0) {
                                        iE3 += gVar.G0;
                                    }
                                    iE3 = gVar.E(dVar5, i11) + iE3;
                                }
                                i58 = i83 + 1;
                            }
                            iArr[0] = iF2;
                            iArr[1] = iE3;
                            if (i56 == 0) {
                                if (iF2 > i11 || iCeil2 <= 1) {
                                    z9 = true;
                                } else {
                                    iCeil2--;
                                    z9 = z9;
                                }
                            } else if (iE3 > i11 || iCeil <= 1) {
                                z9 = true;
                            } else {
                                iCeil--;
                                z9 = z9;
                            }
                            i10 = i10;
                            i50 = i56;
                            i16 = i82;
                        }
                        int[] iArr3 = gVar.P0;
                        iArr3[0] = iCeil2;
                        iArr3[1] = iCeil;
                        c7 = 1;
                        iArr2 = iArr;
                        i20 = mode2;
                        i21 = size3;
                        i22 = i7;
                        i19 = i10;
                        i23 = i13;
                        i18 = i51;
                        c2 = 0;
                    }
                    c2 = 0;
                    c7 = 1;
                } else {
                    i18 = i9;
                    i19 = i10;
                    iArr2 = iArr;
                    i20 = mode2;
                    i21 = size3;
                    i22 = i7;
                    i23 = i13;
                    i24 = i16;
                    i25 = gVar.L0;
                    if (i24 == 0) {
                        c2 = 0;
                        c7 = 1;
                    } else {
                        if (arrayList.size() == 0) {
                            fVar = new f(gVar, i25, gVar.f10414y, gVar.f10415z, gVar.A, gVar.B, i11);
                            arrayList.add(fVar);
                        } else {
                            f fVar9 = (f) arrayList.get(0);
                            fVar9.f10431c = 0;
                            fVar9.f10430b = null;
                            fVar9.f10439l = 0;
                            fVar9.m = 0;
                            fVar9.f10440n = 0;
                            fVar9.f10441o = 0;
                            fVar9.f10442p = 0;
                            fVar9.f(i25, gVar.f10414y, gVar.f10415z, gVar.A, gVar.B, gVar.f10448m0, gVar.i0, gVar.f10449n0, gVar.f10445j0, i11);
                            fVar = fVar9;
                        }
                        for (i26 = 0; i26 < i24; i26++) {
                            fVar.a(dVarArr2[i26]);
                        }
                        c2 = 0;
                        iArr2[0] = fVar.d();
                        c7 = 1;
                        iArr2[1] = fVar.c();
                    }
                }
                i27 = iArr2[c2] + i22 + i23;
                i28 = iArr2[c7] + i18 + i19;
                if (mode != 1073741824) {
                    if (mode == Integer.MIN_VALUE) {
                        size2 = Math.min(i27, size2);
                    } else if (mode == 0) {
                        size2 = i27;
                    } else {
                        size2 = 0;
                    }
                }
                if (i20 == 1073741824) {
                    iMin = i21;
                } else if (i20 == -2147483648) {
                    iMin = Math.min(i28, i21);
                } else if (i20 == 0) {
                    iMin = i28;
                } else {
                    iMin = 0;
                }
                gVar.f10451p0 = size2;
                gVar.f10452q0 = iMin;
                gVar.z(size2);
                gVar.w(iMin);
                if (gVar.f10466h0 > 0) {
                    z4 = c7;
                } else {
                    z4 = 0;
                }
                gVar.f10450o0 = z4;
            }
        } else {
            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour5;
            i7 = gVar.f10448m0;
            i8 = gVar.f10449n0;
            i9 = gVar.i0;
            i10 = gVar.f10445j0;
            iArr = new int[2];
            i11 = (size2 - i7) - i8;
            i12 = gVar.L0;
            if (i12 == 1) {
                i11 = (size3 - i9) - i10;
            }
            if (i12 == 0) {
                if (gVar.t0 == -1) {
                    i68 = 0;
                    gVar.t0 = 0;
                } else {
                    i68 = 0;
                }
                i13 = i8;
                if (gVar.f10455u0 == -1) {
                    gVar.f10455u0 = i68;
                }
            } else {
                i13 = i8;
                if (gVar.t0 == -1) {
                    gVar.t0 = 0;
                }
                if (gVar.f10455u0 == -1) {
                    gVar.f10455u0 = 0;
                }
            }
            dVarArr = gVar.f10465g0;
            i14 = 0;
            i15 = 0;
            while (true) {
                i16 = gVar.f10466h0;
                constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour4;
                if (i14 < i16) {
                    break;
                    break;
                }
                if (gVar.f10465g0[i14].X == 8) {
                    i15++;
                }
                i14++;
                constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour2;
            }
            if (i15 > 0) {
                dVarArr5 = new d[i16 - i15];
                i66 = 0;
                i67 = 0;
                while (i66 < gVar.f10466h0) {
                    dVar11 = gVar.f10465g0[i66];
                    dVarArr6 = dVarArr5;
                    if (dVar11.X != 8) {
                        dVarArr6[i67] = dVar11;
                        i67++;
                    }
                    i66++;
                    dVarArr5 = dVarArr6;
                }
                dVarArr = dVarArr5;
                i16 = i67;
            }
            dVarArr2 = dVarArr;
            gVar.Q0 = dVarArr2;
            gVar.R0 = i16;
            i17 = gVar.J0;
            if (i17 != 0) {
                if (i17 != 1) {
                    i29 = i16;
                    i30 = gVar.L0;
                    cVar = gVar.B;
                    cVar2 = gVar.A;
                    if (i29 == 0) {
                        iArr2 = iArr;
                        i20 = mode2;
                        i21 = size3;
                        i22 = i7;
                        i19 = i10;
                        i23 = i13;
                        i18 = i9;
                    } else {
                        arrayList.clear();
                        i22 = i7;
                        i19 = i10;
                        i23 = i13;
                        i18 = i9;
                        iArr2 = iArr;
                        fVar2 = new f(gVar, i30, gVar.f10414y, gVar.f10415z, gVar.A, gVar.B, i11);
                        arrayList.add(fVar2);
                        if (i30 == 0) {
                            fVar6 = fVar2;
                            i43 = 0;
                            i34 = 0;
                            i44 = 0;
                            while (i43 < i29) {
                                dVar2 = dVarArr2[i43];
                                iF = gVar.F(dVar2, i11);
                                i45 = i43;
                                if (dVar2.J[0] == constraintWidget$DimensionBehaviour2) {
                                    i34++;
                                }
                                int i710 = i34;
                                if (i44 != i11) {
                                }
                                if (!z8) {
                                    z8 = true;
                                }
                                if (z8) {
                                    i46 = mode2;
                                    i47 = size3;
                                    i48 = i45;
                                    dVar3 = dVar2;
                                    f fVar10 = new f(gVar, i30, gVar.f10414y, gVar.f10415z, gVar.A, gVar.B, i11);
                                    fVar10.f10440n = i48;
                                    arrayList.add(fVar10);
                                    fVar6 = fVar10;
                                } else {
                                    i46 = mode2;
                                    i47 = size3;
                                    i48 = i45;
                                    dVar3 = dVar2;
                                    if (i48 > 0) {
                                        i44 = gVar.F0 + iF + i44;
                                    }
                                    fVar6.a(dVar3);
                                    i43 = i48 + 1;
                                    i34 = i710;
                                    size3 = i47;
                                    mode2 = i46;
                                }
                                i44 = iF;
                                fVar6.a(dVar3);
                                i43 = i48 + 1;
                                i34 = i710;
                                size3 = i47;
                                mode2 = i46;
                            }
                            i20 = mode2;
                            i21 = size3;
                        } else {
                            i20 = mode2;
                            i21 = size3;
                            fVar3 = fVar2;
                            i31 = 0;
                            i32 = 0;
                            i33 = 0;
                            while (i33 < i29) {
                                dVar = dVarArr2[i33];
                                iE = gVar.E(dVar, i11);
                                if (dVar.J[1] == constraintWidget$DimensionBehaviour2) {
                                    i31++;
                                }
                                int i711 = i31;
                                if (i32 != i11) {
                                }
                                if (!z6) {
                                    z6 = true;
                                }
                                if (z6) {
                                    f fVar11 = new f(gVar, i30, gVar.f10414y, gVar.f10415z, gVar.A, gVar.B, i11);
                                    fVar11.f10440n = i33;
                                    arrayList.add(fVar11);
                                    fVar3 = fVar11;
                                } else {
                                    if (i33 > 0) {
                                        i32 = gVar.G0 + iE + i32;
                                    }
                                    fVar3.a(dVar);
                                    i33++;
                                    i31 = i711;
                                }
                                i32 = iE;
                                fVar3.a(dVar);
                                i33++;
                                i31 = i711;
                            }
                            i34 = i31;
                        }
                        size = arrayList.size();
                        c cVar11 = gVar.f10414y;
                        c cVar12 = gVar.f10415z;
                        int i712 = gVar.f10448m0;
                        int i713 = gVar.i0;
                        int i714 = gVar.f10449n0;
                        int i715 = gVar.f10445j0;
                        constraintWidget$DimensionBehaviourArr = gVar.J;
                        if (constraintWidget$DimensionBehaviourArr[0] != constraintWidget$DimensionBehaviour) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (i34 > 0) {
                            while (i42 < size) {
                                fVar5 = (f) arrayList.get(i42);
                                if (i30 == 0) {
                                    fVar5.e(i11 - fVar5.d());
                                } else {
                                    fVar5.e(i11 - fVar5.c());
                                }
                            }
                        }
                        cVar3 = cVar11;
                        cVar4 = cVar12;
                        i36 = i712;
                        i37 = i713;
                        i38 = i714;
                        i39 = i715;
                        cVar5 = cVar;
                        cVar6 = cVar2;
                        iMax = 0;
                        i41 = 0;
                        while (i40 < size) {
                            fVar4 = (f) arrayList.get(i40);
                            if (i30 == 0) {
                                if (i40 < size - 1) {
                                    cVar5 = ((f) arrayList.get(i40 + 1)).f10430b.f10415z;
                                    i39 = 0;
                                } else {
                                    i39 = gVar.f10445j0;
                                    cVar5 = cVar;
                                }
                                c cVar13 = fVar4.f10430b.B;
                                fVar4.f(i30, cVar3, cVar4, cVar6, cVar5, i36, i37, i38, i39, i11);
                                iMax = Math.max(iMax, fVar4.d());
                                iC = fVar4.c() + i41;
                                if (i40 > 0) {
                                    iC += gVar.G0;
                                }
                                i41 = iC;
                                cVar4 = cVar13;
                                i37 = 0;
                            } else {
                                if (i40 < size - 1) {
                                    cVar6 = ((f) arrayList.get(i40 + 1)).f10430b.f10414y;
                                    i38 = 0;
                                } else {
                                    i38 = gVar.f10449n0;
                                    cVar6 = cVar2;
                                }
                                c cVar14 = fVar4.f10430b.A;
                                fVar4.f(i30, cVar3, cVar4, cVar6, cVar5, i36, i37, i38, i39, i11);
                                iD = fVar4.d() + iMax;
                                int iMax3 = Math.max(i41, fVar4.c());
                                if (i40 > 0) {
                                    iD += gVar.F0;
                                }
                                i41 = iMax3;
                                iMax = iD;
                                cVar3 = cVar14;
                                i36 = 0;
                            }
                        }
                        iArr2[0] = iMax;
                        iArr2[1] = i41;
                    }
                } else if (i17 != 2) {
                    i18 = i9;
                    i19 = i10;
                    iArr2 = iArr;
                    i20 = mode2;
                    i21 = size3;
                    i22 = i7;
                    i23 = i13;
                } else {
                    i50 = gVar.L0;
                    if (i50 == 0) {
                        i63 = gVar.K0;
                        if (i63 <= 0) {
                            i64 = 0;
                            i65 = 0;
                            iCeil2 = 0;
                            while (true) {
                                i51 = i9;
                                if (i64 >= i16) {
                                    break;
                                    break;
                                }
                                if (i64 > 0) {
                                    i65 += gVar.F0;
                                }
                                dVar10 = dVarArr2[i64];
                                if (dVar10 != null) {
                                    iF3 = gVar.F(dVar10, i11) + i65;
                                    if (iF3 > i11) {
                                        break;
                                        break;
                                    } else {
                                        iCeil2++;
                                        i65 = iF3;
                                    }
                                }
                                i64++;
                                i9 = i51;
                            }
                        } else {
                            i51 = i9;
                            iCeil2 = i63;
                        }
                        iCeil = 0;
                    } else {
                        i51 = i9;
                        i52 = gVar.K0;
                        if (i52 <= 0) {
                            i53 = 0;
                            i54 = 0;
                            iCeil = 0;
                            while (i53 < i16) {
                                int i716 = i53;
                                if (i53 > 0) {
                                    i54 += gVar.G0;
                                }
                                dVar4 = dVarArr2[i716];
                                if (dVar4 != null) {
                                    iE2 = gVar.E(dVar4, i11) + i54;
                                    if (iE2 > i11) {
                                        break;
                                        break;
                                    } else {
                                        iCeil++;
                                        i54 = iE2;
                                    }
                                }
                                i53 = i716 + 1;
                            }
                        } else {
                            iCeil = i52;
                        }
                        iCeil2 = 0;
                    }
                    if (gVar.P0 == null) {
                        gVar.P0 = new int[2];
                    }
                    if (iCeil != 0) {
                    }
                    while (!z9) {
                        if (i50 == 0) {
                            iCeil = (int) Math.ceil(i16 / iCeil2);
                        } else {
                            iCeil2 = (int) Math.ceil(i16 / iCeil);
                        }
                        dVarArr3 = gVar.O0;
                        if (dVarArr3 != null) {
                            gVar.O0 = new d[iCeil2];
                        } else {
                            gVar.O0 = new d[iCeil2];
                        }
                        dVarArr4 = gVar.N0;
                        if (dVarArr4 != null) {
                            gVar.N0 = new d[iCeil];
                        } else {
                            gVar.N0 = new d[iCeil];
                        }
                        i55 = 0;
                        while (i55 < iCeil2) {
                            i59 = 0;
                            while (i59 < iCeil) {
                                i60 = (i59 * iCeil2) + i55;
                                int i84 = i16;
                                if (i50 == 1) {
                                    i60 = (i55 * iCeil) + i59;
                                }
                                i61 = i60;
                                int i85 = i50;
                                if (i61 >= dVarArr2.length) {
                                    i62 = i55;
                                } else {
                                    int iF5 = gVar.F(dVar7, i11);
                                    i62 = i55;
                                    dVar8 = gVar.O0[i62];
                                    if (dVar8 != null) {
                                        gVar.O0[i62] = dVar7;
                                    } else {
                                        gVar.O0[i62] = dVar7;
                                    }
                                    int iE5 = gVar.E(dVar7, i11);
                                    dVar9 = gVar.N0[i59];
                                    if (dVar9 != null) {
                                        gVar.N0[i59] = dVar7;
                                    } else {
                                        gVar.N0[i59] = dVar7;
                                    }
                                }
                                i59++;
                                i50 = i85;
                                i16 = i84;
                                i55 = i62;
                            }
                            i55++;
                        }
                        int i86 = i16;
                        i56 = i50;
                        iF2 = 0;
                        while (i57 < iCeil2) {
                            dVar6 = gVar.O0[i57];
                            if (dVar6 == null) {
                                if (i57 > 0) {
                                    iF2 += gVar.F0;
                                }
                                iF2 = gVar.F(dVar6, i11) + iF2;
                            }
                        }
                        i58 = 0;
                        iE3 = 0;
                        while (i58 < iCeil) {
                            dVar5 = gVar.N0[i58];
                            int i87 = i58;
                            if (dVar5 == null) {
                                if (i58 > 0) {
                                    iE3 += gVar.G0;
                                }
                                iE3 = gVar.E(dVar5, i11) + iE3;
                            }
                            i58 = i87 + 1;
                        }
                        iArr[0] = iF2;
                        iArr[1] = iE3;
                        if (i56 == 0) {
                            if (iF2 > i11) {
                            }
                            z9 = true;
                        } else {
                            if (iE3 > i11) {
                            }
                            z9 = true;
                        }
                        i10 = i10;
                        i50 = i56;
                        i16 = i86;
                    }
                    int[] iArr4 = gVar.P0;
                    iArr4[0] = iCeil2;
                    iArr4[1] = iCeil;
                    c7 = 1;
                    iArr2 = iArr;
                    i20 = mode2;
                    i21 = size3;
                    i22 = i7;
                    i19 = i10;
                    i23 = i13;
                    i18 = i51;
                    c2 = 0;
                }
                c2 = 0;
                c7 = 1;
            } else {
                i18 = i9;
                i19 = i10;
                iArr2 = iArr;
                i20 = mode2;
                i21 = size3;
                i22 = i7;
                i23 = i13;
                i24 = i16;
                i25 = gVar.L0;
                if (i24 == 0) {
                    c2 = 0;
                    c7 = 1;
                } else {
                    if (arrayList.size() == 0) {
                        fVar = new f(gVar, i25, gVar.f10414y, gVar.f10415z, gVar.A, gVar.B, i11);
                        arrayList.add(fVar);
                    } else {
                        f fVar12 = (f) arrayList.get(0);
                        fVar12.f10431c = 0;
                        fVar12.f10430b = null;
                        fVar12.f10439l = 0;
                        fVar12.m = 0;
                        fVar12.f10440n = 0;
                        fVar12.f10441o = 0;
                        fVar12.f10442p = 0;
                        fVar12.f(i25, gVar.f10414y, gVar.f10415z, gVar.A, gVar.B, gVar.f10448m0, gVar.i0, gVar.f10449n0, gVar.f10445j0, i11);
                        fVar = fVar12;
                    }
                    while (i26 < i24) {
                        fVar.a(dVarArr2[i26]);
                    }
                    c2 = 0;
                    iArr2[0] = fVar.d();
                    c7 = 1;
                    iArr2[1] = fVar.c();
                }
            }
            i27 = iArr2[c2] + i22 + i23;
            i28 = iArr2[c7] + i18 + i19;
            if (mode != 1073741824) {
                if (mode == Integer.MIN_VALUE) {
                    size2 = Math.min(i27, size2);
                } else if (mode == 0) {
                    size2 = i27;
                } else {
                    size2 = 0;
                }
            }
            if (i20 == 1073741824) {
                iMin = i21;
            } else if (i20 == -2147483648) {
                iMin = Math.min(i28, i21);
            } else if (i20 == 0) {
                iMin = i28;
            } else {
                iMin = 0;
            }
            gVar.f10451p0 = size2;
            gVar.f10452q0 = iMin;
            gVar.z(size2);
            gVar.w(iMin);
            if (gVar.f10466h0 > 0) {
                z4 = c7;
            } else {
                z4 = 0;
            }
            gVar.f10450o0 = z4;
        }
        setMeasuredDimension(gVar.f10451p0, gVar.f10452q0);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onMeasure(int i3, int i6) {
        m(this.f1041j, i3, i6);
    }

    public void setFirstHorizontalBias(float f) {
        this.f1041j.B0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i3) {
        this.f1041j.f10456v0 = i3;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.f1041j.C0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i3) {
        this.f1041j.f10457w0 = i3;
        requestLayout();
    }

    public void setHorizontalAlign(int i3) {
        this.f1041j.H0 = i3;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.f1041j.f10460z0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i3) {
        this.f1041j.F0 = i3;
        requestLayout();
    }

    public void setHorizontalStyle(int i3) {
        this.f1041j.t0 = i3;
        requestLayout();
    }

    public void setMaxElementsWrap(int i3) {
        this.f1041j.K0 = i3;
        requestLayout();
    }

    public void setOrientation(int i3) {
        this.f1041j.L0 = i3;
        requestLayout();
    }

    public void setPadding(int i3) {
        g gVar = this.f1041j;
        gVar.i0 = i3;
        gVar.f10445j0 = i3;
        gVar.f10446k0 = i3;
        gVar.f10447l0 = i3;
        requestLayout();
    }

    public void setPaddingBottom(int i3) {
        this.f1041j.f10445j0 = i3;
        requestLayout();
    }

    public void setPaddingLeft(int i3) {
        this.f1041j.f10448m0 = i3;
        requestLayout();
    }

    public void setPaddingRight(int i3) {
        this.f1041j.f10449n0 = i3;
        requestLayout();
    }

    public void setPaddingTop(int i3) {
        this.f1041j.i0 = i3;
        requestLayout();
    }

    public void setVerticalAlign(int i3) {
        this.f1041j.I0 = i3;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.f1041j.A0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i3) {
        this.f1041j.G0 = i3;
        requestLayout();
    }

    public void setVerticalStyle(int i3) {
        this.f1041j.f10455u0 = i3;
        requestLayout();
    }

    public void setWrapMode(int i3) {
        this.f1041j.J0 = i3;
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }
}
