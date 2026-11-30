package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class uq5$a extends km5 {
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public uq5$a(String str, String str2, String str3, String str4) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    @Override // defpackage.km5
    public final void a() {
        uq5$e uq5_e = (uq5$e) uq5.T().get(this.b);
        if (uq5_e == null) {
            return;
        }
        uq5$b uq5_b = uq5_e.c;
        uq5$c uq5_cC = uq5.c(uq5.g, uq5_e.a, uq5_e.b, this.c, this.d, this.e);
        if (uq5_cC == null || uq5_b == null) {
            return;
        }
        uq5_b.a(uq5_cC);
    }
}
