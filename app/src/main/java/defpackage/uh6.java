package defpackage;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class uh6 implements Map$Entry, Comparable {
    public final Comparable a;
    public Object b;
    public final /* synthetic */ mi6 c;

    public uh6(mi6 mi6Var, Comparable comparable, Object obj) {
        this.c = mi6Var;
        this.a = comparable;
        this.b = obj;
    }

    public static final boolean b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public final Comparable a() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.a.compareTo(((uh6) obj).a);
    }

    @Override // java.util.Map$Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map$Entry)) {
            return false;
        }
        Map$Entry map$Entry = (Map$Entry) obj;
        return b(this.a, map$Entry.getKey()) && b(this.b, map$Entry.getValue());
    }

    @Override // java.util.Map$Entry
    public final /* synthetic */ Object getKey() {
        return this.a;
    }

    @Override // java.util.Map$Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // java.util.Map$Entry
    public final int hashCode() {
        Comparable comparable = this.a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map$Entry
    public final Object setValue(Object obj) {
        mi6.i(this.c);
        Object obj2 = this.b;
        this.b = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.a) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(this.b);
    }
}
