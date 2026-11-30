package defpackage;

import net.bitdynamic.bitdynamicapp.view.HelpSupportActivity$d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class o02 implements Runnable {
    public final /* synthetic */ HelpSupportActivity$d a;
    public final /* synthetic */ String b;

    public /* synthetic */ o02(HelpSupportActivity$d helpSupportActivity$d, String str) {
        this.a = helpSupportActivity$d;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HelpSupportActivity$d.b(this.a, this.b);
    }
}
