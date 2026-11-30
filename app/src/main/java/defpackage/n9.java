package defpackage;

import android.media.ImageReader;
import android.media.ImageReader$OnImageAvailableListener;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class n9 implements ImageReader$OnImageAvailableListener {
    public final /* synthetic */ o9 a;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ n72$a c;

    public /* synthetic */ n9(o9 o9Var, Executor executor, n72$a n72_a) {
        this.a = o9Var;
        this.b = executor;
        this.c = n72_a;
    }

    @Override // android.media.ImageReader$OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        o9.a(this.a, this.b, this.c, imageReader);
    }
}
