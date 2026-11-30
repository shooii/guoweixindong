package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class gg0 extends dg0 {
    private static final int ENDPOINT = -2;
    private transient int firstEntry;
    private transient int lastEntry;

    @CheckForNull
    private transient int[] predecessor;

    @CheckForNull
    private transient int[] successor;

    public gg0() {
    }

    public static <E> gg0 create(Collection<? extends E> collection) {
        gg0 gg0VarCreateWithExpectedSize = createWithExpectedSize(collection.size());
        gg0VarCreateWithExpectedSize.addAll(collection);
        return gg0VarCreateWithExpectedSize;
    }

    public static <E> gg0 createWithExpectedSize(int i) {
        return new gg0(i);
    }

    private int getPredecessor(int i) {
        return requirePredecessors()[i] - 1;
    }

    private int[] requirePredecessors() {
        int[] iArr = this.predecessor;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private int[] requireSuccessors() {
        int[] iArr = this.successor;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private void setPredecessor(int i, int i2) {
        requirePredecessors()[i] = i2 + 1;
    }

    private void setSucceeds(int i, int i2) {
        if (i == -2) {
            this.firstEntry = i2;
        } else {
            setSuccessor(i, i2);
        }
        if (i2 == -2) {
            this.lastEntry = i;
        } else {
            setPredecessor(i2, i);
        }
    }

    private void setSuccessor(int i, int i2) {
        requireSuccessors()[i] = i2 + 1;
    }

    @Override // defpackage.dg0
    public int adjustAfterRemove(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // defpackage.dg0
    public int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.predecessor = new int[iAllocArrays];
        this.successor = new int[iAllocArrays];
        return iAllocArrays;
    }

    @Override // defpackage.dg0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.firstEntry = -2;
        this.lastEntry = -2;
        int[] iArr = this.predecessor;
        if (iArr != null && this.successor != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.successor, 0, size(), 0);
        }
        super.clear();
    }

    @Override // defpackage.dg0
    public Set<Object> convertToHashFloodingResistantImplementation() {
        Set<Object> setConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.predecessor = null;
        this.successor = null;
        return setConvertToHashFloodingResistantImplementation;
    }

    @Override // defpackage.dg0
    public int firstEntryIndex() {
        return this.firstEntry;
    }

    @Override // defpackage.dg0
    public int getSuccessor(int i) {
        return requireSuccessors()[i] - 1;
    }

    @Override // defpackage.dg0
    public void init(int i) {
        super.init(i);
        this.firstEntry = -2;
        this.lastEntry = -2;
    }

    @Override // defpackage.dg0
    public void insertEntry(int i, Object obj, int i2, int i3) {
        super.insertEntry(i, obj, i2, i3);
        setSucceeds(this.lastEntry, i);
        setSucceeds(i, -2);
    }

    @Override // defpackage.dg0
    public void moveLastEntry(int i, int i2) {
        int size = size() - 1;
        super.moveLastEntry(i, i2);
        setSucceeds(getPredecessor(i), getSuccessor(i));
        if (i < size) {
            setSucceeds(getPredecessor(size), i);
            setSucceeds(i, getSuccessor(size));
        }
        requirePredecessors()[size] = 0;
        requireSuccessors()[size] = 0;
    }

    @Override // defpackage.dg0
    public void resizeEntries(int i) {
        super.resizeEntries(i);
        this.predecessor = Arrays.copyOf(requirePredecessors(), i);
        this.successor = Arrays.copyOf(requireSuccessors(), i);
    }

    @Override // defpackage.dg0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return d63.f(this);
    }

    public gg0(int i) {
        super(i);
    }

    @Override // defpackage.dg0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) d63.g(this, tArr);
    }

    public static <E> gg0 create() {
        return new gg0();
    }

    @SafeVarargs
    public static <E> gg0 create(E... eArr) {
        gg0 gg0VarCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(gg0VarCreateWithExpectedSize, eArr);
        return gg0VarCreateWithExpectedSize;
    }
}
