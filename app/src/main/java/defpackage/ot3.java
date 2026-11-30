package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ot3 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final ot3$b b;
    public boolean c;

    public ot3(ot3$b ot3_b, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = ot3_b;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            if (xx1.m(context)) {
                return xx1.n() ? 1 : 2;
            }
            return 0;
        } catch (xx1$a e2) {
            nn2.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        try {
            if (!e) {
                d = a(context);
                e = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return d != 0;
    }

    public static ot3 c(Context context, boolean z) {
        fw3.s(!z || b(context));
        return new ot3$b().a(z ? d : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.b) {
            try {
                if (!this.c) {
                    this.b.c();
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ ot3(ot3$b ot3_b, SurfaceTexture surfaceTexture, boolean z, ot3$a ot3_a) {
        this(ot3_b, surfaceTexture, z);
    }
}
