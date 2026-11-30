package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class yj2 {
    public static int a(wp4 wp4Var, long j) {
        if (j == -9223372036854775807L) {
            return 0;
        }
        int iA = wp4Var.a(j);
        if (iA == -1) {
            iA = wp4Var.d();
        }
        return (iA <= 0 || wp4Var.c(iA + (-1)) != j) ? iA : iA - 1;
    }

    public static void b(wp4 wp4Var, int i, wj0 wj0Var) {
        long jC = wp4Var.c(i);
        List listB = wp4Var.b(jC);
        if (listB.isEmpty()) {
            return;
        }
        if (i == wp4Var.d() - 1) {
            mq5.a();
            return;
        }
        long jC2 = wp4Var.c(i + 1) - wp4Var.c(i);
        if (jC2 > 0) {
            wj0Var.accept(new dm0(listB, jC, jC2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    public static void c(wp4 wp4Var, eq4$b eq4_b, wj0 wj0Var) {
        boolean z;
        int iA = a(wp4Var, eq4_b.a);
        if (eq4_b.a == -9223372036854775807L || iA >= wp4Var.d()) {
            z = false;
        } else {
            List listB = wp4Var.b(eq4_b.a);
            long jC = wp4Var.c(iA);
            if (listB.isEmpty()) {
                z = false;
            } else {
                long j = eq4_b.a;
                if (j < jC) {
                    wj0Var.accept(new dm0(listB, j, jC - j));
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        for (int i = iA; i < wp4Var.d(); i++) {
            b(wp4Var, i, wj0Var);
        }
        if (eq4_b.b) {
            if (z) {
                iA--;
            }
            for (int i2 = 0; i2 < iA; i2++) {
                b(wp4Var, i2, wj0Var);
            }
            if (z) {
                wj0Var.accept(new dm0(wp4Var.b(eq4_b.a), wp4Var.c(iA), eq4_b.a - wp4Var.c(iA)));
            }
        }
    }
}
