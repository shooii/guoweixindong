package com.alibaba.fastjson;

import defpackage.be3;
import defpackage.de3;
import defpackage.if3;
import defpackage.wh3;
import defpackage.yh3;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Fastjson1xWriterModule implements wh3 {
    final yh3 provider;

    public Fastjson1xWriterModule(yh3 yh3Var) {
        this.provider = yh3Var;
    }

    @Override // defpackage.wh3
    public /* bridge */ /* synthetic */ boolean createFieldWriters(if3 if3Var, Class cls, List list) {
        return super.createFieldWriters(if3Var, cls, list);
    }

    @Override // defpackage.wh3
    public /* bridge */ /* synthetic */ de3 getAnnotationProcessor() {
        return super.getAnnotationProcessor();
    }

    @Override // defpackage.wh3
    public be3 getObjectWriter(Type type, Class cls) {
        if (cls == null || !JSONAware.class.isAssignableFrom(cls) || JSONArray.class == cls || JSONObject.class == cls) {
            return null;
        }
        return Fastjson1xWriterModule$JSONAwareWriter.INSTANCE;
    }

    @Override // defpackage.wh3
    public /* bridge */ /* synthetic */ yh3 getProvider() {
        return super.getProvider();
    }

    @Override // defpackage.wh3
    public /* bridge */ /* synthetic */ void init(yh3 yh3Var) {
        super.init(yh3Var);
    }
}
