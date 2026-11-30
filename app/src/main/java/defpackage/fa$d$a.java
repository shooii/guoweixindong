package defpackage;

import android.view.Choreographer$FrameCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fa$d$a implements Choreographer$FrameCallback {
    public final /* synthetic */ fa$d a;

    public fa$d$a(fa$d fa_d) {
        this.a = fa_d;
    }

    @Override // android.view.Choreographer$FrameCallback
    public void doFrame(long j) {
        this.a.a.a();
    }
}
