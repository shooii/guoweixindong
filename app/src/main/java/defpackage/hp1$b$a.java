package defpackage;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hp1$b$a implements hp1$d {
    @Override // defpackage.hp1$d
    public Class a() {
        return ParcelFileDescriptor.class;
    }

    @Override // defpackage.hp1$d
    public /* bridge */ /* synthetic */ Object b(File file) {
        return d(file);
    }

    public void c(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        parcelFileDescriptor.close();
    }

    @Override // defpackage.hp1$d
    public /* bridge */ /* synthetic */ void close(Object obj) throws IOException {
        c((ParcelFileDescriptor) obj);
    }

    public ParcelFileDescriptor d(File file) {
        return ParcelFileDescriptor.open(file, 268435456);
    }
}
