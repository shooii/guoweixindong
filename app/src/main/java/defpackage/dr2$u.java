package defpackage;

import java.lang.ref.ReferenceQueue;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$u extends dr2$m {
    private final ReferenceQueue<Object> queueForValues;

    public dr2$u(dr2 dr2Var, int i) {
        super(dr2Var, i);
        this.queueForValues = new ReferenceQueue<>();
    }

    public static /* synthetic */ ReferenceQueue access$500(dr2$u dr2_u) {
        return dr2_u.queueForValues;
    }

    @Override // defpackage.dr2$m
    @CheckForNull
    public /* bridge */ /* synthetic */ dr2$i castForTesting(@CheckForNull dr2$i dr2_i) {
        return castForTesting(dr2_i);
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
        clearReferenceQueue(this.queueForValues);
    }

    @Override // defpackage.dr2$m
    public void maybeDrainReferenceQueues() {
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
        dr2$t dr2_tCastForTesting = castForTesting(dr2_i);
        dr2$e0 dr2_e0D = dr2$t.d(dr2_tCastForTesting);
        dr2$t.e(dr2_tCastForTesting, dr2_e0);
        dr2_e0D.clear();
    }

    @Override // defpackage.dr2$m
    @CheckForNull
    public dr2$t castForTesting(@CheckForNull dr2$i dr2_i) {
        return (dr2$t) dr2_i;
    }

    @Override // defpackage.dr2$m
    public dr2$u self() {
        return this;
    }
}
