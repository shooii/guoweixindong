package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class su implements e81 {
    @Override // defpackage.e81
    public /* bridge */ /* synthetic */ boolean a(Object obj, File file, jn3 jn3Var) {
        return c((ByteBuffer) obj, file, jn3Var);
    }

    public boolean c(ByteBuffer byteBuffer, File file, jn3 jn3Var) throws Throwable {
        try {
            wu.f(byteBuffer, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("ByteBufferEncoder", 3);
            return false;
        }
    }
}
