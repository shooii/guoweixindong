package io.netty.buffer.search;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KmpSearchProcessorFactory extends AbstractSearchProcessorFactory {
    private final int[] jumpTable;
    private final byte[] needle;

    public KmpSearchProcessorFactory(byte[] bArr) {
        this.needle = (byte[]) bArr.clone();
        int i = 1;
        this.jumpTable = new int[bArr.length + 1];
        int i2 = 0;
        while (i < bArr.length) {
            while (i2 > 0 && bArr[i2] != bArr[i]) {
                i2 = this.jumpTable[i2];
            }
            if (bArr[i2] == bArr[i]) {
                i2++;
            }
            i++;
            this.jumpTable[i] = i2;
        }
    }

    @Override // io.netty.buffer.search.SearchProcessorFactory
    public KmpSearchProcessorFactory$Processor newSearchProcessor() {
        return new KmpSearchProcessorFactory$Processor(this.needle, this.jumpTable);
    }

    @Override // io.netty.buffer.search.SearchProcessorFactory
    public /* bridge */ /* synthetic */ SearchProcessor newSearchProcessor() {
        return newSearchProcessor();
    }
}
