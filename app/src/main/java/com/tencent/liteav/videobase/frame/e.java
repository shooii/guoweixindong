package com.tencent.liteav.videobase.frame;

import com.tencent.liteav.videobase.utils.OpenGlUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class e extends a<d> {
    private static final AtomicInteger a = new AtomicInteger();

    @Override // com.tencent.liteav.videobase.frame.a
    public final /* synthetic */ i a(g gVar, a$a a_a) {
        e$c e_c = (e$c) a_a;
        e$a e_a = new e$a(gVar, e_c.a, e_c.b, (byte) 0);
        e_a.a = OpenGlUtils.createTexture(e_a.b, e_a.c, 6408, 6408);
        a.incrementAndGet();
        return e_a;
    }

    @Override // com.tencent.liteav.videobase.frame.a
    public final /* synthetic */ a$a b(i iVar) {
        d dVar = (d) iVar;
        return new e$c(dVar.b(), dVar.c());
    }

    @Override // com.tencent.liteav.videobase.frame.a
    public final void b() {
        super.b();
    }

    public final d a(int i, int i2) {
        d dVar = (d) super.a(new e$c(i, i2));
        dVar.e();
        return dVar;
    }

    @Override // com.tencent.liteav.videobase.frame.a
    public final void a() {
        super.a();
    }

    @Override // com.tencent.liteav.videobase.frame.a
    public final /* synthetic */ void a(i iVar) {
        e$a e_a = (e$a) ((d) iVar);
        OpenGlUtils.deleteTexture(e_a.a);
        e_a.a = -1;
        a.getAndDecrement();
    }
}
