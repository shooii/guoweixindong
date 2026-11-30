package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u50$b implements e84 {
    public final d84 d;

    public u50$b(long j) {
        this.d = new u50(j);
    }

    @Override // defpackage.d84
    public long a() {
        return this.d.a();
    }

    @Override // defpackage.d84
    public d84$c b(d84$b d84_b) {
        if (this.d.b(d84_b).d()) {
            return d84$c.e;
        }
        Throwable thA = d84_b.a();
        if (thA instanceof t60$b) {
            wn2.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
            if (((t60$b) thA).getAvailableCameraCount() > 0) {
                return d84$c.g;
            }
        }
        return d84$c.d;
    }

    @Override // defpackage.e84
    public d84 c(long j) {
        return new u50$b(j);
    }
}
