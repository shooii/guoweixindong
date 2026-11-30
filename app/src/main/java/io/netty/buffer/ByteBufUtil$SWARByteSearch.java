package io.netty.buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ByteBufUtil$SWARByteSearch {
    private ByteBufUtil$SWARByteSearch() {
    }

    public static /* synthetic */ long access$200(byte b) {
        return compilePattern(b);
    }

    public static /* synthetic */ int access$300(long j, long j2, boolean z) {
        return firstAnyPattern(j, j2, z);
    }

    private static long compilePattern(byte b) {
        return (((long) b) & 255) * 72340172838076673L;
    }

    private static int firstAnyPattern(long j, long j2, boolean z) {
        long j3 = j ^ j2;
        long j4 = ~(j3 | ((j3 & 9187201950435737471L) + 9187201950435737471L) | 9187201950435737471L);
        return (z ? Long.numberOfLeadingZeros(j4) : Long.numberOfTrailingZeros(j4)) >>> 3;
    }
}
