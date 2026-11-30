package defpackage;

import java.util.List;
import net.bitdynamic.bitdynamicapp.view.SimultaneousActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class di4 implements Runnable {
    public final /* synthetic */ SimultaneousActivity a;
    public final /* synthetic */ List b;

    public /* synthetic */ di4(SimultaneousActivity simultaneousActivity, List list) {
        this.a = simultaneousActivity;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SimultaneousActivity.S0(this.a, this.b);
    }
}
