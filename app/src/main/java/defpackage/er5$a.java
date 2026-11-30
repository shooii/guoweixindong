package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class er5$a {
    public String a;
    public String b;
    public String c;
    public String d;
    public boolean e = true;
    public String f = "standard";
    public String[] g = null;

    public er5$a(String str, String str2, String str3) {
        this.a = str2;
        this.b = str2;
        this.d = str3;
        this.c = str;
    }

    public static /* synthetic */ String a(er5$a er5_a) {
        return er5_a.a;
    }

    public static /* synthetic */ String e(er5$a er5_a) {
        return er5_a.b;
    }

    public static /* synthetic */ String f(er5$a er5_a) {
        return er5_a.c;
    }

    public static /* synthetic */ String g(er5$a er5_a) {
        return er5_a.d;
    }

    public static /* synthetic */ boolean h(er5$a er5_a) {
        return er5_a.e;
    }

    public static /* synthetic */ String i(er5$a er5_a) {
        return er5_a.f;
    }

    public static /* synthetic */ String[] j(er5$a er5_a) {
        return er5_a.g;
    }

    public final er5$a b(String str) {
        this.b = str;
        return this;
    }

    public final er5$a c(String[] strArr) {
        if (strArr != null) {
            this.g = (String[]) strArr.clone();
        }
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sq5 */
    public final er5 d() throws sq5 {
        if (this.g != null) {
            return new er5(this, (byte) 0);
        }
        throw new sq5("sdk packages is null");
    }
}
