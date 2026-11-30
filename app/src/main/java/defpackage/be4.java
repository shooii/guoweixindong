package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class be4 {
    public static final wl4 d = wl4.d(':');
    public static final wl4 e = wl4.d('*');
    public final List a = new ArrayList();
    public int b = 0;
    public int c;

    public static int b(String str) throws rp3 {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw rp3.createForMalformedContainer("Invalid SEF name", null);
        }
    }

    public static mj4 f(op3 op3Var, int i) throws rp3 {
        ArrayList arrayList = new ArrayList();
        List listG = e.g(op3Var.N(i));
        for (int i2 = 0; i2 < listG.size(); i2++) {
            List listG2 = d.g((CharSequence) listG.get(i2));
            if (listG2.size() != 3) {
                throw rp3.createForMalformedContainer(null, null);
            }
            try {
                arrayList.add(new mj4$a(Long.parseLong((String) listG2.get(0)), Long.parseLong((String) listG2.get(1)), 1 << (Integer.parseInt((String) listG2.get(2)) - 1)));
            } catch (NumberFormatException e2) {
                throw rp3.createForMalformedContainer(null, e2);
            }
        }
        return new mj4(arrayList);
    }

    public final void a(od1 od1Var, xv3 xv3Var) {
        op3 op3Var = new op3(8);
        od1Var.readFully(op3Var.f(), 0, 8);
        this.c = op3Var.D() + 8;
        if (op3Var.z() != 1397048916) {
            xv3Var.a = 0L;
        } else {
            xv3Var.a = od1Var.getPosition() - ((long) (this.c - 12));
            this.b = 2;
        }
    }

    public int c(od1 od1Var, xv3 xv3Var, List list) throws rp3 {
        int i = this.b;
        long j = 0;
        if (i == 0) {
            long jC = od1Var.c();
            if (jC != -1 && jC >= 8) {
                j = jC - 8;
            }
            xv3Var.a = j;
            this.b = 1;
        } else if (i == 1) {
            a(od1Var, xv3Var);
        } else if (i == 2) {
            d(od1Var, xv3Var);
        } else {
            if (i != 3) {
                mq5.a();
                return 0;
            }
            e(od1Var, list);
            xv3Var.a = 0L;
        }
        return 1;
    }

    public final void d(od1 od1Var, xv3 xv3Var) {
        long jC = od1Var.c();
        int i = this.c - 20;
        op3 op3Var = new op3(i);
        od1Var.readFully(op3Var.f(), 0, i);
        for (int i2 = 0; i2 < i / 12; i2++) {
            op3Var.g0(2);
            short sF = op3Var.F();
            if (sF == 2192 || sF == 2816 || sF == 2817 || sF == 2819 || sF == 2820) {
                this.a.add(new be4$a(sF, (jC - ((long) this.c)) - ((long) op3Var.D()), op3Var.D()));
            } else {
                op3Var.g0(8);
            }
        }
        if (this.a.isEmpty()) {
            xv3Var.a = 0L;
        } else {
            this.b = 3;
            xv3Var.a = ((be4$a) this.a.get(0)).b;
        }
    }

    public final void e(od1 od1Var, List list) throws rp3 {
        long position = od1Var.getPosition();
        int iC = (int) ((od1Var.c() - od1Var.getPosition()) - ((long) this.c));
        op3 op3Var = new op3(iC);
        od1Var.readFully(op3Var.f(), 0, iC);
        for (int i = 0; i < this.a.size(); i++) {
            be4$a be4_a = (be4$a) this.a.get(i);
            op3Var.f0((int) (be4_a.b - position));
            op3Var.g0(4);
            int iD = op3Var.D();
            int iB = b(op3Var.N(iD));
            int i2 = be4_a.c - (iD + 8);
            if (iB == 2192) {
                list.add(f(op3Var, i2));
            } else if (iB != 2816 && iB != 2817 && iB != 2819 && iB != 2820) {
                mq5.a();
                return;
            }
        }
    }

    public void g() {
        this.a.clear();
        this.b = 0;
    }
}
