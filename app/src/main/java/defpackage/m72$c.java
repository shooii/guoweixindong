package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory$Options;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.a;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m72$c implements m72 {
    public final od a;
    public final List b;
    public final ParcelFileDescriptorRewinder c;

    public m72$c(ParcelFileDescriptor parcelFileDescriptor, List list, od odVar) {
        this.a = (od) cw3.d(odVar);
        this.b = (List) cw3.d(list);
        this.c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
    }

    @Override // defpackage.m72
    public Bitmap a(BitmapFactory$Options bitmapFactory$Options) {
        return BitmapFactory.decodeFileDescriptor(this.c.d().getFileDescriptor(), null, bitmapFactory$Options);
    }

    @Override // defpackage.m72
    public int c() {
        return a.a(this.b, this.c, this.a);
    }

    @Override // defpackage.m72
    public ImageHeaderParser$ImageType d() {
        return a.e(this.b, this.c, this.a);
    }

    @Override // defpackage.m72
    public void b() {
    }
}
