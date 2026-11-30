package defpackage;

import com.google.common.collect.p;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bn4 implements fl {
    public final zr1 a;

    public bn4(zr1 zr1Var) {
        this.a = zr1Var;
    }

    public static String a(int i) {
        switch (i) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    public static String b(int i) {
        if (i == 1) {
            return "audio/raw";
        }
        if (i == 85) {
            return "audio/mpeg";
        }
        if (i == 255) {
            return "audio/mp4a-latm";
        }
        if (i == 8192) {
            return "audio/ac3";
        }
        if (i != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    public static fl c(op3 op3Var) {
        op3Var.g0(4);
        int iD = op3Var.D();
        int iD2 = op3Var.D();
        op3Var.g0(4);
        int iD3 = op3Var.D();
        String strA = a(iD3);
        if (strA != null) {
            zr1$b zr1_b = new zr1$b();
            zr1_b.D0(iD).h0(iD2).y0(strA);
            return new bn4(zr1_b.P());
        }
        nn2.h("StreamFormatChunk", "Ignoring track with unsupported compression " + iD3);
        return null;
    }

    public static fl d(int i, op3 op3Var) {
        if (i == 2) {
            return c(op3Var);
        }
        if (i == 1) {
            return e(op3Var);
        }
        nn2.h("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + f85.r0(i));
        return null;
    }

    public static fl e(op3 op3Var) {
        int I = op3Var.I();
        String strB = b(I);
        if (strB == null) {
            nn2.h("StreamFormatChunk", "Ignoring track with unsupported format tag " + I);
            return null;
        }
        int I2 = op3Var.I();
        int iD = op3Var.D();
        op3Var.g0(6);
        int iF0 = f85.f0(op3Var.I());
        int I3 = op3Var.a() > 0 ? op3Var.I() : 0;
        zr1$b zr1_b = new zr1$b();
        zr1_b.y0(strB).T(I2).z0(iD);
        if (strB.equals("audio/raw") && iF0 != 0) {
            zr1_b.s0(iF0);
        }
        if (strB.equals("audio/mp4a-latm") && I3 > 0) {
            byte[] bArr = new byte[I3];
            op3Var.u(bArr, 0, I3);
            zr1_b.k0(p.of(bArr));
        }
        return new bn4(zr1_b.P());
    }

    @Override // defpackage.fl
    public int getType() {
        return 1718776947;
    }
}
