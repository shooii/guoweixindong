package defpackage;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class xh0$a {
    public final int a;
    public final xh0$b[] b;

    public xh0$a(int i, ThreadFactory threadFactory) {
        this.a = i;
        this.b = new xh0$b[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.b[i2] = new xh0$b(threadFactory);
        }
    }

    public void a() {
        for (xh0$b xh0_b : this.b) {
            xh0_b.a();
        }
    }
}
