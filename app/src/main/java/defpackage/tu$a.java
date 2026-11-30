package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tu$a implements hn0 {
    public final File a;

    public tu$a(File file) {
        this.a = file;
    }

    @Override // defpackage.hn0
    public Class a() {
        return ByteBuffer.class;
    }

    @Override // defpackage.hn0
    public void d(mx3 mx3Var, hn0$a hn0_a) {
        try {
            hn0_a.f(wu.a(this.a));
        } catch (IOException e) {
            Log.isLoggable("ByteBufferFileLoader", 3);
            hn0_a.c(e);
        }
    }

    @Override // defpackage.hn0
    public qn0 e() {
        return qn0.LOCAL;
    }

    @Override // defpackage.hn0
    public void b() {
    }

    @Override // defpackage.hn0
    public void cancel() {
    }
}
