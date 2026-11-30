package io.netty.buffer.search;

import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AhoCorasicSearchProcessorFactory$Processor implements MultiSearchProcessor {
    private long currentPosition;
    private final int[] jumpTable;
    private final int[] matchForNeedleId;

    public AhoCorasicSearchProcessorFactory$Processor(int[] iArr, int[] iArr2) {
        this.jumpTable = iArr;
        this.matchForNeedleId = iArr2;
    }

    @Override // io.netty.buffer.search.MultiSearchProcessor
    public int getFoundNeedleId() {
        return this.matchForNeedleId[((int) this.currentPosition) >> 8];
    }

    public boolean process(byte b) {
        long j = PlatformDependent.getInt(this.jumpTable, this.currentPosition | (((long) b) & 255));
        this.currentPosition = j;
        if (j >= 0) {
            return true;
        }
        this.currentPosition = -j;
        return false;
    }

    @Override // io.netty.buffer.search.SearchProcessor
    public void reset() {
        this.currentPosition = 0L;
    }
}
