package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nj$b extends sy1$a {
    public String a;
    public String b;
    public String c;
    public String d;

    @Override // defpackage.sy1$a
    public sy1 a() {
        String strConcat = this.a == null ? " glVersion" : "";
        if (this.b == null) {
            strConcat = strConcat.concat(" eglVersion");
        }
        if (this.c == null) {
            strConcat = strConcat.concat(" glExtensions");
        }
        if (this.d == null) {
            strConcat = strConcat.concat(" eglExtensions");
        }
        if (strConcat.isEmpty()) {
            return new nj(this.a, this.b, this.c, this.d, null);
        }
        uk5.a("Missing required properties:".concat(strConcat));
        return null;
    }

    @Override // defpackage.sy1$a
    public sy1$a b(String str) {
        if (str != null) {
            this.d = str;
            return this;
        }
        lj5.a("Null eglExtensions");
        return null;
    }

    @Override // defpackage.sy1$a
    public sy1$a c(String str) {
        if (str != null) {
            this.b = str;
            return this;
        }
        lj5.a("Null eglVersion");
        return null;
    }

    @Override // defpackage.sy1$a
    public sy1$a d(String str) {
        if (str != null) {
            this.c = str;
            return this;
        }
        lj5.a("Null glExtensions");
        return null;
    }

    @Override // defpackage.sy1$a
    public sy1$a e(String str) {
        if (str != null) {
            this.a = str;
            return this;
        }
        lj5.a("Null glVersion");
        return null;
    }
}
