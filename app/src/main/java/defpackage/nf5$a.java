package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nf5$a implements nf5$b {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final pd1 a;
    public final g25 b;
    public final of5 c;
    public final int d;
    public final byte[] e;
    public final op3 f;
    public final int g;
    public final zr1 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public nf5$a(pd1 pd1Var, g25 g25Var, of5 of5Var) throws rp3 {
        this.a = pd1Var;
        this.b = g25Var;
        this.c = of5Var;
        int iMax = Math.max(1, of5Var.c / 10);
        this.g = iMax;
        op3 op3Var = new op3(of5Var.g);
        op3Var.I();
        int I = op3Var.I();
        this.d = I;
        int i = of5Var.b;
        int i2 = (((of5Var.e - (i * 4)) * 8) / (of5Var.f * i)) + 1;
        if (I != i2) {
            throw rp3.createForMalformedContainer("Expected frames per block: " + i2 + "; got: " + I, null);
        }
        int iJ = f85.j(iMax, I);
        this.e = new byte[of5Var.e * iJ];
        this.f = new op3(iJ * h(I, i));
        int i3 = ((of5Var.c * of5Var.e) * 8) / I;
        this.h = new zr1$b().y0("audio/raw").S(i3).t0(i3).o0(h(iMax, i)).T(of5Var.b).z0(of5Var.c).s0(2).P();
    }

    public static int h(int i, int i2) {
        return i * 2 * i2;
    }

    @Override // defpackage.nf5$b
    public void a(int i, long j) {
        qf5 qf5Var = new qf5(this.c, this.d, i, j);
        this.a.j(qf5Var);
        this.b.g(this.h);
        this.b.e(qf5Var.h());
    }

    @Override // defpackage.nf5$b
    public void b(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[LOOP:0: B:6:0x001e->B:12:0x0038, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x001b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nf5$b
    public boolean c(defpackage.od1 r7, long r8) {
        /*
            r6 = this;
            int r0 = r6.g
            int r1 = r6.k
            int r1 = r6.f(r1)
            int r0 = r0 - r1
            int r1 = r6.d
            int r0 = defpackage.f85.j(r0, r1)
            of5 r1 = r6.c
            int r1 = r1.e
            int r0 = r0 * r1
            r1 = 0
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            r2 = 1
            if (r1 != 0) goto L1d
        L1b:
            r1 = r2
            goto L1e
        L1d:
            r1 = 0
        L1e:
            if (r1 != 0) goto L3e
            int r3 = r6.i
            if (r3 >= r0) goto L3e
            int r3 = r0 - r3
            long r3 = (long) r3
            long r3 = java.lang.Math.min(r3, r8)
            int r3 = (int) r3
            byte[] r4 = r6.e
            int r5 = r6.i
            int r3 = r7.read(r4, r5, r3)
            r4 = -1
            if (r3 != r4) goto L38
            goto L1b
        L38:
            int r4 = r6.i
            int r4 = r4 + r3
            r6.i = r4
            goto L1e
        L3e:
            int r7 = r6.i
            of5 r8 = r6.c
            int r8 = r8.e
            int r7 = r7 / r8
            if (r7 <= 0) goto L75
            byte[] r8 = r6.e
            op3 r9 = r6.f
            r6.d(r8, r7, r9)
            int r8 = r6.i
            of5 r9 = r6.c
            int r9 = r9.e
            int r7 = r7 * r9
            int r8 = r8 - r7
            r6.i = r8
            op3 r7 = r6.f
            int r7 = r7.j()
            g25 r8 = r6.b
            op3 r9 = r6.f
            r8.a(r9, r7)
            int r8 = r6.k
            int r8 = r8 + r7
            r6.k = r8
            int r7 = r6.f(r8)
            int r8 = r6.g
            if (r7 < r8) goto L75
            r6.i(r8)
        L75:
            if (r1 == 0) goto L82
            int r7 = r6.k
            int r7 = r6.f(r7)
            if (r7 <= 0) goto L82
            r6.i(r7)
        L82:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf5$a.c(od1, long):boolean");
    }

    public final void d(byte[] bArr, int i, op3 op3Var) {
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < this.c.b; i3++) {
                e(bArr, i2, i3, op3Var.f());
            }
        }
        int iG = g(this.d * i);
        op3Var.f0(0);
        op3Var.e0(iG);
    }

    public final void e(byte[] bArr, int i, int i2, byte[] bArr2) {
        of5 of5Var = this.c;
        int i3 = of5Var.e;
        int i4 = of5Var.b;
        int i5 = (i * i3) + (i2 * 4);
        int i6 = (i4 * 4) + i5;
        int i7 = (i3 / i4) - 4;
        int iN = (short) (((bArr[i5 + 1] & Command.INFO_MAX_PACKET_SIZE) << 8) | (bArr[i5] & Command.INFO_MAX_PACKET_SIZE));
        int iMin = Math.min(bArr[i5 + 2] & Command.INFO_MAX_PACKET_SIZE, 88);
        int i8 = n[iMin];
        int i9 = ((i * this.d * i4) + i2) * 2;
        bArr2[i9] = (byte) (iN & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        bArr2[i9 + 1] = (byte) (iN >> 8);
        for (int i10 = 0; i10 < i7 * 2; i10++) {
            byte b = bArr[((i10 / 8) * i4 * 4) + i6 + ((i10 / 2) % 4)];
            int i11 = i10 % 2 == 0 ? b & 15 : (b & Command.INFO_MAX_PACKET_SIZE) >> 4;
            int i12 = ((((i11 & 7) * 2) + 1) * i8) >> 3;
            if ((i11 & 8) != 0) {
                i12 = -i12;
            }
            iN = f85.n(iN + i12, -32768, 32767);
            i9 += i4 * 2;
            bArr2[i9] = (byte) (iN & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArr2[i9 + 1] = (byte) (iN >> 8);
            int i13 = iMin + m[i11];
            int[] iArr = n;
            iMin = f85.n(i13, 0, iArr.length - 1);
            i8 = iArr[iMin];
        }
    }

    public final int f(int i) {
        return i / (this.c.b * 2);
    }

    public final int g(int i) {
        return h(i, this.c.b);
    }

    public final void i(int i) {
        long jY0 = this.j + f85.Y0(this.l, 1000000L, this.c.c);
        int iG = g(i);
        this.b.b(jY0, 1, iG, this.k - iG, null);
        this.l += (long) i;
        this.k -= iG;
    }
}
