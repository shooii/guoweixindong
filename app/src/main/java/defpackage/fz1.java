package defpackage;

import android.util.Pair;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fz1 implements x61 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public g25 b;
    public final p75 c;
    public final String d;
    public final op3 e;
    public final n33 f;
    public final boolean[] g;
    public final fz1$a h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public fz1(p75 p75Var, String str) {
        this.c = p75Var;
        this.d = str;
        this.g = new boolean[4];
        this.h = new fz1$a(128);
        if (p75Var != null) {
            this.f = new n33(178, 128);
            this.e = new op3();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x007c  */
    /* JADX WARN: Code duplicated, block: B:18:0x008b  */
    /* JADX WARN: Code duplicated, block: B:20:0x009c  */
    public static Pair b(fz1$a fz1_a, String str, String str2) {
        float f;
        int i;
        float f2;
        int i2;
        long j;
        double[] dArr;
        double d;
        int i3;
        int i4;
        byte[] bArrCopyOf = Arrays.copyOf(fz1_a.d, fz1_a.b);
        int i5 = bArrCopyOf[4] & Command.INFO_MAX_PACKET_SIZE;
        byte b = bArrCopyOf[5];
        int i6 = (i5 << 4) | ((b & Command.INFO_MAX_PACKET_SIZE) >> 4);
        int i7 = ((b & 15) << 8) | (bArrCopyOf[6] & Command.INFO_MAX_PACKET_SIZE);
        int i8 = (bArrCopyOf[7] & 240) >> 4;
        if (i8 == 2) {
            f = i7 * 4;
            i = i6 * 3;
        } else {
            if (i8 != 3) {
                if (i8 != 4) {
                    f2 = 1.0f;
                } else {
                    f = i7 * 121;
                    i = i6 * 100;
                }
                zr1 zr1VarP = new zr1$b().j0(str).W(str2).y0("video/mpeg2").D0(i6).h0(i7).u0(f2).k0(Collections.singletonList(bArrCopyOf)).P();
                i2 = (bArrCopyOf[7] & 15) - 1;
                if (i2 >= 0) {
                    dArr = r;
                    if (i2 < dArr.length) {
                        d = dArr[i2];
                        byte b2 = bArrCopyOf[fz1_a.c + 9];
                        i3 = (b2 & 96) >> 5;
                        i4 = b2 & Command.INFO_BASS_ENGINE_VALUE;
                        if (i3 != i4) {
                            d *= (((double) i3) + 1.0d) / ((double) (i4 + 1));
                        }
                        j = (long) (1000000.0d / d);
                    } else {
                        j = 0;
                    }
                } else {
                    j = 0;
                }
                return Pair.create(zr1VarP, Long.valueOf(j));
            }
            f = i7 * 16;
            i = i6 * 9;
        }
        f2 = f / i;
        zr1 zr1VarP2 = new zr1$b().j0(str).W(str2).y0("video/mpeg2").D0(i6).h0(i7).u0(f2).k0(Collections.singletonList(bArrCopyOf)).P();
        i2 = (bArrCopyOf[7] & 15) - 1;
        if (i2 >= 0) {
            dArr = r;
            if (i2 < dArr.length) {
                d = dArr[i2];
                byte b3 = bArrCopyOf[fz1_a.c + 9];
                i3 = (b3 & 96) >> 5;
                i4 = b3 & Command.INFO_BASS_ENGINE_VALUE;
                if (i3 != i4) {
                    d *= (((double) i3) + 1.0d) / ((double) (i4 + 1));
                }
                j = (long) (1000000.0d / d);
            } else {
                j = 0;
            }
        } else {
            j = 0;
        }
        return Pair.create(zr1VarP2, Long.valueOf(j));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0114  */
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
    @Override // defpackage.x61
    public void a(op3 op3Var) {
        boolean z;
        int i;
        fw3.n(this.b);
        int iG = op3Var.g();
        int iJ = op3Var.j();
        byte[] bArrF = op3Var.f();
        this.i += (long) op3Var.a();
        this.b.a(op3Var, op3Var.a());
        while (true) {
            int iE = o33.e(bArrF, iG, iJ, this.g);
            if (iE == iJ) {
                break;
            }
            int i2 = iE + 3;
            int i3 = op3Var.f()[i2] & Command.INFO_MAX_PACKET_SIZE;
            int i4 = iE - iG;
            if (!this.k) {
                if (i4 > 0) {
                    this.h.a(bArrF, iG, iE);
                }
                if (this.h.b(i3, i4 < 0 ? -i4 : 0)) {
                    Pair pairB = b(this.h, (String) fw3.n(this.a), this.d);
                    this.b.g((zr1) pairB.first);
                    this.l = ((Long) pairB.second).longValue();
                    this.k = true;
                }
            }
            n33 n33Var = this.f;
            if (n33Var != null) {
                if (i4 > 0) {
                    n33Var.a(bArrF, iG, iE);
                    i = 0;
                } else {
                    i = -i4;
                }
                if (this.f.b(i)) {
                    n33 n33Var2 = this.f;
                    ((op3) f85.h(this.e)).d0(this.f.d, o33.M(n33Var2.d, n33Var2.e));
                    ((p75) f85.h(this.c)).b(this.o, this.e);
                }
                if (i3 == 178 && op3Var.f()[iE + 2] == 1) {
                    this.f.e(i3);
                }
            }
            if (i3 == 0 || i3 == 179) {
                int i5 = iJ - iE;
                if (this.q && this.k) {
                    long j = this.o;
                    if (j != -9223372036854775807L) {
                        this.b.b(j, this.p ? 1 : 0, ((int) (this.i - this.n)) - i5, i5, null);
                    }
                }
                if (!this.j || this.q) {
                    this.n = this.i - ((long) i5);
                    long j2 = this.m;
                    if (j2 == -9223372036854775807L) {
                        long j3 = this.o;
                        j2 = j3 != -9223372036854775807L ? j3 + this.l : -9223372036854775807L;
                    }
                    this.o = j2;
                    this.p = false;
                    this.m = -9223372036854775807L;
                    z = true;
                    this.j = true;
                } else {
                    z = true;
                }
                this.q = i3 == 0 ? z : false;
            } else {
                if (i3 == 184) {
                    this.p = true;
                }
                iJ = iJ;
            }
            iJ = iJ;
            iG = i2;
        }
        if (!this.k) {
            this.h.a(bArrF, iG, iJ);
        }
        n33 n33Var3 = this.f;
        if (n33Var3 != null) {
            n33Var3.a(bArrF, iG, iJ);
        }
    }

    @Override // defpackage.x61
    public void c() {
        o33.c(this.g);
        this.h.c();
        n33 n33Var = this.f;
        if (n33Var != null) {
            n33Var.d();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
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
    @Override // defpackage.x61
    public void d(boolean z) {
        fw3.n(this.b);
        if (z) {
            boolean z2 = this.p;
            this.b.b(this.o, z2 ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        i45_d.a();
        this.a = i45_d.b();
        this.b = pd1Var.q(i45_d.c(), 2);
        p75 p75Var = this.c;
        if (p75Var != null) {
            p75Var.c(pd1Var, i45_d);
        }
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        this.m = j;
    }

    public fz1(String str) {
        this(null, str);
    }
}
