package defpackage;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bi3$a {
    public final List a;
    public final Object b;

    public /* synthetic */ bi3$a(Object obj, ey5 ey5Var) {
        ew3.k(obj);
        this.b = obj;
        this.a = new ArrayList();
    }

    public bi3$a a(String str, Object obj) {
        ew3.k(str);
        this.a.add(str + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(obj));
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(this.b.getClass().getSimpleName());
        sb.append('{');
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            sb.append((String) this.a.get(i));
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
