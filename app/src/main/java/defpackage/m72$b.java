package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory$Options;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.a;
import com.bumptech.glide.load.data.c;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m72$b implements m72 {
    public final c a;
    public final od b;
    public final List c;

    public m72$b(InputStream inputStream, List list, od odVar) {
        this.b = (od) cw3.d(odVar);
        this.c = (List) cw3.d(list);
        this.a = new c(inputStream, odVar);
    }

    @Override // defpackage.m72
    public Bitmap a(BitmapFactory$Options bitmapFactory$Options) {
        return BitmapFactory.decodeStream(this.a.d(), null, bitmapFactory$Options);
    }

    @Override // defpackage.m72
    public void b() {
        this.a.c();
    }

    @Override // defpackage.m72
    public int c() {
        return a.b(this.c, this.a.d(), this.b);
    }

    @Override // defpackage.m72
    public ImageHeaderParser$ImageType d() {
        return a.f(this.c, this.a.d(), this.b);
    }
}
