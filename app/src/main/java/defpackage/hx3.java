package defpackage;

import androidx.camera.view.PreviewView$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class hx3 implements Runnable {
    public final /* synthetic */ PreviewView$a a;
    public final /* synthetic */ wt4 b;

    public /* synthetic */ hx3(PreviewView$a previewView$a, wt4 wt4Var) {
        this.a = previewView$a;
        this.b = wt4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PreviewView$a.a(this.a, this.b);
    }
}
