package defpackage;

import android.util.SparseArray;
import com.bluetrum.devicemanager.cmd.Command;
import com.google.common.collect.p;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nw0 implements i45$c {
    public final int a;
    public final List b;

    public nw0(int i) {
        this(i, p.of());
    }

    @Override // defpackage.i45$c
    public SparseArray a() {
        return new SparseArray();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0059  */
    @Override // defpackage.i45$c
    public i45 b(int i, i45$b i45_b) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new gs3(new p23(i45_b.b, i45_b.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new gs3(new u52("video/mp2t"));
            }
            if (i == 27) {
                if (f(4)) {
                    return null;
                }
                return new gs3(new hz1(c(i45_b), f(1), f(8), "video/mp2t"));
            }
            if (i == 36) {
                return new gs3(new iz1(c(i45_b), "video/mp2t"));
            }
            if (i == 45) {
                return new gs3(new r23("video/mp2t"));
            }
            if (i == 89) {
                return new gs3(new h51(i45_b.d, "video/mp2t"));
            }
            if (i == 172) {
                return new gs3(new u1(i45_b.b, i45_b.a(), "video/mp2t"));
            }
            if (i == 257) {
                return new wd4(new wp3("application/vnd.dvb.ait", "video/mp2t"));
            }
            if (i != 138) {
                if (i == 139) {
                    return new gs3(new m41(i45_b.b, i45_b.a(), 5408, "video/mp2t"));
                }
                switch (i) {
                    case 15:
                        if (f(2)) {
                            return null;
                        }
                        return new gs3(new s3(false, i45_b.b, i45_b.a(), "video/mp2t"));
                    case 16:
                        return new gs3(new gz1(d(i45_b), "video/mp2t"));
                    case 17:
                        if (f(2)) {
                            return null;
                        }
                        return new gs3(new hj2(i45_b.b, i45_b.a(), "video/mp2t"));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case 129:
                                return new gs3(new q1(i45_b.b, i45_b.a(), "video/mp2t"));
                            case 130:
                                if (!f(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case 134:
                                        if (f(16)) {
                                            return null;
                                        }
                                        return new wd4(new wp3("application/x-scte35", "video/mp2t"));
                                    case 135:
                                        return new gs3(new q1(i45_b.b, i45_b.a(), "video/mp2t"));
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new gs3(new m41(i45_b.b, i45_b.a(), 4096, "video/mp2t"));
        }
        return new gs3(new fz1(d(i45_b), "video/mp2t"));
    }

    public final fe4 c(i45$b i45_b) {
        return new fe4(e(i45_b), "video/mp2t");
    }

    public final p75 d(i45$b i45_b) {
        return new p75(e(i45_b), "video/mp2t");
    }

    public final List e(i45$b i45_b) {
        String str;
        int i;
        if (f(32)) {
            return this.b;
        }
        op3 op3Var = new op3(i45_b.e);
        List arrayList = this.b;
        while (op3Var.a() > 0) {
            int iQ = op3Var.Q();
            int iG = op3Var.g() + op3Var.Q();
            if (iQ == 134) {
                arrayList = new ArrayList();
                int iQ2 = op3Var.Q() & 31;
                for (int i2 = 0; i2 < iQ2; i2++) {
                    String strN = op3Var.N(3);
                    int iQ3 = op3Var.Q();
                    boolean z = (iQ3 & 128) != 0;
                    if (z) {
                        i = iQ3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bQ = (byte) op3Var.Q();
                    op3Var.g0(1);
                    arrayList.add(new zr1$b().y0(str).n0(strN).Q(i).k0(z ? zc0.h((bQ & Command.COMMAND_GESTURE_SPECIFIC_SCENE) != 0) : null).P());
                }
            }
            op3Var.f0(iG);
        }
        return arrayList;
    }

    public final boolean f(int i) {
        return (this.a & i) != 0;
    }

    public nw0(int i, List list) {
        this.a = i;
        this.b = list;
    }
}
