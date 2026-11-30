package com.huawei.hms.common.internal;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class Objects$ToStringHelper {
    private final List<String> a;
    private final Object b;

    private Objects$ToStringHelper(Object obj) {
        this.b = Preconditions.checkNotNull(obj);
        this.a = new ArrayList();
    }

    public final Objects$ToStringHelper add(String str, Object obj) {
        String str2 = (String) Preconditions.checkNotNull(str);
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(str2.length() + strValueOf.length() + 1);
        sb.append(str2);
        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        sb.append(strValueOf);
        this.a.add(sb.toString());
        return this;
    }

    public final String toString() {
        String simpleName = this.b.getClass().getSimpleName();
        StringBuilder sb = new StringBuilder(100);
        sb.append(simpleName);
        sb.append('{');
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            sb.append(this.a.get(i));
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ Objects$ToStringHelper(Object obj, Objects$a objects$a) {
        this(obj);
    }
}
