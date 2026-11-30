package okio;

import defpackage.ea1;
import defpackage.f92;
import defpackage.he4;
import defpackage.zu;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.functions.Function1;
import okio.internal.ResourceFileSystem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class FileSystem {
    public static final FileSystem$Companion Companion = new FileSystem$Companion(null);
    public static final FileSystem RESOURCES;
    public static final FileSystem SYSTEM;
    public static final Path SYSTEM_TEMPORARY_DIRECTORY;

    /* JADX INFO: renamed from: -write$default, reason: not valid java name */
    public static /* synthetic */ Object m262write$default(FileSystem fileSystem, Path path, boolean z, Function1 function1, int i, Object obj) throws Throwable {
        Object objInvoke;
        Throwable th = null;
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: write");
            return null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        path.getClass();
        function1.getClass();
        BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(path, z));
        try {
            objInvoke = function1.invoke(bufferedSinkBuffer);
            f92.b(1);
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            f92.a(1);
        } catch (Throwable th3) {
            f92.b(1);
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th4) {
                    ea1.a(th3, th4);
                }
            }
            f92.a(1);
            th = th3;
            objInvoke = null;
        }
        if (th != null) {
            throw th;
        }
        objInvoke.getClass();
        return objInvoke;
    }

    static {
        FileSystem jvmSystemFileSystem;
        try {
            Class.forName("java.nio.file.Files");
            jvmSystemFileSystem = new NioSystemFileSystem();
        } catch (ClassNotFoundException unused) {
            jvmSystemFileSystem = new JvmSystemFileSystem();
        }
        SYSTEM = jvmSystemFileSystem;
        Path$Companion path$Companion = Path.Companion;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        SYSTEM_TEMPORARY_DIRECTORY = Path$Companion.get$default(path$Companion, property, false, 1, (Object) null);
        ClassLoader classLoader = ResourceFileSystem.class.getClassLoader();
        classLoader.getClass();
        RESOURCES = new ResourceFileSystem(classLoader, false, null, 4, null);
    }

    public static /* synthetic */ Sink appendingSink$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: appendingSink");
            return null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return fileSystem.appendingSink(path, z);
    }

    public static /* synthetic */ void createDirectories$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: createDirectories");
            return;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        fileSystem.createDirectories(path, z);
    }

    public static /* synthetic */ void createDirectory$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: createDirectory");
            return;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        fileSystem.createDirectory(path, z);
    }

    public static /* synthetic */ void delete$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: delete");
            return;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        fileSystem.delete(path, z);
    }

    public static /* synthetic */ void deleteRecursively$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: deleteRecursively");
            return;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        fileSystem.deleteRecursively(path, z);
    }

    public static final FileSystem get(java.nio.file.FileSystem fileSystem) {
        return Companion.get(fileSystem);
    }

    public static /* synthetic */ he4 listRecursively$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) {
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: listRecursively");
            return null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return fileSystem.listRecursively(path, z);
    }

    public static /* synthetic */ FileHandle openReadWrite$default(FileSystem fileSystem, Path path, boolean z, boolean z2, int i, Object obj) throws IOException {
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: openReadWrite");
            return null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return fileSystem.openReadWrite(path, z, z2);
    }

    public static /* synthetic */ Sink sink$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: sink");
            return null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return fileSystem.sink(path, z);
    }

    /* JADX INFO: renamed from: -read, reason: not valid java name */
    public final <T> T m263read(Path path, Function1 function1) throws Throwable {
        T t;
        path.getClass();
        function1.getClass();
        BufferedSource bufferedSourceBuffer = Okio.buffer(source(path));
        Throwable th = null;
        try {
            t = (T) function1.invoke(bufferedSourceBuffer);
            f92.b(1);
            if (bufferedSourceBuffer != null) {
                try {
                    bufferedSourceBuffer.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            f92.a(1);
        } catch (Throwable th3) {
            f92.b(1);
            if (bufferedSourceBuffer != null) {
                try {
                    bufferedSourceBuffer.close();
                } catch (Throwable th4) {
                    ea1.a(th3, th4);
                }
            }
            f92.a(1);
            th = th3;
            t = null;
        }
        if (th != null) {
            throw th;
        }
        t.getClass();
        return t;
    }

    /* JADX INFO: renamed from: -write, reason: not valid java name */
    public final <T> T m264write(Path path, boolean z, Function1 function1) throws Throwable {
        T t;
        path.getClass();
        function1.getClass();
        BufferedSink bufferedSinkBuffer = Okio.buffer(sink(path, z));
        Throwable th = null;
        try {
            t = (T) function1.invoke(bufferedSinkBuffer);
            f92.b(1);
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            f92.a(1);
        } catch (Throwable th3) {
            f92.b(1);
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th4) {
                    ea1.a(th3, th4);
                }
            }
            f92.a(1);
            t = null;
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        t.getClass();
        return t;
    }

    public final Sink appendingSink(Path path) throws IOException {
        path.getClass();
        return appendingSink(path, false);
    }

    public abstract Sink appendingSink(Path path, boolean z) throws IOException;

    public abstract void atomicMove(Path path, Path path2) throws IOException;

    public abstract Path canonicalize(Path path) throws IOException;

    public void copy(Path path, Path path2) throws IOException {
        path.getClass();
        path2.getClass();
        okio.internal.FileSystem.commonCopy(this, path, path2);
    }

    public final void createDirectories(Path path) throws IOException {
        path.getClass();
        createDirectories(path, false);
    }

    public final void createDirectory(Path path) throws IOException {
        path.getClass();
        createDirectory(path, false);
    }

    public abstract void createDirectory(Path path, boolean z) throws IOException;

    public abstract void createSymlink(Path path, Path path2) throws IOException;

    public final void delete(Path path) throws IOException {
        path.getClass();
        delete(path, false);
    }

    public abstract void delete(Path path, boolean z) throws IOException;

    public final void deleteRecursively(Path path) throws IOException {
        path.getClass();
        deleteRecursively(path, false);
    }

    public final boolean exists(Path path) throws IOException {
        path.getClass();
        return okio.internal.FileSystem.commonExists(this, path);
    }

    public abstract List<Path> list(Path path) throws IOException;

    public abstract List<Path> listOrNull(Path path);

    public final he4 listRecursively(Path path) {
        path.getClass();
        return listRecursively(path, false);
    }

    public final FileMetadata metadata(Path path) throws IOException {
        path.getClass();
        return okio.internal.FileSystem.commonMetadata(this, path);
    }

    public abstract FileMetadata metadataOrNull(Path path) throws IOException;

    public abstract FileHandle openReadOnly(Path path) throws IOException;

    public final FileHandle openReadWrite(Path path) throws IOException {
        path.getClass();
        return openReadWrite(path, false, false);
    }

    public abstract FileHandle openReadWrite(Path path, boolean z, boolean z2) throws IOException;

    public final Sink sink(Path path) throws IOException {
        path.getClass();
        return sink(path, false);
    }

    public abstract Sink sink(Path path, boolean z) throws IOException;

    public abstract Source source(Path path) throws IOException;

    public final void createDirectories(Path path, boolean z) throws IOException {
        path.getClass();
        okio.internal.FileSystem.commonCreateDirectories(this, path, z);
    }

    public void deleteRecursively(Path path, boolean z) throws IOException {
        path.getClass();
        okio.internal.FileSystem.commonDeleteRecursively(this, path, z);
    }

    public he4 listRecursively(Path path, boolean z) {
        path.getClass();
        return okio.internal.FileSystem.commonListRecursively(this, path, z);
    }
}
