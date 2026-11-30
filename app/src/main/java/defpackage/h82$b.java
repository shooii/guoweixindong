package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class h82$b extends AbstractList implements RandomAccess, Serializable {
    private final h82 parent;

    private h82$b(h82 h82Var) {
        this.parent = h82Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(@CheckForNull Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof h82$b) {
            return this.parent.equals(((h82$b) obj).parent);
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        if (size() != list.size()) {
            return false;
        }
        int iAccess$100 = h82.access$100(this.parent);
        for (Object obj2 : list) {
            if (obj2 instanceof Integer) {
                int i = iAccess$100 + 1;
                if (h82.access$000(this.parent)[iAccess$100] == ((Integer) obj2).intValue()) {
                    iAccess$100 = i;
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer get(int i) {
        return Integer.valueOf(this.parent.get(i));
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return this.parent.hashCode();
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(@CheckForNull Object obj) {
        if (obj instanceof Integer) {
            return this.parent.indexOf(((Integer) obj).intValue());
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(@CheckForNull Object obj) {
        if (obj instanceof Integer) {
            return this.parent.lastIndexOf(((Integer) obj).intValue());
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.parent.length();
    }

    @Override // java.util.AbstractList, java.util.List
    public List<Integer> subList(int i, int i2) {
        return this.parent.subArray(i, i2).asList();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return this.parent.toString();
    }

    public /* synthetic */ h82$b(h82 h82Var, h82$a h82_a) {
        this(h82Var);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return get(i);
    }
}
