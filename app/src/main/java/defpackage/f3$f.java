package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f3$f extends d3 {
    public final /* synthetic */ f3 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ x2 c;

    public f3$f(f3 f3Var, String str, x2 x2Var) {
        this.a = f3Var;
        this.b = str;
        this.c = x2Var;
    }

    @Override // defpackage.d3
    public void b(Object obj, u2 u2Var) throws Exception {
        Object obj2 = f3.b(this.a).get(this.b);
        x2 x2Var = this.c;
        if (obj2 == null) {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + x2Var + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
        int iIntValue = ((Number) obj2).intValue();
        f3.c(this.a).add(this.b);
        try {
            this.a.i(iIntValue, this.c, obj, u2Var);
        } catch (Exception e) {
            f3.c(this.a).remove(this.b);
            throw e;
        }
    }

    @Override // defpackage.d3
    public void c() {
        this.a.o(this.b);
    }
}
