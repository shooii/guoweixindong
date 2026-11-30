package okio;

import defpackage.ts0;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Path$Companion {
    public /* synthetic */ Path$Companion(ts0 ts0Var) {
        this();
    }

    public static /* synthetic */ Path get$default(Path$Companion path$Companion, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return path$Companion.get(str, z);
    }

    public final Path get(File file, boolean z) {
        file.getClass();
        String string = file.toString();
        string.getClass();
        return get(string, z);
    }

    private Path$Companion() {
    }

    public static /* synthetic */ Path get$default(Path$Companion path$Companion, File file, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return path$Companion.get(file, z);
    }

    public static /* synthetic */ Path get$default(Path$Companion path$Companion, java.nio.file.Path path, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return path$Companion.get(path, z);
    }

    public final Path get(String str) {
        str.getClass();
        return get$default(this, str, false, 1, (Object) null);
    }

    public final Path get(java.nio.file.Path path) {
        path.getClass();
        return get$default(this, path, false, 1, (Object) null);
    }

    public final Path get(String str, boolean z) {
        str.getClass();
        return okio.internal.Path.commonToPath(str, z);
    }

    public final Path get(File file) {
        file.getClass();
        return get$default(this, file, false, 1, (Object) null);
    }

    public final Path get(java.nio.file.Path path, boolean z) {
        path.getClass();
        return get(path.toString(), z);
    }
}
