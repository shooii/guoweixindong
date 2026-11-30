package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class la extends eg2 {
    public final eg2[] o;

    /* JADX WARN: Multi-variable type inference failed */
    public la(ie2 ie2Var, eg2 eg2Var) {
        super(ie2Var);
        vd2 jSONArray = ie2Var.getJSONArray("anyOf");
        if (jSONArray == null || jSONArray.isEmpty()) {
            he2.a("anyOf not found");
            throw null;
        }
        this.o = new eg2[jSONArray.size()];
        for (int i = 0; i < this.o.length; i++) {
            E e = jSONArray.get(i);
            boolean z = e instanceof Boolean;
            eg2[] eg2VarArr = this.o;
            if (z) {
                eg2VarArr[i] = ((Boolean) e).booleanValue() ? ja.o : ja.p;
            } else {
                eg2VarArr[i] = eg2.n((ie2) e, eg2Var);
            }
        }
    }

    @Override // defpackage.eg2
    public eg2$b k() {
        return eg2$b.AnyOf;
    }

    @Override // defpackage.eg2
    public h85 z(Object obj) {
        for (eg2 eg2Var : this.o) {
            h85 h85VarZ = eg2Var.z(obj);
            h85 h85Var = eg2.e;
            if (h85VarZ == h85Var) {
                return h85Var;
            }
        }
        return eg2.g;
    }

    public la(eg2[] eg2VarArr) {
        super(null, null);
        this.o = eg2VarArr;
    }
}
