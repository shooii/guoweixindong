package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pa {
    public final pa$a a;
    public final pa$g b;
    public final String c;

    public pa(String str, pa$a pa_a, pa$g pa_g) {
        ew3.l(pa_a, "Cannot construct an Api with a null ClientBuilder");
        ew3.l(pa_g, "Cannot construct an Api with a null ClientKey");
        this.c = str;
        this.a = pa_a;
        this.b = pa_g;
    }

    public final pa$a a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }
}
