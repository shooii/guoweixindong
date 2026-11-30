package defpackage;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bb0$c$a implements bb0$b {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ zc4 b;
    public final /* synthetic */ ExecutorService c;

    public bb0$c$a(ExecutorService executorService, zc4 zc4Var, ExecutorService executorService2) {
        this.a = executorService;
        this.b = zc4Var;
        this.c = executorService2;
    }

    @Override // defpackage.bb0$b
    public void a() {
        this.a.shutdown();
        this.b.b();
        this.c.shutdown();
    }
}
