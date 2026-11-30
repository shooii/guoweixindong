package io.netty.handler.ssl;

import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ReferenceCounted;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ReferenceCountedOpenSslContext$1 extends AbstractReferenceCounted {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ ReferenceCountedOpenSslContext this$0;

    public ReferenceCountedOpenSslContext$1(ReferenceCountedOpenSslContext referenceCountedOpenSslContext) {
        this.this$0 = referenceCountedOpenSslContext;
    }

    @Override // io.netty.util.AbstractReferenceCounted
    public void deallocate() {
        ReferenceCountedOpenSslContext.access$100(this.this$0);
        if (ReferenceCountedOpenSslContext.access$000(this.this$0) != null) {
            ReferenceCountedOpenSslContext.access$000(this.this$0).close(this.this$0);
        }
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public ReferenceCounted touch(Object obj) {
        if (ReferenceCountedOpenSslContext.access$000(this.this$0) != null) {
            ReferenceCountedOpenSslContext.access$000(this.this$0).record(obj);
        }
        return this.this$0;
    }
}
