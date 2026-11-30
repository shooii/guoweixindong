package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ci$a implements Runnable {
    public final /* synthetic */ ci a;

    public ci$a(ci ciVar) {
        this.a = ciVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ci ciVar = this.a;
        ciVar.f.execute(ciVar.l);
    }
}
