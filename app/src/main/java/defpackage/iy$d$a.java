package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class iy$d$a extends i1 {
    public final /* synthetic */ iy$d h;

    public iy$d$a(iy$d iy_d) {
        this.h = iy_d;
    }

    @Override // defpackage.i1
    public String l() {
        iy$a iy_a = (iy$a) this.h.a.get();
        if (iy_a == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + iy_a.a + "]";
    }
}
