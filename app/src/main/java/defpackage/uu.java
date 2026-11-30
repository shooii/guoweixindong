package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.a;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class uu implements a74 {
    public static final uu$a f = new uu$a();
    public static final uu$b g = new uu$b();
    public final Context a;
    public final List b;
    public final uu$b c;
    public final uu$a d;
    public final jx1 e;

    public uu(Context context, List list, dr drVar, od odVar, uu$b uu_b, uu$a uu_a) {
        this.a = context.getApplicationContext();
        this.b = list;
        this.d = uu_a;
        this.e = new jx1(drVar, odVar);
        this.c = uu_b;
    }

    public static int e(tx1 tx1Var, int i, int i2) {
        int iMin = Math.min(tx1Var.a() / i2, tx1Var.d() / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + tx1Var.d() + "x" + tx1Var.a() + "]");
        }
        return iMax;
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ boolean a(Object obj, jn3 jn3Var) {
        return f((ByteBuffer) obj, jn3Var);
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ u64 b(Object obj, int i, int i2, jn3 jn3Var) {
        return d((ByteBuffer) obj, i, i2, jn3Var);
    }

    public final ox1 c(ByteBuffer byteBuffer, int i, int i2, ux1 ux1Var, jn3 jn3Var) {
        StringBuilder sb;
        long jB = sn2.b();
        try {
            tx1 tx1VarC = ux1Var.c();
            if (tx1VarC.b() > 0 && tx1VarC.c() == 0) {
                Bitmap$Config bitmap$Config = jn3Var.c(vx1.a) == ko0.PREFER_RGB_565 ? Bitmap$Config.RGB_565 : Bitmap$Config.ARGB_8888;
                kx1 kx1VarA = this.d.a(this.e, tx1VarC, byteBuffer, e(tx1VarC, i, i2));
                kx1VarA.d(bitmap$Config);
                kx1VarA.b();
                Bitmap bitmapA = kx1VarA.a();
                if (bitmapA == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder("Decoded GIF from stream in ");
                    }
                    return null;
                }
                ox1 ox1Var = new ox1(new lx1(this.a, kx1VarA, d65.c(), i, i2, bitmapA));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + sn2.a(jB));
                }
                return ox1Var;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb = new StringBuilder("Decoded GIF from stream in ");
            sb.append(sn2.a(jB));
            Log.v("BufferGifDecoder", sb.toString());
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + sn2.a(jB));
            }
            throw th;
        }
    }

    public ox1 d(ByteBuffer byteBuffer, int i, int i2, jn3 jn3Var) {
        ux1 ux1VarA = this.c.a(byteBuffer);
        try {
            return c(byteBuffer, i, i2, ux1VarA, jn3Var);
        } finally {
            this.c.b(ux1VarA);
        }
    }

    public boolean f(ByteBuffer byteBuffer, jn3 jn3Var) {
        return !((Boolean) jn3Var.c(vx1.b)).booleanValue() && a.g(this.b, byteBuffer) == ImageHeaderParser$ImageType.GIF;
    }

    public uu(Context context, List list, dr drVar, od odVar) {
        this(context, list, drVar, odVar, g, f);
    }
}
