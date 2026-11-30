package defpackage;

import androidx.camera.core.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class xv4 implements Runnable {
    public final /* synthetic */ cw4 a;
    public final /* synthetic */ c b;

    public /* synthetic */ xv4(cw4 cw4Var, c cVar) {
        this.a = cw4Var;
        this.b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cw4.c(this.a, this.b);
    }
}
