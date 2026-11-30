package androidx.room;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$a$a implements Runnable {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ d$a b;

    public d$a$a(d$a d_a, String[] strArr) {
        this.b = d_a;
        this.a = strArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.a.d.h(this.a);
    }
}
