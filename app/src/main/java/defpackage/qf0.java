package defpackage;

import android.graphics.Color;
import android.util.TimingLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qf0 {
    public static final Comparator g = new qf0$a();
    public final int[] a;
    public final int[] b;
    public final List c;
    public final hp3$c[] e;
    public final float[] f = new float[3];
    public final TimingLogger d = null;

    public qf0(int[] iArr, int i, hp3$c[] hp3_cArr) {
        this.e = hp3_cArr;
        int[] iArr2 = new int[32768];
        this.b = iArr2;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int iG = g(iArr[i2]);
            iArr[i2] = iG;
            iArr2[iG] = iArr2[iG] + 1;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 32768; i4++) {
            if (iArr2[i4] > 0 && l(i4)) {
                iArr2[i4] = 0;
            }
            if (iArr2[i4] > 0) {
                i3++;
            }
        }
        int[] iArr3 = new int[i3];
        this.a = iArr3;
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                iArr3[i5] = i6;
                i5++;
            }
        }
        if (i3 > i) {
            this.c = h(i);
            return;
        }
        this.c = new ArrayList();
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = iArr3[i7];
            this.c.add(new hp3$e(a(i8), iArr2[i8]));
        }
    }

    public static int a(int i) {
        return b(k(i), j(i), i(i));
    }

    public static int b(int i, int i2, int i3) {
        return Color.rgb(f(i, 5, 8), f(i2, 5, 8), f(i3, 5, 8));
    }

    public static void e(int[] iArr, int i, int i2, int i3) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = i(i4) | (j(i4) << 10) | (k(i4) << 5);
                i2++;
            }
            return;
        }
        if (i != -1) {
            return;
        }
        while (i2 <= i3) {
            int i5 = iArr[i2];
            iArr[i2] = k(i5) | (i(i5) << 10) | (j(i5) << 5);
            i2++;
        }
    }

    public static int f(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public static int g(int i) {
        return f(Color.blue(i), 8, 5) | (f(Color.red(i), 8, 5) << 10) | (f(Color.green(i), 8, 5) << 5);
    }

    public static int i(int i) {
        return i & 31;
    }

    public static int j(int i) {
        return (i >> 5) & 31;
    }

    public static int k(int i) {
        return (i >> 10) & 31;
    }

    public final List c(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            hp3$e hp3_eD = ((qf0$b) it.next()).d();
            if (!n(hp3_eD)) {
                arrayList.add(hp3_eD);
            }
        }
        return arrayList;
    }

    public List d() {
        return this.c;
    }

    public final List h(int i) {
        PriorityQueue priorityQueue = new PriorityQueue(i, g);
        priorityQueue.offer(new qf0$b(this, 0, this.a.length - 1));
        o(priorityQueue, i);
        return c(priorityQueue);
    }

    public final boolean l(int i) {
        int iA = a(i);
        vf0.g(iA, this.f);
        return m(iA, this.f);
    }

    public final boolean m(int i, float[] fArr) {
        hp3$c[] hp3_cArr = this.e;
        if (hp3_cArr != null && hp3_cArr.length > 0) {
            int length = hp3_cArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (!this.e[i2].a(i, fArr)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean n(hp3$e hp3_e) {
        return m(hp3_e.e(), hp3_e.c());
    }

    public final void o(PriorityQueue priorityQueue, int i) {
        qf0$b qf0_b;
        while (priorityQueue.size() < i && (qf0_b = (qf0$b) priorityQueue.poll()) != null && qf0_b.a()) {
            priorityQueue.offer(qf0_b.h());
            priorityQueue.offer(qf0_b);
        }
    }
}
