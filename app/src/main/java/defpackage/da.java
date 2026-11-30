package defpackage;

import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$Source;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build$VERSION;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.a;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class da {
    public final List a;
    public final od b;

    public da(List list, od odVar) {
        this.a = list;
        this.b = odVar;
    }

    public static a74 a(List list, od odVar) {
        return new da$b(new da(list, odVar));
    }

    public static a74 f(List list, od odVar) {
        return new da$c(new da(list, odVar));
    }

    public u64 b(ImageDecoder$Source imageDecoder$Source, int i, int i2, jn3 jn3Var) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(imageDecoder$Source, new au0(i, i2, jn3Var));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new da$a((AnimatedImageDrawable) drawableDecodeDrawable);
        }
        fi5.a("Received unexpected drawable type for animated image, failing: ", drawableDecodeDrawable);
        return null;
    }

    public boolean c(InputStream inputStream) {
        return e(a.f(this.a, inputStream, this.b));
    }

    public boolean d(ByteBuffer byteBuffer) {
        return e(a.g(this.a, byteBuffer));
    }

    public final boolean e(ImageHeaderParser$ImageType imageHeaderParser$ImageType) {
        if (imageHeaderParser$ImageType != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
            return Build$VERSION.SDK_INT >= 31 && imageHeaderParser$ImageType == ImageHeaderParser$ImageType.ANIMATED_AVIF;
        }
        return true;
    }
}
