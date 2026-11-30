package defpackage;

import android.view.Surface;
import androidx.camera.core.c;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface n72 {
    c b();

    int c();

    void close();

    void d();

    int e();

    void f(n72$a n72_a, Executor executor);

    c g();

    int getHeight();

    Surface getSurface();

    int getWidth();
}
