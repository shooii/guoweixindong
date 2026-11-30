package io.netty.handler.ssl;

import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ReferenceCounted;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ReferenceCountedOpenSslEngine$1 extends AbstractReferenceCounted {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ ReferenceCountedOpenSslEngine this$0;

    public ReferenceCountedOpenSslEngine$1(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        this.this$0 = referenceCountedOpenSslEngine;
    }

    @Override // io.netty.util.AbstractReferenceCounted
    public void deallocate() {
        this.this$0.shutdown();
        if (ReferenceCountedOpenSslEngine.access$000(this.this$0) != null) {
            ReferenceCountedOpenSslEngine.access$000(this.this$0).close(this.this$0);
        }
        ReferenceCountedOpenSslEngine.access$100(this.this$0).release();
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public ReferenceCounted touch(Object obj) {
        if (ReferenceCountedOpenSslEngine.access$000(this.this$0) != null) {
            ReferenceCountedOpenSslEngine.access$000(this.this$0).record(obj);
        }
        return this.this$0;
    }
}
