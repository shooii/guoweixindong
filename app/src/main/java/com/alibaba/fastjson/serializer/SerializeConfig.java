package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.util.TypeUtils;
import defpackage.be3;
import defpackage.c55;
import defpackage.dz3;
import defpackage.yh3;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SerializeConfig {
    public static final yh3 DEFAULT_PROVIDER;
    public static final SerializeConfig global;
    public static final SerializeConfig globalInstance;
    public final boolean fieldBased;
    public PropertyNamingStrategy propertyNamingStrategy;
    private yh3 provider;

    static {
        SerializeConfig serializeConfig = new SerializeConfig((yh3) null);
        global = serializeConfig;
        globalInstance = serializeConfig;
        DEFAULT_PROVIDER = new yh3(TypeUtils.compatibleWithFieldName ? null : dz3.CamelCase1x);
    }

    public SerializeConfig() {
        this(new yh3());
    }

    public static SerializeConfig getGlobalInstance() {
        return global;
    }

    public void addFilter(Class<?> cls, SerializeFilter serializeFilter) {
        getProvider().h(cls).setFilter(serializeFilter);
    }

    public void configEnumAsJavaBean(Class<? extends Enum>... clsArr) {
        for (Class<? extends Enum> cls : clsArr) {
            put((Type) cls, createJavaBeanSerializer(cls));
        }
    }

    public final ObjectSerializer createJavaBeanSerializer(Class<?> cls) {
        return new JavaBeanSerializer(getProvider().d().m(cls));
    }

    public final ObjectSerializer get(Type type) {
        be3 be3VarI = getProvider().i(type, c55.j(type));
        return be3VarI instanceof ObjectSerializer ? (ObjectSerializer) be3VarI : new JavaBeanSerializer(be3VarI);
    }

    public ObjectSerializer getObjectWriter(Class<?> cls) {
        be3 be3VarH = getProvider().h(cls);
        return be3VarH instanceof ObjectSerializer ? (ObjectSerializer) be3VarH : new JavaBeanSerializer(be3VarH);
    }

    public yh3 getProvider() {
        yh3 yh3Var = this.provider;
        if (yh3Var == null) {
            yh3Var = DEFAULT_PROVIDER;
        }
        if (TypeUtils.compatibleWithFieldName && yh3Var.g() == dz3.CamelCase1x) {
            yh3Var.t(null);
        }
        return yh3Var;
    }

    public boolean put(Type type, ObjectSerializer objectSerializer) {
        yh3 yh3Var = this.provider;
        if (yh3Var == null) {
            yh3Var = DEFAULT_PROVIDER;
        }
        return yh3Var.q(type, new SerializeConfig$ObjectSerializerAdapter(objectSerializer), this.fieldBased) == null;
    }

    public SerializeConfig(yh3 yh3Var) {
        this.fieldBased = false;
        this.provider = yh3Var;
    }

    public SerializeConfig(boolean z) {
        this.fieldBased = z;
    }

    public void setAsmEnable(boolean z) {
    }

    @Deprecated
    public boolean put(Object obj, Object obj2) {
        return put((Type) obj, (ObjectSerializer) obj2);
    }
}
