package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tk$b extends q35$a {
    public String a;
    public byte[] b;
    public lx3 c;

    @Override // defpackage.q35$a
    public q35 a() {
        String strConcat = this.a == null ? " backendName" : "";
        if (this.c == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new tk(this.a, this.b, this.c, null);
        }
        uk5.a("Missing required properties:".concat(strConcat));
        return null;
    }

    @Override // defpackage.q35$a
    public q35$a b(String str) {
        if (str != null) {
            this.a = str;
            return this;
        }
        lj5.a("Null backendName");
        return null;
    }

    @Override // defpackage.q35$a
    public q35$a c(byte[] bArr) {
        this.b = bArr;
        return this;
    }

    @Override // defpackage.q35$a
    public q35$a d(lx3 lx3Var) {
        if (lx3Var != null) {
            this.c = lx3Var;
            return this;
        }
        lj5.a("Null priority");
        return null;
    }
}
