package defpackage;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class kh4$a implements kh4 {
    public final Random a;
    public final int[] b;
    public final int[] c;

    public kh4$a(int[] iArr, Random random) {
        this.b = iArr;
        this.a = random;
        this.c = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            this.c[iArr[i]] = i;
        }
    }

    public static int[] i(int i, Random random) {
        int[] iArr = new int[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = i2 + 1;
            int iNextInt = random.nextInt(i3);
            iArr[i2] = iArr[iNextInt];
            iArr[iNextInt] = i2;
            i2 = i3;
        }
        return iArr;
    }

    @Override // defpackage.kh4
    public int a(int i) {
        int i2 = this.c[i] - 1;
        if (i2 >= 0) {
            return this.b[i2];
        }
        return -1;
    }

    @Override // defpackage.kh4
    public int b(int i) {
        int i2 = this.c[i] + 1;
        int[] iArr = this.b;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    @Override // defpackage.kh4
    public int c() {
        return this.b.length;
    }

    @Override // defpackage.kh4
    public int d() {
        int[] iArr = this.b;
        if (iArr.length > 0) {
            return iArr[iArr.length - 1];
        }
        return -1;
    }

    @Override // defpackage.kh4
    public kh4 e() {
        return new kh4$a(0, new Random(this.a.nextLong()));
    }

    @Override // defpackage.kh4
    public int g() {
        int[] iArr = this.b;
        if (iArr.length > 0) {
            return iArr[0];
        }
        return -1;
    }

    @Override // defpackage.kh4
    public kh4 h(int i, int i2) {
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        int i3 = 0;
        int i4 = 0;
        while (i4 < i2) {
            iArr[i4] = this.a.nextInt(this.b.length + 1);
            int i5 = i4 + 1;
            int iNextInt = this.a.nextInt(i5);
            iArr2[i4] = iArr2[iNextInt];
            iArr2[iNextInt] = i4 + i;
            i4 = i5;
        }
        Arrays.sort(iArr);
        int[] iArr3 = new int[this.b.length + i2];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int[] iArr4 = this.b;
            if (i3 >= iArr4.length + i2) {
                return new kh4$a(iArr3, new Random(this.a.nextLong()));
            }
            if (i6 >= i2 || i7 != iArr[i6]) {
                int i8 = i7 + 1;
                int i9 = iArr4[i7];
                iArr3[i3] = i9;
                if (i9 >= i) {
                    iArr3[i3] = i9 + i2;
                }
                i7 = i8;
            } else {
                iArr3[i3] = iArr2[i6];
                i6++;
            }
            i3++;
        }
    }

    public kh4$a(int i, Random random) {
        this(i(i, random), random);
    }

    public kh4$a(int i) {
        this(i, new Random());
    }
}
