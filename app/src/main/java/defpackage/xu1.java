package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xu1 implements ds4 {
    public final Context a;
    public final String b;
    public final ds4$a c;
    public final boolean d;
    public final Object e = new Object();
    public xu1$a f;
    public boolean g;

    public xu1(Context context, String str, ds4$a ds4_a, boolean z) {
        this.a = context;
        this.b = str;
        this.c = ds4_a;
        this.d = z;
    }

    public final xu1$a a() {
        xu1$a xu1_a;
        xu1$a xu1_a2;
        synchronized (this.e) {
            try {
                if (this.f == null) {
                    wu1[] wu1VarArr = new wu1[1];
                    if (this.b == null || !this.d) {
                        xu1_a2 = new xu1$a(this.a, this.b, wu1VarArr, this.c);
                        this.f = xu1_a2;
                    } else {
                        xu1_a2 = new xu1$a(this.a, new File(zr4.a(this.a), this.b).getAbsolutePath(), wu1VarArr, this.c);
                        this.f = xu1_a2;
                    }
                    xr4.d(xu1_a2, this.g);
                }
                xu1_a = this.f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xu1_a;
    }

    @Override // defpackage.ds4, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }

    @Override // defpackage.ds4
    public String getDatabaseName() {
        return this.b;
    }

    @Override // defpackage.ds4
    public cs4 getWritableDatabase() {
        return a().e();
    }

    @Override // defpackage.ds4
    public void setWriteAheadLoggingEnabled(boolean z) {
        synchronized (this.e) {
            try {
                xu1$a xu1_a = this.f;
                if (xu1_a != null) {
                    xr4.d(xu1_a, z);
                }
                this.g = z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
