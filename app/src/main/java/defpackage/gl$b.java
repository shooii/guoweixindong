package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gl$b implements xd4 {
    public final long a;
    public final /* synthetic */ gl b;

    public gl$b(gl glVar, long j) {
        this.b = glVar;
        this.a = j;
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        xd4$a xd4_aI = gl.g(this.b)[0].i(j);
        for (int i = 1; i < gl.g(this.b).length; i++) {
            xd4$a xd4_aI2 = gl.g(this.b)[i].i(j);
            if (xd4_aI2.a.b < xd4_aI.a.b) {
                xd4_aI = xd4_aI2;
            }
        }
        return xd4_aI;
    }

    @Override // defpackage.xd4
    public boolean e() {
        return true;
    }

    @Override // defpackage.xd4
    public long h() {
        return this.a;
    }
}
