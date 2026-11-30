package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class rt {
    public final mq a;
    public final z74 b;
    public final z74 c;
    public final z74 d;
    public final z74 e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public rt(mq mqVar, z74 z74Var, z74 z74Var2, z74 z74Var3, z74 z74Var4) throws f53 {
        boolean z = z74Var == null || z74Var2 == null;
        boolean z2 = z74Var3 == null || z74Var4 == null;
        if (z && z2) {
            throw f53.getNotFoundInstance();
        }
        if (z) {
            z74Var = new z74(0.0f, z74Var3.d());
            z74Var2 = new z74(0.0f, z74Var4.d());
        } else if (z2) {
            z74Var3 = new z74(mqVar.j() - 1, z74Var.d());
            z74Var4 = new z74(mqVar.j() - 1, z74Var2.d());
        }
        this.a = mqVar;
        this.b = z74Var;
        this.c = z74Var2;
        this.d = z74Var3;
        this.e = z74Var4;
        this.f = (int) Math.min(z74Var.c(), z74Var2.c());
        this.g = (int) Math.max(z74Var3.c(), z74Var4.c());
        this.h = (int) Math.min(z74Var.d(), z74Var3.d());
        this.i = (int) Math.max(z74Var2.d(), z74Var4.d());
    }

    public static rt j(rt rtVar, rt rtVar2) {
        if (rtVar == null) {
            return rtVar2;
        }
        return rtVar2 == null ? rtVar : new rt(rtVar.a, rtVar.b, rtVar.c, rtVar2.d, rtVar2.e);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    public rt a(int i, int i2, boolean z) {
        z74 z74Var;
        z74 z74Var2;
        z74 z74Var3;
        z74 z74Var4;
        z74 z74Var5;
        int iD;
        z74 z74Var6;
        z74 z74Var7 = this.b;
        z74 z74Var8 = this.c;
        z74 z74Var9 = this.d;
        z74 z74Var10 = this.e;
        if (i > 0) {
            z74 z74Var11 = z ? z74Var7 : z74Var9;
            int iD2 = ((int) z74Var11.d()) - i;
            if (iD2 < 0) {
                iD2 = 0;
            }
            z74 z74Var12 = new z74(z74Var11.c(), iD2);
            if (z) {
                z74Var = z74Var12;
            } else {
                z74Var2 = z74Var12;
                z74Var = z74Var7;
            }
            if (i2 > 0) {
                if (z) {
                    z74Var5 = this.c;
                } else {
                    z74Var5 = this.e;
                }
                iD = ((int) z74Var5.d()) + i2;
                if (iD >= this.a.g()) {
                    iD = this.a.g() - 1;
                }
                z74Var6 = new z74(z74Var5.c(), iD);
                if (z) {
                    z74Var3 = z74Var6;
                } else {
                    z74Var4 = z74Var6;
                    z74Var3 = z74Var8;
                }
                return new rt(this.a, z74Var, z74Var3, z74Var2, z74Var4);
            }
            z74Var3 = z74Var8;
            z74Var4 = z74Var10;
            return new rt(this.a, z74Var, z74Var3, z74Var2, z74Var4);
        }
        z74Var = z74Var7;
        z74Var2 = z74Var9;
        if (i2 > 0) {
            if (z) {
                z74Var5 = this.c;
            } else {
                z74Var5 = this.e;
            }
            iD = ((int) z74Var5.d()) + i2;
            if (iD >= this.a.g()) {
                iD = this.a.g() - 1;
            }
            z74Var6 = new z74(z74Var5.c(), iD);
            if (z) {
                z74Var3 = z74Var6;
            } else {
                z74Var4 = z74Var6;
                z74Var3 = z74Var8;
            }
            return new rt(this.a, z74Var, z74Var3, z74Var2, z74Var4);
        }
        z74Var3 = z74Var8;
        z74Var4 = z74Var10;
        return new rt(this.a, z74Var, z74Var3, z74Var2, z74Var4);
    }

    public z74 b() {
        return this.c;
    }

    public z74 c() {
        return this.e;
    }

    public int d() {
        return this.g;
    }

    public int e() {
        return this.i;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.h;
    }

    public z74 h() {
        return this.b;
    }

    public z74 i() {
        return this.d;
    }

    public rt(rt rtVar) {
        this.a = rtVar.a;
        this.b = rtVar.b;
        this.c = rtVar.c;
        this.d = rtVar.d;
        this.e = rtVar.e;
        this.f = rtVar.f;
        this.g = rtVar.g;
        this.h = rtVar.h;
        this.i = rtVar.i;
    }
}
