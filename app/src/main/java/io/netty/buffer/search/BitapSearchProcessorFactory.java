package io.netty.buffer.search;

import com.umeng.analytics.pro.bc;
import defpackage.wk5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BitapSearchProcessorFactory extends AbstractSearchProcessorFactory {
    private final long[] bitMasks = new long[bc.e];
    private final long successBit;

    public BitapSearchProcessorFactory(byte[] bArr) {
        if (bArr.length > 64) {
            wk5.a("Maximum supported search pattern length is 64, got ", bArr.length);
            throw null;
        }
        long j = 1;
        for (byte b : bArr) {
            long[] jArr = this.bitMasks;
            int i = b & 255;
            jArr[i] = jArr[i] | j;
            j <<= 1;
        }
        this.successBit = 1 << (bArr.length - 1);
    }

    @Override // io.netty.buffer.search.SearchProcessorFactory
    public BitapSearchProcessorFactory$Processor newSearchProcessor() {
        return new BitapSearchProcessorFactory$Processor(this.bitMasks, this.successBit);
    }

    @Override // io.netty.buffer.search.SearchProcessorFactory
    public /* bridge */ /* synthetic */ SearchProcessor newSearchProcessor() {
        return newSearchProcessor();
    }
}
