package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rm3 extends eg2 {
    public final eg2[] o;

    /* JADX WARN: Multi-variable type inference failed */
    public rm3(ie2 ie2Var, eg2 eg2Var) {
        super(ie2Var);
        vd2 jSONArray = ie2Var.getJSONArray("oneOf");
        if (jSONArray == null || jSONArray.isEmpty()) {
            he2.a("oneOf not found");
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
        return eg2$b.OneOf;
    }

    @Override // defpackage.eg2
    public h85 z(Object obj) {
        int i = 0;
        for (eg2 eg2Var : this.o) {
            if (eg2Var.z(obj).b() && (i = i + 1) > 1) {
                return eg2.h;
            }
        }
        return i != 1 ? eg2.h : eg2.e;
    }

    public rm3(eg2[] eg2VarArr) {
        super(null, null);
        this.o = eg2VarArr;
    }
}
