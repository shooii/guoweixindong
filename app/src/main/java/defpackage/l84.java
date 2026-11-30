package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.c;
import androidx.camera.core.c$a;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l84 implements c {
    public final Object a;
    public final int b;
    public final int c;
    public final Rect d;
    public c$a[] e;
    public final v62 f;

    public l84(ByteBuffer byteBuffer, int i, int i2, int i3, Rect rect, int i4, Matrix matrix, long j) {
        this.a = new Object();
        this.b = i2;
        this.c = i3;
        this.d = rect;
        this.f = b(j, i4, matrix);
        byteBuffer.rewind();
        this.e = new c$a[]{e(byteBuffer, i2 * i, i)};
    }

    public static v62 b(long j, int i, Matrix matrix) {
        return new l84$b(j, i, matrix);
    }

    public static c$a e(ByteBuffer byteBuffer, int i, int i2) {
        return new l84$a(i, i2, byteBuffer);
    }

    @Override // androidx.camera.core.c
    public c$a[] C() {
        c$a[] c_aArr;
        synchronized (this.a) {
            a();
            c$a[] c_aArr2 = this.e;
            Objects.requireNonNull(c_aArr2);
            c_aArr = c_aArr2;
        }
        return c_aArr;
    }

    @Override // androidx.camera.core.c
    public v62 L() {
        v62 v62Var;
        synchronized (this.a) {
            a();
            v62Var = this.f;
        }
        return v62Var;
    }

    public final void a() {
        synchronized (this.a) {
            hw3.j(this.e != null, "The image is closed.");
        }
    }

    @Override // androidx.camera.core.c, java.lang.AutoCloseable
    public void close() {
        synchronized (this.a) {
            a();
            this.e = null;
        }
    }

    @Override // androidx.camera.core.c
    public void g(Rect rect) {
        synchronized (this.a) {
            try {
                a();
                if (rect != null) {
                    this.d.set(rect);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.c
    public int getFormat() {
        synchronized (this.a) {
            a();
        }
        return 1;
    }

    @Override // androidx.camera.core.c
    public int getHeight() {
        int i;
        synchronized (this.a) {
            a();
            i = this.c;
        }
        return i;
    }

    @Override // androidx.camera.core.c
    public Image getImage() {
        synchronized (this.a) {
            a();
        }
        return null;
    }

    @Override // androidx.camera.core.c
    public int getWidth() {
        int i;
        synchronized (this.a) {
            a();
            i = this.b;
        }
        return i;
    }

    public l84(Bitmap bitmap, Rect rect, int i, Matrix matrix, long j) {
        this(t72.e(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i, matrix, j);
    }

    public l84(ap3 ap3Var) {
        this((Bitmap) ap3Var.c(), ap3Var.b(), ap3Var.f(), ap3Var.g(), ap3Var.a().d());
    }
}
