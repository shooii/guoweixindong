package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class by2$a implements by2 {
    @Override // defpackage.by2
    public boolean a(zr1 zr1Var) {
        String str = zr1Var.o;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // defpackage.by2
    public ay2 b(zr1 zr1Var) {
        String str = zr1Var.o;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new wc();
                case "application/x-icy":
                    return new n52();
                case "application/id3":
                    return new r52();
                case "application/x-emsg":
                    return new s91();
                case "application/x-scte35":
                    return new sl4();
            }
        }
        b.a("Attempted to create decoder for unsupported MIME type: ", str);
        return null;
    }
}
