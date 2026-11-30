package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a9 extends eg2 {
    public final eg2[] o;

    /* JADX WARN: Multi-variable type inference failed */
    public a9(ie2 ie2Var, eg2 eg2Var) {
        eg2 eg2VarN;
        super(ie2Var);
        vd2 jSONArray = ie2Var.getJSONArray("allOf");
        if (jSONArray == null || jSONArray.isEmpty()) {
            he2.a("allOf not found");
            throw null;
        }
        this.o = new eg2[jSONArray.size()];
        int i = 0;
        eg2$b eg2_b = null;
        while (i < this.o.length) {
            E e = jSONArray.get(i);
            if (e instanceof Boolean) {
                eg2VarN = ((Boolean) e).booleanValue() ? ja.o : ja.p;
            } else {
                ie2 ie2Var2 = (ie2) e;
                if (!ie2Var2.containsKey("type") && eg2_b != null) {
                    switch (a9$a.a[eg2_b.ordinal()]) {
                        case 1:
                            eg2VarN = new mo4(ie2Var2);
                            break;
                        case 2:
                            eg2VarN = new da2(ie2Var2);
                            break;
                        case 3:
                            eg2VarN = new t53(ie2Var2);
                            break;
                        case 4:
                            eg2VarN = new ot(ie2Var2);
                            break;
                        case 5:
                            eg2VarN = new sd(ie2Var2, null);
                            break;
                        case 6:
                            eg2VarN = new kd3(ie2Var2);
                            break;
                        default:
                            eg2VarN = null;
                            break;
                    }
                } else {
                    eg2VarN = null;
                }
                if (eg2VarN == null) {
                    eg2VarN = eg2.n(ie2Var2, eg2Var);
                }
            }
            eg2$b eg2_bK = eg2VarN.k();
            this.o[i] = eg2VarN;
            i++;
            eg2_b = eg2_bK;
        }
    }

    @Override // defpackage.eg2
    public eg2$b k() {
        return eg2$b.AllOf;
    }

    @Override // defpackage.eg2
    public h85 z(Object obj) {
        for (eg2 eg2Var : this.o) {
            h85 h85VarZ = eg2Var.z(obj);
            if (!h85VarZ.b()) {
                return h85VarZ;
            }
        }
        return eg2.e;
    }

    public a9(eg2[] eg2VarArr) {
        super(null, null);
        this.o = eg2VarArr;
    }
}
