package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class v81 extends x0 implements t81, Serializable {
    private final Enum<Object>[] entries;

    public v81(Enum<Object>[] enumArr) {
        enumArr.getClass();
        this.entries = enumArr;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new w81(this.entries);
    }

    public boolean contains(Enum<Object> r2) {
        r2.getClass();
        return ((Enum) be.v(this.entries, r2.ordinal())) == r2;
    }

    @Override // defpackage.x0, java.util.List
    public Enum<Object> get(int i) {
        x0.Companion.b(i, this.entries.length);
        return this.entries[i];
    }

    @Override // defpackage.o0
    public int getSize() {
        return this.entries.length;
    }

    public int indexOf(Enum<Object> r2) {
        r2.getClass();
        int iOrdinal = r2.ordinal();
        if (((Enum) be.v(this.entries, iOrdinal)) == r2) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // defpackage.x0, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return lastIndexOf((Enum<Object>) obj);
        }
        return -1;
    }

    @Override // defpackage.x0, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return get(i);
    }

    public int lastIndexOf(Enum<Object> r1) {
        r1.getClass();
        return indexOf(r1);
    }

    @Override // defpackage.x0, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return indexOf((Enum<Object>) obj);
        }
        return -1;
    }

    @Override // defpackage.o0, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return contains((Enum<Object>) obj);
        }
        return false;
    }
}
