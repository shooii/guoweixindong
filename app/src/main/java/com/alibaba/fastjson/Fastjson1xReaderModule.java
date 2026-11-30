package com.alibaba.fastjson;

import defpackage.ed3;
import defpackage.hd3;
import defpackage.ip;
import defpackage.pi1;
import defpackage.w63;
import defpackage.y63;
import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Fastjson1xReaderModule implements ed3 {
    final hd3 provider;

    public Fastjson1xReaderModule(hd3 hd3Var) {
        this.provider = hd3Var;
    }

    @Override // defpackage.ed3
    public /* bridge */ /* synthetic */ y63 getAnnotationProcessor() {
        return super.getAnnotationProcessor();
    }

    @Override // defpackage.ed3
    public /* bridge */ /* synthetic */ void getBeanInfo(ip ipVar, Class cls) {
        super.getBeanInfo(ipVar, cls);
    }

    @Override // defpackage.ed3
    public /* bridge */ /* synthetic */ void getFieldInfo(pi1 pi1Var, Class cls, Field field) {
        super.getFieldInfo(pi1Var, cls, field);
    }

    @Override // defpackage.ed3
    public w63 getObjectReader(hd3 hd3Var, Type type) {
        if (type == JSON.class) {
            return new Fastjson1xReaderModule$JSONImpl();
        }
        return null;
    }

    @Override // defpackage.ed3
    public /* bridge */ /* synthetic */ hd3 getProvider() {
        return super.getProvider();
    }

    @Override // defpackage.ed3
    public /* bridge */ /* synthetic */ void init(hd3 hd3Var) {
        super.init(hd3Var);
    }

    @Override // defpackage.ed3
    public /* bridge */ /* synthetic */ w63 getObjectReader(Type type) {
        return super.getObjectReader(type);
    }
}
