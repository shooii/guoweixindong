package defpackage;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$a0 extends dr2$m {
    private final ReferenceQueue<Object> queueForKeys;

    public dr2$a0(dr2 dr2Var, int i) {
        super(dr2Var, i);
        this.queueForKeys = new ReferenceQueue<>();
    }

    public static /* synthetic */ ReferenceQueue access$1200(dr2$a0 dr2_a0) {
        return dr2_a0.queueForKeys;
    }

    @Override // defpackage.dr2$m
    public /* bridge */ /* synthetic */ dr2$i castForTesting(dr2$i dr2_i) {
        return castForTesting(dr2_i);
    }

    @Override // defpackage.dr2$m
    public ReferenceQueue<Object> getKeyReferenceQueueForTesting() {
        return this.queueForKeys;
    }

    @Override // defpackage.dr2$m
    public void maybeClearReferenceQueues() {
        clearReferenceQueue(this.queueForKeys);
    }

    @Override // defpackage.dr2$m
    public void maybeDrainReferenceQueues() {
        drainKeyReferenceQueue(this.queueForKeys);
    }

    @Override // defpackage.dr2$m
    public /* bridge */ /* synthetic */ dr2$m self() {
        return self();
    }

    @Override // defpackage.dr2$m
    public dr2$z castForTesting(dr2$i dr2_i) {
        return (dr2$z) dr2_i;
    }

    @Override // defpackage.dr2$m
    public dr2$a0 self() {
        return this;
    }
}
