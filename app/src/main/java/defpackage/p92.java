package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.media.Image$Plane;
import android.os.SystemClock;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class p92 implements zp2 {
    public volatile Bitmap a;
    public volatile ByteBuffer b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final Matrix g;

    public p92(Bitmap bitmap, int i) {
        this.a = (Bitmap) ew3.k(bitmap);
        this.c = bitmap.getWidth();
        this.d = bitmap.getHeight();
        k(i);
        this.e = i;
        this.f = -1;
        this.g = null;
    }

    public static p92 a(Bitmap bitmap, int i) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        p92 p92Var = new p92(bitmap, i);
        l(-1, 1, jElapsedRealtime, bitmap.getHeight(), bitmap.getWidth(), bitmap.getAllocationByteCount(), i);
        return p92Var;
    }

    public static int k(int i) {
        boolean z = true;
        if (i != 0 && i != 90 && i != 180) {
            if (i == 270) {
                i = 270;
            } else {
                z = false;
            }
        }
        ew3.b(z, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i;
    }

    public static void l(int i, int i2, long j, int i3, int i4, int i5, int i6) {
        o07.a(k07.b("vision-common"), i, i2, j, i3, i4, i5, i6);
    }

    public Bitmap b() {
        return this.a;
    }

    public ByteBuffer c() {
        return this.b;
    }

    public Matrix d() {
        return this.g;
    }

    public int e() {
        return this.f;
    }

    public int f() {
        return this.d;
    }

    public Image g() {
        return null;
    }

    public Image$Plane[] h() {
        return null;
    }

    public int i() {
        return this.e;
    }

    public int j() {
        return this.c;
    }
}
