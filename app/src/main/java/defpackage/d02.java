package defpackage;

import net.bitdynamic.bitdynamicapp.view.HelpSupportActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class d02 implements Runnable {
    public final /* synthetic */ HelpSupportActivity a;
    public final /* synthetic */ int b;

    public /* synthetic */ d02(HelpSupportActivity helpSupportActivity, int i) {
        this.a = helpSupportActivity;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HelpSupportActivity.T0(this.a, this.b);
    }
}
