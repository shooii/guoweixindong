package io.netty.buffer.search;

import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BitapSearchProcessorFactory$Processor implements SearchProcessor {
    private final long[] bitMasks;
    private long currentMask;
    private final long successBit;

    public BitapSearchProcessorFactory$Processor(long[] jArr, long j) {
        this.bitMasks = jArr;
        this.successBit = j;
    }

    public boolean process(byte b) {
        long j = ((this.currentMask << 1) | 1) & PlatformDependent.getLong(this.bitMasks, ((long) b) & 255);
        this.currentMask = j;
        return (this.successBit & j) == 0;
    }

    @Override // io.netty.buffer.search.SearchProcessor
    public void reset() {
        this.currentMask = 0L;
    }
}
