package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vi$b extends hm$a {
    public Iterable a;
    public byte[] b;

    @Override // defpackage.hm$a
    public hm a() {
        String str = this.a == null ? " events" : "";
        if (str.isEmpty()) {
            return new vi(this.a, this.b, null);
        }
        uk5.a("Missing required properties:".concat(str));
        return null;
    }

    @Override // defpackage.hm$a
    public hm$a b(Iterable iterable) {
        if (iterable != null) {
            this.a = iterable;
            return this;
        }
        lj5.a("Null events");
        return null;
    }

    @Override // defpackage.hm$a
    public hm$a c(byte[] bArr) {
        this.b = bArr;
        return this;
    }
}
