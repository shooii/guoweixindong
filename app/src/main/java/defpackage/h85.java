package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h85 {
    public final boolean a;
    public final String b;
    public final Object[] c;
    public final h85 d;
    public String e;

    public h85(h85 h85Var, String str, Object... objArr) {
        this.a = false;
        this.b = str;
        this.c = objArr;
        this.d = h85Var;
        if (objArr.length == 0) {
            this.e = str;
        }
    }

    public String a() {
        String str;
        String str2 = this.e;
        if (str2 == null && (str = this.b) != null) {
            Object[] objArr = this.c;
            if (objArr.length > 0) {
                str2 = String.format(str, objArr);
                if (this.d != null) {
                    str2 = str2 + "; " + this.d.a();
                }
                this.e = str2;
            }
        }
        return str2;
    }

    public boolean b() {
        return this.a;
    }

    public h85(boolean z, String str, Object... objArr) {
        this.a = z;
        this.b = str;
        this.c = objArr;
        this.d = null;
        if (objArr.length == 0) {
            this.e = str;
        }
    }
}
