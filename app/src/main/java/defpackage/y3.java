package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class y3 implements op1 {
    private static final ThreadLocal<ig2> writerLocal = new ThreadLocal<>();

    public void writeAfter(ig2 ig2Var, Object obj) {
        ThreadLocal<ig2> threadLocal = writerLocal;
        ig2 ig2Var2 = threadLocal.get();
        threadLocal.set(ig2Var);
        writeAfter(obj);
        threadLocal.set(ig2Var2);
    }

    public abstract void writeAfter(Object obj);

    public final void writeKeyValue(String str, Object obj) {
        ig2 ig2Var = writerLocal.get();
        boolean zB = ig2Var.b(obj);
        ig2Var.B1(str);
        ig2Var.S0();
        ig2Var.J0(obj);
        if (zB) {
            return;
        }
        ig2Var.x0(obj);
    }
}
