package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lh$e implements xh$a {
    public final /* synthetic */ lh a;

    public lh$e(lh lhVar) {
        this.a = lhVar;
    }

    public static /* synthetic */ void e(long j, kg$a kg_a) {
        kg_a.a(j);
    }

    @Override // defpackage.xh$a
    public void a(long j) {
        lh.t(this.a).k(new ph(j));
    }

    @Override // defpackage.xh$a
    public void b(long j) {
        nn2.h("AudioTrackAudioOutput", "Ignoring impossibly large audio latency: " + j);
    }

    @Override // defpackage.xh$a
    public void c(long j, long j2, long j3, long j4) {
        String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + lh.s(this.a);
        if (vh.l) {
            throw new lh$c(str, null);
        }
        nn2.h("AudioTrackAudioOutput", str);
    }

    @Override // defpackage.xh$a
    public void d(long j, long j2, long j3, long j4) {
        String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + lh.s(this.a);
        if (vh.l) {
            throw new lh$c(str, null);
        }
        nn2.h("AudioTrackAudioOutput", str);
    }

    public /* synthetic */ lh$e(lh lhVar, lh$a lh_a) {
        this(lhVar);
    }
}
