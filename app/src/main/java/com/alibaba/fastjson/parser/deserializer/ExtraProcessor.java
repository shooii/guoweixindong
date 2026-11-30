package com.alibaba.fastjson.parser.deserializer;

import defpackage.ld1;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface ExtraProcessor extends ParseProcess, ld1 {
    @Override // defpackage.ld1
    /* bridge */ /* synthetic */ default Type getType(String str) {
        return super.getType(str);
    }

    @Override // defpackage.ld1
    /* synthetic */ void processExtra(Object obj, String str, Object obj2);
}
