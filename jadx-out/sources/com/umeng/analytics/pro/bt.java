package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class bt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cp f7195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dc f7196b;

    public bt() {
        this(new cj.a());
    }

    private ck j(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        this.f7196b.a(bArr);
        int length = bxVarArr.length + 1;
        bx[] bxVarArr2 = new bx[length];
        int i3 = 0;
        bxVarArr2[0] = bxVar;
        int i6 = 0;
        while (i6 < bxVarArr.length) {
            int i7 = i6 + 1;
            bxVarArr2[i7] = bxVarArr[i6];
            i6 = i7;
        }
        this.f7195a.j();
        ck ckVarL = null;
        while (i3 < length) {
            ckVarL = this.f7195a.l();
            if (ckVarL.f7271b == 0 || ckVarL.f7272c > bxVarArr2[i3].a()) {
                return null;
            }
            if (ckVarL.f7272c != bxVarArr2[i3].a()) {
                cs.a(this.f7195a, ckVarL.f7271b);
                this.f7195a.m();
            } else {
                i3++;
                if (i3 < length) {
                    this.f7195a.j();
                }
            }
        }
        return ckVarL;
    }

    public void a(bq bqVar, byte[] bArr) throws bw {
        try {
            this.f7196b.a(bArr);
            bqVar.read(this.f7195a);
        } finally {
            this.f7196b.e();
            this.f7195a.B();
        }
    }

    public Byte b(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (Byte) a((byte) 3, bArr, bxVar, bxVarArr);
    }

    public Double c(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (Double) a((byte) 4, bArr, bxVar, bxVarArr);
    }

    public Short d(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (Short) a((byte) 6, bArr, bxVar, bxVarArr);
    }

    public Integer e(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (Integer) a((byte) 8, bArr, bxVar, bxVarArr);
    }

    public Long f(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (Long) a((byte) 10, bArr, bxVar, bxVarArr);
    }

    public String g(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (String) a((byte) 11, bArr, bxVar, bxVarArr);
    }

    public ByteBuffer h(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (ByteBuffer) a((byte) 100, bArr, bxVar, bxVarArr);
    }

    public Short i(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        try {
            try {
                if (j(bArr, bxVar, bxVarArr) == null) {
                    this.f7196b.e();
                    this.f7195a.B();
                    return null;
                }
                this.f7195a.j();
                Short shValueOf = Short.valueOf(this.f7195a.l().f7272c);
                this.f7196b.e();
                this.f7195a.B();
                return shValueOf;
            } catch (Exception e7) {
                throw new bw(e7);
            }
        } catch (Throwable th) {
            this.f7196b.e();
            this.f7195a.B();
            throw th;
        }
    }

    public bt(cr crVar) {
        dc dcVar = new dc();
        this.f7196b = dcVar;
        this.f7195a = crVar.a(dcVar);
    }

    public void a(bq bqVar, String str, String str2) throws bw {
        try {
            try {
                a(bqVar, str.getBytes(str2));
                this.f7195a.B();
            } catch (UnsupportedEncodingException unused) {
                throw new bw("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } catch (Throwable th) {
            this.f7195a.B();
            throw th;
        }
    }

    public void a(bq bqVar, byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        try {
            try {
                if (j(bArr, bxVar, bxVarArr) != null) {
                    bqVar.read(this.f7195a);
                }
                this.f7196b.e();
                this.f7195a.B();
            } catch (Exception e7) {
                throw new bw(e7);
            }
        } catch (Throwable th) {
            this.f7196b.e();
            this.f7195a.B();
            throw th;
        }
    }

    public Boolean a(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (Boolean) a((byte) 2, bArr, bxVar, bxVarArr);
    }

    private Object a(byte b3, byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        try {
            try {
                ck ckVarJ = j(bArr, bxVar, bxVarArr);
                if (ckVarJ != null) {
                    if (b3 != 2) {
                        if (b3 != 3) {
                            if (b3 != 4) {
                                if (b3 != 6) {
                                    if (b3 != 8) {
                                        if (b3 != 100) {
                                            if (b3 != 10) {
                                                if (b3 == 11 && ckVarJ.f7271b == 11) {
                                                    String strZ = this.f7195a.z();
                                                    this.f7196b.e();
                                                    this.f7195a.B();
                                                    return strZ;
                                                }
                                            } else if (ckVarJ.f7271b == 10) {
                                                Long lValueOf = Long.valueOf(this.f7195a.x());
                                                this.f7196b.e();
                                                this.f7195a.B();
                                                return lValueOf;
                                            }
                                        } else if (ckVarJ.f7271b == 11) {
                                            ByteBuffer byteBufferA = this.f7195a.A();
                                            this.f7196b.e();
                                            this.f7195a.B();
                                            return byteBufferA;
                                        }
                                    } else if (ckVarJ.f7271b == 8) {
                                        Integer numValueOf = Integer.valueOf(this.f7195a.w());
                                        this.f7196b.e();
                                        this.f7195a.B();
                                        return numValueOf;
                                    }
                                } else if (ckVarJ.f7271b == 6) {
                                    Short shValueOf = Short.valueOf(this.f7195a.v());
                                    this.f7196b.e();
                                    this.f7195a.B();
                                    return shValueOf;
                                }
                            } else if (ckVarJ.f7271b == 4) {
                                Double dValueOf = Double.valueOf(this.f7195a.y());
                                this.f7196b.e();
                                this.f7195a.B();
                                return dValueOf;
                            }
                        } else if (ckVarJ.f7271b == 3) {
                            Byte bValueOf = Byte.valueOf(this.f7195a.u());
                            this.f7196b.e();
                            this.f7195a.B();
                            return bValueOf;
                        }
                    } else if (ckVarJ.f7271b == 2) {
                        Boolean boolValueOf = Boolean.valueOf(this.f7195a.t());
                        this.f7196b.e();
                        this.f7195a.B();
                        return boolValueOf;
                    }
                }
                this.f7196b.e();
                this.f7195a.B();
                return null;
            } catch (Exception e7) {
                throw new bw(e7);
            }
        } catch (Throwable th) {
            this.f7196b.e();
            this.f7195a.B();
            throw th;
        }
    }

    public void a(bq bqVar, String str) throws bw {
        a(bqVar, str.getBytes());
    }
}
