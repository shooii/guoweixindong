package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fh extends qv4 {
    public static final int[] e = {5512, 11025, 22050, 44100};
    public boolean b;
    public boolean c;
    public int d;

    public fh(g25 g25Var) {
        super(g25Var);
    }

    @Override // defpackage.qv4
    public boolean b(op3 op3Var) throws qv4$a {
        if (this.b) {
            op3Var.g0(1);
        } else {
            int iQ = op3Var.Q();
            int i = (iQ >> 4) & 15;
            this.d = i;
            if (i == 2) {
                this.a.g(new zr1$b().W("video/x-flv").y0("audio/mpeg").T(1).z0(e[(iQ >> 2) & 3]).P());
                this.c = true;
            } else if (i == 7 || i == 8) {
                this.a.g(new zr1$b().W("video/x-flv").y0(i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").T(1).z0(8000).P());
                this.c = true;
            } else if (i != 10) {
                throw new qv4$a("Audio format not supported: " + this.d);
            }
            this.b = true;
        }
        return true;
    }

    @Override // defpackage.qv4
    public boolean c(op3 op3Var, long j) {
        if (this.d == 2) {
            int iA = op3Var.a();
            this.a.a(op3Var, iA);
            this.a.b(j, 1, iA, 0, null);
            return true;
        }
        int iQ = op3Var.Q();
        if (iQ != 0 || this.c) {
            if (this.d == 10 && iQ != 1) {
                return false;
            }
            int iA2 = op3Var.a();
            this.a.a(op3Var, iA2);
            this.a.b(j, 1, iA2, 0, null);
            return true;
        }
        int iA3 = op3Var.a();
        byte[] bArr = new byte[iA3];
        op3Var.u(bArr, 0, iA3);
        c0$b c0_bE = c0.e(bArr);
        this.a.g(new zr1$b().W("video/x-flv").y0("audio/mp4a-latm").U(c0_bE.c).T(c0_bE.b).z0(c0_bE.a).k0(Collections.singletonList(bArr)).P());
        this.c = true;
        return false;
    }
}
