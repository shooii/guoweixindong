package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nx1 implements d74 {
    @Override // defpackage.e81
    public /* bridge */ /* synthetic */ boolean a(Object obj, File file, jn3 jn3Var) {
        return c((u64) obj, file, jn3Var);
    }

    @Override // defpackage.d74
    public a81 b(jn3 jn3Var) {
        return a81.SOURCE;
    }

    public boolean c(u64 u64Var, File file, jn3 jn3Var) throws Throwable {
        try {
            wu.f(((lx1) u64Var.get()).c(), file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            return false;
        }
    }
}
