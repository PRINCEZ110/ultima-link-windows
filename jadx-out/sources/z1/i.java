package z1;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.emoji2.text.u;
import com.airbnb.lottie.j;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import com.blankj.utilcode.util.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import u1.p;
import u1.r;
import y1.m;

/* JADX INFO: loaded from: classes.dex */
public final class i extends b {
    public final StringBuilder C;
    public final RectF D;
    public final Matrix E;
    public final s1.a F;
    public final s1.a G;
    public final HashMap H;
    public final p.e I;
    public final ArrayList J;
    public final u1.f K;
    public final w L;
    public final j M;
    public final u1.f N;
    public r O;
    public final u1.f P;
    public r Q;
    public final u1.i R;
    public r S;
    public final u1.i T;
    public r U;
    public r V;
    public r W;

    public i(w wVar, e eVar) {
        x1.b bVar;
        x1.b bVar2;
        x1.a aVar;
        x1.a aVar2;
        super(wVar, eVar);
        this.C = new StringBuilder(2);
        this.D = new RectF();
        this.E = new Matrix();
        s1.a aVar3 = new s1.a(1, 1);
        aVar3.setStyle(Paint.Style.FILL);
        this.F = aVar3;
        s1.a aVar4 = new s1.a(1, 2);
        aVar4.setStyle(Paint.Style.STROKE);
        this.G = aVar4;
        this.H = new HashMap();
        this.I = new p.e();
        this.J = new ArrayList();
        this.L = wVar;
        this.M = eVar.f11109b;
        u1.f fVar = new u1.f(2, eVar.f11122q.f10766a);
        this.K = fVar;
        fVar.a(this);
        d(fVar);
        u uVar = eVar.f11123r;
        if (uVar != null && (aVar2 = (x1.a) uVar.f1625a) != null) {
            u1.e eVarA = aVar2.a();
            this.N = (u1.f) eVarA;
            eVarA.a(this);
            d(eVarA);
        }
        if (uVar != null && (aVar = (x1.a) uVar.f1626b) != null) {
            u1.e eVarA2 = aVar.a();
            this.P = (u1.f) eVarA2;
            eVarA2.a(this);
            d(eVarA2);
        }
        if (uVar != null && (bVar2 = (x1.b) uVar.f1627c) != null) {
            u1.e eVarA3 = bVar2.a();
            this.R = (u1.i) eVarA3;
            eVarA3.a(this);
            d(eVarA3);
        }
        if (uVar == null || (bVar = (x1.b) uVar.f1628d) == null) {
            return;
        }
        u1.e eVarA4 = bVar.a();
        this.T = (u1.i) eVarA4;
        eVarA4.a(this);
        d(eVarA4);
    }

    public static void t(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void u(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    public static void w(Canvas canvas, w1.b bVar, int i3, float f) {
        PointF pointF = bVar.f10715l;
        PointF pointF2 = bVar.m;
        float fC = d2.g.c();
        float f3 = (i3 * bVar.f * fC) + (pointF == null ? 0.0f : (bVar.f * fC) + pointF.y);
        float f7 = pointF == null ? 0.0f : pointF.x;
        float f8 = pointF2 != null ? pointF2.x : 0.0f;
        int iOrdinal = bVar.f10708d.ordinal();
        if (iOrdinal == 0) {
            canvas.translate(f7, f3);
        } else if (iOrdinal == 1) {
            canvas.translate((f7 + f8) - f, f3);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            canvas.translate(((f8 / 2.0f) + f7) - (f / 2.0f), f3);
        }
    }

    @Override // z1.b, t1.f
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        super.a(rectF, matrix, z4);
        j jVar = this.M;
        rectF.set(0.0f, 0.0f, jVar.f2993j.width(), jVar.f2993j.height());
    }

    @Override // z1.b, w1.f
    public final void g(a0.u uVar, Object obj) {
        super.g(uVar, obj);
        PointF pointF = z.f3114a;
        if (obj == 1) {
            r rVar = this.O;
            if (rVar != null) {
                p(rVar);
            }
            r rVar2 = new r(uVar, null);
            this.O = rVar2;
            rVar2.a(this);
            d(this.O);
            return;
        }
        if (obj == 2) {
            r rVar3 = this.Q;
            if (rVar3 != null) {
                p(rVar3);
            }
            r rVar4 = new r(uVar, null);
            this.Q = rVar4;
            rVar4.a(this);
            d(this.Q);
            return;
        }
        if (obj == z.f3125n) {
            r rVar5 = this.S;
            if (rVar5 != null) {
                p(rVar5);
            }
            r rVar6 = new r(uVar, null);
            this.S = rVar6;
            rVar6.a(this);
            d(this.S);
            return;
        }
        if (obj == z.f3126o) {
            r rVar7 = this.U;
            if (rVar7 != null) {
                p(rVar7);
            }
            r rVar8 = new r(uVar, null);
            this.U = rVar8;
            rVar8.a(this);
            d(this.U);
            return;
        }
        if (obj == z.A) {
            r rVar9 = this.V;
            if (rVar9 != null) {
                p(rVar9);
            }
            r rVar10 = new r(uVar, null);
            this.V = rVar10;
            rVar10.a(this);
            d(this.V);
            return;
        }
        if (obj != z.H) {
            if (obj == z.J) {
                u1.f fVar = this.K;
                fVar.getClass();
                fVar.k(new p(new e2.b(), uVar, new w1.b()));
                return;
            }
            return;
        }
        r rVar11 = this.W;
        if (rVar11 != null) {
            p(rVar11);
        }
        r rVar12 = new r(uVar, null);
        this.W = rVar12;
        rVar12.a(this);
        d(this.W);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0351  */
    /* JADX WARN: Code duplicated, block: B:143:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:145:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:146:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:150:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:153:0x0404  */
    /* JADX WARN: Code duplicated, block: B:156:0x041a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0468  */
    /* JADX WARN: Code duplicated, block: B:175:0x0477  */
    /* JADX WARN: Code duplicated, block: B:176:0x047f  */
    /* JADX WARN: Code duplicated, block: B:178:0x048a A[LOOP:9: B:177:0x0488->B:178:0x048a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:182:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:183:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:204:0x045d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x013e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0148  */
    /* JADX WARN: Code duplicated, block: B:51:0x014e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0164  */
    /* JADX WARN: Code duplicated, block: B:58:0x0183  */
    /* JADX WARN: Code duplicated, block: B:60:0x019a  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01cb A[LOOP:4: B:65:0x01c9->B:66:0x01cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:73:0x021f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0226  */
    @Override // z1.b
    public final void k(Canvas canvas, Matrix matrix, int i3) {
        String str;
        Typeface typefaceCreateFromAsset;
        int i6;
        float fFloatValue;
        float fC;
        List listAsList;
        int size;
        int i7;
        int i8;
        PointF pointF;
        float f;
        float f3;
        List listX;
        int i9;
        String str2;
        int length;
        int iCodePointAt;
        int iCharCount;
        w1.c cVar;
        long j2;
        p.e eVar;
        int i10;
        StringBuilder sb;
        int iCharCount2;
        String string;
        int iCodePointAt2;
        Canvas canvas2;
        float fFloatValue2;
        float f7;
        int i11;
        int i12;
        PointF pointF2;
        float f8;
        float f9;
        List listX2;
        int i13;
        String str3;
        int i14;
        float f10;
        w1.d dVar;
        HashMap map;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i15;
        List list;
        int i16;
        Path pathF;
        i iVar = this;
        w1.b bVar = (w1.b) iVar.K.f();
        j jVar = iVar.M;
        w1.c cVar2 = (w1.c) jVar.f2989e.get(bVar.f10706b);
        if (cVar2 == null) {
            return;
        }
        String str4 = cVar2.f10718c;
        String str5 = cVar2.f10716a;
        canvas.save();
        canvas.concat(matrix);
        r rVar = iVar.O;
        s1.a aVar = iVar.F;
        if (rVar != null) {
            aVar.setColor(((Integer) rVar.f()).intValue());
        } else {
            u1.f fVar = iVar.N;
            if (fVar != null) {
                aVar.setColor(((Integer) fVar.f()).intValue());
            } else {
                aVar.setColor(bVar.f10711h);
            }
        }
        r rVar2 = iVar.Q;
        s1.a aVar2 = iVar.G;
        if (rVar2 != null) {
            aVar2.setColor(((Integer) rVar2.f()).intValue());
        } else {
            u1.f fVar2 = iVar.P;
            if (fVar2 != null) {
                aVar2.setColor(((Integer) fVar2.f()).intValue());
            } else {
                aVar2.setColor(bVar.f10712i);
            }
        }
        u1.e eVar2 = iVar.f11104w.f10516j;
        int iIntValue = ((eVar2 == null ? 100 : ((Integer) eVar2.f()).intValue()) * 255) / 100;
        aVar.setAlpha(iIntValue);
        aVar2.setAlpha(iIntValue);
        r rVar3 = iVar.S;
        if (rVar3 != null) {
            aVar2.setStrokeWidth(((Float) rVar3.f()).floatValue());
        } else {
            u1.i iVar2 = iVar.R;
            if (iVar2 != null) {
                aVar2.setStrokeWidth(((Float) iVar2.f()).floatValue());
            } else {
                aVar2.setStrokeWidth(d2.g.c() * bVar.f10713j);
            }
        }
        w wVar = iVar.L;
        Map map2 = wVar.f3095k;
        String str6 = "\n";
        u1.i iVar3 = iVar.T;
        if (map2 != null || wVar.f3086a.f2990g.f9794c <= 0) {
            r rVar4 = iVar.W;
            if (rVar4 == null || (typefaceCreateFromAsset = (Typeface) rVar4.f()) == null) {
                Map map3 = wVar.f3095k;
                if (map3 != null) {
                    if (map3.containsKey(str5)) {
                        typefaceCreateFromAsset = (Typeface) map3.get(str5);
                    } else {
                        String str7 = cVar2.f10717b;
                        if (map3.containsKey(str7)) {
                            typefaceCreateFromAsset = (Typeface) map3.get(str7);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str5);
                            sb2.append("-");
                            str = str4;
                            sb2.append(str);
                            String string2 = sb2.toString();
                            if (map3.containsKey(string2)) {
                                typefaceCreateFromAsset = (Typeface) map3.get(string2);
                            }
                            if (typefaceCreateFromAsset == null) {
                                typefaceCreateFromAsset = cVar2.f10719d;
                            }
                        }
                    }
                    str6 = "\n";
                    if (typefaceCreateFromAsset == null) {
                        typefaceCreateFromAsset = cVar2.f10719d;
                    }
                } else {
                    str = str4;
                }
                b2.i iVarH = wVar.h();
                if (iVarH != null) {
                    k kVar = (k) iVarH.f2608b;
                    kVar.f3189b = str5;
                    kVar.f3190c = str;
                    HashMap map4 = (HashMap) iVarH.f2609c;
                    Typeface typeface = (Typeface) map4.get(kVar);
                    if (typeface != null) {
                        str6 = "\n";
                        typefaceCreateFromAsset = typeface;
                    } else {
                        HashMap map5 = (HashMap) iVarH.f2610d;
                        Typeface typeface2 = (Typeface) map5.get(str5);
                        if (typeface2 != null) {
                            typefaceCreateFromAsset = typeface2;
                        } else {
                            Typeface typeface3 = cVar2.f10719d;
                            if (typeface3 != null) {
                                typefaceCreateFromAsset = typeface3;
                            } else {
                                typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) iVarH.f2611e, "fonts/" + str5 + ((String) iVarH.f));
                                map5.put(str5, typefaceCreateFromAsset);
                            }
                        }
                        boolean zContains = str.contains("Italic");
                        boolean zContains2 = str.contains("Bold");
                        if (zContains && zContains2) {
                            i6 = 3;
                        } else if (zContains) {
                            i6 = 2;
                        } else {
                            i6 = zContains2 ? 1 : 0;
                        }
                        if (typefaceCreateFromAsset.getStyle() != i6) {
                            typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i6);
                        }
                        map4.put(kVar, typefaceCreateFromAsset);
                    }
                } else {
                    str6 = "\n";
                    typefaceCreateFromAsset = null;
                }
                if (typefaceCreateFromAsset == null) {
                    typefaceCreateFromAsset = cVar2.f10719d;
                }
            } else {
                str6 = "\n";
            }
            if (typefaceCreateFromAsset != null) {
                String str8 = bVar.f10705a;
                aVar.setTypeface(typefaceCreateFromAsset);
                r rVar5 = iVar.V;
                float fFloatValue3 = rVar5 != null ? ((Float) rVar5.f()).floatValue() : bVar.f10707c;
                aVar.setTextSize(d2.g.c() * fFloatValue3);
                aVar2.setTypeface(aVar.getTypeface());
                aVar2.setTextSize(aVar.getTextSize());
                float f11 = bVar.f10709e / 10.0f;
                r rVar6 = iVar.U;
                if (rVar6 != null) {
                    fFloatValue = ((Float) rVar6.f()).floatValue();
                } else {
                    if (iVar3 != null) {
                        fFloatValue = ((Float) iVar3.f()).floatValue();
                    }
                    fC = ((d2.g.c() * f11) * fFloatValue3) / 100.0f;
                    listAsList = Arrays.asList(str8.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll(str6, "\r").split("\r"));
                    size = listAsList.size();
                    i7 = -1;
                    i8 = 0;
                    while (i8 < size) {
                        String str9 = (String) listAsList.get(i8);
                        pointF = bVar.m;
                        if (pointF == null) {
                            f = 0.0f;
                        } else {
                            f = pointF.x;
                        }
                        f3 = fC;
                        listX = iVar.x(str9, f, cVar2, 0.0f, f3, false);
                        i9 = 0;
                        while (i9 < listX.size()) {
                            h hVar = (h) listX.get(i9);
                            i7++;
                            canvas.save();
                            w(canvas, bVar, i7, hVar.f11131b);
                            str2 = hVar.f11130a;
                            length = 0;
                            while (length < str2.length()) {
                                iCodePointAt = str2.codePointAt(length);
                                List list2 = listX;
                                iCharCount = Character.charCount(iCodePointAt) + length;
                                int i17 = i9;
                                while (true) {
                                    if (iCharCount < str2.length()) {
                                        cVar = cVar2;
                                        break;
                                    }
                                    iCodePointAt2 = str2.codePointAt(iCharCount);
                                    cVar = cVar2;
                                    if (Character.getType(iCodePointAt2) == 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                                        break;
                                    }
                                    iCharCount += Character.charCount(iCodePointAt2);
                                    iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                    cVar2 = cVar;
                                }
                                j2 = iCodePointAt;
                                eVar = iVar.I;
                                float f12 = f3;
                                if (eVar.f9762a) {
                                    eVar.b();
                                }
                                i10 = length;
                                if (p.d.b(eVar.f9763b, eVar.f9765d, j2) >= 0) {
                                    string = (String) eVar.c(j2, null);
                                } else {
                                    sb = iVar.C;
                                    sb.setLength(0);
                                    iCharCount2 = i10;
                                    while (iCharCount2 < iCharCount) {
                                        int iCodePointAt3 = str2.codePointAt(iCharCount2);
                                        sb.appendCodePoint(iCodePointAt3);
                                        iCharCount2 += Character.charCount(iCodePointAt3);
                                    }
                                    string = sb.toString();
                                    eVar.e(j2, string);
                                }
                                length = string.length() + i10;
                                if (bVar.f10714k) {
                                    t(string, aVar, canvas);
                                    t(string, aVar2, canvas);
                                } else {
                                    t(string, aVar2, canvas);
                                    t(string, aVar, canvas);
                                }
                                canvas.translate(aVar.measureText(string) + f12, 0.0f);
                                iVar = this;
                                listX = list2;
                                f3 = f12;
                                i9 = i17;
                                cVar2 = cVar;
                            }
                            canvas.restore();
                            i9++;
                            iVar = this;
                            listX = listX;
                        }
                        i8++;
                        iVar = this;
                        fC = f3;
                    }
                }
                f11 += fFloatValue;
                fC = ((d2.g.c() * f11) * fFloatValue3) / 100.0f;
                listAsList = Arrays.asList(str8.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll(str6, "\r").split("\r"));
                size = listAsList.size();
                i7 = -1;
                i8 = 0;
                while (i8 < size) {
                    String str10 = (String) listAsList.get(i8);
                    pointF = bVar.m;
                    if (pointF == null) {
                        f = 0.0f;
                    } else {
                        f = pointF.x;
                    }
                    f3 = fC;
                    listX = iVar.x(str10, f, cVar2, 0.0f, f3, false);
                    i9 = 0;
                    while (i9 < listX.size()) {
                        h hVar2 = (h) listX.get(i9);
                        i7++;
                        canvas.save();
                        w(canvas, bVar, i7, hVar2.f11131b);
                        str2 = hVar2.f11130a;
                        length = 0;
                        while (length < str2.length()) {
                            iCodePointAt = str2.codePointAt(length);
                            List list3 = listX;
                            iCharCount = Character.charCount(iCodePointAt) + length;
                            int i18 = i9;
                            while (true) {
                                if (iCharCount < str2.length()) {
                                    cVar = cVar2;
                                    break;
                                }
                                iCodePointAt2 = str2.codePointAt(iCharCount);
                                cVar = cVar2;
                                if (Character.getType(iCodePointAt2) == 16) {
                                }
                                iCharCount += Character.charCount(iCodePointAt2);
                                iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                cVar2 = cVar;
                            }
                            j2 = iCodePointAt;
                            eVar = iVar.I;
                            float f13 = f3;
                            if (eVar.f9762a) {
                                eVar.b();
                            }
                            i10 = length;
                            if (p.d.b(eVar.f9763b, eVar.f9765d, j2) >= 0) {
                                string = (String) eVar.c(j2, null);
                            } else {
                                sb = iVar.C;
                                sb.setLength(0);
                                iCharCount2 = i10;
                                while (iCharCount2 < iCharCount) {
                                    int iCodePointAt4 = str2.codePointAt(iCharCount2);
                                    sb.appendCodePoint(iCodePointAt4);
                                    iCharCount2 += Character.charCount(iCodePointAt4);
                                }
                                string = sb.toString();
                                eVar.e(j2, string);
                            }
                            length = string.length() + i10;
                            if (bVar.f10714k) {
                                t(string, aVar, canvas);
                                t(string, aVar2, canvas);
                            } else {
                                t(string, aVar2, canvas);
                                t(string, aVar, canvas);
                            }
                            canvas.translate(aVar.measureText(string) + f13, 0.0f);
                            iVar = this;
                            listX = list3;
                            f3 = f13;
                            i9 = i18;
                            cVar2 = cVar;
                        }
                        canvas.restore();
                        i9++;
                        iVar = this;
                        listX = listX;
                    }
                    i8++;
                    iVar = this;
                    fC = f3;
                }
            }
            canvas2 = canvas;
        } else {
            r rVar7 = iVar.V;
            float fFloatValue4 = (rVar7 != null ? ((Float) rVar7.f()).floatValue() : bVar.f10707c) / 100.0f;
            d2.g.d(matrix);
            List listAsList2 = Arrays.asList(bVar.f10705a.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
            int size3 = listAsList2.size();
            float f14 = bVar.f10709e / 10.0f;
            r rVar8 = iVar.U;
            if (rVar8 != null) {
                fFloatValue2 = ((Float) rVar8.f()).floatValue();
            } else {
                if (iVar3 != null) {
                    fFloatValue2 = ((Float) iVar3.f()).floatValue();
                }
                f7 = f14;
                i11 = 0;
                i12 = -1;
                while (i11 < size3) {
                    String str11 = (String) listAsList2.get(i11);
                    pointF2 = bVar.m;
                    if (pointF2 == null) {
                        f8 = 0.0f;
                    } else {
                        f8 = pointF2.x;
                    }
                    int i19 = i11;
                    f9 = fFloatValue4;
                    int i20 = size3;
                    listX2 = x(str11, f8, cVar2, f9, f7, true);
                    i13 = 0;
                    while (i13 < listX2.size()) {
                        h hVar3 = (h) listX2.get(i13);
                        List list4 = listX2;
                        int i21 = i12 + 1;
                        canvas.save();
                        int i22 = i13;
                        w(canvas, bVar, i21, hVar3.f11131b);
                        str3 = hVar3.f11130a;
                        i12 = i21;
                        i14 = 0;
                        while (i14 < str3.length()) {
                            String str12 = str3;
                            f10 = f7;
                            dVar = (w1.d) jVar.f2990g.b(w1.d.a(str3.charAt(i14), str5, str4), null);
                            if (dVar == null) {
                                i14 = i14;
                                str4 = str4;
                                listAsList2 = listAsList2;
                            } else {
                                map = this.H;
                                if (map.containsKey(dVar)) {
                                    list = (List) map.get(dVar);
                                } else {
                                    arrayList = dVar.f10720a;
                                    size2 = arrayList.size();
                                    arrayList2 = new ArrayList(size2);
                                    i15 = 0;
                                    while (i15 < size2) {
                                        arrayList2.add(new t1.e(wVar, this, (m) arrayList.get(i15), jVar));
                                        i15++;
                                        size2 = size2;
                                        arrayList = arrayList;
                                    }
                                    map.put(dVar, arrayList2);
                                    list = arrayList2;
                                }
                                i16 = 0;
                                while (i16 < list.size()) {
                                    pathF = ((t1.e) list.get(i16)).f();
                                    pathF.computeBounds(this.D, false);
                                    Matrix matrix2 = this.E;
                                    matrix2.reset();
                                    List list5 = list;
                                    matrix2.preTranslate(0.0f, (-bVar.f10710g) * d2.g.c());
                                    matrix2.preScale(f9, f9);
                                    pathF.transform(matrix2);
                                    if (bVar.f10714k) {
                                        u(pathF, aVar, canvas);
                                        u(pathF, aVar2, canvas);
                                    } else {
                                        u(pathF, aVar2, canvas);
                                        u(pathF, aVar, canvas);
                                    }
                                    i16++;
                                    list = list5;
                                }
                                canvas.translate((d2.g.c() * ((float) dVar.f10722c) * f9) + f10, 0.0f);
                            }
                            i14++;
                            str3 = str12;
                            f7 = f10;
                            listAsList2 = listAsList2;
                            str4 = str4;
                        }
                        canvas.restore();
                        i13 = i22 + 1;
                        listX2 = list4;
                    }
                    i11 = i19 + 1;
                    fFloatValue4 = f9;
                    size3 = i20;
                }
                canvas2 = canvas;
            }
            f14 += fFloatValue2;
            f7 = f14;
            i11 = 0;
            i12 = -1;
            while (i11 < size3) {
                String str13 = (String) listAsList2.get(i11);
                pointF2 = bVar.m;
                if (pointF2 == null) {
                    f8 = 0.0f;
                } else {
                    f8 = pointF2.x;
                }
                int i110 = i11;
                f9 = fFloatValue4;
                int i23 = size3;
                listX2 = x(str13, f8, cVar2, f9, f7, true);
                i13 = 0;
                while (i13 < listX2.size()) {
                    h hVar4 = (h) listX2.get(i13);
                    List list6 = listX2;
                    int i24 = i12 + 1;
                    canvas.save();
                    int i25 = i13;
                    w(canvas, bVar, i24, hVar4.f11131b);
                    str3 = hVar4.f11130a;
                    i12 = i24;
                    i14 = 0;
                    while (i14 < str3.length()) {
                        String str14 = str3;
                        f10 = f7;
                        dVar = (w1.d) jVar.f2990g.b(w1.d.a(str3.charAt(i14), str5, str4), null);
                        if (dVar == null) {
                            i14 = i14;
                            str4 = str4;
                            listAsList2 = listAsList2;
                        } else {
                            map = this.H;
                            if (map.containsKey(dVar)) {
                                list = (List) map.get(dVar);
                            } else {
                                arrayList = dVar.f10720a;
                                size2 = arrayList.size();
                                arrayList2 = new ArrayList(size2);
                                i15 = 0;
                                while (i15 < size2) {
                                    arrayList2.add(new t1.e(wVar, this, (m) arrayList.get(i15), jVar));
                                    i15++;
                                    size2 = size2;
                                    arrayList = arrayList;
                                }
                                map.put(dVar, arrayList2);
                                list = arrayList2;
                            }
                            i16 = 0;
                            while (i16 < list.size()) {
                                pathF = ((t1.e) list.get(i16)).f();
                                pathF.computeBounds(this.D, false);
                                Matrix matrix3 = this.E;
                                matrix3.reset();
                                List list7 = list;
                                matrix3.preTranslate(0.0f, (-bVar.f10710g) * d2.g.c());
                                matrix3.preScale(f9, f9);
                                pathF.transform(matrix3);
                                if (bVar.f10714k) {
                                    u(pathF, aVar, canvas);
                                    u(pathF, aVar2, canvas);
                                } else {
                                    u(pathF, aVar2, canvas);
                                    u(pathF, aVar, canvas);
                                }
                                i16++;
                                list = list7;
                            }
                            canvas.translate((d2.g.c() * ((float) dVar.f10722c) * f9) + f10, 0.0f);
                        }
                        i14++;
                        str3 = str14;
                        f7 = f10;
                        listAsList2 = listAsList2;
                        str4 = str4;
                    }
                    canvas.restore();
                    i13 = i25 + 1;
                    listX2 = list6;
                }
                i11 = i110 + 1;
                fFloatValue4 = f9;
                size3 = i23;
            }
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public final h v(int i3) {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size(); size < i3; size++) {
            h hVar = new h();
            hVar.f11130a = "";
            hVar.f11131b = 0.0f;
            arrayList.add(hVar);
        }
        return (h) arrayList.get(i3 - 1);
    }

    public final List x(String str, float f, w1.c cVar, float f3, float f7, boolean z4) {
        float f8;
        float fMeasureText;
        int i3 = 0;
        int i6 = 0;
        boolean z6 = false;
        int i7 = 0;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i8 = 0; i8 < str.length(); i8++) {
            char cCharAt = str.charAt(i8);
            if (z4) {
                f8 = 0.0f;
                w1.d dVar = (w1.d) this.M.f2990g.b(w1.d.a(cCharAt, cVar.f10716a, cVar.f10718c), null);
                if (dVar != null) {
                    fMeasureText = (d2.g.c() * ((float) dVar.f10722c) * f3) + f7;
                }
            } else {
                f8 = 0.0f;
                fMeasureText = this.F.measureText(str.substring(i8, i8 + 1)) + f7;
            }
            if (cCharAt == ' ') {
                z6 = true;
                f11 = fMeasureText;
            } else if (z6) {
                z6 = false;
                i7 = i8;
                f10 = fMeasureText;
            } else {
                f10 += fMeasureText;
            }
            f9 += fMeasureText;
            if (f > f8 && f9 >= f && cCharAt != ' ') {
                i3++;
                h hVarV = v(i3);
                if (i7 == i6) {
                    String strSubstring = str.substring(i6, i8);
                    String strTrim = strSubstring.trim();
                    float length = (f9 - fMeasureText) - ((strTrim.length() - strSubstring.length()) * f11);
                    hVarV.f11130a = strTrim;
                    hVarV.f11131b = length;
                    i6 = i8;
                    i7 = i6;
                    f9 = fMeasureText;
                    f10 = f9;
                } else {
                    String strSubstring2 = str.substring(i6, i7 - 1);
                    String strTrim2 = strSubstring2.trim();
                    float length2 = ((f9 - f10) - ((strSubstring2.length() - strTrim2.length()) * f11)) - f11;
                    hVarV.f11130a = strTrim2;
                    hVarV.f11131b = length2;
                    f9 = f10;
                    i6 = i7;
                }
            }
        }
        if (f9 > 0.0f) {
            i3++;
            h hVarV2 = v(i3);
            hVarV2.f11130a = str.substring(i6);
            hVarV2.f11131b = f9;
        }
        return this.J.subList(0, i3);
    }
}
