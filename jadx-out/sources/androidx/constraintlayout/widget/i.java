package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.constant.Command;
import com.jieli.bluetooth.constant.GattError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final SparseIntArray f1316k0;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public float P;
    public float Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1317a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f1318a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1319b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f1320b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1321c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1322c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1323d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f1324d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1325e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int[] f1326e0;
    public int f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public String f1327f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1328g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public String f1329g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1330h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f1331h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1332i;
    public boolean i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1333j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f1334j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1335k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1336l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1337n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1338o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1339p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1340q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1341r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1342s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1343t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f1344u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f1345v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f1346w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1347x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1348y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f1349z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1316k0 = sparseIntArray;
        sparseIntArray.append(38, 24);
        sparseIntArray.append(39, 25);
        sparseIntArray.append(41, 28);
        sparseIntArray.append(42, 29);
        sparseIntArray.append(47, 35);
        sparseIntArray.append(46, 34);
        sparseIntArray.append(20, 4);
        sparseIntArray.append(19, 3);
        sparseIntArray.append(17, 1);
        sparseIntArray.append(55, 6);
        sparseIntArray.append(56, 7);
        sparseIntArray.append(27, 17);
        sparseIntArray.append(28, 18);
        sparseIntArray.append(29, 19);
        sparseIntArray.append(0, 26);
        sparseIntArray.append(43, 31);
        sparseIntArray.append(44, 32);
        sparseIntArray.append(26, 10);
        sparseIntArray.append(25, 9);
        sparseIntArray.append(59, 13);
        sparseIntArray.append(62, 16);
        sparseIntArray.append(60, 14);
        sparseIntArray.append(57, 11);
        sparseIntArray.append(61, 15);
        sparseIntArray.append(58, 12);
        sparseIntArray.append(50, 38);
        sparseIntArray.append(36, 37);
        sparseIntArray.append(35, 39);
        sparseIntArray.append(49, 40);
        sparseIntArray.append(34, 20);
        sparseIntArray.append(48, 36);
        sparseIntArray.append(24, 5);
        sparseIntArray.append(37, 76);
        sparseIntArray.append(45, 76);
        sparseIntArray.append(40, 76);
        sparseIntArray.append(18, 76);
        sparseIntArray.append(16, 76);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(5, 27);
        sparseIntArray.append(7, 30);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(4, 33);
        sparseIntArray.append(6, 2);
        sparseIntArray.append(1, 22);
        sparseIntArray.append(2, 21);
        sparseIntArray.append(21, 61);
        sparseIntArray.append(23, 62);
        sparseIntArray.append(22, 63);
        sparseIntArray.append(54, 69);
        sparseIntArray.append(33, 70);
        sparseIntArray.append(12, 71);
        sparseIntArray.append(10, 72);
        sparseIntArray.append(11, 73);
        sparseIntArray.append(13, 74);
        sparseIntArray.append(9, 75);
    }

    public final void a(i iVar) {
        this.f1317a = iVar.f1317a;
        this.f1321c = iVar.f1321c;
        this.f1319b = iVar.f1319b;
        this.f1323d = iVar.f1323d;
        this.f1325e = iVar.f1325e;
        this.f = iVar.f;
        this.f1328g = iVar.f1328g;
        this.f1330h = iVar.f1330h;
        this.f1332i = iVar.f1332i;
        this.f1333j = iVar.f1333j;
        this.f1335k = iVar.f1335k;
        this.f1336l = iVar.f1336l;
        this.m = iVar.m;
        this.f1337n = iVar.f1337n;
        this.f1338o = iVar.f1338o;
        this.f1339p = iVar.f1339p;
        this.f1340q = iVar.f1340q;
        this.f1341r = iVar.f1341r;
        this.f1342s = iVar.f1342s;
        this.f1343t = iVar.f1343t;
        this.f1344u = iVar.f1344u;
        this.f1345v = iVar.f1345v;
        this.f1346w = iVar.f1346w;
        this.f1347x = iVar.f1347x;
        this.f1348y = iVar.f1348y;
        this.f1349z = iVar.f1349z;
        this.A = iVar.A;
        this.B = iVar.B;
        this.C = iVar.C;
        this.D = iVar.D;
        this.E = iVar.E;
        this.F = iVar.F;
        this.G = iVar.G;
        this.H = iVar.H;
        this.I = iVar.I;
        this.J = iVar.J;
        this.K = iVar.K;
        this.L = iVar.L;
        this.M = iVar.M;
        this.N = iVar.N;
        this.O = iVar.O;
        this.P = iVar.P;
        this.Q = iVar.Q;
        this.R = iVar.R;
        this.S = iVar.S;
        this.T = iVar.T;
        this.U = iVar.U;
        this.V = iVar.V;
        this.W = iVar.W;
        this.X = iVar.X;
        this.Y = iVar.Y;
        this.Z = iVar.Z;
        this.f1318a0 = iVar.f1318a0;
        this.f1320b0 = iVar.f1320b0;
        this.f1322c0 = iVar.f1322c0;
        this.f1324d0 = iVar.f1324d0;
        this.f1329g0 = iVar.f1329g0;
        int[] iArr = iVar.f1326e0;
        if (iArr != null) {
            this.f1326e0 = Arrays.copyOf(iArr, iArr.length);
        } else {
            this.f1326e0 = null;
        }
        this.f1327f0 = iVar.f1327f0;
        this.f1331h0 = iVar.f1331h0;
        this.i0 = iVar.i0;
        this.f1334j0 = iVar.f1334j0;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f1396g);
        this.f1319b = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            SparseIntArray sparseIntArray = f1316k0;
            int i6 = sparseIntArray.get(index);
            if (i6 == 80) {
                this.f1331h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1331h0);
            } else if (i6 != 81) {
                switch (i6) {
                    case 1:
                        this.f1339p = m.l(typedArrayObtainStyledAttributes, index, this.f1339p);
                        break;
                    case 2:
                        this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                        break;
                    case 3:
                        this.f1338o = m.l(typedArrayObtainStyledAttributes, index, this.f1338o);
                        break;
                    case 4:
                        this.f1337n = m.l(typedArrayObtainStyledAttributes, index, this.f1337n);
                        break;
                    case 5:
                        this.f1346w = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A);
                        break;
                    case 7:
                        this.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.B);
                        break;
                    case 8:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 9:
                        this.f1343t = m.l(typedArrayObtainStyledAttributes, index, this.f1343t);
                        break;
                    case 10:
                        this.f1342s = m.l(typedArrayObtainStyledAttributes, index, this.f1342s);
                        break;
                    case 11:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 12:
                        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                        break;
                    case 13:
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 14:
                        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case 15:
                        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 16:
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 17:
                        this.f1325e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1325e);
                        break;
                    case 18:
                        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                        break;
                    case 19:
                        this.f1328g = typedArrayObtainStyledAttributes.getFloat(index, this.f1328g);
                        break;
                    case 20:
                        this.f1344u = typedArrayObtainStyledAttributes.getFloat(index, this.f1344u);
                        break;
                    case 21:
                        this.f1323d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1323d);
                        break;
                    case 22:
                        this.f1321c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1321c);
                        break;
                    case 23:
                        this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                        break;
                    case 24:
                        this.f1330h = m.l(typedArrayObtainStyledAttributes, index, this.f1330h);
                        break;
                    case 25:
                        this.f1332i = m.l(typedArrayObtainStyledAttributes, index, this.f1332i);
                        break;
                    case 26:
                        this.C = typedArrayObtainStyledAttributes.getInt(index, this.C);
                        break;
                    case 27:
                        this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.E);
                        break;
                    case 28:
                        this.f1333j = m.l(typedArrayObtainStyledAttributes, index, this.f1333j);
                        break;
                    case 29:
                        this.f1335k = m.l(typedArrayObtainStyledAttributes, index, this.f1335k);
                        break;
                    case 30:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 31:
                        this.f1340q = m.l(typedArrayObtainStyledAttributes, index, this.f1340q);
                        break;
                    case 32:
                        this.f1341r = m.l(typedArrayObtainStyledAttributes, index, this.f1341r);
                        break;
                    case 33:
                        this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.F);
                        break;
                    case 34:
                        this.m = m.l(typedArrayObtainStyledAttributes, index, this.m);
                        break;
                    case 35:
                        this.f1336l = m.l(typedArrayObtainStyledAttributes, index, this.f1336l);
                        break;
                    case 36:
                        this.f1345v = typedArrayObtainStyledAttributes.getFloat(index, this.f1345v);
                        break;
                    case 37:
                        this.Q = typedArrayObtainStyledAttributes.getFloat(index, this.Q);
                        break;
                    case 38:
                        this.P = typedArrayObtainStyledAttributes.getFloat(index, this.P);
                        break;
                    case Command.CMD_DEV_PARAM_EXTEND /* 39 */:
                        this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                        break;
                    case Command.CMD_SMALL_FILE_TRANSFER /* 40 */:
                        this.S = typedArrayObtainStyledAttributes.getInt(index, this.S);
                        break;
                    default:
                        switch (i6) {
                            case 54:
                                this.T = typedArrayObtainStyledAttributes.getInt(index, this.T);
                                break;
                            case 55:
                                this.U = typedArrayObtainStyledAttributes.getInt(index, this.U);
                                break;
                            case 56:
                                this.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.V);
                                break;
                            case 57:
                                this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.W);
                                break;
                            case 58:
                                this.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.X);
                                break;
                            case 59:
                                this.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Y);
                                break;
                            default:
                                switch (i6) {
                                    case 61:
                                        this.f1347x = m.l(typedArrayObtainStyledAttributes, index, this.f1347x);
                                        break;
                                    case GattError.GATT_CONN_FAIL_ESTABLISH /* 62 */:
                                        this.f1348y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1348y);
                                        break;
                                    case 63:
                                        this.f1349z = typedArrayObtainStyledAttributes.getFloat(index, this.f1349z);
                                        break;
                                    default:
                                        switch (i6) {
                                            case 69:
                                                this.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                break;
                                            case 70:
                                                this.f1318a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                break;
                                            case 71:
                                                Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                break;
                                            case 72:
                                                this.f1320b0 = typedArrayObtainStyledAttributes.getInt(index, this.f1320b0);
                                                break;
                                            case 73:
                                                this.f1322c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1322c0);
                                                break;
                                            case 74:
                                                this.f1327f0 = typedArrayObtainStyledAttributes.getString(index);
                                                break;
                                            case 75:
                                                this.f1334j0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1334j0);
                                                break;
                                            case BluetoothConstant.APPLE_VID /* 76 */:
                                                Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                                break;
                                            case 77:
                                                this.f1329g0 = typedArrayObtainStyledAttributes.getString(index);
                                                break;
                                            default:
                                                Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                this.i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.i0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
