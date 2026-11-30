package defpackage;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ne implements hn0 {
    public final String a;
    public final AssetManager b;
    public Object c;

    public ne(AssetManager assetManager, String str) {
        this.b = assetManager;
        this.a = str;
    }

    @Override // defpackage.hn0
    public void b() {
        Object obj = this.c;
        if (obj == null) {
            return;
        }
        try {
            c(obj);
        } catch (IOException unused) {
        }
    }

    public abstract void c(Object obj);

    @Override // defpackage.hn0
    public void d(mx3 mx3Var, hn0$a hn0_a) {
        try {
            Object objF = f(this.b, this.a);
            this.c = objF;
            hn0_a.f(objF);
        } catch (IOException e) {
            Log.isLoggable("AssetPathFetcher", 3);
            hn0_a.c(e);
        }
    }

    @Override // defpackage.hn0
    public qn0 e() {
        return qn0.LOCAL;
    }

    public abstract Object f(AssetManager assetManager, String str);

    @Override // defpackage.hn0
    public void cancel() {
    }
}
