package defpackage;

import android.net.Uri;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class np1 {
    public static Uri a(File file, i62$g i62_g) {
        throw null;
    }

    public static File b(i62$g i62_g) {
        throw null;
    }

    public static boolean c(i62$g i62_g) {
        throw null;
    }

    public static boolean d(i62$g i62_g) {
        throw null;
    }

    public static boolean e(i62$g i62_g) {
        throw null;
    }

    public static Uri f(File file, i62$g i62_g) {
        Uri uriA = null;
        try {
            try {
                if (d(i62_g)) {
                    uriA = a(file, i62_g);
                } else if (e(i62_g) || c(i62_g)) {
                    throw null;
                }
                file.delete();
                return uriA;
            } catch (IOException unused) {
                throw new m62(1, "Failed to write to OutputStream.", null);
            }
        } catch (Throwable th) {
            file.delete();
            throw th;
        }
    }

    public static void g(File file, la1 la1Var, i62$g i62_g, int i) throws m62 {
        try {
            la1 la1VarE = la1.e(file);
            la1Var.d(la1VarE);
            if (la1VarE.n() == 0 && i != 0) {
                la1VarE.u(i);
            }
            throw null;
        } catch (IOException e) {
            throw new m62(1, "Failed to update Exif data", e);
        }
    }
}
