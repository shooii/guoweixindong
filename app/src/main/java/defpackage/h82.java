package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class h82 implements Serializable {
    private static final h82 EMPTY = new h82(new int[0]);
    private final int[] array;
    private final int end;
    private final transient int start;

    private h82(int[] iArr, int i, int i2) {
        this.array = iArr;
        this.start = i;
        this.end = i2;
    }

    public static /* synthetic */ int[] access$000(h82 h82Var) {
        return h82Var.array;
    }

    public static /* synthetic */ int access$100(h82 h82Var) {
        return h82Var.start;
    }

    public static /* synthetic */ h82 access$200() {
        return EMPTY;
    }

    public static h82$c builder(int i) {
        fw3.g(i >= 0, "Invalid initialCapacity: %s", i);
        return new h82$c(i);
    }

    public static h82 copyOf(Iterable<Integer> iterable) {
        return iterable instanceof Collection ? copyOf((Collection<Integer>) iterable) : builder().b(iterable).d();
    }

    private boolean isPartialView() {
        return this.start > 0 || this.end < this.array.length;
    }

    public static h82 of(int i, int... iArr) {
        fw3.e(iArr.length <= 2147483646, "the total number of elements must fit in an int");
        int[] iArr2 = new int[iArr.length + 1];
        iArr2[0] = i;
        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
        return new h82(iArr2);
    }

    public List<Integer> asList() {
        return new h82$b(this, null);
    }

    public boolean contains(int i) {
        return indexOf(i) >= 0;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h82)) {
            return false;
        }
        h82 h82Var = (h82) obj;
        if (length() != h82Var.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (get(i) != h82Var.get(i)) {
                return false;
            }
        }
        return true;
    }

    public int get(int i) {
        fw3.l(i, length());
        return this.array[this.start + i];
    }

    public int hashCode() {
        int iJ = 1;
        for (int i = this.start; i < this.end; i++) {
            iJ = (iJ * 31) + qc2.j(this.array[i]);
        }
        return iJ;
    }

    public int indexOf(int i) {
        for (int i2 = this.start; i2 < this.end; i2++) {
            if (this.array[i2] == i) {
                return i2 - this.start;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.start;
    }

    public int lastIndexOf(int i) {
        int i2;
        int i3 = this.end;
        do {
            i3--;
            i2 = this.start;
            if (i3 < i2) {
                return -1;
            }
        } while (this.array[i3] != i);
        return i3 - i2;
    }

    public int length() {
        return this.end - this.start;
    }

    public Object readResolve() {
        return isEmpty() ? EMPTY : this;
    }

    public h82 subArray(int i, int i2) {
        fw3.r(i, i2, length());
        if (i == i2) {
            return EMPTY;
        }
        int[] iArr = this.array;
        int i3 = this.start;
        return new h82(iArr, i + i3, i3 + i2);
    }

    public int[] toArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(length() * 5);
        sb.append('[');
        sb.append(this.array[this.start]);
        int i = this.start;
        while (true) {
            i++;
            if (i >= this.end) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.array[i]);
        }
    }

    public h82 trimmed() {
        return isPartialView() ? new h82(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    private h82(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    public /* synthetic */ h82(int[] iArr, int i, int i2, h82$a h82_a) {
        this(iArr, i, i2);
    }

    public static h82$c builder() {
        return new h82$c(10);
    }

    public static h82 copyOf(Collection<Integer> collection) {
        return collection.isEmpty() ? EMPTY : new h82(qc2.n(collection));
    }

    public static h82 copyOf(int[] iArr) {
        return iArr.length == 0 ? EMPTY : new h82(Arrays.copyOf(iArr, iArr.length));
    }

    public static h82 of(int i) {
        return new h82(new int[]{i});
    }

    public static h82 of(int i, int i2) {
        return new h82(new int[]{i, i2});
    }

    public static h82 of(int i, int i2, int i3) {
        return new h82(new int[]{i, i2, i3});
    }

    public static h82 of(int i, int i2, int i3, int i4) {
        return new h82(new int[]{i, i2, i3, i4});
    }

    public static h82 of(int i, int i2, int i3, int i4, int i5) {
        return new h82(new int[]{i, i2, i3, i4, i5});
    }

    public static h82 of(int i, int i2, int i3, int i4, int i5, int i6) {
        return new h82(new int[]{i, i2, i3, i4, i5, i6});
    }

    public static h82 of() {
        return EMPTY;
    }
}
