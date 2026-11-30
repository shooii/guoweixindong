package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$a implements Runnable {
    public final /* synthetic */ l a;

    public l$a(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        synchronized (this.a.a) {
            obj = this.a.f;
            this.a.f = l.k;
        }
        this.a.n(obj);
    }
}
