package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.Resources$Theme;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b21$a implements i03, b21$e {
    public final Context a;

    public b21$a(Context context) {
        this.a = context;
    }

    @Override // defpackage.b21$e
    public Class a() {
        return AssetFileDescriptor.class;
    }

    @Override // defpackage.b21$e
    public /* bridge */ /* synthetic */ Object b(Resources$Theme resources$Theme, Resources resources, int i) {
        return e(resources$Theme, resources, i);
    }

    @Override // defpackage.i03
    public h03 c(y23 y23Var) {
        return new b21(this.a, this);
    }

    @Override // defpackage.b21$e
    public /* bridge */ /* synthetic */ void close(Object obj) throws IOException {
        d((AssetFileDescriptor) obj);
    }

    public void d(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    public AssetFileDescriptor e(Resources$Theme resources$Theme, Resources resources, int i) {
        return resources.openRawResourceFd(i);
    }
}
