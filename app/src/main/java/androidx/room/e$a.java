package androidx.room;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$a implements Runnable {
    public final /* synthetic */ e a;

    public e$a(e eVar) {
        this.a = eVar;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x003b */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        if (this.a.s.compareAndSet(false, true)) {
            this.a.l.getInvalidationTracker().b(this.a.p);
        }
        do {
            if (this.a.r.compareAndSet(false, true)) {
                Object objCall = null;
                z = false;
                while (this.a.q.compareAndSet(true, false)) {
                    try {
                        objCall = this.a.n.call();
                        z = true;
                    } catch (Exception e) {
                        throw new RuntimeException("Exception while computing database live data.", e);
                    }
                }
                if (z) {
                    e.o(this.a, objCall);
                }
                this.a.r.set(false);
            } else {
                z = false;
            }
            if (!z) {
                return;
            }
        } while (this.a.q.get());
    }
}
