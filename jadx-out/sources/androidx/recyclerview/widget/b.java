package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2081e;
    public final Object f;

    public b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i3, y4.p pVar, Rect rect) {
        no.nordicsemi.android.support.v18.scanner.b.g(rect.left);
        no.nordicsemi.android.support.v18.scanner.b.g(rect.top);
        no.nordicsemi.android.support.v18.scanner.b.g(rect.right);
        no.nordicsemi.android.support.v18.scanner.b.g(rect.bottom);
        this.f2078b = rect;
        this.f2079c = colorStateList2;
        this.f2080d = colorStateList;
        this.f2081e = colorStateList3;
        this.f2077a = i3;
        this.f = pVar;
    }

    public static b d(Context context, int i3) {
        no.nordicsemi.android.support.v18.scanner.b.f("Cannot create a CalendarItemStyle with a styleResId of 0", i3 != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, z3.a.B);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListQ = u3.f.q(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListQ2 = u3.f.q(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListQ3 = u3.f.q(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        y4.p pVarA = y4.p.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListQ, colorStateListQ2, colorStateListQ3, dimensionPixelSize, pVarA, rect);
    }

    public boolean a(int i3) {
        ArrayList arrayList = (ArrayList) this.f2080d;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            a aVar = (a) arrayList.get(i6);
            int i7 = aVar.f2069a;
            if (i7 != 8) {
                if (i7 == 1) {
                    int i8 = aVar.f2070b;
                    int i9 = aVar.f2072d + i8;
                    while (i8 < i9) {
                        if (g(i8, i6 + 1) == i3) {
                            return true;
                        }
                        i8++;
                    }
                } else {
                    continue;
                }
            } else {
                if (g(aVar.f2072d, i6 + 1) == i3) {
                    return true;
                }
            }
        }
        return false;
    }

    public void b() {
        ArrayList arrayList = (ArrayList) this.f2080d;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((s0) this.f2081e).a((a) arrayList.get(i3));
        }
        l(arrayList);
        this.f2077a = 0;
    }

    public void c() {
        s0 s0Var = (s0) this.f2081e;
        b();
        ArrayList arrayList = (ArrayList) this.f2079c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            a aVar = (a) arrayList.get(i3);
            int i6 = aVar.f2069a;
            if (i6 == 1) {
                s0Var.a(aVar);
                s0Var.d(aVar.f2070b, aVar.f2072d);
            } else if (i6 == 2) {
                s0Var.a(aVar);
                int i7 = aVar.f2070b;
                int i8 = aVar.f2072d;
                RecyclerView recyclerView = s0Var.f2287a;
                recyclerView.P(i7, i8, true);
                recyclerView.f2017j0 = true;
                recyclerView.f2012g0.f2262c += i8;
            } else if (i6 == 4) {
                s0Var.a(aVar);
                s0Var.c(aVar.f2070b, aVar.f2072d, aVar.f2071c);
            } else if (i6 == 8) {
                s0Var.a(aVar);
                s0Var.e(aVar.f2070b, aVar.f2072d);
            }
        }
        l(arrayList);
        this.f2077a = 0;
    }

    public void e(a aVar) {
        int i3;
        m0.d dVar = (m0.d) this.f2078b;
        int i6 = aVar.f2069a;
        if (i6 == 1 || i6 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iN = n(aVar.f2070b, i6);
        int i7 = aVar.f2070b;
        int i8 = aVar.f2069a;
        if (i8 == 2) {
            i3 = 0;
        } else {
            if (i8 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + aVar);
            }
            i3 = 1;
        }
        int i9 = 1;
        for (int i10 = 1; i10 < aVar.f2072d; i10++) {
            int iN2 = n((i3 * i10) + aVar.f2070b, aVar.f2069a);
            int i11 = aVar.f2069a;
            if (i11 == 2 ? iN2 != iN : !(i11 == 4 && iN2 == iN + 1)) {
                a aVarI = i(aVar.f2071c, i11, iN, i9);
                f(aVarI, i7);
                aVarI.f2071c = null;
                dVar.c(aVarI);
                if (aVar.f2069a == 4) {
                    i7 += i9;
                }
                i9 = 1;
                iN = iN2;
            } else {
                i9++;
            }
        }
        Object obj = aVar.f2071c;
        aVar.f2071c = null;
        dVar.c(aVar);
        if (i9 > 0) {
            a aVarI2 = i(obj, aVar.f2069a, iN, i9);
            f(aVarI2, i7);
            aVarI2.f2071c = null;
            dVar.c(aVarI2);
        }
    }

    public void f(a aVar, int i3) {
        s0 s0Var = (s0) this.f2081e;
        s0Var.a(aVar);
        int i6 = aVar.f2069a;
        if (i6 != 2) {
            if (i6 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            s0Var.c(i3, aVar.f2072d, aVar.f2071c);
        } else {
            int i7 = aVar.f2072d;
            RecyclerView recyclerView = s0Var.f2287a;
            recyclerView.P(i3, i7, true);
            recyclerView.f2017j0 = true;
            recyclerView.f2012g0.f2262c += i7;
        }
    }

    public int g(int i3, int i6) {
        ArrayList arrayList = (ArrayList) this.f2080d;
        int size = arrayList.size();
        while (i6 < size) {
            a aVar = (a) arrayList.get(i6);
            int i7 = aVar.f2069a;
            if (i7 == 8) {
                int i8 = aVar.f2070b;
                if (i8 == i3) {
                    i3 = aVar.f2072d;
                } else {
                    if (i8 < i3) {
                        i3--;
                    }
                    if (aVar.f2072d <= i3) {
                        i3++;
                    }
                }
            } else {
                int i9 = aVar.f2070b;
                if (i9 > i3) {
                    continue;
                } else if (i7 == 2) {
                    int i10 = aVar.f2072d;
                    if (i3 < i9 + i10) {
                        return -1;
                    }
                    i3 -= i10;
                } else if (i7 == 1) {
                    i3 += aVar.f2072d;
                }
            }
            i6++;
        }
        return i3;
    }

    public boolean h() {
        return ((ArrayList) this.f2079c).size() > 0;
    }

    public a i(Object obj, int i3, int i6, int i7) {
        a aVar = (a) ((m0.d) this.f2078b).a();
        if (aVar != null) {
            aVar.f2069a = i3;
            aVar.f2070b = i6;
            aVar.f2072d = i7;
            aVar.f2071c = obj;
            return aVar;
        }
        a aVar2 = new a();
        aVar2.f2069a = i3;
        aVar2.f2070b = i6;
        aVar2.f2072d = i7;
        aVar2.f2071c = obj;
        return aVar2;
    }

    public void j(a aVar) {
        s0 s0Var = (s0) this.f2081e;
        ((ArrayList) this.f2080d).add(aVar);
        int i3 = aVar.f2069a;
        if (i3 == 1) {
            s0Var.d(aVar.f2070b, aVar.f2072d);
            return;
        }
        if (i3 == 2) {
            int i6 = aVar.f2070b;
            int i7 = aVar.f2072d;
            RecyclerView recyclerView = s0Var.f2287a;
            recyclerView.P(i6, i7, false);
            recyclerView.f2017j0 = true;
            return;
        }
        if (i3 == 4) {
            s0Var.c(aVar.f2070b, aVar.f2072d, aVar.f2071c);
        } else if (i3 == 8) {
            s0Var.e(aVar.f2070b, aVar.f2072d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0192  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:187:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    /* JADX WARN: Code duplicated, block: B:77:0x013c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0142  */
    /* JADX WARN: Code duplicated, block: B:82:0x014d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0158  */
    /* JADX WARN: Code duplicated, block: B:88:0x0163  */
    /* JADX WARN: Code duplicated, block: B:89:0x0169  */
    /* JADX WARN: Code duplicated, block: B:90:0x016b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0171  */
    /* JADX WARN: Code duplicated, block: B:95:0x017c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0187  */
    public void k() {
        boolean z4;
        byte b3;
        a aVarI;
        int i3;
        int i6;
        int i7;
        a aVarI2;
        boolean z6;
        boolean z7;
        Object obj;
        a aVar;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        m0.d dVar = (m0.d) this.f2078b;
        s0 s0Var = (s0) this.f2081e;
        c cVar = (c) this.f;
        ArrayList arrayList = (ArrayList) this.f2079c;
        cVar.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z8 = false;
            while (true) {
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((a) arrayList.get(size)).f2069a == 8) {
                    if (z8) {
                        break;
                    }
                } else {
                    z8 = true;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i16 = size + 1;
            b bVar = (b) cVar.f2094a;
            m0.d dVar2 = (m0.d) bVar.f2078b;
            a aVar2 = (a) arrayList.get(size);
            a aVar3 = (a) arrayList.get(i16);
            int i17 = aVar3.f2069a;
            if (i17 == 1) {
                int i18 = aVar2.f2072d;
                int i19 = aVar3.f2070b;
                int i20 = i18 < i19 ? -1 : 0;
                int i21 = aVar2.f2070b;
                if (i21 < i19) {
                    i20++;
                }
                if (i19 <= i21) {
                    aVar2.f2070b = i21 + aVar3.f2072d;
                }
                int i22 = aVar3.f2070b;
                if (i22 <= i18) {
                    aVar2.f2072d = i18 + aVar3.f2072d;
                }
                aVar3.f2070b = i22 + i20;
                arrayList.set(size, aVar3);
                arrayList.set(i16, aVar2);
            } else if (i17 == 2) {
                int i23 = aVar2.f2070b;
                int i24 = aVar2.f2072d;
                if (i23 < i24) {
                    if (aVar3.f2070b == i23 && aVar3.f2072d == i24 - i23) {
                        z7 = true;
                        z6 = false;
                    } else {
                        z6 = false;
                        z7 = false;
                    }
                } else if (aVar3.f2070b == i24 + 1 && aVar3.f2072d == i23 - i24) {
                    z6 = true;
                    z7 = true;
                } else {
                    z6 = true;
                    z7 = false;
                }
                int i25 = aVar3.f2070b;
                if (i24 < i25) {
                    aVar3.f2070b = i25 - 1;
                } else {
                    int i26 = aVar3.f2072d;
                    if (i24 < i25 + i26) {
                        aVar3.f2072d = i26 - 1;
                        aVar2.f2069a = 2;
                        aVar2.f2072d = 1;
                        if (aVar3.f2072d == 0) {
                            arrayList.remove(i16);
                            aVar3.f2071c = null;
                            dVar2.c(aVar3);
                        }
                    }
                }
                int i27 = aVar2.f2070b;
                int i28 = aVar3.f2070b;
                if (i27 <= i28) {
                    aVar3.f2070b = i28 + 1;
                } else {
                    int i29 = i28 + aVar3.f2072d;
                    if (i27 < i29) {
                        obj = null;
                        a aVarI3 = bVar.i(null, 2, i27 + 1, i29 - i27);
                        aVar3.f2072d = aVar2.f2070b - aVar3.f2070b;
                        aVar = aVarI3;
                    }
                    if (z7) {
                        arrayList.set(size, aVar3);
                        arrayList.remove(i16);
                        aVar2.f2071c = obj;
                        dVar2.c(aVar2);
                    } else {
                        if (z6) {
                            if (aVar != null) {
                                i14 = aVar2.f2070b;
                                if (i14 > aVar.f2070b) {
                                    aVar2.f2070b = i14 - aVar.f2072d;
                                }
                                i15 = aVar2.f2072d;
                                if (i15 > aVar.f2070b) {
                                    aVar2.f2072d = i15 - aVar.f2072d;
                                }
                            }
                            i12 = aVar2.f2070b;
                            if (i12 > aVar3.f2070b) {
                                aVar2.f2070b = i12 - aVar3.f2072d;
                            }
                            i13 = aVar2.f2072d;
                            if (i13 > aVar3.f2070b) {
                                aVar2.f2072d = i13 - aVar3.f2072d;
                            }
                        } else {
                            if (aVar != null) {
                                i10 = aVar2.f2070b;
                                if (i10 >= aVar.f2070b) {
                                    aVar2.f2070b = i10 - aVar.f2072d;
                                }
                                i11 = aVar2.f2072d;
                                if (i11 >= aVar.f2070b) {
                                    aVar2.f2072d = i11 - aVar.f2072d;
                                }
                            }
                            i8 = aVar2.f2070b;
                            if (i8 >= aVar3.f2070b) {
                                aVar2.f2070b = i8 - aVar3.f2072d;
                            }
                            i9 = aVar2.f2072d;
                            if (i9 >= aVar3.f2070b) {
                                aVar2.f2072d = i9 - aVar3.f2072d;
                            }
                        }
                        arrayList.set(size, aVar3);
                        if (aVar2.f2070b != aVar2.f2072d) {
                            arrayList.set(i16, aVar2);
                        } else {
                            arrayList.remove(i16);
                        }
                        if (aVar != null) {
                            arrayList.add(size, aVar);
                        }
                    }
                }
                obj = null;
                aVar = null;
                if (z7) {
                    arrayList.set(size, aVar3);
                    arrayList.remove(i16);
                    aVar2.f2071c = obj;
                    dVar2.c(aVar2);
                } else {
                    if (z6) {
                        if (aVar != null) {
                            i14 = aVar2.f2070b;
                            if (i14 > aVar.f2070b) {
                                aVar2.f2070b = i14 - aVar.f2072d;
                            }
                            i15 = aVar2.f2072d;
                            if (i15 > aVar.f2070b) {
                                aVar2.f2072d = i15 - aVar.f2072d;
                            }
                        }
                        i12 = aVar2.f2070b;
                        if (i12 > aVar3.f2070b) {
                            aVar2.f2070b = i12 - aVar3.f2072d;
                        }
                        i13 = aVar2.f2072d;
                        if (i13 > aVar3.f2070b) {
                            aVar2.f2072d = i13 - aVar3.f2072d;
                        }
                    } else {
                        if (aVar != null) {
                            i10 = aVar2.f2070b;
                            if (i10 >= aVar.f2070b) {
                                aVar2.f2070b = i10 - aVar.f2072d;
                            }
                            i11 = aVar2.f2072d;
                            if (i11 >= aVar.f2070b) {
                                aVar2.f2072d = i11 - aVar.f2072d;
                            }
                        }
                        i8 = aVar2.f2070b;
                        if (i8 >= aVar3.f2070b) {
                            aVar2.f2070b = i8 - aVar3.f2072d;
                        }
                        i9 = aVar2.f2072d;
                        if (i9 >= aVar3.f2070b) {
                            aVar2.f2072d = i9 - aVar3.f2072d;
                        }
                    }
                    arrayList.set(size, aVar3);
                    if (aVar2.f2070b != aVar2.f2072d) {
                        arrayList.set(i16, aVar2);
                    } else {
                        arrayList.remove(i16);
                    }
                    if (aVar != null) {
                        arrayList.add(size, aVar);
                    }
                }
            } else if (i17 == 4) {
                int i30 = aVar2.f2072d;
                int i31 = aVar3.f2070b;
                if (i30 < i31) {
                    aVar3.f2070b = i31 - 1;
                } else {
                    int i32 = aVar3.f2072d;
                    if (i30 < i31 + i32) {
                        aVar3.f2072d = i32 - 1;
                        aVarI = bVar.i(aVar3.f2071c, 4, aVar2.f2070b, 1);
                    }
                    i3 = aVar2.f2070b;
                    i6 = aVar3.f2070b;
                    if (i3 <= i6) {
                        aVar3.f2070b = i6 + 1;
                    } else {
                        i7 = i6 + aVar3.f2072d;
                        if (i3 < i7) {
                            int i33 = i7 - i3;
                            aVarI2 = bVar.i(aVar3.f2071c, 4, i3 + 1, i33);
                            aVar3.f2072d -= i33;
                        }
                        arrayList.set(i16, aVar2);
                        if (aVar3.f2072d > 0) {
                            arrayList.set(size, aVar3);
                        } else {
                            arrayList.remove(size);
                            aVar3.f2071c = null;
                            dVar2.c(aVar3);
                        }
                        if (aVarI != null) {
                            arrayList.add(size, aVarI);
                        }
                        if (aVarI2 != null) {
                            arrayList.add(size, aVarI2);
                        }
                    }
                    aVarI2 = null;
                    arrayList.set(i16, aVar2);
                    if (aVar3.f2072d > 0) {
                        arrayList.set(size, aVar3);
                    } else {
                        arrayList.remove(size);
                        aVar3.f2071c = null;
                        dVar2.c(aVar3);
                    }
                    if (aVarI != null) {
                        arrayList.add(size, aVarI);
                    }
                    if (aVarI2 != null) {
                        arrayList.add(size, aVarI2);
                    }
                }
                aVarI = null;
                i3 = aVar2.f2070b;
                i6 = aVar3.f2070b;
                if (i3 <= i6) {
                    aVar3.f2070b = i6 + 1;
                } else {
                    i7 = i6 + aVar3.f2072d;
                    if (i3 < i7) {
                        int i34 = i7 - i3;
                        aVarI2 = bVar.i(aVar3.f2071c, 4, i3 + 1, i34);
                        aVar3.f2072d -= i34;
                    }
                    arrayList.set(i16, aVar2);
                    if (aVar3.f2072d > 0) {
                        arrayList.set(size, aVar3);
                    } else {
                        arrayList.remove(size);
                        aVar3.f2071c = null;
                        dVar2.c(aVar3);
                    }
                    if (aVarI != null) {
                        arrayList.add(size, aVarI);
                    }
                    if (aVarI2 != null) {
                        arrayList.add(size, aVarI2);
                    }
                }
                aVarI2 = null;
                arrayList.set(i16, aVar2);
                if (aVar3.f2072d > 0) {
                    arrayList.set(size, aVar3);
                } else {
                    arrayList.remove(size);
                    aVar3.f2071c = null;
                    dVar2.c(aVar3);
                }
                if (aVarI != null) {
                    arrayList.add(size, aVarI);
                }
                if (aVarI2 != null) {
                    arrayList.add(size, aVarI2);
                }
            }
        }
        int size2 = arrayList.size();
        for (int i35 = 0; i35 < size2; i35++) {
            a aVarI4 = (a) arrayList.get(i35);
            int i36 = aVarI4.f2069a;
            if (i36 == 1) {
                j(aVarI4);
            } else if (i36 == 2) {
                int i37 = aVarI4.f2070b;
                int i38 = aVarI4.f2072d + i37;
                int i39 = i37;
                int i40 = 0;
                byte b5 = -1;
                while (i39 < i38) {
                    if (s0Var.b(i39) != null || a(i39)) {
                        if (b5 == 0) {
                            e(i(null, 2, i37, i40));
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        b3 = 1;
                    } else {
                        if (b5 == 1) {
                            j(i(null, 2, i37, i40));
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        b3 = 0;
                    }
                    if (z4) {
                        i39 -= i40;
                        i38 -= i40;
                        i40 = 1;
                    } else {
                        i40++;
                    }
                    i39++;
                    b5 = b3;
                }
                if (i40 != aVarI4.f2072d) {
                    aVarI4.f2071c = null;
                    dVar.c(aVarI4);
                    aVarI4 = i(null, 2, i37, i40);
                }
                if (b5 == 0) {
                    e(aVarI4);
                } else {
                    j(aVarI4);
                }
            } else if (i36 == 4) {
                int i41 = aVarI4.f2070b;
                int i42 = aVarI4.f2072d + i41;
                int i43 = i41;
                int i44 = 0;
                byte b7 = -1;
                while (i41 < i42) {
                    if (s0Var.b(i41) != null || a(i41)) {
                        if (b7 == 0) {
                            e(i(aVarI4.f2071c, 4, i43, i44));
                            i43 = i41;
                            i44 = 0;
                        }
                        b7 = 1;
                    } else {
                        if (b7 == 1) {
                            j(i(aVarI4.f2071c, 4, i43, i44));
                            i43 = i41;
                            i44 = 0;
                        }
                        b7 = 0;
                    }
                    i44++;
                    i41++;
                }
                if (i44 != aVarI4.f2072d) {
                    Object obj2 = aVarI4.f2071c;
                    aVarI4.f2071c = null;
                    dVar.c(aVarI4);
                    aVarI4 = i(obj2, 4, i43, i44);
                }
                if (b7 == 0) {
                    e(aVarI4);
                } else {
                    j(aVarI4);
                }
            } else if (i36 == 8) {
                j(aVarI4);
            }
        }
        arrayList.clear();
    }

    public void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            a aVar = (a) arrayList.get(i3);
            aVar.f2071c = null;
            ((m0.d) this.f2078b).c(aVar);
        }
        arrayList.clear();
    }

    public void m(TextView textView) {
        ColorStateList colorStateList = (ColorStateList) this.f2079c;
        y4.j jVar = new y4.j();
        y4.j jVar2 = new y4.j();
        y4.p pVar = (y4.p) this.f;
        jVar.setShapeAppearanceModel(pVar);
        jVar2.setShapeAppearanceModel(pVar);
        jVar.m((ColorStateList) this.f2080d);
        float f = this.f2077a;
        ColorStateList colorStateList2 = (ColorStateList) this.f2081e;
        jVar.s(f);
        jVar.r(colorStateList2);
        textView.setTextColor(colorStateList);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList.withAlpha(30), jVar, jVar2);
        Rect rect = (Rect) this.f2078b;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap weakHashMap = n0.a1.f9068a;
        n0.i0.q(textView, insetDrawable);
    }

    public int n(int i3, int i6) {
        int i7;
        int i8;
        m0.d dVar = (m0.d) this.f2078b;
        ArrayList arrayList = (ArrayList) this.f2080d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            int i9 = aVar.f2069a;
            if (i9 == 8) {
                int i10 = aVar.f2070b;
                int i11 = aVar.f2072d;
                if (i10 < i11) {
                    i8 = i10;
                    i7 = i11;
                } else {
                    i7 = i10;
                    i8 = i11;
                }
                if (i3 < i8 || i3 > i7) {
                    if (i3 < i10) {
                        if (i6 == 1) {
                            aVar.f2070b = i10 + 1;
                            aVar.f2072d = i11 + 1;
                        } else if (i6 == 2) {
                            aVar.f2070b = i10 - 1;
                            aVar.f2072d = i11 - 1;
                        }
                    }
                } else if (i8 == i10) {
                    if (i6 == 1) {
                        aVar.f2072d = i11 + 1;
                    } else if (i6 == 2) {
                        aVar.f2072d = i11 - 1;
                    }
                    i3++;
                } else {
                    if (i6 == 1) {
                        aVar.f2070b = i10 + 1;
                    } else if (i6 == 2) {
                        aVar.f2070b = i10 - 1;
                    }
                    i3--;
                }
            } else {
                int i12 = aVar.f2070b;
                if (i12 <= i3) {
                    if (i9 == 1) {
                        i3 -= aVar.f2072d;
                    } else if (i9 == 2) {
                        i3 += aVar.f2072d;
                    }
                } else if (i6 == 1) {
                    aVar.f2070b = i12 + 1;
                } else if (i6 == 2) {
                    aVar.f2070b = i12 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            a aVar2 = (a) arrayList.get(size2);
            if (aVar2.f2069a == 8) {
                int i13 = aVar2.f2072d;
                if (i13 == aVar2.f2070b || i13 < 0) {
                    arrayList.remove(size2);
                    aVar2.f2071c = null;
                    dVar.c(aVar2);
                }
            } else if (aVar2.f2072d <= 0) {
                arrayList.remove(size2);
                aVar2.f2071c = null;
                dVar.c(aVar2);
            }
        }
        return i3;
    }

    public b(s0 s0Var) {
        this.f2078b = new m0.d(30);
        this.f2079c = new ArrayList();
        this.f2080d = new ArrayList();
        this.f2077a = 0;
        this.f2081e = s0Var;
        this.f = new c(this);
    }
}
