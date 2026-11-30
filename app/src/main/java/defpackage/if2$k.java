package defpackage;

import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$k extends if2 {
    public static final if2$k b = new if2$k();
    public Random a;

    /* JADX WARN: Code duplicated, block: B:53:0x00a7  */
    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        Object objE2;
        oe2$a oe2_a2 = oe2_a.b;
        if (oe2_a2 != null && (oe2_a2.h || ((oe2_a2.c instanceof if2$b) && oe2_a.d == null))) {
            c(oe2_a);
            return;
        }
        if (xf2Var.A0()) {
            vd2 vd2Var = new vd2();
            int iQ2 = xf2Var.Q2();
            for (int i = 0; i < iQ2; i++) {
                vd2Var.add(xf2Var.w1());
            }
            Random random = this.a;
            if (random == null) {
                random = new Random();
                this.a = random;
            }
            oe2_a.g = vd2Var.get(Math.abs(random.nextInt()) % vd2Var.size());
            oe2_a.h = true;
            return;
        }
        vd2 vd2Var2 = new vd2();
        xf2Var.N0();
        while (true) {
            char c = xf2Var.d;
            if (c != 26) {
                if (c == ']') {
                    xf2Var.N0();
                } else {
                    if (c == '\"' || c == '\'') {
                        objE2 = xf2Var.E2();
                    } else if (c == '+') {
                        xf2Var.x2();
                        objE2 = xf2Var.i0();
                    } else if (c == '[') {
                        objE2 = xf2Var.x1();
                    } else if (c == 'f') {
                        objE2 = Boolean.valueOf(xf2Var.F1());
                    } else if (c == 'n') {
                        xf2Var.u2();
                        objE2 = null;
                    } else if (c == 't') {
                        objE2 = Boolean.valueOf(xf2Var.F1());
                    } else if (c != '{') {
                        if (c != '-' && c != '.') {
                            switch (c) {
                                case '0':
                                case '1':
                                case '2':
                                case '3':
                                case '4':
                                case '5':
                                case '6':
                                case '7':
                                case '8':
                                case '9':
                                    break;
                                default:
                                    ne2.a("TODO : ", xf2Var.d);
                                    return;
                            }
                        }
                        xf2Var.x2();
                        objE2 = xf2Var.i0();
                    } else {
                        objE2 = xf2Var.y2();
                    }
                    vd2Var2.add(objE2);
                }
            }
        }
        Random random2 = this.a;
        if (random2 == null) {
            random2 = new Random();
            this.a = random2;
        }
        oe2_a.g = vd2Var2.get(Math.abs(random2.nextInt()) % vd2Var2.size());
        oe2_a.h = true;
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.isEmpty()) {
                return;
            }
            Random random = this.a;
            if (random == null) {
                random = new Random();
                this.a = random;
            }
            oe2_a.g = list.get(Math.abs(random.nextInt()) % list.size());
            oe2_a.h = true;
            return;
        }
        if (!(obj instanceof Object[])) {
            he2.a("TODO");
            return;
        }
        Object[] objArr = (Object[]) obj;
        if (objArr.length == 0) {
            return;
        }
        Random random2 = this.a;
        if (random2 == null) {
            random2 = new Random();
            this.a = random2;
        }
        oe2_a.g = objArr[random2.nextInt() % objArr.length];
        oe2_a.h = true;
    }
}
