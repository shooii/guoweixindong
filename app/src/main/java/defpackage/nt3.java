package defpackage;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nt3 implements pn0 {
    public static final nt3 a = new nt3();
    public static final pn0$a b = new mt3();

    public static /* synthetic */ nt3 p() {
        return new nt3();
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // defpackage.pn0
    public Uri getUri() {
        return null;
    }

    @Override // defpackage.ln0
    public int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.pn0
    public void close() {
    }

    @Override // defpackage.pn0
    public void i(s25 s25Var) {
    }
}
