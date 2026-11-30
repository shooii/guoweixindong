package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class xo3 implements ua0 {
    public final Class a;
    public final String b;

    public xo3(Class cls, String str) {
        cls.getClass();
        str.getClass();
        this.a = cls;
        this.b = str;
    }

    @Override // defpackage.ua0
    public Class b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof xo3) && nc2.a(b(), ((xo3) obj).b());
    }

    public int hashCode() {
        return b().hashCode();
    }

    public String toString() {
        return b() + " (Kotlin reflection is not available)";
    }
}
