package io.netty.util;

import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReferenceCountUtil$ReleasingTask implements Runnable {
    private final int decrement;
    private final ReferenceCounted obj;

    public ReferenceCountUtil$ReleasingTask(ReferenceCounted referenceCounted, int i) {
        this.obj = referenceCounted;
        this.decrement = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.obj.release(this.decrement)) {
                ReferenceCountUtil.access$000().debug("Released: {}", this);
            } else {
                ReferenceCountUtil.access$000().warn("Non-zero refCnt: {}", this);
            }
        } catch (Exception e) {
            ReferenceCountUtil.access$000().warn("Failed to release an object: {}", this.obj, e);
        }
    }

    public String toString() {
        return StringUtil.simpleClassName(this.obj) + ".release(" + this.decrement + ") refCnt: " + this.obj.refCnt();
    }
}
