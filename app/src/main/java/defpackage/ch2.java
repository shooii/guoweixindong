package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ch2 implements wm3 {
    public static void b(File file, byte[] bArr) throws m62 {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr, 0, new sc2().b(bArr));
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            throw new m62(1, "Failed to write to temp file", e);
        }
    }

    public i62$h a(ch2$a ch2_a) throws m62 {
        ap3 ap3VarB = ch2_a.b();
        ch2_a.a();
        File fileB = np1.b(null);
        b(fileB, (byte[]) ap3VarB.c());
        la1 la1VarD = ap3VarB.d();
        Objects.requireNonNull(la1VarD);
        np1.g(fileB, la1VarD, null, ap3VarB.f());
        return new i62$h(np1.f(fileB, null), 256);
    }

    @Override // defpackage.wm3
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((ch2$a) obj);
    }
}
