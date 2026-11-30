package com.google.common.collect;

import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class r$b$a {
    public final Object a;
    public final Object b;
    public final Object c;

    public r$b$a(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public IllegalArgumentException a() {
        return new IllegalArgumentException("Multiple entries with same key: " + this.a + ContainerUtils.KEY_VALUE_DELIMITER + this.b + " and " + this.a + ContainerUtils.KEY_VALUE_DELIMITER + this.c);
    }
}
