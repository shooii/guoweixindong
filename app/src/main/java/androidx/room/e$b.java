package androidx.room;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$b implements Runnable {
    public final /* synthetic */ e a;

    public e$b(e eVar) {
        this.a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zG = this.a.g();
        if (this.a.q.compareAndSet(false, true) && zG) {
            this.a.p().execute(this.a.t);
        }
    }
}
