package defpackage;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lz1$c$a implements iy$c {
    public final /* synthetic */ Handler a;
    public final /* synthetic */ Callable b;
    public final /* synthetic */ lz1$c c;

    public lz1$c$a(lz1$c lz1_c, Handler handler, Callable callable) {
        this.c = lz1_c;
        this.a = handler;
        this.b = callable;
    }

    @Override // defpackage.iy$c
    public Object a(iy$a iy_a) {
        iy_a.a(new lz1$c$a$a(this), b70.a());
        this.c.a.set(iy_a);
        return "HandlerScheduledFuture-" + this.b.toString();
    }
}
