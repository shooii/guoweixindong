package com.alibaba.fastjson.serializer;

import defpackage.l85;
import defpackage.m85;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface ValueFilter extends SerializeFilter, m85 {
    static ValueFilter compose(ValueFilter valueFilter, ValueFilter valueFilter2) {
        return new l85(valueFilter2, valueFilter);
    }

    static /* synthetic */ Object g(ValueFilter valueFilter, ValueFilter valueFilter2, Object obj, String str, Object obj2) {
        return valueFilter.process(obj, str, valueFilter2.process(obj, str, obj2));
    }

    @Override // defpackage.m85
    default Object apply(Object obj, String str, Object obj2) {
        return process(obj, str, obj2);
    }

    Object process(Object obj, String str, Object obj2);
}
