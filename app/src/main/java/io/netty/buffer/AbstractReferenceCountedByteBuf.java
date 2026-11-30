package io.netty.buffer;

import io.netty.util.ReferenceCounted;
import io.netty.util.internal.ReferenceCountUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class AbstractReferenceCountedByteBuf extends AbstractByteBuf {
    private volatile int refCnt;
    private static final long REFCNT_FIELD_OFFSET = ReferenceCountUpdater.getUnsafeOffset(AbstractReferenceCountedByteBuf.class, "refCnt");
    private static final AtomicIntegerFieldUpdater<AbstractReferenceCountedByteBuf> AIF_UPDATER = AtomicIntegerFieldUpdater.newUpdater(AbstractReferenceCountedByteBuf.class, "refCnt");
    private static final ReferenceCountUpdater<AbstractReferenceCountedByteBuf> updater = new AbstractReferenceCountedByteBuf$1();

    public AbstractReferenceCountedByteBuf(int i) {
        super(i);
        updater.setInitialValue(this);
    }

    public static /* synthetic */ AtomicIntegerFieldUpdater access$000() {
        return AIF_UPDATER;
    }

    public static /* synthetic */ long access$100() {
        return REFCNT_FIELD_OFFSET;
    }

    private boolean handleRelease(boolean z) {
        if (z) {
            deallocate();
        }
        return z;
    }

    public abstract void deallocate();

    public boolean isAccessible() {
        return updater.isLiveNonVolatile(this);
    }

    public int refCnt() {
        return updater.refCnt(this);
    }

    public boolean release() {
        return handleRelease(updater.release(this));
    }

    public final void resetRefCnt() {
        updater.resetRefCnt(this);
    }

    public ByteBuf retain() {
        return updater.retain(this);
    }

    public final void setRefCnt(int i) {
        updater.setRefCnt(this, i);
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m2touch() {
        return touch();
    }

    public ByteBuf touch(Object obj) {
        return this;
    }

    public ByteBuf touch() {
        return this;
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m3touch(Object obj) {
        return touch(obj);
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m1retain(int i) {
        return retain(i);
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m0retain() {
        return retain();
    }

    public boolean release(int i) {
        return handleRelease(updater.release(this, i));
    }

    public ByteBuf retain(int i) {
        return updater.retain(this, i);
    }
}
