package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pj2$b implements oj2 {
    public final String a;

    public pj2$b(String str) {
        this.a = str;
    }

    @Override // defpackage.oj2
    public String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof pj2$b) {
            return this.a.equals(((pj2$b) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "StringHeaderFactory{value='" + this.a + "'}";
    }
}
