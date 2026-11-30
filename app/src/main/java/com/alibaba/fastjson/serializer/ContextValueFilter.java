package com.alibaba.fastjson.serializer;

import defpackage.hp;
import defpackage.qk0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface ContextValueFilter extends qk0, SerializeFilter {
    Object process(BeanContext beanContext, Object obj, String str, Object obj2);

    @Override // defpackage.qk0
    default Object process(hp hpVar, Object obj, String str, Object obj2) {
        return process(new BeanContext(hpVar), obj, str, obj2);
    }
}
