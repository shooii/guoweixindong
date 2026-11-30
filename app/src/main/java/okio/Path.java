package okio;

import defpackage.if0;
import defpackage.nc2;
import defpackage.xp3;
import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Path implements Comparable<Path> {
    public static final Path$Companion Companion = new Path$Companion(null);
    public static final String DIRECTORY_SEPARATOR;
    private final ByteString bytes;

    static {
        String str = File.separator;
        str.getClass();
        DIRECTORY_SEPARATOR = str;
    }

    public Path(ByteString byteString) {
        byteString.getClass();
        this.bytes = byteString;
    }

    public static final Path get(File file) {
        return Companion.get(file);
    }

    public static /* synthetic */ Path resolve$default(Path path, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return path.resolve(str, z);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(Path path) {
        path.getClass();
        return getBytes$okio().compareTo2(path.getBytes$okio());
    }

    public boolean equals(Object obj) {
        return (obj instanceof Path) && nc2.a(((Path) obj).getBytes$okio(), getBytes$okio());
    }

    public final ByteString getBytes$okio() {
        return this.bytes;
    }

    public final Path getRoot() {
        int iAccess$rootLength = okio.internal.Path.access$rootLength(this);
        if (iAccess$rootLength == -1) {
            return null;
        }
        return new Path(getBytes$okio().substring(0, iAccess$rootLength));
    }

    public final List<String> getSegments() {
        ArrayList arrayList = new ArrayList();
        int iAccess$rootLength = okio.internal.Path.access$rootLength(this);
        int i = 0;
        if (iAccess$rootLength == -1) {
            iAccess$rootLength = 0;
        } else if (iAccess$rootLength < getBytes$okio().size() && getBytes$okio().getByte(iAccess$rootLength) == 92) {
            iAccess$rootLength++;
        }
        int size = getBytes$okio().size();
        int i2 = iAccess$rootLength;
        while (iAccess$rootLength < size) {
            if (getBytes$okio().getByte(iAccess$rootLength) == 47 || getBytes$okio().getByte(iAccess$rootLength) == 92) {
                arrayList.add(getBytes$okio().substring(i2, iAccess$rootLength));
                i2 = iAccess$rootLength + 1;
            }
            iAccess$rootLength++;
        }
        if (i2 < getBytes$okio().size()) {
            arrayList.add(getBytes$okio().substring(i2, getBytes$okio().size()));
        }
        ArrayList arrayList2 = new ArrayList(if0.u(arrayList, 10));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((ByteString) obj).utf8());
        }
        return arrayList2;
    }

    public final List<ByteString> getSegmentsBytes() {
        ArrayList arrayList = new ArrayList();
        int iAccess$rootLength = okio.internal.Path.access$rootLength(this);
        if (iAccess$rootLength == -1) {
            iAccess$rootLength = 0;
        } else if (iAccess$rootLength < getBytes$okio().size() && getBytes$okio().getByte(iAccess$rootLength) == 92) {
            iAccess$rootLength++;
        }
        int size = getBytes$okio().size();
        int i = iAccess$rootLength;
        while (iAccess$rootLength < size) {
            if (getBytes$okio().getByte(iAccess$rootLength) == 47 || getBytes$okio().getByte(iAccess$rootLength) == 92) {
                arrayList.add(getBytes$okio().substring(i, iAccess$rootLength));
                i = iAccess$rootLength + 1;
            }
            iAccess$rootLength++;
        }
        if (i < getBytes$okio().size()) {
            arrayList.add(getBytes$okio().substring(i, getBytes$okio().size()));
        }
        return arrayList;
    }

    public int hashCode() {
        return getBytes$okio().hashCode();
    }

    public final boolean isAbsolute() {
        return okio.internal.Path.access$rootLength(this) != -1;
    }

    public final boolean isRelative() {
        return okio.internal.Path.access$rootLength(this) == -1;
    }

    public final boolean isRoot() {
        return okio.internal.Path.access$rootLength(this) == getBytes$okio().size();
    }

    public final String name() {
        return nameBytes().utf8();
    }

    public final ByteString nameBytes() {
        int iAccess$getIndexOfLastSlash = okio.internal.Path.access$getIndexOfLastSlash(this);
        if (iAccess$getIndexOfLastSlash != -1) {
            return ByteString.substring$default(getBytes$okio(), iAccess$getIndexOfLastSlash + 1, 0, 2, null);
        }
        return (volumeLetter() == null || getBytes$okio().size() != 2) ? getBytes$okio() : ByteString.EMPTY;
    }

    public final Path normalized() {
        return Companion.get(toString(), true);
    }

    public final Path parent() {
        if (nc2.a(getBytes$okio(), okio.internal.Path.access$getDOT$p()) || nc2.a(getBytes$okio(), okio.internal.Path.access$getSLASH$p()) || nc2.a(getBytes$okio(), okio.internal.Path.access$getBACKSLASH$p()) || okio.internal.Path.access$lastSegmentIsDotDot(this)) {
            return null;
        }
        int iAccess$getIndexOfLastSlash = okio.internal.Path.access$getIndexOfLastSlash(this);
        if (iAccess$getIndexOfLastSlash == 2 && volumeLetter() != null) {
            if (getBytes$okio().size() == 3) {
                return null;
            }
            return new Path(ByteString.substring$default(getBytes$okio(), 0, 3, 1, null));
        }
        if (iAccess$getIndexOfLastSlash == 1 && getBytes$okio().startsWith(okio.internal.Path.access$getBACKSLASH$p())) {
            return null;
        }
        if (iAccess$getIndexOfLastSlash != -1 || volumeLetter() == null) {
            if (iAccess$getIndexOfLastSlash == -1) {
                return new Path(okio.internal.Path.access$getDOT$p());
            }
            return iAccess$getIndexOfLastSlash == 0 ? new Path(ByteString.substring$default(getBytes$okio(), 0, 1, 1, null)) : new Path(ByteString.substring$default(getBytes$okio(), 0, iAccess$getIndexOfLastSlash, 1, null));
        }
        if (getBytes$okio().size() == 2) {
            return null;
        }
        return new Path(ByteString.substring$default(getBytes$okio(), 0, 2, 1, null));
    }

    public final Path relativeTo(Path path) {
        path.getClass();
        if (!nc2.a(getRoot(), path.getRoot())) {
            xp3.a("Paths of different roots cannot be relative to each other: ", this, path);
            return null;
        }
        List<ByteString> segmentsBytes = getSegmentsBytes();
        List<ByteString> segmentsBytes2 = path.getSegmentsBytes();
        int iMin = Math.min(segmentsBytes.size(), segmentsBytes2.size());
        int i = 0;
        while (i < iMin && nc2.a(segmentsBytes.get(i), segmentsBytes2.get(i))) {
            i++;
        }
        if (i == iMin && getBytes$okio().size() == path.getBytes$okio().size()) {
            return Path$Companion.get$default(Companion, ".", false, 1, (Object) null);
        }
        if (segmentsBytes2.subList(i, segmentsBytes2.size()).indexOf(okio.internal.Path.access$getDOT_DOT$p()) != -1) {
            xp3.a("Impossible relative path to resolve: ", this, path);
            return null;
        }
        Buffer buffer = new Buffer();
        ByteString byteStringAccess$getSlash = okio.internal.Path.access$getSlash(path);
        if (byteStringAccess$getSlash == null && (byteStringAccess$getSlash = okio.internal.Path.access$getSlash(this)) == null) {
            byteStringAccess$getSlash = okio.internal.Path.access$toSlash(DIRECTORY_SEPARATOR);
        }
        int size = segmentsBytes2.size();
        for (int i2 = i; i2 < size; i2++) {
            buffer.write(okio.internal.Path.access$getDOT_DOT$p());
            buffer.write(byteStringAccess$getSlash);
        }
        int size2 = segmentsBytes.size();
        while (i < size2) {
            buffer.write(segmentsBytes.get(i));
            buffer.write(byteStringAccess$getSlash);
            i++;
        }
        return okio.internal.Path.toPath(buffer, false);
    }

    public final Path resolve(String str) {
        str.getClass();
        return okio.internal.Path.commonResolve(this, okio.internal.Path.toPath(new Buffer().writeUtf8(str), false), false);
    }

    public final File toFile() {
        return new File(toString());
    }

    public final java.nio.file.Path toNioPath() {
        java.nio.file.Path path = Paths.get(toString(), new String[0]);
        path.getClass();
        return path;
    }

    public String toString() {
        return getBytes$okio().utf8();
    }

    public final Character volumeLetter() {
        if (ByteString.indexOf$default(getBytes$okio(), okio.internal.Path.access$getSLASH$p(), 0, 2, (Object) null) != -1 || getBytes$okio().size() < 2 || getBytes$okio().getByte(1) != 58) {
            return null;
        }
        char c = (char) getBytes$okio().getByte(0);
        if (('a' > c || c >= '{') && ('A' > c || c >= '[')) {
            return null;
        }
        return Character.valueOf(c);
    }

    public static final Path get(File file, boolean z) {
        return Companion.get(file, z);
    }

    public static final Path get(String str) {
        return Companion.get(str);
    }

    public static final Path get(String str, boolean z) {
        return Companion.get(str, z);
    }

    public static final Path get(java.nio.file.Path path) {
        return Companion.get(path);
    }

    public static /* synthetic */ Path resolve$default(Path path, ByteString byteString, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return path.resolve(byteString, z);
    }

    public static final Path get(java.nio.file.Path path, boolean z) {
        return Companion.get(path, z);
    }

    public static /* synthetic */ Path resolve$default(Path path, Path path2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return path.resolve(path2, z);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Path path) {
        return compareTo2(path);
    }

    public final Path resolve(Path path, boolean z) {
        path.getClass();
        return okio.internal.Path.commonResolve(this, path, z);
    }

    public final Path resolve(Path path) {
        path.getClass();
        return okio.internal.Path.commonResolve(this, path, false);
    }

    public final Path resolve(ByteString byteString) {
        byteString.getClass();
        return okio.internal.Path.commonResolve(this, okio.internal.Path.toPath(new Buffer().write(byteString), false), false);
    }

    public final Path resolve(String str, boolean z) {
        str.getClass();
        return okio.internal.Path.commonResolve(this, okio.internal.Path.toPath(new Buffer().writeUtf8(str), false), z);
    }

    public final Path resolve(ByteString byteString, boolean z) {
        byteString.getClass();
        return okio.internal.Path.commonResolve(this, okio.internal.Path.toPath(new Buffer().write(byteString), false), z);
    }
}
