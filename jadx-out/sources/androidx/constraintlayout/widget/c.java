package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import com.jieli.bluetooth.constant.Command;

/* JADX INFO: loaded from: classes.dex */
public class c extends ViewGroup.MarginLayoutParams {
    public float A;
    public String B;
    public final int C;
    public float D;
    public float E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public float N;
    public float O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public boolean T;
    public String U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1256a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f1257a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1258b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f1259b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1260c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1261c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1262d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f1263d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1264e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f1265e0;
    public int f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f1266f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1267g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f1268g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1269h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f1270h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1271i;
    public int i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1272j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f1273j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1274k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f1275k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1276l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public u.d f1277l0;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1278n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f1279o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1280p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1281q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1282r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1283s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1284t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1285u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f1286v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1287w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1288x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1289y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f1290z;

    public c(Context context, AttributeSet attributeSet) {
        int i3;
        super(context, attributeSet);
        this.f1256a = -1;
        this.f1258b = -1;
        this.f1260c = -1.0f;
        this.f1262d = -1;
        this.f1264e = -1;
        this.f = -1;
        this.f1267g = -1;
        this.f1269h = -1;
        this.f1271i = -1;
        this.f1272j = -1;
        this.f1274k = -1;
        this.f1276l = -1;
        this.m = -1;
        this.f1278n = 0;
        this.f1279o = 0.0f;
        this.f1280p = -1;
        this.f1281q = -1;
        this.f1282r = -1;
        this.f1283s = -1;
        this.f1284t = -1;
        this.f1285u = -1;
        this.f1286v = -1;
        this.f1287w = -1;
        this.f1288x = -1;
        this.f1289y = -1;
        this.f1290z = 0.5f;
        this.A = 0.5f;
        this.B = null;
        this.C = 1;
        this.D = -1.0f;
        this.E = -1.0f;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.N = 1.0f;
        this.O = 1.0f;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = false;
        this.T = false;
        this.U = null;
        this.V = true;
        this.W = true;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.f1257a0 = false;
        this.f1259b0 = -1;
        this.f1261c0 = -1;
        this.f1263d0 = -1;
        this.f1265e0 = -1;
        this.f1266f0 = -1;
        this.f1268g0 = -1;
        this.f1270h0 = 0.5f;
        this.f1277l0 = new u.d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f1392b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            int i7 = b.f1255a.get(index);
            switch (i7) {
                case 1:
                    this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.m);
                    this.m = resourceId;
                    if (resourceId == -1) {
                        this.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    this.f1278n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1278n);
                    break;
                case 4:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, this.f1279o) % 360.0f;
                    this.f1279o = f;
                    if (f < 0.0f) {
                        this.f1279o = (360.0f - f) % 360.0f;
                    }
                    break;
                case 5:
                    this.f1256a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1256a);
                    break;
                case 6:
                    this.f1258b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1258b);
                    break;
                case 7:
                    this.f1260c = typedArrayObtainStyledAttributes.getFloat(index, this.f1260c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1262d);
                    this.f1262d = resourceId2;
                    if (resourceId2 == -1) {
                        this.f1262d = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1264e);
                    this.f1264e = resourceId3;
                    if (resourceId3 == -1) {
                        this.f1264e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f);
                    this.f = resourceId4;
                    if (resourceId4 == -1) {
                        this.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1267g);
                    this.f1267g = resourceId5;
                    if (resourceId5 == -1) {
                        this.f1267g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1269h);
                    this.f1269h = resourceId6;
                    if (resourceId6 == -1) {
                        this.f1269h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1271i);
                    this.f1271i = resourceId7;
                    if (resourceId7 == -1) {
                        this.f1271i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1272j);
                    this.f1272j = resourceId8;
                    if (resourceId8 == -1) {
                        this.f1272j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1274k);
                    this.f1274k = resourceId9;
                    if (resourceId9 == -1) {
                        this.f1274k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1276l);
                    this.f1276l = resourceId10;
                    if (resourceId10 == -1) {
                        this.f1276l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1280p);
                    this.f1280p = resourceId11;
                    if (resourceId11 == -1) {
                        this.f1280p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1281q);
                    this.f1281q = resourceId12;
                    if (resourceId12 == -1) {
                        this.f1281q = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1282r);
                    this.f1282r = resourceId13;
                    if (resourceId13 == -1) {
                        this.f1282r = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1283s);
                    this.f1283s = resourceId14;
                    if (resourceId14 == -1) {
                        this.f1283s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    this.f1284t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1284t);
                    break;
                case 22:
                    this.f1285u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1285u);
                    break;
                case 23:
                    this.f1286v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1286v);
                    break;
                case 24:
                    this.f1287w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1287w);
                    break;
                case 25:
                    this.f1288x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1288x);
                    break;
                case 26:
                    this.f1289y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1289y);
                    break;
                case 27:
                    this.S = typedArrayObtainStyledAttributes.getBoolean(index, this.S);
                    break;
                case 28:
                    this.T = typedArrayObtainStyledAttributes.getBoolean(index, this.T);
                    break;
                case 29:
                    this.f1290z = typedArrayObtainStyledAttributes.getFloat(index, this.f1290z);
                    break;
                case 30:
                    this.A = typedArrayObtainStyledAttributes.getFloat(index, this.A);
                    break;
                case 31:
                    int i8 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    this.H = i8;
                    if (i8 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i9 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    this.I = i9;
                    if (i9 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, this.J) == -2) {
                            this.J = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, this.L) == -2) {
                            this.L = -2;
                        }
                    }
                    break;
                case 35:
                    this.N = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.N));
                    this.H = 2;
                    break;
                case 36:
                    try {
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, this.K) == -2) {
                            this.K = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, this.M) == -2) {
                            this.M = -2;
                        }
                    }
                    break;
                case 38:
                    this.O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.O));
                    this.I = 2;
                    break;
                default:
                    switch (i7) {
                        case 44:
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.B = string;
                            this.C = -1;
                            if (string != null) {
                                int length = string.length();
                                int iIndexOf = this.B.indexOf(44);
                                if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                    i3 = 0;
                                } else {
                                    String strSubstring = this.B.substring(0, iIndexOf);
                                    if (strSubstring.equalsIgnoreCase(ExifInterface.LONGITUDE_WEST)) {
                                        this.C = 0;
                                    } else if (strSubstring.equalsIgnoreCase("H")) {
                                        this.C = 1;
                                    }
                                    i3 = iIndexOf + 1;
                                }
                                int iIndexOf2 = this.B.indexOf(58);
                                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                    String strSubstring2 = this.B.substring(i3);
                                    if (strSubstring2.length() > 0) {
                                        Float.parseFloat(strSubstring2);
                                    }
                                } else {
                                    String strSubstring3 = this.B.substring(i3, iIndexOf2);
                                    String strSubstring4 = this.B.substring(iIndexOf2 + 1);
                                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                        try {
                                            float f3 = Float.parseFloat(strSubstring3);
                                            float f7 = Float.parseFloat(strSubstring4);
                                            if (f3 > 0.0f && f7 > 0.0f) {
                                                if (this.C == 1) {
                                                    Math.abs(f7 / f3);
                                                } else {
                                                    Math.abs(f3 / f7);
                                                }
                                            }
                                        } catch (NumberFormatException unused5) {
                                        }
                                    }
                                }
                            }
                            break;
                        case 45:
                            this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                            break;
                        case 46:
                            this.E = typedArrayObtainStyledAttributes.getFloat(index, this.E);
                            break;
                        case 47:
                            this.F = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case Command.CMD_DATA_TRANSFER /* 48 */:
                            this.G = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case Command.CMD_QUERY_CONNECTED_PHONE_BT_INFO /* 49 */:
                            this.P = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.P);
                            break;
                        case 50:
                            this.Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                            break;
                        case Command.CMD_PUBLIC_SETTINGS /* 51 */:
                            this.U = typedArrayObtainStyledAttributes.getString(index);
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        a();
    }

    public final void a() {
        this.Y = false;
        this.V = true;
        this.W = true;
        int i3 = ((ViewGroup.MarginLayoutParams) this).width;
        if (i3 == -2 && this.S) {
            this.V = false;
            if (this.H == 0) {
                this.H = 1;
            }
        }
        int i6 = ((ViewGroup.MarginLayoutParams) this).height;
        if (i6 == -2 && this.T) {
            this.W = false;
            if (this.I == 0) {
                this.I = 1;
            }
        }
        if (i3 == 0 || i3 == -1) {
            this.V = false;
            if (i3 == 0 && this.H == 1) {
                ((ViewGroup.MarginLayoutParams) this).width = -2;
                this.S = true;
            }
        }
        if (i6 == 0 || i6 == -1) {
            this.W = false;
            if (i6 == 0 && this.I == 1) {
                ((ViewGroup.MarginLayoutParams) this).height = -2;
                this.T = true;
            }
        }
        if (this.f1260c == -1.0f && this.f1256a == -1 && this.f1258b == -1) {
            return;
        }
        this.Y = true;
        this.V = true;
        this.W = true;
        if (!(this.f1277l0 instanceof u.h)) {
            this.f1277l0 = new u.h();
        }
        ((u.h) this.f1277l0).C(this.R);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
    public final void resolveLayoutDirection(int i3) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
        int i11 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
        super.resolveLayoutDirection(i3);
        boolean z4 = false;
        boolean z6 = 1 == getLayoutDirection();
        this.f1263d0 = -1;
        this.f1265e0 = -1;
        this.f1259b0 = -1;
        this.f1261c0 = -1;
        this.f1266f0 = this.f1284t;
        this.f1268g0 = this.f1286v;
        float f = this.f1290z;
        this.f1270h0 = f;
        int i12 = this.f1256a;
        this.i0 = i12;
        int i13 = this.f1258b;
        this.f1273j0 = i13;
        float f3 = this.f1260c;
        this.f1275k0 = f3;
        if (z6) {
            int i14 = this.f1280p;
            if (i14 != -1) {
                this.f1263d0 = i14;
            } else {
                int i15 = this.f1281q;
                if (i15 != -1) {
                    this.f1265e0 = i15;
                } else {
                    i6 = this.f1282r;
                    if (i6 != -1) {
                        this.f1261c0 = i6;
                        z4 = true;
                    }
                    i7 = this.f1283s;
                    if (i7 != -1) {
                        this.f1259b0 = i7;
                        z4 = true;
                    }
                    i8 = this.f1288x;
                    if (i8 != -1) {
                        this.f1268g0 = i8;
                    }
                    i9 = this.f1289y;
                    if (i9 != -1) {
                        this.f1266f0 = i9;
                    }
                    if (z4) {
                        this.f1270h0 = 1.0f - f;
                    }
                    if (this.Y && this.R == 1) {
                        if (f3 != -1.0f) {
                            this.f1275k0 = 1.0f - f3;
                            this.i0 = -1;
                            this.f1273j0 = -1;
                        } else if (i12 != -1) {
                            this.f1273j0 = i12;
                            this.i0 = -1;
                            this.f1275k0 = -1.0f;
                        } else if (i13 != -1) {
                            this.i0 = i13;
                            this.f1273j0 = -1;
                            this.f1275k0 = -1.0f;
                        }
                    }
                }
            }
            z4 = true;
            i6 = this.f1282r;
            if (i6 != -1) {
                this.f1261c0 = i6;
                z4 = true;
            }
            i7 = this.f1283s;
            if (i7 != -1) {
                this.f1259b0 = i7;
                z4 = true;
            }
            i8 = this.f1288x;
            if (i8 != -1) {
                this.f1268g0 = i8;
            }
            i9 = this.f1289y;
            if (i9 != -1) {
                this.f1266f0 = i9;
            }
            if (z4) {
                this.f1270h0 = 1.0f - f;
            }
            if (this.Y) {
                if (f3 != -1.0f) {
                    this.f1275k0 = 1.0f - f3;
                    this.i0 = -1;
                    this.f1273j0 = -1;
                } else if (i12 != -1) {
                    this.f1273j0 = i12;
                    this.i0 = -1;
                    this.f1275k0 = -1.0f;
                } else if (i13 != -1) {
                    this.i0 = i13;
                    this.f1273j0 = -1;
                    this.f1275k0 = -1.0f;
                }
            }
        } else {
            int i16 = this.f1280p;
            if (i16 != -1) {
                this.f1261c0 = i16;
            }
            int i17 = this.f1281q;
            if (i17 != -1) {
                this.f1259b0 = i17;
            }
            int i18 = this.f1282r;
            if (i18 != -1) {
                this.f1263d0 = i18;
            }
            int i19 = this.f1283s;
            if (i19 != -1) {
                this.f1265e0 = i19;
            }
            int i20 = this.f1288x;
            if (i20 != -1) {
                this.f1266f0 = i20;
            }
            int i21 = this.f1289y;
            if (i21 != -1) {
                this.f1268g0 = i21;
            }
        }
        if (this.f1282r == -1 && this.f1283s == -1 && this.f1281q == -1 && this.f1280p == -1) {
            int i22 = this.f;
            if (i22 != -1) {
                this.f1263d0 = i22;
                if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i11 > 0) {
                    ((ViewGroup.MarginLayoutParams) this).rightMargin = i11;
                }
            } else {
                int i23 = this.f1267g;
                if (i23 != -1) {
                    this.f1265e0 = i23;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i11 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i11;
                    }
                }
            }
            int i24 = this.f1262d;
            if (i24 != -1) {
                this.f1259b0 = i24;
                if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i10 <= 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i10;
                return;
            }
            int i25 = this.f1264e;
            if (i25 != -1) {
                this.f1261c0 = i25;
                if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i10 <= 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i10;
            }
        }
    }

    public c() {
        super(-2, -2);
        this.f1256a = -1;
        this.f1258b = -1;
        this.f1260c = -1.0f;
        this.f1262d = -1;
        this.f1264e = -1;
        this.f = -1;
        this.f1267g = -1;
        this.f1269h = -1;
        this.f1271i = -1;
        this.f1272j = -1;
        this.f1274k = -1;
        this.f1276l = -1;
        this.m = -1;
        this.f1278n = 0;
        this.f1279o = 0.0f;
        this.f1280p = -1;
        this.f1281q = -1;
        this.f1282r = -1;
        this.f1283s = -1;
        this.f1284t = -1;
        this.f1285u = -1;
        this.f1286v = -1;
        this.f1287w = -1;
        this.f1288x = -1;
        this.f1289y = -1;
        this.f1290z = 0.5f;
        this.A = 0.5f;
        this.B = null;
        this.C = 1;
        this.D = -1.0f;
        this.E = -1.0f;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.N = 1.0f;
        this.O = 1.0f;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = false;
        this.T = false;
        this.U = null;
        this.V = true;
        this.W = true;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.f1257a0 = false;
        this.f1259b0 = -1;
        this.f1261c0 = -1;
        this.f1263d0 = -1;
        this.f1265e0 = -1;
        this.f1266f0 = -1;
        this.f1268g0 = -1;
        this.f1270h0 = 0.5f;
        this.f1277l0 = new u.d();
    }

    public c(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f1256a = -1;
        this.f1258b = -1;
        this.f1260c = -1.0f;
        this.f1262d = -1;
        this.f1264e = -1;
        this.f = -1;
        this.f1267g = -1;
        this.f1269h = -1;
        this.f1271i = -1;
        this.f1272j = -1;
        this.f1274k = -1;
        this.f1276l = -1;
        this.m = -1;
        this.f1278n = 0;
        this.f1279o = 0.0f;
        this.f1280p = -1;
        this.f1281q = -1;
        this.f1282r = -1;
        this.f1283s = -1;
        this.f1284t = -1;
        this.f1285u = -1;
        this.f1286v = -1;
        this.f1287w = -1;
        this.f1288x = -1;
        this.f1289y = -1;
        this.f1290z = 0.5f;
        this.A = 0.5f;
        this.B = null;
        this.C = 1;
        this.D = -1.0f;
        this.E = -1.0f;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.N = 1.0f;
        this.O = 1.0f;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = false;
        this.T = false;
        this.U = null;
        this.V = true;
        this.W = true;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.f1257a0 = false;
        this.f1259b0 = -1;
        this.f1261c0 = -1;
        this.f1263d0 = -1;
        this.f1265e0 = -1;
        this.f1266f0 = -1;
        this.f1268g0 = -1;
        this.f1270h0 = 0.5f;
        this.f1277l0 = new u.d();
    }
}
