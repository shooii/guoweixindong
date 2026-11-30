package com.alibaba.fastjson.parser;

import defpackage.ce2;
import defpackage.hd3;
import defpackage.he2;
import defpackage.w63;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ParserConfig {
    public static final String AUTOTYPE_ACCEPT = "fastjson.parser.autoTypeAccept";
    public static final String DENY_PROPERTY = "fastjson.parser.deny";
    public static ParserConfig global = new ParserConfig(ce2.i(), false);
    private boolean asmEnable;
    private boolean autoTypeSupport;
    public final boolean fieldBase;
    final hd3 provider;

    public ParserConfig() {
        this(new hd3(), false);
    }

    private void addItemsToAccept(String[] strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            addAccept(str);
        }
    }

    private void addItemsToDeny(String[] strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            addDeny(str);
        }
    }

    public static Field getFieldFromCache(String str, Map<String, Field> map) {
        Field field = map.get(str);
        if (field == null) {
            field = map.get("_" + str);
        }
        if (field == null) {
            field = map.get("m_" + str);
        }
        if (field == null) {
            char cCharAt = str.charAt(0);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                charArray[0] = (char) (charArray[0] - ' ');
                field = map.get(new String(charArray));
            }
            if (str.length() > 2) {
                char cCharAt2 = str.charAt(1);
                if (cCharAt >= 'a' && cCharAt <= 'z' && cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                    for (Map$Entry<String, Field> map$Entry : map.entrySet()) {
                        if (str.equalsIgnoreCase(map$Entry.getKey())) {
                            return map$Entry.getValue();
                        }
                    }
                }
            }
        }
        return field;
    }

    public static ParserConfig getGlobalInstance() {
        return global;
    }

    public static void parserAllFieldToCache(Class<?> cls, Map<String, Field> map) {
        for (Field field : cls.getDeclaredFields()) {
            String name = field.getName();
            if (!map.containsKey(name)) {
                map.put(name, field);
            }
        }
        if (cls.getSuperclass() == null || cls.getSuperclass() == Object.class) {
            return;
        }
        parserAllFieldToCache(cls.getSuperclass(), map);
    }

    private static String[] splitItemsFormProperty(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str.split(",");
    }

    public void addAccept(String str) {
        getProvider().b(str);
    }

    public void addAutoTypeCheckHandler(ParserConfig$AutoTypeCheckHandler parserConfig$AutoTypeCheckHandler) {
        if (getProvider().g() == null) {
            getProvider().A(parserConfig$AutoTypeCheckHandler);
        } else {
            he2.a("not support operation");
        }
    }

    public void addDeny(String str) {
        getProvider().c(str);
    }

    public void addDenyInternal(String str) {
        getProvider().c(str);
    }

    public Class<?> checkAutoType(Class cls) {
        return ce2.i().e(cls.getName(), null, 0L);
    }

    public void configFromPropety(Properties properties) {
        addItemsToDeny(splitItemsFormProperty(properties.getProperty("fastjson.parser.deny")));
        addItemsToAccept(splitItemsFormProperty(properties.getProperty(AUTOTYPE_ACCEPT)));
    }

    public com.alibaba.fastjson.parser.deserializer.ObjectDeserializer get(Type type) {
        w63 w63VarP = getProvider().p(type);
        return w63VarP instanceof com.alibaba.fastjson.parser.deserializer.ObjectDeserializer ? (com.alibaba.fastjson.parser.deserializer.ObjectDeserializer) w63VarP : new ObjectDeserializerWrapper(w63VarP);
    }

    public com.alibaba.fastjson.parser.deserializer.ObjectDeserializer getDeserializer(Class<?> cls, Type type) {
        Type type2 = cls;
        if (type != null) {
            type2 = type;
        }
        w63 w63VarP = getProvider().p(type2);
        return w63VarP instanceof com.alibaba.fastjson.parser.deserializer.ObjectDeserializer ? (com.alibaba.fastjson.parser.deserializer.ObjectDeserializer) w63VarP : new ObjectDeserializerWrapper(w63VarP);
    }

    public hd3 getProvider() {
        return this.provider;
    }

    public boolean isAsmEnable() {
        return this.asmEnable;
    }

    public boolean isAutoTypeSupport() {
        return this.autoTypeSupport;
    }

    public boolean isSafeMode() {
        return hd3.o;
    }

    public void putDeserializer(Type type, com.alibaba.fastjson.parser.deserializer.ObjectDeserializer objectDeserializer) {
        getProvider().w(type, objectDeserializer);
    }

    public void setAsmEnable(boolean z) {
        this.asmEnable = z;
    }

    public void setAutoTypeSupport(boolean z) {
        this.autoTypeSupport = z;
    }

    public void setSafeMode(boolean z) {
        if (z == hd3.o) {
            return;
        }
        he2.a("not support operation");
    }

    public ParserConfig(hd3 hd3Var, boolean z) {
        this.provider = hd3Var;
        this.fieldBase = z;
    }

    public ParserConfig(ClassLoader classLoader) {
        this(new hd3(), false);
    }

    public ParserConfig(boolean z) {
        this(new hd3(), z);
    }

    @Deprecated
    public void setDefaultClassLoader(ClassLoader classLoader) {
    }

    public com.alibaba.fastjson.parser.deserializer.ObjectDeserializer getDeserializer(Type type) {
        w63 w63VarP = getProvider().p(type);
        if (w63VarP instanceof com.alibaba.fastjson.parser.deserializer.ObjectDeserializer) {
            return (com.alibaba.fastjson.parser.deserializer.ObjectDeserializer) w63VarP;
        }
        return new ObjectDeserializerWrapper(w63VarP);
    }
}
