package com.alibaba.fastjson.serializer;

import defpackage.yh4;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SimplePropertyPreFilter extends yh4 implements SerializeFilter {
    public SimplePropertyPreFilter(String... strArr) {
        super(strArr);
    }

    @Override // defpackage.yh4
    public Set<String> getExcludes() {
        return super.getExcludes();
    }

    @Override // defpackage.yh4
    public Set<String> getIncludes() {
        return super.getIncludes();
    }

    public SimplePropertyPreFilter(Class<?> cls, String... strArr) {
        super(cls, strArr);
    }
}
