package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class za {
    public final int a;
    public final pa b;
    public final pa$d c;
    public final String d;

    public za(pa paVar, pa$d pa_d, String str) {
        this.b = paVar;
        this.c = pa_d;
        this.d = str;
        this.a = bi3.b(paVar, pa_d, str);
    }

    public static za a(pa paVar, pa$d pa_d, String str) {
        return new za(paVar, pa_d, str);
    }

    public final String b() {
        return this.b.b();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof za)) {
            return false;
        }
        za zaVar = (za) obj;
        return bi3.a(this.b, zaVar.b) && bi3.a(this.c, zaVar.c) && bi3.a(this.d, zaVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
