package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ef2$d extends ef2$a {
    public final String a;

    public ef2$d(String str) {
        this.a = str;
    }

    @Override // defpackage.ef2$a
    public boolean a(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.a.equals(obj.toString());
    }
}
