package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class qe7 implements Runnable {
    public final /* synthetic */ se7 a;
    public final /* synthetic */ w67 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ bu6 e;

    public /* synthetic */ qe7(se7 se7Var, w67 w67Var, Object obj, long j, bu6 bu6Var) {
        this.a = se7Var;
        this.b = w67Var;
        this.c = obj;
        this.d = j;
        this.e = bu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.h(this.b, this.c, this.d, this.e);
    }
}
