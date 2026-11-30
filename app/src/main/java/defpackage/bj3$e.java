package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bj3$e {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final boolean j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final int q;
    public final byte r;
    public final byte s;
    public final byte t;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public bj3$e(bj3$d bj3_d) {
        int iH;
        int iH2;
        boolean zG;
        ?? r8;
        boolean zG2;
        boolean zG3;
        boolean zG4;
        boolean zG5;
        byte bH;
        byte bH2;
        byte bH3;
        boolean zG6;
        boolean zG7 = true;
        fw3.d(bj3_d.a == 1);
        byte[] bArr = new byte[bj3_d.b.remaining()];
        bj3_d.b.asReadOnlyBuffer().get(bArr);
        np3 np3Var = new np3(bArr);
        this.g = np3Var.h(3);
        np3Var.q();
        boolean zG8 = np3Var.g();
        this.a = zG8;
        if (zG8) {
            iH2 = np3Var.h(5);
            this.b = false;
            this.j = false;
            r8 = 0;
            iH = 0;
        } else {
            if (np3Var.g()) {
                b(np3Var);
                boolean zG9 = np3Var.g();
                this.b = zG9;
                if (zG9) {
                    np3Var.r(47);
                }
            } else {
                this.b = false;
            }
            this.j = np3Var.g();
            int iH3 = np3Var.h(5);
            int iH4 = 0;
            int i = 0;
            boolean z = false;
            iH = 0;
            while (i <= iH3) {
                np3Var.r(12);
                if (i == 0) {
                    iH4 = np3Var.h(5);
                    zG = z;
                    if (iH4 > 7) {
                        zG = np3Var.g();
                    }
                } else {
                    zG = z;
                    if (np3Var.h(5) > 7) {
                        np3Var.q();
                        zG = z;
                    }
                }
                if (this.b) {
                    np3Var.q();
                }
                if (this.j && np3Var.g()) {
                    if (i == 0) {
                        iH = np3Var.h(4);
                    } else {
                        np3Var.r(4);
                    }
                }
                i++;
                z = zG;
            }
            iH2 = iH4;
            r8 = z;
        }
        int iH5 = np3Var.h(4);
        int iH6 = np3Var.h(4);
        np3Var.r(iH5 + 1);
        np3Var.r(iH6 + 1);
        if (this.a) {
            this.c = false;
            zG2 = false;
        } else {
            zG2 = np3Var.g();
            this.c = zG2;
        }
        if (zG2) {
            np3Var.r(4);
            np3Var.r(3);
        }
        np3Var.r(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            np3Var.r(4);
            boolean zG10 = np3Var.g();
            if (zG10) {
                np3Var.r(2);
            }
            if (np3Var.g()) {
                this.d = true;
                zG3 = true;
            } else {
                zG3 = np3Var.g();
                this.d = zG3;
            }
            if (!zG3 || np3Var.g()) {
                this.e = true;
            } else {
                this.e = np3Var.g();
            }
            if (zG10) {
                this.f = np3Var.h(3) + 1;
            } else {
                this.f = 0;
            }
        }
        this.h = iH2;
        this.i = r8;
        this.k = iH;
        np3Var.r(3);
        boolean zG11 = np3Var.g();
        this.l = zG11;
        if (this.g == 2 && zG11) {
            zG4 = np3Var.g();
            this.m = zG4;
        } else {
            this.m = false;
            zG4 = false;
        }
        if (this.g != 1) {
            zG5 = np3Var.g();
            this.n = zG5;
        } else {
            this.n = false;
            zG5 = false;
        }
        if (np3Var.g()) {
            bH2 = (byte) np3Var.h(8);
            this.r = bH2;
            bH3 = (byte) np3Var.h(8);
            this.s = bH3;
            bH = (byte) np3Var.h(8);
            this.t = bH;
        } else {
            this.r = (byte) 0;
            this.s = (byte) 0;
            this.t = (byte) 0;
            bH = 0;
            bH2 = 0;
            bH3 = 0;
        }
        if (zG5) {
            np3Var.q();
            this.o = false;
            this.p = false;
            this.q = 0;
        } else if (bH2 == 1 && bH3 == 13 && bH == 0) {
            this.o = false;
            this.p = false;
            this.q = 0;
        } else {
            np3Var.q();
            int i2 = this.g;
            if (i2 == 0) {
                this.o = true;
                this.p = true;
                zG6 = true;
            } else if (i2 == 1) {
                this.o = false;
                this.p = false;
                zG6 = false;
                zG7 = false;
            } else {
                if (zG4) {
                    zG7 = np3Var.g();
                    this.o = zG7;
                    if (zG7) {
                        zG6 = np3Var.g();
                        this.p = zG6;
                    } else {
                        this.p = false;
                    }
                } else {
                    this.o = true;
                    this.p = false;
                }
                zG6 = false;
            }
            if (zG7 && zG6) {
                this.q = np3Var.h(2);
            } else {
                this.q = 0;
            }
        }
        np3Var.q();
    }

    public static bj3$e a(bj3$d bj3_d) {
        try {
            return new bj3$e(bj3_d);
        } catch (bj3$c unused) {
            return null;
        }
    }

    public static void b(np3 np3Var) {
        np3Var.r(64);
        if (np3Var.g()) {
            bj3.a(np3Var);
        }
    }
}
