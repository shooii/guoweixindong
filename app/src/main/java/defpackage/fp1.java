package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fp1 extends ne {
    public fp1(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // defpackage.hn0
    public Class a() {
        return AssetFileDescriptor.class;
    }

    @Override // defpackage.ne
    public /* bridge */ /* synthetic */ void c(Object obj) throws IOException {
        g((AssetFileDescriptor) obj);
    }

    @Override // defpackage.ne
    public /* bridge */ /* synthetic */ Object f(AssetManager assetManager, String str) {
        return h(assetManager, str);
    }

    public void g(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    public AssetFileDescriptor h(AssetManager assetManager, String str) {
        return assetManager.openFd(str);
    }
}
