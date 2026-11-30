package io.netty.buffer.search;

import defpackage.xm5;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AhoCorasicSearchProcessorFactory extends AbstractMultiSearchProcessorFactory {
    static final int ALPHABET_SIZE = 256;
    static final int BITS_PER_SYMBOL = 8;
    private final int[] jumpTable;
    private final int[] matchForNeedleId;

    public AhoCorasicSearchProcessorFactory(byte[]... bArr) {
        int i = 0;
        for (byte[] bArr2 : bArr) {
            if (bArr2.length == 0) {
                xm5.a("Needle must be non empty");
                throw null;
            }
        }
        AhoCorasicSearchProcessorFactory$Context ahoCorasicSearchProcessorFactory$ContextBuildTrie = buildTrie(bArr);
        this.jumpTable = ahoCorasicSearchProcessorFactory$ContextBuildTrie.jumpTable;
        this.matchForNeedleId = ahoCorasicSearchProcessorFactory$ContextBuildTrie.matchForNeedleId;
        linkSuffixes();
        while (true) {
            int[] iArr = this.jumpTable;
            if (i >= iArr.length) {
                return;
            }
            int[] iArr2 = this.matchForNeedleId;
            int i2 = iArr[i];
            if (iArr2[i2 >> 8] >= 0) {
                iArr[i] = -i2;
            }
            i++;
        }
    }

    private static AhoCorasicSearchProcessorFactory$Context buildTrie(byte[][] bArr) {
        ArrayList arrayList = new ArrayList(256);
        for (int i = 0; i < 256; i++) {
            arrayList.add(-1);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(-1);
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int iIntValue = 0;
            for (byte b : bArr[i2]) {
                int i3 = iIntValue + (b & 255);
                if (((Integer) arrayList.get(i3)).intValue() == -1) {
                    arrayList.set(i3, Integer.valueOf(arrayList.size()));
                    for (int i4 = 0; i4 < 256; i4++) {
                        arrayList.add(-1);
                    }
                    arrayList2.add(-1);
                }
                iIntValue = ((Integer) arrayList.get(i3)).intValue();
            }
            arrayList2.set(iIntValue >> 8, Integer.valueOf(i2));
        }
        AhoCorasicSearchProcessorFactory$Context ahoCorasicSearchProcessorFactory$Context = new AhoCorasicSearchProcessorFactory$Context(null);
        ahoCorasicSearchProcessorFactory$Context.jumpTable = new int[arrayList.size()];
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            ahoCorasicSearchProcessorFactory$Context.jumpTable[i5] = ((Integer) arrayList.get(i5)).intValue();
        }
        ahoCorasicSearchProcessorFactory$Context.matchForNeedleId = new int[arrayList2.size()];
        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
            ahoCorasicSearchProcessorFactory$Context.matchForNeedleId[i6] = ((Integer) arrayList2.get(i6)).intValue();
        }
        return ahoCorasicSearchProcessorFactory$Context;
    }

    private void linkSuffixes() {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(0);
        int[] iArr = new int[this.matchForNeedleId.length];
        Arrays.fill(iArr, -1);
        while (!arrayDeque.isEmpty()) {
            int iIntValue = ((Integer) arrayDeque.remove()).intValue();
            int i = iIntValue >> 8;
            int i2 = iArr[i];
            if (i2 == -1) {
                i2 = 0;
            }
            int[] iArr2 = this.matchForNeedleId;
            if (iArr2[i] == -1) {
                iArr2[i] = iArr2[i2 >> 8];
            }
            for (int i3 = 0; i3 < 256; i3++) {
                int i4 = iIntValue | i3;
                int[] iArr3 = this.jumpTable;
                int i5 = iArr3[i4];
                int i6 = iArr3[i2 | i3];
                if (i5 != -1) {
                    int i7 = i5 >> 8;
                    if (iIntValue <= 0 || i6 == -1) {
                        i6 = 0;
                    }
                    iArr[i7] = i6;
                    arrayDeque.add(Integer.valueOf(i5));
                } else {
                    if (i6 == -1) {
                        i6 = 0;
                    }
                    iArr3[i4] = i6;
                }
            }
        }
    }

    @Override // io.netty.buffer.search.MultiSearchProcessorFactory, io.netty.buffer.search.SearchProcessorFactory
    public AhoCorasicSearchProcessorFactory$Processor newSearchProcessor() {
        return new AhoCorasicSearchProcessorFactory$Processor(this.jumpTable, this.matchForNeedleId);
    }

    @Override // io.netty.buffer.search.SearchProcessorFactory
    public /* bridge */ /* synthetic */ SearchProcessor newSearchProcessor() {
        return newSearchProcessor();
    }

    @Override // io.netty.buffer.search.MultiSearchProcessorFactory, io.netty.buffer.search.SearchProcessorFactory
    public /* bridge */ /* synthetic */ MultiSearchProcessor newSearchProcessor() {
        return newSearchProcessor();
    }
}
