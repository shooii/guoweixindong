package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class me extends vm2 {
    public me(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // defpackage.hn0
    public Class a() {
        return AssetFileDescriptor.class;
    }

    @Override // defpackage.vm2
    public /* bridge */ /* synthetic */ void c(Object obj) throws IOException {
        g((AssetFileDescriptor) obj);
    }

    @Override // defpackage.vm2
    public /* bridge */ /* synthetic */ Object f(Uri uri, ContentResolver contentResolver) {
        return h(uri, contentResolver);
    }

    public void g(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    public AssetFileDescriptor h(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return assetFileDescriptorOpenAssetFileDescriptor;
        }
        gi5.a("FileDescriptor is null for: ", uri);
        return null;
    }
}
