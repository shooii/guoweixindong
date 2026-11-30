package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class us5 implements rl3 {
    public final ny1 a;
    public final int b;
    public final za c;
    public final long d;
    public final long e;

    public us5(ny1 ny1Var, int i, za zaVar, long j, long j2, String str, String str2) {
        this.a = ny1Var;
        this.b = i;
        this.c = zaVar;
        this.d = j;
        this.e = j2;
    }

    public static us5 b(ny1 ny1Var, int i, za zaVar) {
        boolean zD;
        if (!ny1Var.d()) {
            return null;
        }
        a94 a94VarA = z84.b().a();
        if (a94VarA == null) {
            zD = true;
        } else {
            if (!a94VarA.c()) {
                return null;
            }
            zD = a94VarA.d();
            gs5 gs5VarS = ny1Var.s(zaVar);
            if (gs5VarS != null) {
                if (!(gs5VarS.u() instanceof xn)) {
                    return null;
                }
                xn xnVar = (xn) gs5VarS.u();
                if (xnVar.F() && !xnVar.isConnecting()) {
                    ji0 ji0VarC = c(gs5VarS, xnVar, i);
                    if (ji0VarC == null) {
                        return null;
                    }
                    gs5VarS.F();
                    zD = ji0VarC.e();
                }
            }
        }
        return new us5(ny1Var, i, zaVar, zD ? System.currentTimeMillis() : 0L, zD ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    public static ji0 c(gs5 gs5Var, xn xnVar, int i) {
        int[] iArrB;
        int[] iArrC;
        ji0 ji0VarD = xnVar.D();
        if (ji0VarD == null || !ji0VarD.d() || ((iArrB = ji0VarD.b()) != null ? !xd.a(iArrB, i) : !((iArrC = ji0VarD.c()) == null || !xd.a(iArrC, i))) || gs5Var.s() >= ji0VarD.a()) {
            return null;
        }
        return ji0VarD;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009a A[PHI: r9
  0x009a: PHI (r9v3 int) = (r9v0 int), (r9v2 int) binds: [B:38:0x0098, B:44:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.rl3
    public final void a(kw4 kw4Var) {
        gs5 gs5VarS;
        int iE;
        int i;
        int i2;
        int iA;
        long j;
        long j2;
        if (this.a.d()) {
            a94 a94VarA = z84.b().a();
            if ((a94VarA == null || a94VarA.c()) && (gs5VarS = this.a.s(this.c)) != null && (gs5VarS.u() instanceof xn)) {
                xn xnVar = (xn) gs5VarS.u();
                int i3 = 0;
                boolean zD = this.d > 0;
                int iV = xnVar.v();
                int iC = 100;
                if (a94VarA != null) {
                    zD &= a94VarA.d();
                    int iA2 = a94VarA.a();
                    int iB = a94VarA.b();
                    iE = a94VarA.e();
                    if (xnVar.F() && !xnVar.isConnecting()) {
                        ji0 ji0VarC = c(gs5VarS, xnVar, this.b);
                        if (ji0VarC == null) {
                            return;
                        }
                        boolean z = ji0VarC.e() && this.d > 0;
                        iB = ji0VarC.a();
                        zD = z;
                    }
                    i2 = iA2;
                    i = iB;
                } else {
                    iE = 0;
                    i = 100;
                    i2 = 5000;
                }
                ny1 ny1Var = this.a;
                int iElapsedRealtime = -1;
                if (kw4Var.l()) {
                    iA = 0;
                } else if (kw4Var.j()) {
                    i3 = iC;
                    iA = -1;
                } else {
                    Exception excH = kw4Var.h();
                    if (excH instanceof va) {
                        Status status = ((va) excH).getStatus();
                        iC = status.c();
                        hi0 hi0VarA = status.a();
                        if (hi0VarA == null) {
                            i3 = iC;
                            iA = -1;
                        } else {
                            iA = hi0VarA.a();
                            i3 = iC;
                        }
                    } else {
                        i3 = 101;
                        iA = -1;
                    }
                }
                if (zD) {
                    long j3 = this.d;
                    long j4 = this.e;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                    j2 = jCurrentTimeMillis;
                    j = j3;
                } else {
                    j = 0;
                    j2 = 0;
                }
                ny1Var.A(new ty2(this.b, i3, iA, j, j2, null, null, iV, iElapsedRealtime), iE, i2, i);
            }
        }
    }
}
