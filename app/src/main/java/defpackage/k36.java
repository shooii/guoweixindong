package defpackage;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map$Entry;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class k36 implements Map$Entry {
    @Override // java.util.Map$Entry
    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Map$Entry) {
            Map$Entry map$Entry = (Map$Entry) obj;
            if (j06.a(getKey(), map$Entry.getKey()) && j06.a(getValue(), map$Entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map$Entry
    public abstract Object getKey();

    @Override // java.util.Map$Entry
    public abstract Object getValue();

    @Override // java.util.Map$Entry
    public final int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    public final String toString() {
        return String.valueOf(getKey()) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(getValue());
    }
}
