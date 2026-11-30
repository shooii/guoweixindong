package io.netty.util.internal;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class TypeParameterMatcher {
    private static final TypeParameterMatcher NOOP = new TypeParameterMatcher$1();

    private static Class<?> fail(Class<?> cls, String str) {
        throw new IllegalStateException("cannot determine the type of the type parameter '" + str + "': " + cls);
    }

    public static TypeParameterMatcher find(Object obj, Class<?> cls, String str) {
        Map mapTypeParameterMatcherFindCache = InternalThreadLocalMap.get().typeParameterMatcherFindCache();
        Class<?> cls2 = obj.getClass();
        Map map = (Map) mapTypeParameterMatcherFindCache.get(cls2);
        if (map == null) {
            map = new HashMap();
            mapTypeParameterMatcherFindCache.put(cls2, map);
        }
        TypeParameterMatcher typeParameterMatcher = (TypeParameterMatcher) map.get(str);
        if (typeParameterMatcher != null) {
            return typeParameterMatcher;
        }
        TypeParameterMatcher typeParameterMatcher2 = get(find0(obj, cls, str));
        map.put(str, typeParameterMatcher2);
        return typeParameterMatcher2;
    }

    private static Class<?> find0(Object obj, Class<?> cls, String str) {
        Class<?> cls2 = obj.getClass();
        while (true) {
            Class<?> superclass = cls2;
            while (superclass.getSuperclass() != cls) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    return fail(cls2, str);
                }
            }
            TypeVariable<Class<? super Object>>[] typeParameters = superclass.getSuperclass().getTypeParameters();
            int i = 0;
            while (true) {
                if (i >= typeParameters.length) {
                    i = -1;
                    break;
                }
                if (str.equals(typeParameters[i].getName())) {
                    break;
                }
                i++;
            }
            if (i < 0) {
                u33.a("unknown type parameter '", str, "': ", cls);
                return null;
            }
            Type genericSuperclass = superclass.getGenericSuperclass();
            if (!(genericSuperclass instanceof ParameterizedType)) {
                return Object.class;
            }
            Type rawType = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[i];
            if (rawType instanceof ParameterizedType) {
                rawType = ((ParameterizedType) rawType).getRawType();
            }
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            if (rawType instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) rawType).getGenericComponentType();
                if (genericComponentType instanceof ParameterizedType) {
                    genericComponentType = ((ParameterizedType) genericComponentType).getRawType();
                }
                if (genericComponentType instanceof Class) {
                    return Array.newInstance((Class<?>) genericComponentType, 0).getClass();
                }
            }
            if (!(rawType instanceof TypeVariable)) {
                return fail(cls2, str);
            }
            TypeVariable typeVariable = (TypeVariable) rawType;
            if (!(typeVariable.getGenericDeclaration() instanceof Class)) {
                return Object.class;
            }
            Class<?> cls3 = (Class) typeVariable.getGenericDeclaration();
            String name = typeVariable.getName();
            if (!cls3.isAssignableFrom(cls2)) {
                return Object.class;
            }
            str = name;
            cls = cls3;
        }
    }

    public static TypeParameterMatcher get(Class<?> cls) {
        Map mapTypeParameterMatcherGetCache = InternalThreadLocalMap.get().typeParameterMatcherGetCache();
        TypeParameterMatcher typeParameterMatcher$ReflectiveMatcher = (TypeParameterMatcher) mapTypeParameterMatcherGetCache.get(cls);
        if (typeParameterMatcher$ReflectiveMatcher == null) {
            typeParameterMatcher$ReflectiveMatcher = cls == Object.class ? NOOP : new TypeParameterMatcher$ReflectiveMatcher(cls);
            mapTypeParameterMatcherGetCache.put(cls, typeParameterMatcher$ReflectiveMatcher);
        }
        return typeParameterMatcher$ReflectiveMatcher;
    }

    public abstract boolean match(Object obj);
}
