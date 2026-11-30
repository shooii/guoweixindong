package defpackage;

import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ct2$c implements xd4 {
    public final oa0 a;
    public final SparseArray b;
    public final long c;
    public final int d;

    public ct2$c(SparseArray sparseArray, long j, int i, long j2, long j3) {
        this.b = sparseArray;
        this.c = j;
        this.d = i;
        this.a = i(sparseArray, j, i, j2, j3);
    }

    public static oa0 i(SparseArray sparseArray, long j, int i, long j2, long j3) {
        int i2;
        List list = (List) sparseArray.get(i);
        if (list == null || list.isEmpty()) {
            return null;
        }
        int size = list.size();
        int[] iArrCopyOf = new int[size];
        long[] jArrCopyOf = new long[size];
        long[] jArrCopyOf2 = new long[size];
        long[] jArrCopyOf3 = new long[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            ct2$c$a ct2_c_a = (ct2$c$a) list.get(i4);
            jArrCopyOf3[i4] = ct2$c$a.c(ct2_c_a);
            jArrCopyOf[i4] = ct2$c$a.a(ct2_c_a);
        }
        while (true) {
            i2 = size - 1;
            if (i3 >= i2) {
                break;
            }
            int i5 = i3 + 1;
            iArrCopyOf[i3] = (int) (jArrCopyOf[i5] - jArrCopyOf[i3]);
            jArrCopyOf2[i3] = jArrCopyOf3[i5] - jArrCopyOf3[i3];
            i3 = i5;
        }
        int i6 = i2;
        while (i6 > 0 && jArrCopyOf3[i6] >= j) {
            i6--;
        }
        iArrCopyOf[i6] = (int) ((j2 + j3) - jArrCopyOf[i6]);
        jArrCopyOf2[i6] = j - jArrCopyOf3[i6];
        if (i6 < i2) {
            nn2.h("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
            int i7 = i6 + 1;
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i7);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i7);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i7);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i7);
        }
        return new oa0(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        oa0 oa0Var = this.a;
        return oa0Var != null ? oa0Var.c(j) : new xd4$a(zd4.c);
    }

    @Override // defpackage.xd4
    public boolean e() {
        return j(this.d);
    }

    @Override // defpackage.xd4
    public long h() {
        return this.c;
    }

    public boolean j(int i) {
        List list = (List) this.b.get(i);
        return (list == null || list.isEmpty()) ? false : true;
    }
}
