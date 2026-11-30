package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qp2 implements dr {
    public static final Bitmap$Config k = Bitmap$Config.ARGB_8888;
    public final up2 a;
    public final Set b;
    public final long c;
    public final qp2$a d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public int j;

    public qp2(long j, up2 up2Var, Set set) {
        this.c = j;
        this.e = j;
        this.a = up2Var;
        this.b = set;
        this.d = new qp2$b();
    }

    public static void f(Bitmap$Config bitmap$Config) {
        if (bitmap$Config != Bitmap$Config.HARDWARE) {
            return;
        }
        tk5.a("Cannot create a mutable Bitmap with config: ", bitmap$Config, ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    }

    public static Bitmap g(int i, int i2, Bitmap$Config bitmap$Config) {
        if (bitmap$Config == null) {
            bitmap$Config = k;
        }
        return Bitmap.createBitmap(i, i2, bitmap$Config);
    }

    public static Set k() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap$Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap$Config.HARDWARE);
        return Collections.unmodifiableSet(hashSet);
    }

    public static up2 l() {
        return new zi4();
    }

    public static void o(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    public static void p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        o(bitmap);
    }

    @Override // defpackage.dr
    public void a(int i) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i >= 40 || i >= 20) {
            b();
        } else if (i >= 20 || i == 15) {
            q(n() / 2);
        }
    }

    @Override // defpackage.dr
    public void b() {
        Log.isLoggable("LruBitmapPool", 3);
        q(0L);
    }

    @Override // defpackage.dr
    public synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.a.e(bitmap) <= this.e && this.b.contains(bitmap.getConfig())) {
                int iE = this.a.e(bitmap);
                this.a.c(bitmap);
                this.d.b(bitmap);
                this.i++;
                this.f += (long) iE;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.a.a(bitmap));
                }
                h();
                j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.a.a(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.dr
    public Bitmap d(int i, int i2, Bitmap$Config bitmap$Config) {
        Bitmap bitmapM = m(i, i2, bitmap$Config);
        if (bitmapM == null) {
            return g(i, i2, bitmap$Config);
        }
        bitmapM.eraseColor(0);
        return bitmapM;
    }

    @Override // defpackage.dr
    public Bitmap e(int i, int i2, Bitmap$Config bitmap$Config) {
        Bitmap bitmapM = m(i, i2, bitmap$Config);
        return bitmapM == null ? g(i, i2, bitmap$Config) : bitmapM;
    }

    public final void h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            i();
        }
    }

    public final void i() {
        Log.v("LruBitmapPool", "Hits=" + this.g + ", misses=" + this.h + ", puts=" + this.i + ", evictions=" + this.j + ", currentSize=" + this.f + ", maxSize=" + this.e + "\nStrategy=" + this.a);
    }

    public final void j() {
        q(this.e);
    }

    public final synchronized Bitmap m(int i, int i2, Bitmap$Config bitmap$Config) {
        Bitmap bitmapD;
        try {
            f(bitmap$Config);
            bitmapD = this.a.d(i, i2, bitmap$Config != null ? bitmap$Config : k);
            if (bitmapD == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.a.b(i, i2, bitmap$Config);
                }
                this.h++;
            } else {
                this.g++;
                this.f -= (long) this.a.e(bitmapD);
                this.d.a(bitmapD);
                p(bitmapD);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=" + this.a.b(i, i2, bitmap$Config));
            }
            h();
        } catch (Throwable th) {
            throw th;
        }
        return bitmapD;
    }

    public long n() {
        return this.e;
    }

    public final synchronized void q(long j) {
        while (this.f > j) {
            try {
                Bitmap bitmapRemoveLast = this.a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        i();
                    }
                    this.f = 0L;
                    return;
                }
                this.d.a(bitmapRemoveLast);
                this.f -= (long) this.a.e(bitmapRemoveLast);
                this.j++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.a.a(bitmapRemoveLast);
                }
                h();
                bitmapRemoveLast.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public qp2(long j) {
        this(j, l(), k());
    }
}
