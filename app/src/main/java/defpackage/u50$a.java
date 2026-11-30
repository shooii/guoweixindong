package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class u50$a implements d84 {
    public final /* synthetic */ long d;
    public final /* synthetic */ u50 e;

    public u50$a(u50 u50Var, long j) {
        this.e = u50Var;
        this.d = j;
    }

    @Override // defpackage.d84
    public long a() {
        return this.d;
    }

    @Override // defpackage.d84
    public d84$c b(d84$b d84_b) {
        return d84_b.getStatus() == 1 ? d84$c.d : d84$c.e;
    }
}
