package okio.internal;

import defpackage.ap4;
import defpackage.cp4;
import defpackage.ts0;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ResourceFileSystem$Companion {
    public /* synthetic */ ResourceFileSystem$Companion(ts0 ts0Var) {
        this();
    }

    public static final /* synthetic */ boolean access$keepPath(ResourceFileSystem$Companion resourceFileSystem$Companion, Path path) {
        return resourceFileSystem$Companion.keepPath(path);
    }

    private final boolean keepPath(Path path) {
        return !ap4.n(path.name(), ".class", true);
    }

    public final Path getROOT() {
        return ResourceFileSystem.access$getROOT$cp();
    }

    public final Path removeBase(Path path, Path path2) {
        path.getClass();
        path2.getClass();
        return getROOT().resolve(ap4.w(cp4.d0(path.toString(), path2.toString()), '\\', '/', false, 4, null));
    }

    private ResourceFileSystem$Companion() {
    }
}
