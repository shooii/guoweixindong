package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class t54$b$a implements Runnable {
    public final /* synthetic */ yj0 a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ t54$b c;

    public t54$b$a(t54$b t54_b, yj0 yj0Var, Object obj) {
        this.c = t54_b;
        this.a = yj0Var;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.accept(this.b);
    }
}
