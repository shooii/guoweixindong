package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hp1$e$a implements hp1$d {
    @Override // defpackage.hp1$d
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.hp1$d
    public /* bridge */ /* synthetic */ Object b(File file) {
        return d(file);
    }

    public void c(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // defpackage.hp1$d
    public /* bridge */ /* synthetic */ void close(Object obj) throws IOException {
        c((InputStream) obj);
    }

    public InputStream d(File file) {
        return new FileInputStream(file);
    }
}
