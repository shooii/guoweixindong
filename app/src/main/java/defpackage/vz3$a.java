package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vz3$a implements gi3$a {
    public final yj0 a;

    public vz3$a(yj0 yj0Var) {
        this.a = yj0Var;
    }

    @Override // defpackage.gi3$a
    public void a(Object obj) {
        this.a.accept(obj);
    }

    @Override // defpackage.gi3$a
    public void onError(Throwable th) {
        wn2.d("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
    }
}
