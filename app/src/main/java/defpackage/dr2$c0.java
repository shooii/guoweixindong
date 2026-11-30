package defpackage;

import java.lang.ref.ReferenceQueue;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$c0 extends dr2$m {
    private final ReferenceQueue<Object> queueForKeys;
    private final ReferenceQueue<Object> queueForValues;

    public dr2$c0(dr2 dr2Var, int i) {
        super(dr2Var, i);
        this.queueForKeys = new ReferenceQueue<>();
        this.queueForValues = new ReferenceQueue<>();
    }

    public static /* synthetic */ ReferenceQueue access$1500(dr2$c0 dr2_c0) {
        return dr2_c0.queueForValues;
    }

    public static /* synthetic */ ReferenceQueue access$1600(dr2$c0 dr2_c0) {
        return dr2_c0.queueForKeys;
    }

    @Override // defpackage.dr2$m
    @CheckForNull
    public /* bridge */ /* synthetic */ dr2$i castForTesting(@CheckForNull dr2$i dr2_i) {
        return castForTesting(dr2_i);
    }

    @Override // defpackage.dr2$m
    public ReferenceQueue<Object> getKeyReferenceQueueForTesting() {
        return this.queueForKeys;
    }

    @Override // defpackage.dr2$m
    public ReferenceQueue<Object> getValueReferenceQueueForTesting() {
        return this.queueForValues;
    }

    @Override // defpackage.dr2$m
    public dr2$e0 getWeakValueReferenceForTesting(dr2$i dr2_i) {
        return castForTesting(dr2_i).a();
    }

    @Override // defpackage.dr2$m
    public void maybeClearReferenceQueues() {
        clearReferenceQueue(this.queueForKeys);
    }

    @Override // defpackage.dr2$m
    public void maybeDrainReferenceQueues() {
        drainKeyReferenceQueue(this.queueForKeys);
        drainValueReferenceQueue(this.queueForValues);
    }

    @Override // defpackage.dr2$m
    public dr2$e0 newWeakValueReferenceForTesting(dr2$i dr2_i, Object obj) {
        return new dr2$f0(this.queueForValues, obj, castForTesting(dr2_i));
    }

    @Override // defpackage.dr2$m
    public /* bridge */ /* synthetic */ dr2$m self() {
        return self();
    }

    @Override // defpackage.dr2$m
    public void setWeakValueReferenceForTesting(dr2$i dr2_i, dr2$e0 dr2_e0) {
        dr2$b0 dr2_b0CastForTesting = castForTesting(dr2_i);
        dr2$e0 dr2_e0D = dr2$b0.d(dr2_b0CastForTesting);
        dr2$b0.e(dr2_b0CastForTesting, dr2_e0);
        dr2_e0D.clear();
    }

    @Override // defpackage.dr2$m
    @CheckForNull
    public dr2$b0 castForTesting(@CheckForNull dr2$i dr2_i) {
        return (dr2$b0) dr2_i;
    }

    @Override // defpackage.dr2$m
    public dr2$c0 self() {
        return this;
    }
}
