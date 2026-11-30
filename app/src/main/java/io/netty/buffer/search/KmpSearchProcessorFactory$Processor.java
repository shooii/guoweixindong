package io.netty.buffer.search;

import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KmpSearchProcessorFactory$Processor implements SearchProcessor {
    private long currentPosition;
    private final int[] jumpTable;
    private final byte[] needle;

    public KmpSearchProcessorFactory$Processor(byte[] bArr, int[] iArr) {
        this.needle = bArr;
        this.jumpTable = iArr;
    }

    public boolean process(byte b) {
        while (true) {
            long j = this.currentPosition;
            if (j <= 0 || PlatformDependent.getByte(this.needle, j) == b) {
                break;
            }
            this.currentPosition = PlatformDependent.getInt(this.jumpTable, this.currentPosition);
        }
        if (PlatformDependent.getByte(this.needle, this.currentPosition) == b) {
            this.currentPosition++;
        }
        long j2 = this.currentPosition;
        if (j2 != this.needle.length) {
            return true;
        }
        this.currentPosition = PlatformDependent.getInt(this.jumpTable, j2);
        return false;
    }

    @Override // io.netty.buffer.search.SearchProcessor
    public void reset() {
        this.currentPosition = 0L;
    }
}
