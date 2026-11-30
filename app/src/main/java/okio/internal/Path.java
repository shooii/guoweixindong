package okio.internal;

import defpackage.a;
import defpackage.b;
import defpackage.if0;
import defpackage.mf0;
import defpackage.nc2;
import defpackage.pf0;
import defpackage.xp3;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import okio.Buffer;
import okio.ByteString;
import okio.ByteString$Companion;
import okio.Path$Companion;

/* JADX INFO: renamed from: okio.internal.-Path, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Path {
    private static final ByteString ANY_SLASH;
    private static final ByteString BACKSLASH;
    private static final ByteString DOT;
    private static final ByteString DOT_DOT;
    private static final ByteString SLASH;

    static {
        ByteString$Companion byteString$Companion = ByteString.Companion;
        SLASH = byteString$Companion.encodeUtf8("/");
        BACKSLASH = byteString$Companion.encodeUtf8("\\");
        ANY_SLASH = byteString$Companion.encodeUtf8("/\\");
        DOT = byteString$Companion.encodeUtf8(".");
        DOT_DOT = byteString$Companion.encodeUtf8("..");
    }

    public static final /* synthetic */ ByteString access$getBACKSLASH$p() {
        return BACKSLASH;
    }

    public static final /* synthetic */ ByteString access$getDOT$p() {
        return DOT;
    }

    public static final /* synthetic */ ByteString access$getDOT_DOT$p() {
        return DOT_DOT;
    }

    public static final /* synthetic */ int access$getIndexOfLastSlash(okio.Path path) {
        return getIndexOfLastSlash(path);
    }

    public static final /* synthetic */ ByteString access$getSLASH$p() {
        return SLASH;
    }

    public static final /* synthetic */ ByteString access$getSlash(okio.Path path) {
        return getSlash(path);
    }

    public static final /* synthetic */ boolean access$lastSegmentIsDotDot(okio.Path path) {
        return lastSegmentIsDotDot(path);
    }

    public static final /* synthetic */ int access$rootLength(okio.Path path) {
        return rootLength(path);
    }

    public static final /* synthetic */ ByteString access$toSlash(String str) {
        return toSlash(str);
    }

    public static final int commonCompareTo(okio.Path path, okio.Path path2) {
        path.getClass();
        path2.getClass();
        return path.getBytes$okio().compareTo2(path2.getBytes$okio());
    }

    public static final boolean commonEquals(okio.Path path, Object obj) {
        path.getClass();
        return (obj instanceof okio.Path) && nc2.a(((okio.Path) obj).getBytes$okio(), path.getBytes$okio());
    }

    public static final int commonHashCode(okio.Path path) {
        path.getClass();
        return path.getBytes$okio().hashCode();
    }

    public static final boolean commonIsAbsolute(okio.Path path) {
        path.getClass();
        return access$rootLength(path) != -1;
    }

    public static final boolean commonIsRelative(okio.Path path) {
        path.getClass();
        return access$rootLength(path) == -1;
    }

    public static final boolean commonIsRoot(okio.Path path) {
        path.getClass();
        return access$rootLength(path) == path.getBytes$okio().size();
    }

    public static final String commonName(okio.Path path) {
        path.getClass();
        return path.nameBytes().utf8();
    }

    public static final ByteString commonNameBytes(okio.Path path) {
        path.getClass();
        int iAccess$getIndexOfLastSlash = access$getIndexOfLastSlash(path);
        if (iAccess$getIndexOfLastSlash != -1) {
            return ByteString.substring$default(path.getBytes$okio(), iAccess$getIndexOfLastSlash + 1, 0, 2, null);
        }
        return (path.volumeLetter() == null || path.getBytes$okio().size() != 2) ? path.getBytes$okio() : ByteString.EMPTY;
    }

    public static final okio.Path commonNormalized(okio.Path path) {
        path.getClass();
        return okio.Path.Companion.get(path.toString(), true);
    }

    public static final okio.Path commonParent(okio.Path path) {
        path.getClass();
        if (nc2.a(path.getBytes$okio(), access$getDOT$p()) || nc2.a(path.getBytes$okio(), access$getSLASH$p()) || nc2.a(path.getBytes$okio(), access$getBACKSLASH$p()) || access$lastSegmentIsDotDot(path)) {
            return null;
        }
        int iAccess$getIndexOfLastSlash = access$getIndexOfLastSlash(path);
        if (iAccess$getIndexOfLastSlash == 2 && path.volumeLetter() != null) {
            if (path.getBytes$okio().size() == 3) {
                return null;
            }
            return new okio.Path(ByteString.substring$default(path.getBytes$okio(), 0, 3, 1, null));
        }
        if (iAccess$getIndexOfLastSlash == 1 && path.getBytes$okio().startsWith(access$getBACKSLASH$p())) {
            return null;
        }
        if (iAccess$getIndexOfLastSlash != -1 || path.volumeLetter() == null) {
            if (iAccess$getIndexOfLastSlash == -1) {
                return new okio.Path(access$getDOT$p());
            }
            return iAccess$getIndexOfLastSlash == 0 ? new okio.Path(ByteString.substring$default(path.getBytes$okio(), 0, 1, 1, null)) : new okio.Path(ByteString.substring$default(path.getBytes$okio(), 0, iAccess$getIndexOfLastSlash, 1, null));
        }
        if (path.getBytes$okio().size() == 2) {
            return null;
        }
        return new okio.Path(ByteString.substring$default(path.getBytes$okio(), 0, 2, 1, null));
    }

    public static final okio.Path commonRelativeTo(okio.Path path, okio.Path path2) {
        path.getClass();
        path2.getClass();
        if (!nc2.a(path.getRoot(), path2.getRoot())) {
            xp3.a("Paths of different roots cannot be relative to each other: ", path, path2);
            return null;
        }
        List<ByteString> segmentsBytes = path.getSegmentsBytes();
        List<ByteString> segmentsBytes2 = path2.getSegmentsBytes();
        int iMin = Math.min(segmentsBytes.size(), segmentsBytes2.size());
        int i = 0;
        while (i < iMin && nc2.a(segmentsBytes.get(i), segmentsBytes2.get(i))) {
            i++;
        }
        if (i == iMin && path.getBytes$okio().size() == path2.getBytes$okio().size()) {
            return Path$Companion.get$default(okio.Path.Companion, ".", false, 1, (Object) null);
        }
        if (segmentsBytes2.subList(i, segmentsBytes2.size()).indexOf(access$getDOT_DOT$p()) != -1) {
            xp3.a("Impossible relative path to resolve: ", path, path2);
            return null;
        }
        Buffer buffer = new Buffer();
        ByteString byteStringAccess$getSlash = access$getSlash(path2);
        if (byteStringAccess$getSlash == null && (byteStringAccess$getSlash = access$getSlash(path)) == null) {
            byteStringAccess$getSlash = access$toSlash(okio.Path.DIRECTORY_SEPARATOR);
        }
        int size = segmentsBytes2.size();
        for (int i2 = i; i2 < size; i2++) {
            buffer.write(access$getDOT_DOT$p());
            buffer.write(byteStringAccess$getSlash);
        }
        int size2 = segmentsBytes.size();
        while (i < size2) {
            buffer.write(segmentsBytes.get(i));
            buffer.write(byteStringAccess$getSlash);
            i++;
        }
        return toPath(buffer, false);
    }

    public static final okio.Path commonResolve(okio.Path path, okio.Path path2, boolean z) {
        path.getClass();
        path2.getClass();
        if (path2.isAbsolute() || path2.volumeLetter() != null) {
            return path2;
        }
        ByteString slash = getSlash(path);
        if (slash == null && (slash = getSlash(path2)) == null) {
            slash = toSlash(okio.Path.DIRECTORY_SEPARATOR);
        }
        Buffer buffer = new Buffer();
        buffer.write(path.getBytes$okio());
        if (buffer.size() > 0) {
            buffer.write(slash);
        }
        buffer.write(path2.getBytes$okio());
        return toPath(buffer, z);
    }

    public static final okio.Path commonRoot(okio.Path path) {
        path.getClass();
        int iAccess$rootLength = access$rootLength(path);
        if (iAccess$rootLength == -1) {
            return null;
        }
        return new okio.Path(path.getBytes$okio().substring(0, iAccess$rootLength));
    }

    public static final List<String> commonSegments(okio.Path path) {
        path.getClass();
        ArrayList arrayList = new ArrayList();
        int iAccess$rootLength = access$rootLength(path);
        int i = 0;
        if (iAccess$rootLength == -1) {
            iAccess$rootLength = 0;
        } else if (iAccess$rootLength < path.getBytes$okio().size() && path.getBytes$okio().getByte(iAccess$rootLength) == 92) {
            iAccess$rootLength++;
        }
        int size = path.getBytes$okio().size();
        int i2 = iAccess$rootLength;
        while (iAccess$rootLength < size) {
            if (path.getBytes$okio().getByte(iAccess$rootLength) == 47 || path.getBytes$okio().getByte(iAccess$rootLength) == 92) {
                arrayList.add(path.getBytes$okio().substring(i2, iAccess$rootLength));
                i2 = iAccess$rootLength + 1;
            }
            iAccess$rootLength++;
        }
        if (i2 < path.getBytes$okio().size()) {
            arrayList.add(path.getBytes$okio().substring(i2, path.getBytes$okio().size()));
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

    public static final List<ByteString> commonSegmentsBytes(okio.Path path) {
        path.getClass();
        ArrayList arrayList = new ArrayList();
        int iAccess$rootLength = access$rootLength(path);
        if (iAccess$rootLength == -1) {
            iAccess$rootLength = 0;
        } else if (iAccess$rootLength < path.getBytes$okio().size() && path.getBytes$okio().getByte(iAccess$rootLength) == 92) {
            iAccess$rootLength++;
        }
        int size = path.getBytes$okio().size();
        int i = iAccess$rootLength;
        while (iAccess$rootLength < size) {
            if (path.getBytes$okio().getByte(iAccess$rootLength) == 47 || path.getBytes$okio().getByte(iAccess$rootLength) == 92) {
                arrayList.add(path.getBytes$okio().substring(i, iAccess$rootLength));
                i = iAccess$rootLength + 1;
            }
            iAccess$rootLength++;
        }
        if (i < path.getBytes$okio().size()) {
            arrayList.add(path.getBytes$okio().substring(i, path.getBytes$okio().size()));
        }
        return arrayList;
    }

    public static final okio.Path commonToPath(String str, boolean z) {
        str.getClass();
        return toPath(new Buffer().writeUtf8(str), z);
    }

    public static final String commonToString(okio.Path path) {
        path.getClass();
        return path.getBytes$okio().utf8();
    }

    public static final Character commonVolumeLetter(okio.Path path) {
        path.getClass();
        if (ByteString.indexOf$default(path.getBytes$okio(), access$getSLASH$p(), 0, 2, (Object) null) != -1 || path.getBytes$okio().size() < 2 || path.getBytes$okio().getByte(1) != 58) {
            return null;
        }
        char c = (char) path.getBytes$okio().getByte(0);
        if (('a' > c || c >= '{') && ('A' > c || c >= '[')) {
            return null;
        }
        return Character.valueOf(c);
    }

    private static final int getIndexOfLastSlash(okio.Path path) {
        int iLastIndexOf$default = ByteString.lastIndexOf$default(path.getBytes$okio(), SLASH, 0, 2, (Object) null);
        return iLastIndexOf$default != -1 ? iLastIndexOf$default : ByteString.lastIndexOf$default(path.getBytes$okio(), BACKSLASH, 0, 2, (Object) null);
    }

    private static final ByteString getSlash(okio.Path path) {
        ByteString bytes$okio = path.getBytes$okio();
        ByteString byteString = SLASH;
        if (ByteString.indexOf$default(bytes$okio, byteString, 0, 2, (Object) null) != -1) {
            return byteString;
        }
        ByteString bytes$okio2 = path.getBytes$okio();
        ByteString byteString2 = BACKSLASH;
        if (ByteString.indexOf$default(bytes$okio2, byteString2, 0, 2, (Object) null) != -1) {
            return byteString2;
        }
        return null;
    }

    private static final boolean lastSegmentIsDotDot(okio.Path path) {
        return path.getBytes$okio().endsWith(DOT_DOT) && (path.getBytes$okio().size() == 2 || path.getBytes$okio().rangeEquals(path.getBytes$okio().size() + (-3), SLASH, 0, 1) || path.getBytes$okio().rangeEquals(path.getBytes$okio().size() + (-3), BACKSLASH, 0, 1));
    }

    private static final int rootLength(okio.Path path) {
        if (path.getBytes$okio().size() == 0) {
            return -1;
        }
        if (path.getBytes$okio().getByte(0) == 47) {
            return 1;
        }
        if (path.getBytes$okio().getByte(0) == 92) {
            if (path.getBytes$okio().size() <= 2 || path.getBytes$okio().getByte(1) != 92) {
                return 1;
            }
            int iIndexOf = path.getBytes$okio().indexOf(BACKSLASH, 2);
            return iIndexOf == -1 ? path.getBytes$okio().size() : iIndexOf;
        }
        if (path.getBytes$okio().size() > 2 && path.getBytes$okio().getByte(1) == 58 && path.getBytes$okio().getByte(2) == 92) {
            char c = (char) path.getBytes$okio().getByte(0);
            if ('a' <= c && c < '{') {
                return 3;
            }
            if ('A' <= c && c < '[') {
                return 3;
            }
        }
        return -1;
    }

    private static final boolean startsWithVolumeLetterAndColon(Buffer buffer, ByteString byteString) {
        if (!nc2.a(byteString, BACKSLASH) || buffer.size() < 2 || buffer.getByte(1L) != 58) {
            return false;
        }
        char c = (char) buffer.getByte(0L);
        if ('a' > c || c >= '{') {
            return 'A' <= c && c < '[';
        }
        return true;
    }

    public static final okio.Path toPath(Buffer buffer, boolean z) throws EOFException {
        ByteString byteString;
        ByteString byteString2;
        buffer.getClass();
        Buffer buffer2 = new Buffer();
        ByteString slash = null;
        int i = 0;
        while (true) {
            if (!buffer.rangeEquals(0L, SLASH)) {
                byteString = BACKSLASH;
                if (!buffer.rangeEquals(0L, byteString)) {
                    break;
                }
            }
            byte b = buffer.readByte();
            if (slash == null) {
                slash = toSlash(b);
            }
            i++;
        }
        boolean z2 = i >= 2 && nc2.a(slash, byteString);
        if (z2) {
            slash.getClass();
            buffer2.write(slash);
            buffer2.write(slash);
        } else if (i > 0) {
            slash.getClass();
            buffer2.write(slash);
        } else {
            long jIndexOfElement = buffer.indexOfElement(ANY_SLASH);
            if (slash == null) {
                slash = jIndexOfElement == -1 ? toSlash(okio.Path.DIRECTORY_SEPARATOR) : toSlash(buffer.getByte(jIndexOfElement));
            }
            if (startsWithVolumeLetterAndColon(buffer, slash)) {
                if (jIndexOfElement == 2) {
                    buffer2.write(buffer, 3L);
                } else {
                    buffer2.write(buffer, 2L);
                }
            }
        }
        boolean z3 = buffer2.size() > 0;
        ArrayList arrayList = new ArrayList();
        while (!buffer.exhausted()) {
            long jIndexOfElement2 = buffer.indexOfElement(ANY_SLASH);
            if (jIndexOfElement2 == -1) {
                byteString2 = buffer.readByteString();
            } else {
                byteString2 = buffer.readByteString(jIndexOfElement2);
                buffer.readByte();
            }
            ByteString byteString3 = DOT_DOT;
            if (nc2.a(byteString2, byteString3)) {
                if (!z3 || !arrayList.isEmpty()) {
                    if (!z || (!z3 && (arrayList.isEmpty() || nc2.a(pf0.d0(arrayList), byteString3)))) {
                        arrayList.add(byteString2);
                    } else if (!z2 || arrayList.size() != 1) {
                        mf0.D(arrayList);
                    }
                }
            } else if (!nc2.a(byteString2, DOT) && !nc2.a(byteString2, ByteString.EMPTY)) {
                arrayList.add(byteString2);
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                buffer2.write(slash);
            }
            buffer2.write((ByteString) arrayList.get(i2));
        }
        if (buffer2.size() == 0) {
            buffer2.write(DOT);
        }
        return new okio.Path(buffer2.readByteString());
    }

    private static final ByteString toSlash(String str) {
        if (nc2.a(str, "/")) {
            return SLASH;
        }
        if (nc2.a(str, "\\")) {
            return BACKSLASH;
        }
        b.a("not a directory separator: ", str);
        return null;
    }

    private static /* synthetic */ void getANY_SLASH$annotations() {
    }

    private static /* synthetic */ void getBACKSLASH$annotations() {
    }

    private static /* synthetic */ void getDOT$annotations() {
    }

    private static /* synthetic */ void getDOT_DOT$annotations() {
    }

    private static /* synthetic */ void getSLASH$annotations() {
    }

    private static final ByteString toSlash(byte b) {
        if (b == 47) {
            return SLASH;
        }
        if (b == 92) {
            return BACKSLASH;
        }
        a.a("not a directory separator: ", b);
        return null;
    }

    public static final okio.Path commonResolve(okio.Path path, ByteString byteString, boolean z) {
        path.getClass();
        byteString.getClass();
        return commonResolve(path, toPath(new Buffer().write(byteString), false), z);
    }

    public static final okio.Path commonResolve(okio.Path path, Buffer buffer, boolean z) {
        path.getClass();
        buffer.getClass();
        return commonResolve(path, toPath(buffer, false), z);
    }

    public static final okio.Path commonResolve(okio.Path path, String str, boolean z) {
        path.getClass();
        str.getClass();
        return commonResolve(path, toPath(new Buffer().writeUtf8(str), false), z);
    }
}
