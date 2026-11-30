package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum vj5 {
    MIUI(fr5.t("IeGlhb21p")),
    Flyme(fr5.t("IbWVpenU")),
    RH(fr5.t("IaHVhd2Vp")),
    ColorOS(fr5.t("Ib3Bwbw")),
    FuntouchOS(fr5.t("Idml2bw")),
    SmartisanOS(fr5.t("Mc21hcnRpc2Fu")),
    AmigoOS(fr5.t("IYW1pZ28")),
    EUI(fr5.t("IbGV0dg")),
    Sense(fr5.t("EaHRj")),
    LG(fr5.t("EbGdl")),
    Google(fr5.t("IZ29vZ2xl")),
    NubiaUI(fr5.t("IbnViaWE")),
    Other("");

    private String n;
    private int o;
    private String p;
    private String q;
    private String r = Build.MANUFACTURER;

    vj5(String str) {
        this.n = str;
    }

    public final String a() {
        return this.n;
    }

    public final String b() {
        return this.p;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "ROM{name='" + name() + "',versionCode=" + this.o + ", versionName='" + this.q + "',ma=" + this.n + "',manufacturer=" + this.r + "'}";
    }

    public final void a(int i) {
        this.o = i;
    }

    public final void b(String str) {
        this.q = str;
    }

    public final void a(String str) {
        this.p = str;
    }
}
