package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ot extends eg2 {
    public ot(ie2 ie2Var) {
        super(ie2Var);
    }

    @Override // defpackage.eg2
    public eg2$b k() {
        return eg2$b.Boolean;
    }

    @Override // defpackage.eg2
    public ie2 s() {
        return ie2.of("type", (Object) "boolean");
    }

    @Override // defpackage.eg2
    public h85 z(Object obj) {
        if (obj == null) {
            return eg2.f;
        }
        return obj instanceof Boolean ? eg2.e : new h85(false, "expect type %s, but %s", eg2$b.Boolean, obj.getClass());
    }
}
