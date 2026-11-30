package okio.internal;

import defpackage.ap4;
import defpackage.cp4;
import defpackage.ep3;
import defpackage.gi5;
import defpackage.if0;
import defpackage.lj2;
import defpackage.mf0;
import defpackage.nc2;
import defpackage.pf0;
import defpackage.q45;
import defpackage.rj2;
import defpackage.ts0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import okio.FileHandle;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.Path$Companion;
import okio.Sink;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ResourceFileSystem extends FileSystem {
    private static final ResourceFileSystem$Companion Companion = new ResourceFileSystem$Companion(null);
    private static final Path ROOT = Path$Companion.get$default(Path.Companion, "/", false, 1, (Object) null);
    private final ClassLoader classLoader;
    private final lj2 roots$delegate;
    private final FileSystem systemFileSystem;

    public ResourceFileSystem(ClassLoader classLoader, boolean z, FileSystem fileSystem) {
        classLoader.getClass();
        fileSystem.getClass();
        this.classLoader = classLoader;
        this.systemFileSystem = fileSystem;
        this.roots$delegate = rj2.a(new ResourceFileSystem$roots$2(this));
        if (z) {
            getRoots().size();
        }
    }

    public static final /* synthetic */ ClassLoader access$getClassLoader$p(ResourceFileSystem resourceFileSystem) {
        return resourceFileSystem.classLoader;
    }

    public static final /* synthetic */ ResourceFileSystem$Companion access$getCompanion$p() {
        return Companion;
    }

    public static final /* synthetic */ Path access$getROOT$cp() {
        return ROOT;
    }

    public static final /* synthetic */ List access$toClasspathRoots(ResourceFileSystem resourceFileSystem, ClassLoader classLoader) {
        return resourceFileSystem.toClasspathRoots(classLoader);
    }

    private final Path canonicalizeInternal(Path path) {
        return ROOT.resolve(path, true);
    }

    private final List<ep3> getRoots() {
        return (List) this.roots$delegate.getValue();
    }

    private final List<ep3> toClasspathRoots(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources("");
        resources.getClass();
        ArrayList list = Collections.list(resources);
        list.getClass();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = list.get(i2);
            i2++;
            URL url = (URL) obj;
            url.getClass();
            ep3 fileRoot = toFileRoot(url);
            if (fileRoot != null) {
                arrayList.add(fileRoot);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        resources2.getClass();
        ArrayList list2 = Collections.list(resources2);
        list2.getClass();
        ArrayList arrayList2 = new ArrayList();
        int size2 = list2.size();
        while (i < size2) {
            Object obj2 = list2.get(i);
            i++;
            URL url2 = (URL) obj2;
            url2.getClass();
            ep3 jarRoot = toJarRoot(url2);
            if (jarRoot != null) {
                arrayList2.add(jarRoot);
            }
        }
        return pf0.e0(arrayList, arrayList2);
    }

    private final ep3 toFileRoot(URL url) {
        if (nc2.a(url.getProtocol(), "file")) {
            return q45.a(this.systemFileSystem, Path$Companion.get$default(Path.Companion, new File(url.toURI()), false, 1, (Object) null));
        }
        return null;
    }

    private final ep3 toJarRoot(URL url) {
        int iV;
        String string = url.toString();
        string.getClass();
        if (ap4.B(string, "jar:file:", false, 2, null) && (iV = cp4.V(string, "!", 0, false, 6, null)) != -1) {
            return q45.a(ZipFilesKt.openZip(Path$Companion.get$default(Path.Companion, new File(URI.create(string.substring(4, iV))), false, 1, (Object) null), this.systemFileSystem, ResourceFileSystem$toJarRoot$zip$1.INSTANCE), ROOT);
        }
        return null;
    }

    private final String toRelativePath(Path path) {
        return canonicalizeInternal(path).relativeTo(ROOT).toString();
    }

    @Override // okio.FileSystem
    public Sink appendingSink(Path path, boolean z) throws IOException {
        path.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void atomicMove(Path path, Path path2) throws IOException {
        path.getClass();
        path2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public Path canonicalize(Path path) {
        path.getClass();
        return canonicalizeInternal(path);
    }

    @Override // okio.FileSystem
    public void createDirectory(Path path, boolean z) throws IOException {
        path.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void createSymlink(Path path, Path path2) throws IOException {
        path.getClass();
        path2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void delete(Path path, boolean z) throws IOException {
        path.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public List<Path> list(Path path) throws FileNotFoundException {
        path.getClass();
        String relativePath = toRelativePath(path);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (ep3 ep3Var : getRoots()) {
            FileSystem fileSystem = (FileSystem) ep3Var.component1();
            Path path2 = (Path) ep3Var.component2();
            try {
                List<Path> list = fileSystem.list(path2.resolve(relativePath));
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (ResourceFileSystem$Companion.access$keepPath(Companion, (Path) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(if0.u(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(Companion.removeBase((Path) obj2, path2));
                }
                mf0.y(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return pf0.j0(linkedHashSet);
        }
        gi5.a("file not found: ", path);
        return null;
    }

    @Override // okio.FileSystem
    public List<Path> listOrNull(Path path) {
        path.getClass();
        String relativePath = toRelativePath(path);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<ep3> it = getRoots().iterator();
        boolean z = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            ep3 next = it.next();
            FileSystem fileSystem = (FileSystem) next.component1();
            Path path2 = (Path) next.component2();
            List<Path> listListOrNull = fileSystem.listOrNull(path2.resolve(relativePath));
            if (listListOrNull != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listListOrNull) {
                    if (ResourceFileSystem$Companion.access$keepPath(Companion, (Path) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(if0.u(arrayList2, 10));
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    arrayList3.add(Companion.removeBase((Path) obj2, path2));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                mf0.y(linkedHashSet, arrayList);
                z = true;
            }
        }
        if (z) {
            return pf0.j0(linkedHashSet);
        }
        return null;
    }

    @Override // okio.FileSystem
    public FileMetadata metadataOrNull(Path path) throws IOException {
        path.getClass();
        if (!ResourceFileSystem$Companion.access$keepPath(Companion, path)) {
            return null;
        }
        String relativePath = toRelativePath(path);
        for (ep3 ep3Var : getRoots()) {
            FileMetadata fileMetadataMetadataOrNull = ((FileSystem) ep3Var.component1()).metadataOrNull(((Path) ep3Var.component2()).resolve(relativePath));
            if (fileMetadataMetadataOrNull != null) {
                return fileMetadataMetadataOrNull;
            }
        }
        return null;
    }

    @Override // okio.FileSystem
    public FileHandle openReadOnly(Path path) throws FileNotFoundException {
        path.getClass();
        if (!ResourceFileSystem$Companion.access$keepPath(Companion, path)) {
            gi5.a("file not found: ", path);
            return null;
        }
        String relativePath = toRelativePath(path);
        Iterator<ep3> it = getRoots().iterator();
        while (it.hasNext()) {
            ep3 next = it.next();
            try {
                return ((FileSystem) next.component1()).openReadOnly(((Path) next.component2()).resolve(relativePath));
            } catch (FileNotFoundException unused) {
            }
        }
        gi5.a("file not found: ", path);
        return null;
    }

    @Override // okio.FileSystem
    public FileHandle openReadWrite(Path path, boolean z, boolean z2) throws IOException {
        path.getClass();
        throw new IOException("resources are not writable");
    }

    @Override // okio.FileSystem
    public Sink sink(Path path, boolean z) throws IOException {
        path.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public Source source(Path path) throws FileNotFoundException {
        Source source;
        path.getClass();
        if (!ResourceFileSystem$Companion.access$keepPath(Companion, path)) {
            gi5.a("file not found: ", path);
            return null;
        }
        Path path2 = ROOT;
        InputStream resourceAsStream = this.classLoader.getResourceAsStream(Path.resolve$default(path2, path, false, 2, (Object) null).relativeTo(path2).toString());
        if (resourceAsStream != null && (source = Okio.source(resourceAsStream)) != null) {
            return source;
        }
        gi5.a("file not found: ", path);
        return null;
    }

    public /* synthetic */ ResourceFileSystem(ClassLoader classLoader, boolean z, FileSystem fileSystem, int i, ts0 ts0Var) {
        this(classLoader, z, (i & 4) != 0 ? FileSystem.SYSTEM : fileSystem);
    }
}
