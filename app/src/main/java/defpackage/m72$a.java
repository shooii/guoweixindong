package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory$Options;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.a;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m72$a implements m72 {
    public final ByteBuffer a;
    public final List b;
    public final od c;

    public m72$a(ByteBuffer byteBuffer, List list, od odVar) {
        this.a = byteBuffer;
        this.b = list;
        this.c = odVar;
    }

    @Override // defpackage.m72
    public Bitmap a(BitmapFactory$Options bitmapFactory$Options) {
        return BitmapFactory.decodeStream(e(), null, bitmapFactory$Options);
    }

    @Override // defpackage.m72
    public int c() {
        return a.c(this.b, wu.d(this.a), this.c);
    }

    @Override // defpackage.m72
    public ImageHeaderParser$ImageType d() {
        return a.g(this.b, wu.d(this.a));
    }

    public final InputStream e() {
        return wu.g(wu.d(this.a));
    }

    @Override // defpackage.m72
    public void b() {
    }
}
