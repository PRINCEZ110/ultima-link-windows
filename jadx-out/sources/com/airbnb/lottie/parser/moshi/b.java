package com.airbnb.lottie.parser.moshi;

import a0.u;
import com.tencent.bugly.Bugly;
import java.io.EOFException;
import okio.ByteString;
import okio.d;
import okio.k;
import okio.o;
import okio.v;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ByteString f3064l = ByteString.e("'\\");
    public static final ByteString m = ByteString.e("\"\\");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ByteString f3065n = ByteString.e("{}[]:, \n\t\r\f/\\;#=");
    public final o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f3066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3068i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f3070k;

    static {
        ByteString.e("\n\r");
        ByteString.e("*/");
    }

    public b(o oVar) {
        this.f3061b = new int[32];
        this.f3062c = new String[32];
        this.f3063d = new int[32];
        this.f3067h = 0;
        this.f = oVar;
        this.f3066g = oVar.f9658a;
        P(6);
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final int A() throws JsonEncodingException, EOFException {
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        if (iW == 16) {
            long j2 = this.f3068i;
            int i3 = (int) j2;
            if (j2 == i3) {
                this.f3067h = 0;
                int[] iArr = this.f3063d;
                int i6 = this.f3060a - 1;
                iArr[i6] = iArr[i6] + 1;
                return i3;
            }
            throw new JsonDataException("Expected an int but was " + this.f3068i + " at path " + q());
        }
        if (iW == 17) {
            long j5 = this.f3069j;
            d dVar = this.f3066g;
            dVar.getClass();
            this.f3070k = dVar.x(j5, v.f9674a);
        } else if (iW == 9 || iW == 8) {
            String strB0 = iW == 9 ? b0(m) : b0(f3064l);
            this.f3070k = strB0;
            try {
                int i7 = Integer.parseInt(strB0);
                this.f3067h = 0;
                int[] iArr2 = this.f3063d;
                int i8 = this.f3060a - 1;
                iArr2[i8] = iArr2[i8] + 1;
                return i7;
            } catch (NumberFormatException unused) {
            }
        } else if (iW != 11) {
            throw new JsonDataException("Expected an int but was " + K() + " at path " + q());
        }
        this.f3067h = 11;
        try {
            double d3 = Double.parseDouble(this.f3070k);
            int i9 = (int) d3;
            if (i9 != d3) {
                throw new JsonDataException("Expected an int but was " + this.f3070k + " at path " + q());
            }
            this.f3070k = null;
            this.f3067h = 0;
            int[] iArr3 = this.f3063d;
            int i10 = this.f3060a - 1;
            iArr3[i10] = iArr3[i10] + 1;
            return i9;
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f3070k + " at path " + q());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final String H() throws JsonEncodingException, EOFException {
        String strX;
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        if (iW == 10) {
            strX = c0();
        } else if (iW == 9) {
            strX = b0(m);
        } else if (iW == 8) {
            strX = b0(f3064l);
        } else if (iW == 11) {
            strX = this.f3070k;
            this.f3070k = null;
        } else if (iW == 16) {
            strX = Long.toString(this.f3068i);
        } else {
            if (iW != 17) {
                throw new JsonDataException("Expected a string but was " + K() + " at path " + q());
            }
            long j2 = this.f3069j;
            d dVar = this.f3066g;
            dVar.getClass();
            strX = dVar.x(j2, v.f9674a);
        }
        this.f3067h = 0;
        int[] iArr = this.f3063d;
        int i3 = this.f3060a - 1;
        iArr[i3] = iArr[i3] + 1;
        return strX;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final JsonReader$Token K() throws JsonEncodingException, EOFException {
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        switch (iW) {
            case 1:
                return JsonReader$Token.f3051c;
            case 2:
                return JsonReader$Token.f3052d;
            case 3:
                return JsonReader$Token.f3049a;
            case 4:
                return JsonReader$Token.f3050b;
            case 5:
            case 6:
                return JsonReader$Token.f3055h;
            case 7:
                return JsonReader$Token.f3056i;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader$Token.f;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader$Token.f3053e;
            case 16:
            case 17:
                return JsonReader$Token.f3054g;
            case 18:
                return JsonReader$Token.f3057j;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final int R(u uVar) throws JsonEncodingException, EOFException {
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        if (iW < 12 || iW > 15) {
            return -1;
        }
        if (iW == 15) {
            return X(this.f3070k, uVar);
        }
        int iQ = this.f.Q((k) uVar.f39c);
        if (iQ != -1) {
            this.f3067h = 0;
            this.f3062c[this.f3060a - 1] = ((String[]) uVar.f38b)[iQ];
            return iQ;
        }
        String str = this.f3062c[this.f3060a - 1];
        String strZ = Z();
        int iX = X(strZ, uVar);
        if (iX == -1) {
            this.f3067h = 15;
            this.f3070k = strZ;
            this.f3062c[this.f3060a - 1] = str;
        }
        return iX;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void S() throws JsonEncodingException, EOFException {
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        if (iW == 14) {
            long jM = this.f.m(f3065n);
            d dVar = this.f3066g;
            if (jM == -1) {
                jM = dVar.f9635b;
            }
            dVar.skip(jM);
        } else if (iW == 13) {
            e0(m);
        } else if (iW == 12) {
            e0(f3064l);
        } else if (iW != 15) {
            throw new JsonDataException("Expected a name but was " + K() + " at path " + q());
        }
        this.f3067h = 0;
        this.f3062c[this.f3060a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void T() throws JsonEncodingException, EOFException {
        int i3 = 0;
        do {
            int iW = this.f3067h;
            if (iW == 0) {
                iW = W();
            }
            if (iW == 3) {
                P(1);
            } else {
                if (iW == 1) {
                    P(3);
                } else if (iW == 4) {
                    i3--;
                    if (i3 < 0) {
                        throw new JsonDataException("Expected a value but was " + K() + " at path " + q());
                    }
                    this.f3060a--;
                } else if (iW == 2) {
                    i3--;
                    if (i3 < 0) {
                        throw new JsonDataException("Expected a value but was " + K() + " at path " + q());
                    }
                    this.f3060a--;
                } else {
                    d dVar = this.f3066g;
                    if (iW == 14 || iW == 10) {
                        long jM = this.f.m(f3065n);
                        if (jM == -1) {
                            jM = dVar.f9635b;
                        }
                        dVar.skip(jM);
                    } else if (iW == 9 || iW == 13) {
                        e0(m);
                    } else if (iW == 8 || iW == 12) {
                        e0(f3064l);
                    } else if (iW == 17) {
                        dVar.skip(this.f3069j);
                    } else if (iW == 18) {
                        throw new JsonDataException("Expected a value but was " + K() + " at path " + q());
                    }
                }
                this.f3067h = 0;
            }
            i3++;
            this.f3067h = 0;
        } while (i3 != 0);
        int[] iArr = this.f3063d;
        int i6 = this.f3060a - 1;
        iArr[i6] = iArr[i6] + 1;
        this.f3062c[i6] = "null";
    }

    public final void V() throws JsonEncodingException {
        U("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:162:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:164:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:167:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:172:0x01ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:175:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:177:0x0200  */
    /* JADX WARN: Code duplicated, block: B:230:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:92:0x0127  */
    /* JADX WARN: Code duplicated, block: B:94:0x0130  */
    public final int W() throws JsonEncodingException, EOFException {
        int i3;
        String str;
        String str2;
        long j2;
        char cN;
        char c2;
        int i6;
        int i7;
        int i8;
        byte bN;
        char c7;
        int[] iArr = this.f3061b;
        int i9 = this.f3060a - 1;
        int i10 = iArr[i9];
        d dVar = this.f3066g;
        if (i10 == 1) {
            iArr[i9] = 2;
        } else if (i10 == 2) {
            int iA0 = a0(true);
            dVar.readByte();
            if (iA0 != 44) {
                if (iA0 == 59) {
                    V();
                    throw null;
                }
                if (iA0 == 93) {
                    this.f3067h = 4;
                    return 4;
                }
                U("Unterminated array");
                throw null;
            }
        } else {
            if (i10 == 3 || i10 == 5) {
                iArr[i9] = 4;
                if (i10 == 5) {
                    int iA1 = a0(true);
                    dVar.readByte();
                    if (iA1 != 44) {
                        if (iA1 == 59) {
                            V();
                            throw null;
                        }
                        if (iA1 == 125) {
                            this.f3067h = 2;
                            return 2;
                        }
                        U("Unterminated object");
                        throw null;
                    }
                }
                int iA2 = a0(true);
                if (iA2 == 34) {
                    dVar.readByte();
                    this.f3067h = 13;
                    return 13;
                }
                if (iA2 == 39) {
                    dVar.readByte();
                    V();
                    throw null;
                }
                if (iA2 != 125) {
                    V();
                    throw null;
                }
                if (i10 == 5) {
                    U("Expected name");
                    throw null;
                }
                dVar.readByte();
                this.f3067h = 2;
                return 2;
            }
            if (i10 == 4) {
                iArr[i9] = 5;
                int iA3 = a0(true);
                dVar.readByte();
                if (iA3 != 58) {
                    if (iA3 != 61) {
                        U("Expected ':'");
                        throw null;
                    }
                    V();
                    throw null;
                }
            } else if (i10 == 6) {
                iArr[i9] = 7;
            } else {
                if (i10 == 7) {
                    if (a0(false) == -1) {
                        this.f3067h = 18;
                        return 18;
                    }
                    V();
                    throw null;
                }
                if (i10 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
        }
        int iA4 = a0(true);
        if (iA4 == 34) {
            dVar.readByte();
            this.f3067h = 9;
            return 9;
        }
        if (iA4 == 39) {
            V();
            throw null;
        }
        if (iA4 != 44 && iA4 != 59) {
            if (iA4 == 91) {
                dVar.readByte();
                this.f3067h = 3;
                return 3;
            }
            if (iA4 != 93) {
                if (iA4 == 123) {
                    dVar.readByte();
                    this.f3067h = 1;
                    return 1;
                }
                byte bN2 = dVar.n(0L);
                o oVar = this.f;
                if (bN2 == 116 || bN2 == 84) {
                    i3 = 5;
                    str2 = "true";
                    str = "TRUE";
                } else {
                    if (bN2 != 102 && bN2 != 70) {
                        if (bN2 == 110 || bN2 == 78) {
                            i3 = 7;
                            str2 = "null";
                            str = "NULL";
                        } else {
                            j2 = 0;
                            i3 = 0;
                        }
                        if (i3 != 0) {
                            return i3;
                        }
                        boolean z4 = true;
                        long j5 = j2;
                        c2 = 0;
                        i6 = 0;
                        boolean z6 = false;
                        while (true) {
                            i7 = i6 + 1;
                            if (oVar.request(i7)) {
                                bN = dVar.n(i6);
                                if (bN != 43) {
                                    if (bN != 69 || bN == 101) {
                                        c7 = 6;
                                        if (c2 != 2 || c2 == 4) {
                                            c2 = 5;
                                            i6 = i7;
                                        } else {
                                            i8 = 0;
                                        }
                                    } else if (bN == 45) {
                                        c7 = 6;
                                        if (c2 == 0) {
                                            c2 = 1;
                                            z6 = true;
                                        } else {
                                            if (c2 != 5) {
                                                i8 = 0;
                                            }
                                            c2 = c7;
                                        }
                                        i6 = i7;
                                    } else if (bN != 46) {
                                        if (bN >= 48 && bN <= 57) {
                                            if (c2 == 1 || c2 == 0) {
                                                c7 = 6;
                                                j5 = -(bN - 48);
                                                c2 = 2;
                                            } else {
                                                if (c2 == 2) {
                                                    if (j5 != j2) {
                                                        long j6 = (10 * j5) - ((long) (bN - 48));
                                                        z4 &= j5 > -922337203685477580L || (j5 == -922337203685477580L && j6 < j5);
                                                        j5 = j6;
                                                    }
                                                } else if (c2 == 3) {
                                                    c2 = 4;
                                                } else {
                                                    c7 = 6;
                                                    if (c2 == 5 || c2 == 6) {
                                                        c2 = 7;
                                                    }
                                                }
                                                c7 = 6;
                                                i6 = i7;
                                            }
                                            i6 = i7;
                                        } else if (!Y(bN)) {
                                        }
                                        i8 = 0;
                                    } else {
                                        c7 = 6;
                                        if (c2 == 2) {
                                            c2 = 3;
                                            i6 = i7;
                                        } else {
                                            i8 = 0;
                                        }
                                    }
                                    if (i8 != 0) {
                                        return i8;
                                    }
                                    if (Y(dVar.n(j2))) {
                                        V();
                                        throw null;
                                    }
                                    U("Expected value");
                                    throw null;
                                }
                                c7 = 6;
                                if (c2 != 5) {
                                    i8 = 0;
                                    if (i8 != 0) {
                                        return i8;
                                    }
                                    if (Y(dVar.n(j2))) {
                                        U("Expected value");
                                        throw null;
                                    }
                                    V();
                                    throw null;
                                }
                                c2 = c7;
                                i6 = i7;
                            }
                            if (c2 != 2 && z4 && ((j5 != Long.MIN_VALUE || z6) && (j5 != j2 || !z6))) {
                                if (!z6) {
                                    j5 = -j5;
                                }
                                this.f3068i = j5;
                                dVar.skip(i6);
                                i8 = 16;
                                this.f3067h = 16;
                            } else if (c2 != 2 || c2 == 4 || c2 == 7) {
                                this.f3069j = i6;
                                i8 = 17;
                                this.f3067h = 17;
                            } else {
                                i8 = 0;
                            }
                            if (i8 != 0) {
                                return i8;
                            }
                            if (Y(dVar.n(j2))) {
                                U("Expected value");
                                throw null;
                            }
                            V();
                            throw null;
                        }
                    }
                    i3 = 6;
                    str2 = Bugly.SDK_IS_DEV;
                    str = "FALSE";
                }
                int length = str2.length();
                j2 = 0;
                int i11 = 1;
                while (true) {
                    if (i11 >= length) {
                        if (!oVar.request(length + 1) || !Y(dVar.n(length))) {
                            dVar.skip(length);
                            this.f3067h = i3;
                            break;
                        }
                    } else {
                        int i12 = i11 + 1;
                        if (oVar.request(i12) && ((cN = dVar.n(i11)) == str2.charAt(i11) || cN == str.charAt(i11))) {
                            i11 = i12;
                        }
                    }
                    i3 = 0;
                    break;
                }
                if (i3 != 0) {
                    return i3;
                }
                boolean z7 = true;
                long j7 = j2;
                c2 = 0;
                i6 = 0;
                boolean z8 = false;
                while (true) {
                    i7 = i6 + 1;
                    if (oVar.request(i7)) {
                        bN = dVar.n(i6);
                        if (bN != 43) {
                            if (bN != 69) {
                                c7 = 6;
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i6 = i7;
                            } else {
                                c7 = 6;
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i6 = i7;
                            }
                            if (i8 != 0) {
                                return i8;
                            }
                            if (Y(dVar.n(j2))) {
                                U("Expected value");
                                throw null;
                            }
                            V();
                            throw null;
                        }
                        c7 = 6;
                        if (c2 != 5) {
                            i8 = 0;
                            if (i8 != 0) {
                                return i8;
                            }
                            if (Y(dVar.n(j2))) {
                                U("Expected value");
                                throw null;
                            }
                            V();
                            throw null;
                        }
                        c2 = c7;
                        i6 = i7;
                    }
                    if (c2 != 2) {
                        if (c2 != 2) {
                        }
                        this.f3069j = i6;
                        i8 = 17;
                        this.f3067h = 17;
                    } else {
                        if (c2 != 2) {
                        }
                        this.f3069j = i6;
                        i8 = 17;
                        this.f3067h = 17;
                    }
                    if (i8 != 0) {
                        return i8;
                    }
                    if (Y(dVar.n(j2))) {
                        U("Expected value");
                        throw null;
                    }
                    V();
                    throw null;
                }
            }
            if (i10 == 1) {
                dVar.readByte();
                this.f3067h = 4;
                return 4;
            }
        }
        if (i10 == 1 || i10 == 2) {
            V();
            throw null;
        }
        U("Unexpected value");
        throw null;
    }

    public final int X(String str, u uVar) {
        int length = ((String[]) uVar.f38b).length;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(((String[]) uVar.f38b)[i3])) {
                this.f3067h = 0;
                this.f3062c[this.f3060a - 1] = str;
                return i3;
            }
        }
        return -1;
    }

    public final boolean Y(int i3) throws JsonEncodingException {
        if (i3 == 9 || i3 == 10 || i3 == 12 || i3 == 13 || i3 == 32) {
            return false;
        }
        if (i3 != 35) {
            if (i3 == 44) {
                return false;
            }
            if (i3 != 47 && i3 != 61) {
                if (i3 == 123 || i3 == 125 || i3 == 58) {
                    return false;
                }
                if (i3 != 59) {
                    switch (i3) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        V();
        throw null;
    }

    public final String Z() throws JsonEncodingException, EOFException {
        String strB0;
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        if (iW == 14) {
            strB0 = c0();
        } else if (iW == 13) {
            strB0 = b0(m);
        } else if (iW == 12) {
            strB0 = b0(f3064l);
        } else {
            if (iW != 15) {
                throw new JsonDataException("Expected a name but was " + K() + " at path " + q());
            }
            strB0 = this.f3070k;
        }
        this.f3067h = 0;
        this.f3062c[this.f3060a - 1] = strB0;
        return strB0;
    }

    public final int a0(boolean z4) throws JsonEncodingException, EOFException {
        int i3 = 0;
        while (true) {
            int i6 = i3 + 1;
            o oVar = this.f;
            if (!oVar.request(i6)) {
                if (z4) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j2 = i3;
            d dVar = this.f3066g;
            byte bN = dVar.n(j2);
            if (bN != 10 && bN != 32 && bN != 13 && bN != 9) {
                dVar.skip(j2);
                if (bN == 47) {
                    if (oVar.request(2L)) {
                        V();
                        throw null;
                    }
                } else if (bN == 35) {
                    V();
                    throw null;
                }
                return bN;
            }
            i3 = i6;
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void b() throws JsonEncodingException, EOFException {
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        if (iW == 3) {
            P(1);
            this.f3063d[this.f3060a - 1] = 0;
            this.f3067h = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + K() + " at path " + q());
        }
    }

    public final String b0(ByteString byteString) throws JsonEncodingException {
        StringBuilder sb = null;
        while (true) {
            long jM = this.f.m(byteString);
            if (jM == -1) {
                U("Unterminated string");
                throw null;
            }
            d dVar = this.f3066g;
            if (dVar.n(jM) != 92) {
                if (sb == null) {
                    String strX = dVar.x(jM, v.f9674a);
                    dVar.readByte();
                    return strX;
                }
                sb.append(dVar.x(jM, v.f9674a));
                dVar.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(dVar.x(jM, v.f9674a));
            dVar.readByte();
            sb.append(d0());
        }
    }

    public final String c0() {
        long jM = this.f.m(f3065n);
        d dVar = this.f3066g;
        if (jM == -1) {
            return dVar.z();
        }
        dVar.getClass();
        return dVar.x(jM, v.f9674a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3067h = 0;
        this.f3061b[0] = 8;
        this.f3060a = 1;
        this.f3066g.b();
        this.f.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void d() throws JsonEncodingException, EOFException {
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        if (iW == 1) {
            P(3);
            this.f3067h = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_OBJECT but was " + K() + " at path " + q());
        }
    }

    public final char d0() throws JsonEncodingException, EOFException {
        int i3;
        o oVar = this.f;
        if (!oVar.request(1L)) {
            U("Unterminated escape sequence");
            throw null;
        }
        d dVar = this.f3066g;
        byte b3 = dVar.readByte();
        if (b3 == 10 || b3 == 34 || b3 == 39 || b3 == 47 || b3 == 92) {
            return (char) b3;
        }
        if (b3 == 98) {
            return '\b';
        }
        if (b3 == 102) {
            return '\f';
        }
        if (b3 == 110) {
            return '\n';
        }
        if (b3 == 114) {
            return '\r';
        }
        if (b3 == 116) {
            return '\t';
        }
        if (b3 != 117) {
            U("Invalid escape sequence: \\" + ((char) b3));
            throw null;
        }
        if (!oVar.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + q());
        }
        char c2 = 0;
        for (int i6 = 0; i6 < 4; i6++) {
            byte bN = dVar.n(i6);
            char c7 = (char) (c2 << 4);
            if (bN >= 48 && bN <= 57) {
                i3 = bN - 48;
            } else if (bN >= 97 && bN <= 102) {
                i3 = bN - 87;
            } else {
                if (bN < 65 || bN > 70) {
                    U("\\u".concat(dVar.x(4L, v.f9674a)));
                    throw null;
                }
                i3 = bN - 55;
            }
            c2 = (char) (i3 + c7);
        }
        dVar.skip(4L);
        return c2;
    }

    public final void e0(ByteString byteString) throws JsonEncodingException, EOFException {
        while (true) {
            long jM = this.f.m(byteString);
            if (jM == -1) {
                U("Unterminated string");
                throw null;
            }
            d dVar = this.f3066g;
            if (dVar.n(jM) != 92) {
                dVar.skip(jM + 1);
                return;
            } else {
                dVar.skip(jM + 1);
                d0();
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void m() throws JsonEncodingException, EOFException {
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        if (iW != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + K() + " at path " + q());
        }
        int i3 = this.f3060a;
        this.f3060a = i3 - 1;
        int[] iArr = this.f3063d;
        int i6 = i3 - 2;
        iArr[i6] = iArr[i6] + 1;
        this.f3067h = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void n() throws JsonEncodingException, EOFException {
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        if (iW != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + K() + " at path " + q());
        }
        int i3 = this.f3060a;
        int i6 = i3 - 1;
        this.f3060a = i6;
        this.f3062c[i6] = null;
        int[] iArr = this.f3063d;
        int i7 = i3 - 2;
        iArr[i7] = iArr[i7] + 1;
        this.f3067h = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final boolean t() throws JsonEncodingException, EOFException {
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        return (iW == 2 || iW == 4 || iW == 18) ? false : true;
    }

    public final String toString() {
        return "JsonReader(" + this.f + ")";
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final boolean x() throws JsonEncodingException, EOFException {
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        if (iW == 5) {
            this.f3067h = 0;
            int[] iArr = this.f3063d;
            int i3 = this.f3060a - 1;
            iArr[i3] = iArr[i3] + 1;
            return true;
        }
        if (iW == 6) {
            this.f3067h = 0;
            int[] iArr2 = this.f3063d;
            int i6 = this.f3060a - 1;
            iArr2[i6] = iArr2[i6] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + K() + " at path " + q());
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final double z() throws JsonEncodingException, EOFException {
        int iW = this.f3067h;
        if (iW == 0) {
            iW = W();
        }
        if (iW == 16) {
            this.f3067h = 0;
            int[] iArr = this.f3063d;
            int i3 = this.f3060a - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f3068i;
        }
        if (iW == 17) {
            long j2 = this.f3069j;
            d dVar = this.f3066g;
            dVar.getClass();
            this.f3070k = dVar.x(j2, v.f9674a);
        } else if (iW == 9) {
            this.f3070k = b0(m);
        } else if (iW == 8) {
            this.f3070k = b0(f3064l);
        } else if (iW == 10) {
            this.f3070k = c0();
        } else if (iW != 11) {
            throw new JsonDataException("Expected a double but was " + K() + " at path " + q());
        }
        this.f3067h = 11;
        try {
            double d3 = Double.parseDouble(this.f3070k);
            if (Double.isNaN(d3) || Double.isInfinite(d3)) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + d3 + " at path " + q());
            }
            this.f3070k = null;
            this.f3067h = 0;
            int[] iArr2 = this.f3063d;
            int i6 = this.f3060a - 1;
            iArr2[i6] = iArr2[i6] + 1;
            return d3;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f3070k + " at path " + q());
        }
    }
}
