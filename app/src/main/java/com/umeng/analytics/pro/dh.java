package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dh {
    private final ed a;
    private final eq b;

    public dh(ef efVar) {
        eq eqVar = new eq();
        this.b = eqVar;
        this.a = efVar.a(eqVar);
    }

    private Object a(byte b, byte[] bArr, dl dlVar, dl... dlVarArr) throws dk {
        Object objValueOf;
        try {
            try {
                dy dyVarJ = j(bArr, dlVar, dlVarArr);
                if (dyVarJ != null) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b != 4) {
                                if (b != 6) {
                                    if (b != 8) {
                                        if (b != 100) {
                                            if (b != 10) {
                                                if (b == 11 && dyVarJ.b == 11) {
                                                    objValueOf = this.a.z();
                                                    this.b.e();
                                                    this.a.B();
                                                    return objValueOf;
                                                }
                                            } else if (dyVarJ.b == 10) {
                                                objValueOf = Long.valueOf(this.a.x());
                                                this.b.e();
                                                this.a.B();
                                                return objValueOf;
                                            }
                                        } else if (dyVarJ.b == 11) {
                                            objValueOf = this.a.A();
                                            this.b.e();
                                            this.a.B();
                                            return objValueOf;
                                        }
                                    } else if (dyVarJ.b == 8) {
                                        objValueOf = Integer.valueOf(this.a.w());
                                        this.b.e();
                                        this.a.B();
                                        return objValueOf;
                                    }
                                } else if (dyVarJ.b == 6) {
                                    objValueOf = Short.valueOf(this.a.v());
                                    this.b.e();
                                    this.a.B();
                                    return objValueOf;
                                }
                            } else if (dyVarJ.b == 4) {
                                objValueOf = Double.valueOf(this.a.y());
                                this.b.e();
                                this.a.B();
                                return objValueOf;
                            }
                        } else if (dyVarJ.b == 3) {
                            objValueOf = Byte.valueOf(this.a.u());
                            this.b.e();
                            this.a.B();
                            return objValueOf;
                        }
                    } else if (dyVarJ.b == 2) {
                        objValueOf = Boolean.valueOf(this.a.t());
                        this.b.e();
                        this.a.B();
                        return objValueOf;
                    }
                }
                this.b.e();
                this.a.B();
                return null;
            } catch (Exception e) {
                throw new dk(e);
            }
        } catch (Throwable th) {
            this.b.e();
            this.a.B();
            throw th;
        }
    }

    private dy j(byte[] bArr, dl dlVar, dl... dlVarArr) throws dk {
        this.b.a(bArr);
        int length = dlVarArr.length + 1;
        dl[] dlVarArr2 = new dl[length];
        int i = 0;
        dlVarArr2[0] = dlVar;
        int i2 = 0;
        while (i2 < dlVarArr.length) {
            int i3 = i2 + 1;
            dlVarArr2[i3] = dlVarArr[i2];
            i2 = i3;
        }
        this.a.j();
        dy dyVarL = null;
        while (i < length) {
            dyVarL = this.a.l();
            if (dyVarL.b == 0 || dyVarL.c > dlVarArr2[i].a()) {
                return null;
            }
            if (dyVarL.c != dlVarArr2[i].a()) {
                eg.a(this.a, dyVarL.b);
                this.a.m();
            } else {
                i++;
                if (i < length) {
                    this.a.j();
                }
            }
        }
        return dyVarL;
    }

    public Byte b(byte[] bArr, dl dlVar, dl... dlVarArr) throws dk {
        return (Byte) a((byte) 3, bArr, dlVar, dlVarArr);
    }

    public Double c(byte[] bArr, dl dlVar, dl... dlVarArr) throws dk {
        return (Double) a((byte) 4, bArr, dlVar, dlVarArr);
    }

    public Short d(byte[] bArr, dl dlVar, dl... dlVarArr) throws dk {
        return (Short) a((byte) 6, bArr, dlVar, dlVarArr);
    }

    public Integer e(byte[] bArr, dl dlVar, dl... dlVarArr) throws dk {
        return (Integer) a((byte) 8, bArr, dlVar, dlVarArr);
    }

    public Long f(byte[] bArr, dl dlVar, dl... dlVarArr) throws dk {
        return (Long) a((byte) 10, bArr, dlVar, dlVarArr);
    }

    public String g(byte[] bArr, dl dlVar, dl... dlVarArr) throws dk {
        return (String) a((byte) 11, bArr, dlVar, dlVarArr);
    }

    public ByteBuffer h(byte[] bArr, dl dlVar, dl... dlVarArr) throws dk {
        return (ByteBuffer) a((byte) 100, bArr, dlVar, dlVarArr);
    }

    public Short i(byte[] bArr, dl dlVar, dl... dlVarArr) throws dk {
        try {
            try {
                if (j(bArr, dlVar, dlVarArr) == null) {
                    this.b.e();
                    this.a.B();
                    return null;
                }
                this.a.j();
                Short shValueOf = Short.valueOf(this.a.l().c);
                this.b.e();
                this.a.B();
                return shValueOf;
            } catch (Exception e) {
                throw new dk(e);
            }
        } catch (Throwable th) {
            this.b.e();
            this.a.B();
            throw th;
        }
    }

    public dh() {
        this(new dx$a());
    }

    public void a(de deVar, String str, String str2) throws dk {
        try {
            try {
                a(deVar, str.getBytes(str2));
                this.a.B();
            } catch (UnsupportedEncodingException unused) {
                throw new dk("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } catch (Throwable th) {
            this.a.B();
            throw th;
        }
    }

    public void a(de deVar, byte[] bArr, dl dlVar, dl... dlVarArr) throws dk {
        try {
            try {
                if (j(bArr, dlVar, dlVarArr) != null) {
                    deVar.read(this.a);
                }
                this.b.e();
                this.a.B();
            } catch (Exception e) {
                throw new dk(e);
            }
        } catch (Throwable th) {
            this.b.e();
            this.a.B();
            throw th;
        }
    }

    public Boolean a(byte[] bArr, dl dlVar, dl... dlVarArr) throws dk {
        return (Boolean) a((byte) 2, bArr, dlVar, dlVarArr);
    }

    public void a(de deVar, byte[] bArr) throws dk {
        try {
            this.b.a(bArr);
            deVar.read(this.a);
        } finally {
            this.b.e();
            this.a.B();
        }
    }

    public void a(de deVar, String str) throws dk {
        a(deVar, str.getBytes());
    }
}
