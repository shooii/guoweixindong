package com.alibaba.fastjson.support.spring;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import org.springframework.core.ResolvableType;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class FastJsonHttpMessageConverter$Spring4TypeResolvableHelper {
    private static boolean hasClazzResolvableType;

    static {
        try {
            Class.forName("org.springframework.core.ResolvableType");
            hasClazzResolvableType = true;
        } catch (ClassNotFoundException unused) {
            hasClazzResolvableType = false;
        }
    }

    private FastJsonHttpMessageConverter$Spring4TypeResolvableHelper() {
    }

    public static /* synthetic */ boolean access$000() {
        return isSupport();
    }

    public static /* synthetic */ Type access$100(Type type, Class cls) {
        return getType(type, cls);
    }

    private static Type getType(Type type, Class<?> cls) {
        if (cls == null) {
            return type;
        }
        ResolvableType resolvableTypeForType = ResolvableType.forType(type);
        if (type instanceof TypeVariable) {
            ResolvableType resolvableTypeResolveVariable = resolveVariable((TypeVariable) type, ResolvableType.forClass(cls));
            return resolvableTypeResolveVariable != ResolvableType.NONE ? resolvableTypeResolveVariable.resolve() : type;
        }
        if (!(type instanceof ParameterizedType) || !resolvableTypeForType.hasUnresolvableGenerics()) {
            return type;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Class[] clsArr = new Class[parameterizedType.getActualTypeArguments().length];
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i = 0; i < actualTypeArguments.length; i++) {
            Type type2 = actualTypeArguments[i];
            if (type2 instanceof TypeVariable) {
                ResolvableType resolvableTypeResolveVariable2 = resolveVariable((TypeVariable) type2, ResolvableType.forClass(cls));
                if (resolvableTypeResolveVariable2 != ResolvableType.NONE) {
                    clsArr[i] = resolvableTypeResolveVariable2.resolve();
                } else {
                    clsArr[i] = ResolvableType.forType(type2).resolve();
                }
            } else {
                clsArr[i] = ResolvableType.forType(type2).resolve();
            }
        }
        return ResolvableType.forClassWithGenerics(resolvableTypeForType.getRawClass(), clsArr).getType();
    }

    private static boolean isSupport() {
        return hasClazzResolvableType;
    }

    private static ResolvableType resolveVariable(TypeVariable<?> typeVariable, ResolvableType resolvableType) {
        if (resolvableType.hasGenerics()) {
            ResolvableType resolvableTypeForType = ResolvableType.forType(typeVariable, resolvableType);
            if (resolvableTypeForType.resolve() != null) {
                return resolvableTypeForType;
            }
        }
        ResolvableType superType = resolvableType.getSuperType();
        if (superType != ResolvableType.NONE) {
            ResolvableType resolvableTypeResolveVariable = resolveVariable(typeVariable, superType);
            if (resolvableTypeResolveVariable.resolve() != null) {
                return resolvableTypeResolveVariable;
            }
        }
        for (ResolvableType resolvableType2 : resolvableType.getInterfaces()) {
            ResolvableType resolvableTypeResolveVariable2 = resolveVariable(typeVariable, resolvableType2);
            if (resolvableTypeResolveVariable2.resolve() != null) {
                return resolvableTypeResolveVariable2;
            }
        }
        return ResolvableType.NONE;
    }
}
