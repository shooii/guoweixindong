package defpackage;

import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class mi2 {
    public static final mi2 i = new mi2();
    public short a;
    public int b;
    public int[] c;
    public short d;
    public ou1 e;
    public mi2 f;
    public b61 g;
    public mi2 h;

    public final void a(int i2, int i3, int i4) {
        int[] iArr = this.c;
        if (iArr == null) {
            iArr = new int[6];
            this.c = iArr;
        }
        int i5 = iArr[0];
        if (i5 + 2 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.c = iArr2;
            iArr = iArr2;
        }
        iArr[i5 + 1] = i2;
        int i6 = i5 + 2;
        iArr[i6] = i3 | i4;
        iArr[0] = i6;
    }

    public final mi2 b() {
        ou1 ou1Var = this.e;
        return ou1Var == null ? this : ou1Var.a;
    }

    public final void c(bv bvVar, int i2, boolean z) {
        if ((this.a & 4) != 0) {
            int i3 = this.b;
            if (z) {
                bvVar.h(i3 - i2);
                return;
            } else {
                bvVar.j(i3 - i2);
                return;
            }
        }
        if (z) {
            a(i2, 536870912, bvVar.b);
            bvVar.h(-1);
        } else {
            a(i2, 268435456, bvVar.b);
            bvVar.j(-1);
        }
    }

    public final boolean d(byte[] bArr, int i2) {
        this.a = (short) (this.a | 4);
        this.b = i2;
        int[] iArr = this.c;
        boolean z = false;
        if (iArr == null) {
            return false;
        }
        for (int i3 = iArr[0]; i3 > 0; i3 -= 2) {
            int[] iArr2 = this.c;
            int i4 = iArr2[i3 - 1];
            int i5 = iArr2[i3];
            int i6 = i2 - i4;
            int i7 = 268435455 & i5;
            if ((i5 & (-268435456)) != 268435456) {
                int i8 = i7 + 1;
                bArr[i7] = (byte) (i6 >>> 24);
                i7 += 2;
                bArr[i8] = (byte) (i6 >>> 16);
            } else if (i6 < -32768 || i6 > 32767) {
                int i9 = bArr[i4] & Command.INFO_MAX_PACKET_SIZE;
                if (i9 < 198) {
                    bArr[i4] = (byte) (i9 + 49);
                } else {
                    bArr[i4] = (byte) (i9 + 20);
                }
                z = true;
            }
            bArr[i7] = (byte) (i6 >>> 8);
            bArr[i7 + 1] = (byte) i6;
        }
        return z;
    }
}
