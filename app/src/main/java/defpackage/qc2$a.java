package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class qc2$a extends AbstractList implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final int[] array;
    final int end;
    final int start;

    public qc2$a(int[] iArr, int i, int i2) {
        this.array = iArr;
        this.start = i;
        this.end = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(@CheckForNull Object obj) {
        return (obj instanceof Integer) && qc2.a(this.array, ((Integer) obj).intValue(), this.start, this.end) != -1;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qc2$a)) {
            return super.equals(obj);
        }
        qc2$a qc2_a = (qc2$a) obj;
        int size = size();
        if (qc2_a.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.array[this.start + i] != qc2_a.array[qc2_a.start + i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer get(int i) {
        fw3.l(i, size());
        return Integer.valueOf(this.array[this.start + i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iJ = 1;
        for (int i = this.start; i < this.end; i++) {
            iJ = (iJ * 31) + qc2.j(this.array[i]);
        }
        return iJ;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(@CheckForNull Object obj) {
        int iA;
        if (!(obj instanceof Integer) || (iA = qc2.a(this.array, ((Integer) obj).intValue(), this.start, this.end)) < 0) {
            return -1;
        }
        return iA - this.start;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(@CheckForNull Object obj) {
        int iB;
        if (!(obj instanceof Integer) || (iB = qc2.b(this.array, ((Integer) obj).intValue(), this.start, this.end)) < 0) {
            return -1;
        }
        return iB - this.start;
    }

    public Integer set(int i, Integer num) {
        fw3.l(i, size());
        int[] iArr = this.array;
        int i2 = this.start;
        int i3 = iArr[i2 + i];
        iArr[i2 + i] = ((Integer) fw3.n(num)).intValue();
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.end - this.start;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<Integer> subList(int i, int i2) {
        fw3.r(i, i2, size());
        if (i == i2) {
            return Collections.EMPTY_LIST;
        }
        int[] iArr = this.array;
        int i3 = this.start;
        return new qc2$a(iArr, i + i3, i3 + i2);
    }

    public int[] toIntArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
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

    public qc2$a(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        return set(i, (Integer) obj);
    }
}
