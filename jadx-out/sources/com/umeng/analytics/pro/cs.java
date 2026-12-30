package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes.dex */
public class cs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f7293a = Integer.MAX_VALUE;

    public static void a(int i3) {
        f7293a = i3;
    }

    public static void a(cp cpVar, byte b3) throws bw {
        a(cpVar, b3, f7293a);
    }

    public static void a(cp cpVar, byte b3, int i3) throws bw {
        if (i3 > 0) {
            int i6 = 0;
            switch (b3) {
                case 2:
                    cpVar.t();
                    return;
                case 3:
                    cpVar.u();
                    return;
                case 4:
                    cpVar.y();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    cpVar.v();
                    return;
                case 8:
                    cpVar.w();
                    return;
                case 10:
                    cpVar.x();
                    return;
                case 11:
                    cpVar.A();
                    return;
                case 12:
                    cpVar.j();
                    while (true) {
                        byte b5 = cpVar.l().f7271b;
                        if (b5 == 0) {
                            cpVar.k();
                            return;
                        } else {
                            a(cpVar, b5, i3 - 1);
                            cpVar.m();
                        }
                    }
                    break;
                case 13:
                    cm cmVarN = cpVar.n();
                    while (i6 < cmVarN.f7277c) {
                        int i7 = i3 - 1;
                        a(cpVar, cmVarN.f7275a, i7);
                        a(cpVar, cmVarN.f7276b, i7);
                        i6++;
                    }
                    cpVar.o();
                    return;
                case 14:
                    ct ctVarR = cpVar.r();
                    while (i6 < ctVarR.f7295b) {
                        a(cpVar, ctVarR.f7294a, i3 - 1);
                        i6++;
                    }
                    cpVar.s();
                    return;
                case 15:
                    cl clVarP = cpVar.p();
                    while (i6 < clVarP.f7274b) {
                        a(cpVar, clVarP.f7273a, i3 - 1);
                        i6++;
                    }
                    cpVar.q();
                    return;
            }
        } else {
            throw new bw("Maximum skip depth exceeded");
        }
    }

    public static cr a(byte[] bArr, cr crVar) {
        if (bArr[0] > 16) {
            return new cj.a();
        }
        return (bArr.length <= 1 || (bArr[1] & 128) == 0) ? crVar : new cj.a();
    }
}
