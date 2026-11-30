package okio.internal;

import defpackage.ae;
import defpackage.de4;
import defpackage.r75;
import kotlin.jvm.functions.Function3;
import okio.Buffer;
import okio.ByteString;
import okio.C0000SegmentedByteString;
import okio.Segment;

/* JADX INFO: renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SegmentedByteString {
    public static final int binarySearch(int[] iArr, int i, int i2, int i3) {
        iArr.getClass();
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else {
                if (i6 <= i) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return (-i2) - 1;
    }

    public static final void commonCopyInto(C0000SegmentedByteString c0000SegmentedByteString, int i, byte[] bArr, int i2, int i3) {
        c0000SegmentedByteString.getClass();
        bArr.getClass();
        long j = i3;
        okio.SegmentedByteString.checkOffsetAndCount(c0000SegmentedByteString.size(), i, j);
        okio.SegmentedByteString.checkOffsetAndCount(bArr.length, i2, j);
        int i4 = i3 + i;
        int iSegment = segment(c0000SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c0000SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i6 = c0000SegmentedByteString.getDirectory$okio()[iSegment] - i5;
            int i7 = c0000SegmentedByteString.getDirectory$okio()[c0000SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            int i8 = i7 + (i - i5);
            ae.d(c0000SegmentedByteString.getSegments$okio()[iSegment], bArr, i2, i8, i8 + iMin);
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(C0000SegmentedByteString c0000SegmentedByteString, Object obj) {
        c0000SegmentedByteString.getClass();
        if (obj == c0000SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c0000SegmentedByteString.size() && c0000SegmentedByteString.rangeEquals(0, byteString, 0, c0000SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(C0000SegmentedByteString c0000SegmentedByteString) {
        c0000SegmentedByteString.getClass();
        return c0000SegmentedByteString.getDirectory$okio()[c0000SegmentedByteString.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(C0000SegmentedByteString c0000SegmentedByteString) {
        c0000SegmentedByteString.getClass();
        int hashCode$okio = c0000SegmentedByteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = c0000SegmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = c0000SegmentedByteString.getDirectory$okio()[length + i];
            int i5 = c0000SegmentedByteString.getDirectory$okio()[i];
            byte[] bArr = c0000SegmentedByteString.getSegments$okio()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        c0000SegmentedByteString.setHashCode$okio(i2);
        return i2;
    }

    public static final byte commonInternalGet(C0000SegmentedByteString c0000SegmentedByteString, int i) {
        c0000SegmentedByteString.getClass();
        okio.SegmentedByteString.checkOffsetAndCount(c0000SegmentedByteString.getDirectory$okio()[c0000SegmentedByteString.getSegments$okio().length - 1], i, 1L);
        int iSegment = segment(c0000SegmentedByteString, i);
        return c0000SegmentedByteString.getSegments$okio()[iSegment][(i - (iSegment == 0 ? 0 : c0000SegmentedByteString.getDirectory$okio()[iSegment - 1])) + c0000SegmentedByteString.getDirectory$okio()[c0000SegmentedByteString.getSegments$okio().length + iSegment]];
    }

    public static final boolean commonRangeEquals(C0000SegmentedByteString c0000SegmentedByteString, int i, byte[] bArr, int i2, int i3) {
        c0000SegmentedByteString.getClass();
        bArr.getClass();
        if (i < 0 || i > c0000SegmentedByteString.size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iSegment = segment(c0000SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c0000SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i6 = c0000SegmentedByteString.getDirectory$okio()[iSegment] - i5;
            int i7 = c0000SegmentedByteString.getDirectory$okio()[c0000SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!okio.SegmentedByteString.arrayRangeEquals(c0000SegmentedByteString.getSegments$okio()[iSegment], i7 + (i - i5), bArr, i2, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }

    public static final ByteString commonSubstring(C0000SegmentedByteString c0000SegmentedByteString, int i, int i2) {
        c0000SegmentedByteString.getClass();
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c0000SegmentedByteString, i2);
        if (i < 0) {
            de4.a("beginIndex=", i, " < 0");
            return null;
        }
        if (iResolveDefaultParameter > c0000SegmentedByteString.size()) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " > length(" + c0000SegmentedByteString.size() + ')').toString());
        }
        int i3 = iResolveDefaultParameter - i;
        if (i3 < 0) {
            r75.a("endIndex=", iResolveDefaultParameter, " < beginIndex=", i);
            return null;
        }
        if (i == 0 && iResolveDefaultParameter == c0000SegmentedByteString.size()) {
            return c0000SegmentedByteString;
        }
        if (i == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c0000SegmentedByteString, i);
        int iSegment2 = segment(c0000SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) ae.l(c0000SegmentedByteString.getSegments$okio(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i4 = iSegment;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(c0000SegmentedByteString.getDirectory$okio()[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr.length] = c0000SegmentedByteString.getDirectory$okio()[c0000SegmentedByteString.getSegments$okio().length + i4];
                if (i4 == iSegment2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iSegment != 0 ? c0000SegmentedByteString.getDirectory$okio()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i - i7);
        return new C0000SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(C0000SegmentedByteString c0000SegmentedByteString) {
        c0000SegmentedByteString.getClass();
        byte[] bArr = new byte[c0000SegmentedByteString.size()];
        int length = c0000SegmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = c0000SegmentedByteString.getDirectory$okio()[length + i];
            int i5 = c0000SegmentedByteString.getDirectory$okio()[i];
            int i6 = i5 - i2;
            ae.d(c0000SegmentedByteString.getSegments$okio()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public static final void commonWrite(C0000SegmentedByteString c0000SegmentedByteString, Buffer buffer, int i, int i2) {
        c0000SegmentedByteString.getClass();
        buffer.getClass();
        int i3 = i + i2;
        int iSegment = segment(c0000SegmentedByteString, i);
        while (i < i3) {
            int i4 = iSegment == 0 ? 0 : c0000SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i5 = c0000SegmentedByteString.getDirectory$okio()[iSegment] - i4;
            int i6 = c0000SegmentedByteString.getDirectory$okio()[c0000SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i3, i5 + i4) - i;
            int i7 = i6 + (i - i4);
            Segment segment = new Segment(c0000SegmentedByteString.getSegments$okio()[iSegment], i7, i7 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                segment2.getClass();
                Segment segment3 = segment2.prev;
                segment3.getClass();
                segment3.push(segment);
            }
            i += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i2));
    }

    private static final void forEachSegment(C0000SegmentedByteString c0000SegmentedByteString, int i, int i2, Function3 function3) {
        int iSegment = segment(c0000SegmentedByteString, i);
        while (i < i2) {
            int i3 = iSegment == 0 ? 0 : c0000SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i4 = c0000SegmentedByteString.getDirectory$okio()[iSegment] - i3;
            int i5 = c0000SegmentedByteString.getDirectory$okio()[c0000SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i2, i4 + i3) - i;
            function3.b(c0000SegmentedByteString.getSegments$okio()[iSegment], Integer.valueOf(i5 + (i - i3)), Integer.valueOf(iMin));
            i += iMin;
            iSegment++;
        }
    }

    public static final int segment(C0000SegmentedByteString c0000SegmentedByteString, int i) {
        c0000SegmentedByteString.getClass();
        int iBinarySearch = binarySearch(c0000SegmentedByteString.getDirectory$okio(), i + 1, 0, c0000SegmentedByteString.getSegments$okio().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    public static final void forEachSegment(C0000SegmentedByteString c0000SegmentedByteString, Function3 function3) {
        c0000SegmentedByteString.getClass();
        function3.getClass();
        int length = c0000SegmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = c0000SegmentedByteString.getDirectory$okio()[length + i];
            int i4 = c0000SegmentedByteString.getDirectory$okio()[i];
            function3.b(c0000SegmentedByteString.getSegments$okio()[i], Integer.valueOf(i3), Integer.valueOf(i4 - i2));
            i++;
            i2 = i4;
        }
    }

    public static final boolean commonRangeEquals(C0000SegmentedByteString c0000SegmentedByteString, int i, ByteString byteString, int i2, int i3) {
        c0000SegmentedByteString.getClass();
        byteString.getClass();
        if (i < 0 || i > c0000SegmentedByteString.size() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iSegment = segment(c0000SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c0000SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i6 = c0000SegmentedByteString.getDirectory$okio()[iSegment] - i5;
            int i7 = c0000SegmentedByteString.getDirectory$okio()[c0000SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!byteString.rangeEquals(i2, c0000SegmentedByteString.getSegments$okio()[iSegment], i7 + (i - i5), iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }
}
