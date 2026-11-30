package com.tencent.liteav.videobase.frame;

import com.tencent.liteav.videobase.utils.ConsumerChainTimestamp;
import com.tencent.liteav.videobase.utils.ProducerChainTimestamp;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class e$a extends d {
    int a;
    final int b;
    final int c;
    private FrameMetaData d;
    private ProducerChainTimestamp e;
    private ConsumerChainTimestamp f;

    private e$a(g<d> gVar, int i, int i2) {
        super(gVar);
        this.a = -1;
        this.b = i;
        this.c = i2;
    }

    @Override // com.tencent.liteav.videobase.frame.d
    public final PixelFrame a(Object obj) {
        e$b e_b = new e$b(this, obj, (byte) 0);
        e_b.retain();
        return e_b;
    }

    @Override // com.tencent.liteav.videobase.frame.d
    public final int b() {
        return this.b;
    }

    @Override // com.tencent.liteav.videobase.frame.d
    public final int c() {
        return this.c;
    }

    @Override // com.tencent.liteav.videobase.frame.d
    public final FrameMetaData d() {
        return this.d;
    }

    @Override // com.tencent.liteav.videobase.frame.d
    public final void e() {
        this.d = null;
        this.e = null;
        this.f = null;
    }

    @Override // com.tencent.liteav.videobase.frame.i
    public final void release() {
        super.release();
    }

    @Override // com.tencent.liteav.videobase.frame.d
    public final int a() {
        return this.a;
    }

    public /* synthetic */ e$a(g gVar, int i, int i2, byte b) {
        this(gVar, i, i2);
    }
}
