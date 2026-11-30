package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class vk5$b implements Callable {
    public final /* synthetic */ vk5 a;

    public vk5$b(vk5 vk5Var) {
        this.a = vk5Var;
    }

    public final Void a() {
        synchronized (this.a) {
            try {
                if (vk5.e(this.a) == null) {
                    return null;
                }
                vk5.W(this.a);
                if (vk5.Z(this.a)) {
                    vk5.d0(this.a);
                    vk5.e0(this.a);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        return a();
    }
}
