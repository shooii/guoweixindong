package com.alibaba.fastjson.parser;

import defpackage.xf2$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface ParserConfig$AutoTypeCheckHandler extends xf2$a {
    @Override // defpackage.xf2$a
    default Class<?> apply(String str, Class<?> cls, long j) {
        return handler(str, cls, (int) j);
    }

    Class<?> handler(String str, Class<?> cls, int i);

    @Override // defpackage.xf2$a
    default Class<?> apply(long j, Class<?> cls, long j2) {
        return null;
    }
}
