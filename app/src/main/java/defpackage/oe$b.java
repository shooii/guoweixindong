package defpackage;

import android.content.res.AssetManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class oe$b implements i03, oe$a {
    public final AssetManager a;

    public oe$b(AssetManager assetManager) {
        this.a = assetManager;
    }

    @Override // defpackage.oe$a
    public hn0 a(AssetManager assetManager, String str) {
        return new fp1(assetManager, str);
    }

    @Override // defpackage.i03
    public h03 c(y23 y23Var) {
        return new oe(this.a, this);
    }
}
