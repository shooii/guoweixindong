package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pg5 {
    public final mq a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public pg5(mq mqVar, int i, int i2, int i3) throws f53 {
        this.a = mqVar;
        int iG = mqVar.g();
        this.b = iG;
        int iJ = mqVar.j();
        this.c = iJ;
        int i4 = i / 2;
        int i5 = i2 - i4;
        this.d = i5;
        int i6 = i2 + i4;
        this.e = i6;
        int i7 = i3 - i4;
        this.g = i7;
        int i8 = i3 + i4;
        this.f = i8;
        if (i7 < 0 || i5 < 0 || i8 >= iG || i6 >= iJ) {
            throw f53.getNotFoundInstance();
        }
    }

    public final z74[] a(z74 z74Var, z74 z74Var2, z74 z74Var3, z74 z74Var4) {
        float fC = z74Var.c();
        float fD = z74Var.d();
        float fC2 = z74Var2.c();
        float fD2 = z74Var2.d();
        float fC3 = z74Var3.c();
        float fD3 = z74Var3.d();
        float fC4 = z74Var4.c();
        float fD4 = z74Var4.d();
        return fC < ((float) this.c) / 2.0f ? new z74[]{new z74(fC4 - 1.0f, fD4 + 1.0f), new z74(fC2 + 1.0f, fD2 + 1.0f), new z74(fC3 - 1.0f, fD3 - 1.0f), new z74(fC + 1.0f, fD - 1.0f)} : new z74[]{new z74(fC4 + 1.0f, fD4 + 1.0f), new z74(fC2 + 1.0f, fD2 - 1.0f), new z74(fC3 - 1.0f, fD3 + 1.0f), new z74(fC - 1.0f, fD - 1.0f)};
    }

    public final boolean b(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.a.d(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.a.d(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }

    public z74[] c() throws f53 {
        int i = this.d;
        int i2 = this.e;
        int i3 = this.g;
        int i4 = this.f;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = true;
        while (z6) {
            boolean z7 = false;
            boolean zB = true;
            while (true) {
                if ((!zB && z2) || i2 >= this.c) {
                    break;
                }
                zB = b(i3, i4, i2, false);
                if (zB) {
                    i2++;
                    z2 = true;
                    z7 = true;
                } else if (!z2) {
                    i2++;
                }
            }
            if (i2 < this.c) {
                boolean zB2 = true;
                while (true) {
                    if ((!zB2 && z3) || i4 >= this.b) {
                        break;
                    }
                    zB2 = b(i, i2, i4, true);
                    if (zB2) {
                        i4++;
                        z3 = true;
                        z7 = true;
                    } else if (!z3) {
                        i4++;
                    }
                }
                if (i4 < this.b) {
                    boolean zB3 = true;
                    while (true) {
                        if ((!zB3 && z4) || i < 0) {
                            break;
                        }
                        zB3 = b(i3, i4, i, false);
                        if (zB3) {
                            i--;
                            z4 = true;
                            z7 = true;
                        } else if (!z4) {
                            i--;
                        }
                    }
                    if (i >= 0) {
                        z6 = z7;
                        boolean zB4 = true;
                        while (true) {
                            if ((!zB4 && z5) || i3 < 0) {
                                break;
                            }
                            zB4 = b(i, i2, i3, true);
                            if (zB4) {
                                i3--;
                                z6 = true;
                                z5 = true;
                            } else if (!z5) {
                                i3--;
                            }
                        }
                        if (i3 < 0) {
                        }
                    }
                }
            }
            z = true;
            break;
        }
        if (z) {
            throw f53.getNotFoundInstance();
        }
        int i5 = i2 - i;
        z74 z74VarD = null;
        z74 z74VarD2 = null;
        for (int i6 = 1; z74VarD2 == null && i6 < i5; i6++) {
            z74VarD2 = d(i, i4 - i6, i + i6, i4);
        }
        if (z74VarD2 == null) {
            throw f53.getNotFoundInstance();
        }
        z74 z74VarD3 = null;
        for (int i7 = 1; z74VarD3 == null && i7 < i5; i7++) {
            z74VarD3 = d(i, i3 + i7, i + i7, i3);
        }
        if (z74VarD3 == null) {
            throw f53.getNotFoundInstance();
        }
        z74 z74VarD4 = null;
        for (int i8 = 1; z74VarD4 == null && i8 < i5; i8++) {
            z74VarD4 = d(i2, i3 + i8, i2 - i8, i3);
        }
        if (z74VarD4 == null) {
            throw f53.getNotFoundInstance();
        }
        for (int i9 = 1; z74VarD == null && i9 < i5; i9++) {
            z74VarD = d(i2, i4 - i9, i2 - i9, i4);
        }
        if (z74VarD != null) {
            return a(z74VarD, z74VarD2, z74VarD4, z74VarD3);
        }
        throw f53.getNotFoundInstance();
    }

    public final z74 d(float f, float f2, float f3, float f4) {
        int iC = ys2.c(ys2.a(f, f2, f3, f4));
        float f5 = iC;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < iC; i++) {
            float f8 = i;
            int iC2 = ys2.c((f8 * f6) + f);
            int iC3 = ys2.c((f8 * f7) + f2);
            if (this.a.d(iC2, iC3)) {
                return new z74(iC2, iC3);
            }
        }
        return null;
    }

    public pg5(mq mqVar) {
        this(mqVar, 10, mqVar.j() / 2, mqVar.g() / 2);
    }
}
