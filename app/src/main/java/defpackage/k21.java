package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k21 implements e21 {
    public final File b;
    public final long c;
    public i21 e;
    public final h21 d = new h21();
    public final db4 a = new db4();

    public k21(File file, long j) {
        this.b = file;
        this.c = j;
    }

    public static e21 c(File file, long j) {
        return new k21(file, j);
    }

    @Override // defpackage.e21
    public File a(fi2 fi2Var) throws Throwable {
        String strB = this.a.b(fi2Var);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + fi2Var);
        }
        try {
            i21$e i21_eA0 = d().a0(strB);
            if (i21_eA0 != null) {
                return i21_eA0.a(0);
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // defpackage.e21
    public void b(fi2 fi2Var, e21$b e21_b) {
        String strB = this.a.b(fi2Var);
        this.d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + fi2Var);
            }
            try {
                i21 i21VarD = d();
                if (i21VarD.a0(strB) == null) {
                    i21$c i21_cX = i21VarD.X(strB);
                    if (i21_cX == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                    }
                    try {
                        if (e21_b.a(i21_cX.f(0))) {
                            i21_cX.e();
                        }
                        i21_cX.b();
                    } catch (Throwable th) {
                        i21_cX.b();
                        throw th;
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            this.d.b(strB);
        } catch (Throwable th2) {
            this.d.b(strB);
            throw th2;
        }
    }

    public final synchronized i21 d() {
        i21 i21VarC0;
        i21VarC0 = this.e;
        if (i21VarC0 == null) {
            i21VarC0 = i21.c0(this.b, 1, 1, this.c);
            this.e = i21VarC0;
        }
        return i21VarC0;
    }
}
