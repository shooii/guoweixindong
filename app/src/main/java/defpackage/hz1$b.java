package defpackage;

import android.util.SparseArray;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hz1$b {
    public final g25 a;
    public final boolean b;
    public final boolean c;
    public final pp3 f;
    public byte[] g;
    public int h;
    public int i;
    public long j;
    public boolean k;
    public long l;
    public boolean o;
    public long p;
    public long q;
    public boolean r;
    public boolean s;
    public final SparseArray d = new SparseArray();
    public final SparseArray e = new SparseArray();
    public hz1$b$a m = new hz1$b$a(null);
    public hz1$b$a n = new hz1$b$a(null);

    public hz1$b(g25 g25Var, boolean z, boolean z2) {
        this.a = g25Var;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[128];
        this.g = bArr;
        this.f = new pp3(bArr, 0, 0);
        g();
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0107  */
    /* JADX WARN: Code duplicated, block: B:54:0x010a  */
    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0118  */
    /* JADX WARN: Code duplicated, block: B:60:0x0121  */
    /* JADX WARN: Code duplicated, block: B:63:0x0127  */
    /* JADX WARN: Code duplicated, block: B:66:0x0132  */
    /* JADX WARN: Code duplicated, block: B:76:0x015f  */
    public void a(byte[] bArr, int i, int i2) {
        boolean z;
        boolean z2;
        boolean zE;
        boolean z3;
        int i3;
        int i4;
        int i5;
        int iH;
        int i6;
        int iH2;
        int iF;
        if (this.k) {
            int i7 = i2 - i;
            byte[] bArrCopyOf = this.g;
            int length = bArrCopyOf.length;
            int i8 = this.h;
            if (length < i8 + i7) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, (i8 + i7) * 2);
                this.g = bArrCopyOf;
            }
            System.arraycopy(bArr, i, bArrCopyOf, this.h, i7);
            int i9 = this.h + i7;
            this.h = i9;
            this.f.j(this.g, 0, i9);
            if (this.f.c(8)) {
                this.f.l();
                int iF2 = this.f.f(2);
                this.f.m(5);
                if (this.f.d()) {
                    this.f.i();
                    if (this.f.d()) {
                        int i10 = this.f.i();
                        if (!this.c) {
                            this.k = false;
                            this.n.f(i10);
                            return;
                        }
                        if (this.f.d()) {
                            int i11 = this.f.i();
                            if (this.e.indexOfKey(i11) < 0) {
                                this.k = false;
                                return;
                            }
                            o33$l o33_l = (o33$l) this.e.get(i11);
                            o33$m o33_m = (o33$m) this.d.get(o33_l.b);
                            if (o33_m.k) {
                                if (!this.f.c(2)) {
                                    return;
                                } else {
                                    this.f.m(2);
                                }
                            }
                            if (this.f.c(o33_m.m)) {
                                int iF3 = this.f.f(o33_m.m);
                                if (!o33_m.l) {
                                    if (this.f.c(1)) {
                                        boolean zE2 = this.f.e();
                                        if (!zE2) {
                                            z = zE2;
                                            z2 = false;
                                        } else {
                                            if (!this.f.c(1)) {
                                                return;
                                            }
                                            z = zE2;
                                            z2 = true;
                                            zE = this.f.e();
                                        }
                                        if (this.i == 5) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            i3 = 0;
                                        } else if (!this.f.d()) {
                                            return;
                                        } else {
                                            i3 = this.f.i();
                                        }
                                        i4 = o33_m.n;
                                        if (i4 != 0) {
                                            if (this.f.c(o33_m.o)) {
                                                iF = this.f.f(o33_m.o);
                                                if (o33_l.c || z) {
                                                    i5 = iF;
                                                    iH = 0;
                                                } else {
                                                    if (!this.f.d()) {
                                                        return;
                                                    }
                                                    iH = this.f.h();
                                                    i5 = iF;
                                                    i6 = 0;
                                                }
                                                iH2 = i6;
                                                this.n.e(o33_m, iF2, i10, iF3, i11, z, z2, zE, z3, i3, i5, iH, i6, iH2);
                                                this.k = false;
                                            }
                                            return;
                                        }
                                        if (i4 == 1 || o33_m.p) {
                                            i5 = 0;
                                            iH = 0;
                                        } else {
                                            if (!this.f.d()) {
                                                return;
                                            }
                                            int iH3 = this.f.h();
                                            if (!o33_l.c || z) {
                                                i6 = iH3;
                                                i5 = 0;
                                                iH = 0;
                                                iH2 = 0;
                                            } else {
                                                if (!this.f.d()) {
                                                    return;
                                                }
                                                iH2 = this.f.h();
                                                i6 = iH3;
                                                i5 = 0;
                                                iH = 0;
                                            }
                                        }
                                        this.n.e(o33_m, iF2, i10, iF3, i11, z, z2, zE, z3, i3, i5, iH, i6, iH2);
                                        this.k = false;
                                        i6 = iH;
                                        iH2 = i6;
                                        this.n.e(o33_m, iF2, i10, iF3, i11, z, z2, zE, z3, i3, i5, iH, i6, iH2);
                                        this.k = false;
                                    }
                                    return;
                                }
                                z = false;
                                z2 = false;
                                zE = z2;
                                if (this.i == 5) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    i3 = 0;
                                } else if (!this.f.d()) {
                                    return;
                                } else {
                                    i3 = this.f.i();
                                }
                                i4 = o33_m.n;
                                if (i4 != 0) {
                                    if (i4 == 1) {
                                    }
                                    i5 = 0;
                                    iH = 0;
                                } else {
                                    if (this.f.c(o33_m.o)) {
                                        return;
                                    }
                                    iF = this.f.f(o33_m.o);
                                    if (o33_l.c) {
                                    }
                                    i5 = iF;
                                    iH = 0;
                                }
                                i6 = iH;
                                iH2 = i6;
                                this.n.e(o33_m, iF2, i10, iF3, i11, z, z2, zE, z3, i3, i5, iH, i6, iH2);
                                this.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean b(long j, int i, boolean z) {
        if (this.i == 9 || (this.c && hz1$b$a.a(this.n, this.m))) {
            if (z && this.o) {
                d(i + ((int) (j - this.j)));
            }
            this.p = this.j;
            this.q = this.l;
            this.r = false;
            this.o = true;
        }
        h();
        this.i = 24;
        return this.r;
    }

    public boolean c() {
        return this.c;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d(int i) {
        long j = this.q;
        if (j != -9223372036854775807L) {
            long j2 = this.j;
            long j3 = this.p;
            if (j2 == j3) {
                return;
            }
            int i2 = (int) (j2 - j3);
            this.a.b(j, this.r ? 1 : 0, i2, i, null);
        }
    }

    public void e(o33$l o33_l) {
        this.e.append(o33_l.a, o33_l);
    }

    public void f(o33$m o33_m) {
        this.d.append(o33_m.d, o33_m);
    }

    public void g() {
        this.k = false;
        this.o = false;
        this.n.b();
    }

    public final void h() {
        boolean zD = this.b ? this.n.d() : this.s;
        boolean z = this.r;
        int i = this.i;
        boolean z2 = true;
        if (i != 5 && (!zD || i != 1)) {
            z2 = false;
        }
        this.r = z | z2;
    }

    public void i(long j, int i, long j2, boolean z) {
        this.i = i;
        this.l = j2;
        this.j = j;
        this.s = z;
        if (!this.b || i != 1) {
            if (!this.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        hz1$b$a hz1_b_a = this.m;
        this.m = this.n;
        this.n = hz1_b_a;
        hz1_b_a.b();
        this.h = 0;
        this.k = true;
    }
}
