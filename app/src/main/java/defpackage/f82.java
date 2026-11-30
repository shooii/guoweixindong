package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class f82 extends z0 implements Serializable {
    private static final long serialVersionUID = 0;
    final Object key;
    final Object value;

    public f82(Object obj, Object obj2) {
        this.key = obj;
        this.value = obj2;
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public final Object getKey() {
        return this.key;
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public final Object getValue() {
        return this.value;
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
