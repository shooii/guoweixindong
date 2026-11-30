package io.netty.handler.codec;

import io.netty.util.internal.MathUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CodecOutputList$CodecOutputLists implements CodecOutputList$CodecOutputListRecycler {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private int count;
    private int currentIdx;
    private final CodecOutputList[] elements;
    private final int mask;

    public CodecOutputList$CodecOutputLists(int i) {
        this.elements = new CodecOutputList[MathUtil.safeFindNextPositivePowerOfTwo(i)];
        int i2 = 0;
        while (true) {
            CodecOutputList[] codecOutputListArr = this.elements;
            if (i2 >= codecOutputListArr.length) {
                this.count = codecOutputListArr.length;
                this.currentIdx = codecOutputListArr.length;
                this.mask = codecOutputListArr.length - 1;
                return;
            }
            codecOutputListArr[i2] = new CodecOutputList(this, 16, null);
            i2++;
        }
    }

    public CodecOutputList getOrCreate() {
        int i = this.count;
        if (i == 0) {
            return new CodecOutputList(CodecOutputList.access$100(), 4, null);
        }
        this.count = i - 1;
        int i2 = (this.currentIdx - 1) & this.mask;
        CodecOutputList codecOutputList = this.elements[i2];
        this.currentIdx = i2;
        return codecOutputList;
    }

    @Override // io.netty.handler.codec.CodecOutputList$CodecOutputListRecycler
    public void recycle(CodecOutputList codecOutputList) {
        int i = this.currentIdx;
        this.elements[i] = codecOutputList;
        this.currentIdx = this.mask & (i + 1);
        this.count++;
    }
}
