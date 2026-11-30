package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ac0$a implements Runnable {
    public final /* synthetic */ zc4 a;
    public final /* synthetic */ ac0 b;

    public ac0$a(ac0 ac0Var, zc4 zc4Var) {
        this.b = ac0Var;
        this.a = zc4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                this.b.a.a();
                throw null;
            } catch (InterruptedException e) {
                aa4.b(e, "Error while processing client operation queue", new Object[0]);
            }
        }
    }
}
