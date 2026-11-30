package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class y21 {
    public abstract rn$b a(Object obj, Object obj2);

    public abstract Object b(Object obj);

    public abstract void c(Object obj, Object obj2, ev1 ev1Var);

    public final void d(rn rnVar, Object obj) {
        rnVar.getClass();
        Object objB = b(obj);
        if (objB == null) {
            uk5.a("Please set an adapter to the view pager (1 or 2) or the recycler before initializing the dots indicator");
            return;
        }
        c(obj, objB, new y21$a(rnVar));
        rnVar.setPager(a(obj, objB));
        rnVar.m();
    }
}
