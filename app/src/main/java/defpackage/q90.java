package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q90 extends ln {
    public int[] i;
    public int[] j;

    @Override // defpackage.ln
    public ng$a b(ng$a ng_a) throws ng$c {
        int[] iArr = this.i;
        if (iArr == null) {
            return ng$a.e;
        }
        if (!f85.E0(ng_a.c)) {
            throw new ng$c(ng_a);
        }
        boolean z = ng_a.b != iArr.length;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 >= ng_a.b) {
                throw new ng$c("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", ng_a);
            }
            z |= i2 != i;
            i++;
        }
        return z ? new ng$a(ng_a.a, iArr.length, ng_a.c) : ng$a.e;
    }

    @Override // defpackage.ln
    public void c() {
        this.j = this.i;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    @Override // defpackage.ng
    public void g(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) fw3.n(this.j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferN = n(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                int iP = (f85.P(this.b.c) * i) + iPosition;
                int i2 = this.b.c;
                if (i2 == 2) {
                    byteBufferN.putShort(byteBuffer.getShort(iP));
                } else if (i2 == 3) {
                    byteBufferN.put(byteBuffer.get(iP));
                } else if (i2 == 4) {
                    byteBufferN.putFloat(byteBuffer.getFloat(iP));
                } else if (i2 == 21) {
                    f85.W0(byteBufferN, f85.a0(byteBuffer, iP));
                } else {
                    if (i2 != 22) {
                        if (i2 == 268435456) {
                            byteBufferN.putShort(byteBuffer.getShort(iP));
                        } else if (i2 == 1342177280) {
                            f85.W0(byteBufferN, f85.a0(byteBuffer, iP));
                        } else if (i2 != 1610612736) {
                            ci2.a("Unexpected encoding: ", this.b.c);
                            return;
                        }
                    }
                    byteBufferN.putInt(byteBuffer.getInt(iP));
                }
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferN.flip();
    }

    @Override // defpackage.ln
    public void m() {
        this.j = null;
        this.i = null;
    }

    public void o(int[] iArr) {
        this.i = iArr;
    }
}
