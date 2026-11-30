package io.netty.util.internal;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.PosixFilePermission;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NativeLibraryLoader$NoexecVolumeDetector {
    private NativeLibraryLoader$NoexecVolumeDetector() {
    }

    public static /* synthetic */ boolean access$000(File file) throws IOException {
        return canExecuteExecutable(file);
    }

    private static boolean canExecuteExecutable(File file) throws IOException {
        if (PlatformDependent.javaVersion() < 7 || file.canExecute()) {
            return true;
        }
        Set<PosixFilePermission> posixFilePermissions = Files.getPosixFilePermissions(file.toPath(), new LinkOption[0]);
        EnumSet enumSetOf = EnumSet.of(PosixFilePermission.OWNER_EXECUTE, PosixFilePermission.GROUP_EXECUTE, PosixFilePermission.OTHERS_EXECUTE);
        if (posixFilePermissions.containsAll(enumSetOf)) {
            return false;
        }
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) posixFilePermissions);
        enumSetCopyOf.addAll(enumSetOf);
        Files.setPosixFilePermissions(file.toPath(), enumSetCopyOf);
        return file.canExecute();
    }
}
