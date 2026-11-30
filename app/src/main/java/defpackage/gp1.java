package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gp1 extends vm2 {
    public gp1(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // defpackage.hn0
    public Class a() {
        return ParcelFileDescriptor.class;
    }

    @Override // defpackage.vm2
    public /* bridge */ /* synthetic */ void c(Object obj) throws IOException {
        g((ParcelFileDescriptor) obj);
    }

    @Override // defpackage.vm2
    public /* bridge */ /* synthetic */ Object f(Uri uri, ContentResolver contentResolver) {
        return h(uri, contentResolver);
    }

    public void g(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        parcelFileDescriptor.close();
    }

    public ParcelFileDescriptor h(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return assetFileDescriptorOpenAssetFileDescriptor.getParcelFileDescriptor();
        }
        gi5.a("FileDescriptor is null for: ", uri);
        return null;
    }
}
