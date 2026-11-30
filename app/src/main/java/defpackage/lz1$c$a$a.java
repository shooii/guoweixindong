package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lz1$c$a$a implements Runnable {
    public final /* synthetic */ lz1$c$a a;

    public lz1$c$a$a(lz1$c$a lz1_c_a) {
        this.a = lz1_c_a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.c.a.getAndSet(null) != null) {
            lz1$c$a lz1_c_a = this.a;
            lz1_c_a.a.removeCallbacks(lz1_c_a.c);
        }
    }
}
