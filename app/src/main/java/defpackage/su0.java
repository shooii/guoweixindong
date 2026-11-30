package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class su0 implements eq4$a {
    @Override // defpackage.eq4$a
    public boolean a(zr1 zr1Var) {
        String str = zr1Var.o;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // defpackage.eq4$a
    public eq4 b(zr1 zr1Var) {
        String str = zr1Var.o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new g51(zr1Var.r);
                case "application/pgs":
                    return new hs3();
                case "application/x-mp4-vtt":
                    return new o23();
                case "text/vtt":
                    return new lg5();
                case "application/x-quicktime-tx3g":
                    return new t45(zr1Var.r);
                case "text/x-ssa":
                    return new am4(zr1Var.r);
                case "application/vobsub":
                    return new fd5(zr1Var.r);
                case "application/x-subrip":
                    return new lp4();
                case "application/ttml+xml":
                    return new l45();
            }
        }
        b.a("Unsupported MIME type: ", str);
        return null;
    }

    @Override // defpackage.eq4$a
    public int c(zr1 zr1Var) {
        String str = zr1Var.o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        b.a("Unsupported MIME type: ", str);
        return 0;
    }
}
