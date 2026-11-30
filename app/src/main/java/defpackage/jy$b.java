package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jy$b implements Runnable {
    public final /* synthetic */ vr1$c a;
    public final /* synthetic */ int b;
    public final /* synthetic */ jy c;

    public jy$b(jy jyVar, vr1$c vr1_c, int i) {
        this.c = jyVar;
        this.a = vr1_c;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.a(this.b);
    }
}
