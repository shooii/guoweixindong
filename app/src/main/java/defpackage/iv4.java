package defpackage;

import com.amap.api.services.core.AMapException;
import java.util.Arrays;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class iv4 {
    public static final int g;
    public static final int[] h;
    public int[] a;
    public long[] b;
    public boolean c;
    public int d;
    public int e;
    public int f;

    static {
        int[] iArr = {5, 11, 23, 47, 97, 197, 397, 797, 1597, 3203, 6421, 12853, 25717, 51437, 102877, 205759, 411527, 823117, 1646237, 3292489, 6584983, 13169977, 26339969, 52679969, 105359939, 210719881, 421439783, 842879579, 1685759167, 433, 877, 1759, 3527, 7057, 14143, 28289, 56591, 113189, 226379, 452759, 905551, 1811107, 3622219, 7244441, 14488931, 28977863, 57955739, 115911563, 231823147, 463646329, 927292699, 1854585413, 953, 1907, 3821, 7643, 15287, 30577, 61169, 122347, 244703, 489407, 978821, 1957651, 3915341, 7830701, 15661423, 31322867, 62645741, 125291483, 250582987, 501165979, 1002331963, 2004663929, 1039, 2081, 4177, 8363, 16729, 33461, 66923, 133853, 267713, 535481, 1070981, 2141977, 4283963, 8567929, 17135863, 34271747, 68543509, 137087021, 274174111, 548348231, 1096696463, 31, 67, 137, 277, 557, 1117, 2237, 4481, 8963, 17929, 35863, 71741, 143483, 286973, 573953, 1147921, 2295859, 4591721, 9183457, 18366923, 36733847, 73467739, 146935499, 293871013, 587742049, 1175484103, 599, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 2411, 4831, 9677, 19373, 38747, 77509, 155027, 310081, 620171, 1240361, 2480729, 4961459, 9922933, 19845871, 39691759, 79383533, 158767069, 317534141, 635068283, 1270136683, 311, 631, 1277, 2557, 5119, 10243, 20507, 41017, 82037, 164089, 328213, 656429, 1312867, 2625761, 5251529, 10503061, 21006137, 42012281, 84024581, 168049163, 336098327, 672196673, 1344393353, 3, 7, 17, 37, 79, 163, 331, 673, 1361, 2729, 5471, 10949, 21911, 43853, 87719, 175447, 350899, 701819, 1403641, 2807303, 5614657, 11229331, 22458671, 44917381, 89834777, 179669557, 359339171, 718678369, 1437356741, 43, 89, 179, 359, 719, 1439, 2879, 5779, 11579, 23159, 46327, 92657, 185323, 370661, 741337, 1482707, 2965421, 5930887, 11861791, 23723597, 47447201, 94894427, 189788857, 379577741, 759155483, 1518310967, 379, 761, 1523, 3049, 6101, 12203, 24407, 48817, 97649, 195311, 390647, 781301, 1562611, 3125257, 6250537, 12501169, 25002389, 50004791, 100009607, 200019221, 400038451, 800076929, 1600153859};
        h = iArr;
        Arrays.sort(iArr);
        g = iArr[iArr.length - 1];
    }

    public iv4(long j, int i) {
        this.f = 18;
        long[] jArr = new long[37];
        this.b = jArr;
        int[] iArr = new int[37];
        this.a = iArr;
        this.c = true;
        int length = (((int) ((j >>> 32) ^ j)) & Integer.MAX_VALUE) % jArr.length;
        jArr[length] = j;
        iArr[length] = i;
        this.e = 36;
        this.d = 1;
    }

    public static int d(int i) {
        int i2 = g;
        if (i >= i2) {
            return i2;
        }
        int[] iArr = h;
        int iBinarySearch = Arrays.binarySearch(iArr, i);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        return iArr[iBinarySearch];
    }

    public boolean a(BiFunction biFunction) {
        long[] jArr = this.b;
        int[] iArr = this.a;
        int length = jArr.length;
        while (true) {
            int i = length - 1;
            if (length <= 0) {
                return true;
            }
            if (this.b[i] != 0 && !((Boolean) biFunction.apply(Long.valueOf(jArr[i]), Integer.valueOf(iArr[i]))).booleanValue()) {
                return false;
            }
            length = i;
        }
    }

    public int b(long j) {
        long[] jArr = this.b;
        int i = ((int) ((j >>> 32) ^ j)) & Integer.MAX_VALUE;
        int length = i % jArr.length;
        long j2 = jArr[length];
        if (j2 == 0) {
            return -1;
        }
        if (j2 == j) {
            return this.a[length];
        }
        int length2 = jArr.length;
        int i2 = (i % (length2 - 2)) + 1;
        int i3 = length;
        do {
            i3 -= i2;
            if (i3 < 0) {
                i3 += length2;
            }
            long j3 = this.b[i3];
            if (j3 == 0) {
                return -1;
            }
            if (j == j3) {
                return this.a[i3];
            }
        } while (i3 != length);
        return -1;
    }

    public final int c(long j) {
        int i = ((int) ((j >>> 32) ^ j)) & Integer.MAX_VALUE;
        long[] jArr = this.b;
        int length = i % jArr.length;
        long j2 = jArr[length];
        boolean z = j2 != 0;
        this.c = false;
        if (!z) {
            this.c = true;
            jArr[length] = j;
            return length;
        }
        if (j2 == j) {
            return (-length) - 1;
        }
        int length2 = jArr.length;
        int i2 = (i % (length2 - 2)) + 1;
        int i3 = length;
        do {
            i3 -= i2;
            if (i3 < 0) {
                i3 += length2;
            }
            long[] jArr2 = this.b;
            long j3 = jArr2[i3];
            if (j3 == 0) {
                this.c = true;
                jArr2[i3] = j;
                return i3;
            }
            if (j3 == j) {
                return (-i3) - 1;
            }
        } while (i3 != length);
        uk5.a("No free or removed slots available. Key set full?!!");
        return 0;
    }

    public void e(long j, int i) {
        long[] jArr;
        int i2 = ((int) ((j >>> 32) ^ j)) & Integer.MAX_VALUE;
        long[] jArr2 = this.b;
        int length = i2 % jArr2.length;
        long j2 = jArr2[length];
        boolean z = false;
        this.c = false;
        if (j2 == 0) {
            this.c = true;
            jArr2[length] = j;
        } else if (j2 == j) {
            length = (-length) - 1;
        } else {
            int length2 = jArr2.length;
            int i3 = (i2 % (length2 - 2)) + 1;
            int i4 = length;
            while (true) {
                i4 -= i3;
                if (i4 < 0) {
                    i4 += length2;
                }
                jArr = this.b;
                long j3 = jArr[i4];
                if (j3 == 0) {
                    this.c = true;
                    jArr[i4] = j;
                } else if (j3 == j) {
                    length = (-i4) - 1;
                    break;
                } else if (i4 == length) {
                }
                length = i4;
                break;
            }
            jArr2 = jArr;
        }
        if (length < 0) {
            length = (-length) - 1;
        } else {
            z = true;
        }
        this.a[length] = i;
        if (!z) {
            return;
        }
        if (this.c) {
            this.e--;
        }
        int i5 = this.d + 1;
        this.d = i5;
        int i6 = this.f;
        if (i5 <= i6 && this.e != 0) {
            return;
        }
        int length3 = jArr2.length;
        if (i5 > i6) {
            length3 = d(length3 << 1);
        }
        long[] jArr3 = this.b;
        int length4 = jArr3.length;
        int[] iArr = this.a;
        this.b = new long[length3];
        this.a = new int[length3];
        while (true) {
            int i7 = length4 - 1;
            if (length4 <= 0) {
                int length5 = this.b.length;
                this.f = Math.min(length5 - 1, (int) (length5 * 0.5f));
                this.e = length5 - this.d;
                return;
            } else {
                long j4 = jArr3[i7];
                if (j4 != 0) {
                    this.a[c(j4)] = iArr[i7];
                }
                length4 = i7;
            }
        }
    }

    public int f(long j, int i) {
        long[] jArr;
        int i2 = ((int) ((j >>> 32) ^ j)) & Integer.MAX_VALUE;
        long[] jArr2 = this.b;
        int length = i2 % jArr2.length;
        long j2 = jArr2[length];
        this.c = false;
        if (j2 == 0) {
            this.c = true;
            jArr2[length] = j;
        } else if (j2 == j) {
            length = (-length) - 1;
        } else {
            int length2 = length;
            while (true) {
                jArr = this.b;
                length2 -= (i2 % (jArr.length - 2)) + 1;
                if (length2 < 0) {
                    length2 += jArr.length;
                }
                long j3 = jArr[length2];
                if (j3 == 0) {
                    this.c = true;
                    jArr[length2] = j;
                } else {
                    if (j3 == j) {
                        length = (-length2) - 1;
                        break;
                    }
                    if (length2 == length) {
                    }
                }
                length = length2;
                break;
            }
            jArr2 = jArr;
        }
        int[] iArr = this.a;
        if (length < 0) {
            return iArr[(-length) - 1];
        }
        iArr[length] = i;
        if (this.c) {
            this.e--;
        }
        int i3 = this.d + 1;
        this.d = i3;
        if (i3 <= this.f && this.e != 0) {
            return i;
        }
        g(jArr2.length);
        int length3 = this.b.length;
        this.f = Math.min(length3 - 1, (int) (length3 * 0.5f));
        this.e = length3 - this.d;
        return i;
    }

    public final void g(int i) {
        if (this.d > this.f) {
            i = d(i << 1);
        }
        long[] jArr = this.b;
        int length = jArr.length;
        int[] iArr = this.a;
        this.b = new long[i];
        this.a = new int[i];
        while (true) {
            int i2 = length - 1;
            if (length <= 0) {
                return;
            }
            long j = jArr[i2];
            if (j != 0) {
                this.a[c(j)] = iArr[i2];
            }
            length = i2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        a(new iv4$a(this, sb));
        sb.append("}");
        return sb.toString();
    }

    public iv4() {
        this.f = 18;
        this.e = 37;
        this.b = new long[37];
        this.a = new int[37];
    }
}
