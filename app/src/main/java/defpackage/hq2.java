package defpackage;

import net.bitdynamic.bitdynamicapp.view.MainActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class hq2 implements Runnable {
    public final /* synthetic */ MainActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ hq2(MainActivity mainActivity, String str) {
        this.a = mainActivity;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MainActivity.R0(this.a, this.b);
    }
}
