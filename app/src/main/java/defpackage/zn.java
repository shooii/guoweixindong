package defpackage;

import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class zn {
    public final Queue a = b85.e(20);

    public abstract ov3 a();

    public ov3 b() {
        ov3 ov3Var = (ov3) this.a.poll();
        return ov3Var == null ? a() : ov3Var;
    }

    public void c(ov3 ov3Var) {
        if (this.a.size() < 20) {
            this.a.offer(ov3Var);
        }
    }
}
