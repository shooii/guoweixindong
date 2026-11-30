package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class wl4$b implements wl4$d {
    public final /* synthetic */ String a;

    public wl4$b(String str) {
        this.a = str;
    }

    @Override // defpackage.wl4$d
    public /* bridge */ /* synthetic */ Iterator a(wl4 wl4Var, CharSequence charSequence) {
        return b(wl4Var, charSequence);
    }

    public wl4$c b(wl4 wl4Var, CharSequence charSequence) {
        return new wl4$b$a(this, wl4Var, charSequence);
    }
}
