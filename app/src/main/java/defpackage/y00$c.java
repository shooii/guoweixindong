package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y00$c implements e30 {
    public final Executor a;
    public final y00$d b;
    public int c;

    public y00$c(y00$d y00_d, Executor executor, int i) {
        this.b = y00_d;
        this.a = executor;
        this.c = i;
    }

    public static /* synthetic */ Object c(y00$c y00_c, iy$a iy_a) {
        y00_c.b.j();
        iy_a.c(null);
        return "invokePostCaptureFuture";
    }

    public static /* synthetic */ Void d(TotalCaptureResult totalCaptureResult) {
        return null;
    }

    @Override // defpackage.e30
    public yl2 a() {
        wn2.a("Camera2CapturePipeline", "invokePreCapture");
        return lw1.b(this.b.k(this.c)).e(new a10(), this.a);
    }

    @Override // defpackage.e30
    public yl2 b() {
        return iy.a(new z00(this));
    }
}
