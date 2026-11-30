package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ax5 implements gx5 {
    public final CountDownLatch a = new CountDownLatch(1);

    public /* synthetic */ ax5(sw5 sw5Var) {
    }

    public final void a() throws InterruptedException {
        this.a.await();
    }

    @Override // defpackage.ql3
    public final void onCanceled() {
        this.a.countDown();
    }

    @Override // defpackage.xl3
    public final void onFailure(Exception exc) {
        this.a.countDown();
    }

    @Override // defpackage.km3
    public final void onSuccess(Object obj) {
        this.a.countDown();
    }
}
