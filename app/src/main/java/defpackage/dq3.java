package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class dq3 extends cq3 {
    public static final List a(Path path, String str) throws IllegalAccessException, IOException, InvocationTargetException {
        path.getClass();
        str.getClass();
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            directoryStreamNewDirectoryStream.getClass();
            List listJ0 = pf0.j0(directoryStreamNewDirectoryStream);
            mc0.a(directoryStreamNewDirectoryStream, null);
            return listJ0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                mc0.a(directoryStreamNewDirectoryStream, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ List b(Path path, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "*";
        }
        return a(path, str);
    }
}
