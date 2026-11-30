package defpackage;

import net.bitdynamic.bitdynamicapp.view.MainActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class dq2 implements Runnable {
    public final /* synthetic */ MainActivity a;
    public final /* synthetic */ double b;
    public final /* synthetic */ double c;

    public /* synthetic */ dq2(MainActivity mainActivity, double d, double d2) {
        this.a = mainActivity;
        this.b = d;
        this.c = d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MainActivity.Y0(this.a, this.b, this.c);
    }
}
