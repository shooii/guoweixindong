package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.PropertyNamingStrategy;
import defpackage.q33;
import defpackage.r33;
import defpackage.s33;
import defpackage.xp;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface NameFilter extends SerializeFilter, s33 {
    static /* synthetic */ String c(PropertyNamingStrategy propertyNamingStrategy, Object obj, String str, Object obj2) {
        return xp.B(str, propertyNamingStrategy.name());
    }

    static NameFilter compose(NameFilter nameFilter, NameFilter nameFilter2) {
        return new q33(nameFilter2, nameFilter);
    }

    static /* synthetic */ String d(NameFilter nameFilter, NameFilter nameFilter2, Object obj, String str, Object obj2) {
        return nameFilter.process(obj, nameFilter2.process(obj, str, obj2), obj2);
    }

    static NameFilter of(PropertyNamingStrategy propertyNamingStrategy) {
        return new r33(propertyNamingStrategy);
    }

    @Override // defpackage.s33
    /* synthetic */ String process(Object obj, String str, Object obj2);
}
