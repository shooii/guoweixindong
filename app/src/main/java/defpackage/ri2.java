package defpackage;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles$Lookup;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.LongFunction;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ri2 {
    public static volatile boolean a;
    public static volatile Throwable b;

    public static BiFunction a(Constructor constructor) {
        try {
            Class<?> declaringClass = constructor.getDeclaringClass();
            MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            Class<?> cls = parameterTypes[0];
            Class<?> cls2 = parameterTypes[1];
            return (BiFunction) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.s, c55.C, methodHandles$LookupE.findConstructor(declaringClass, MethodType.methodType(Void.TYPE, cls, cls2)), MethodType.methodType(declaringClass, cls, cls2)).getTarget().invokeExact();
        } catch (Throwable th) {
            b = th;
            return new ri2$a(constructor);
        }
    }

    public static BiFunction b(Method method) {
        MethodType methodType;
        MethodHandle methodHandle;
        try {
            Class<?> declaringClass = method.getDeclaringClass();
            Class<?> returnType = method.getReturnType();
            MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
            Class<?>[] parameterTypes = method.getParameterTypes();
            Class<?> cls = parameterTypes[0];
            if (Modifier.isStatic(method.getModifiers())) {
                Class<?> cls2 = parameterTypes[1];
                MethodHandle methodHandleFindStatic = methodHandles$LookupE.findStatic(declaringClass, method.getName(), MethodType.methodType(returnType, cls, cls2));
                methodType = MethodType.methodType(returnType, cls, cls2);
                methodHandle = methodHandleFindStatic;
            } else {
                MethodHandle methodHandleFindVirtual = methodHandles$LookupE.findVirtual(declaringClass, method.getName(), MethodType.methodType(returnType, cls));
                methodType = MethodType.methodType(returnType, declaringClass, cls);
                methodHandle = methodHandleFindVirtual;
            }
            return (BiFunction) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.s, c55.C, methodHandle, methodType).getTarget().invokeExact();
        } catch (Throwable th) {
            b = th;
            return new ri2$e(method);
        }
    }

    public static Function c(Constructor constructor) {
        try {
            Class<?> declaringClass = constructor.getDeclaringClass();
            MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
            Class<?> cls = constructor.getParameterTypes()[0];
            return (Function) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.m, c55.w, methodHandles$LookupE.findConstructor(declaringClass, MethodType.methodType((Class<?>) Void.TYPE, cls)), MethodType.methodType(declaringClass, cls)).getTarget().invokeExact();
        } catch (Throwable th) {
            b = th;
            return new ri2$b(constructor);
        }
    }

    public static Function d(Method method) {
        Class<?> cls;
        Class<?> declaringClass = method.getDeclaringClass();
        int modifiers = method.getModifiers();
        Class<?>[] parameterTypes = method.getParameterTypes();
        boolean zIsStatic = Modifier.isStatic(modifiers);
        Class<?> returnType = method.getReturnType();
        if (parameterTypes.length == 1 && zIsStatic) {
            cls = parameterTypes[0];
        } else {
            if (parameterTypes.length != 0 || zIsStatic) {
                me2.a("not support parameters ", method);
                return null;
            }
            cls = declaringClass;
        }
        try {
            MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
            return (Function) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.m, c55.w, zIsStatic ? methodHandles$LookupE.findStatic(declaringClass, method.getName(), MethodType.methodType(returnType, cls)) : methodHandles$LookupE.findVirtual(declaringClass, method.getName(), MethodType.methodType(returnType)), MethodType.methodType(returnType, cls)).getTarget().invokeExact();
        } catch (Throwable th) {
            b = th;
            return !Modifier.isStatic(method.getModifiers()) ? new ri2$d(method) : new ri2$c(method);
        }
    }

    public static LongFunction e(Constructor constructor) {
        try {
            Class<?> declaringClass = constructor.getDeclaringClass();
            MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
            return (LongFunction) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.r, c55.A, methodHandles$LookupE.findConstructor(declaringClass, c55.B), MethodType.methodType(declaringClass, (Class<?>) Long.TYPE)).getTarget().invokeExact();
        } catch (Throwable th) {
            b = th;
            return new ri2$f(constructor);
        }
    }

    public static ObjIntConsumer f(Method method) {
        Class<?> declaringClass = method.getDeclaringClass();
        try {
            MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
            Class cls = Void.TYPE;
            Class cls2 = Integer.TYPE;
            return (ObjIntConsumer) LambdaMetafactory.metafactory(methodHandles$LookupE, "accept", c55.p, c55.z, methodHandles$LookupE.findVirtual(declaringClass, method.getName(), MethodType.methodType((Class<?>) cls, (Class<?>) cls2)), MethodType.methodType(cls, declaringClass, cls2)).getTarget().invokeExact();
        } catch (Throwable th) {
            b = th;
            return new ri2$g(method);
        }
    }

    public static Supplier g(Method method) {
        try {
            Class<?> declaringClass = method.getDeclaringClass();
            Class<?> returnType = method.getReturnType();
            MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
            return (Supplier) LambdaMetafactory.metafactory(methodHandles$LookupE, "get", c55.l, c55.v, methodHandles$LookupE.findStatic(declaringClass, method.getName(), MethodType.methodType(returnType)), MethodType.methodType(returnType)).getTarget().invokeExact();
        } catch (Throwable th) {
            b = th;
            return new ri2$h(method);
        }
    }

    public static ToIntFunction h(Method method) {
        Class<?> declaringClass = method.getDeclaringClass();
        try {
            MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
            Class cls = Integer.TYPE;
            return (ToIntFunction) LambdaMetafactory.metafactory(methodHandles$LookupE, "applyAsInt", c55.n, c55.x, methodHandles$LookupE.findVirtual(declaringClass, method.getName(), MethodType.methodType(cls)), MethodType.methodType((Class<?>) cls, declaringClass)).getTarget().invokeExact();
        } catch (Throwable th) {
            b = th;
            return new ri2$i(method);
        }
    }

    public static ToLongFunction i(Method method) {
        Class<?> declaringClass = method.getDeclaringClass();
        try {
            MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
            Class cls = Long.TYPE;
            return (ToLongFunction) LambdaMetafactory.metafactory(methodHandles$LookupE, "applyAsLong", c55.o, c55.y, methodHandles$LookupE.findVirtual(declaringClass, method.getName(), MethodType.methodType(cls)), MethodType.methodType((Class<?>) cls, declaringClass)).getTarget().invokeExact();
        } catch (Throwable th) {
            b = th;
            return new ri2$j(method);
        }
    }

    public static w63 j(Class cls) {
        if (a) {
            return null;
        }
        String name = cls.getName();
        if (!name.equals("com.carrotsearch.hppc.LongHashSet")) {
            if (!name.equals("gnu.trove.set.hash.TShortHashSet")) {
                if (name.equals("com.carrotsearch.hppc.CharHashSet") || name.equals("com.carrotsearch.hppc.CharArrayList")) {
                    try {
                        return jd3.f(d(cls.getMethod("from", char[].class)));
                    } catch (NoSuchMethodException | SecurityException e) {
                        od2.a("illegal state", e);
                        return null;
                    }
                }
                if (!name.equals("com.carrotsearch.hppc.IntArrayList")) {
                    if (!name.equals("gnu.trove.list.array.TLongArrayList")) {
                        if (!name.equals("gnu.trove.list.array.TShortArrayList")) {
                            if (!name.equals("gnu.trove.set.hash.TIntHashSet")) {
                                if (name.equals("com.carrotsearch.hppc.ShortArrayList")) {
                                    try {
                                        return jd3.k(d(cls.getMethod("from", short[].class)));
                                    } catch (NoSuchMethodException | SecurityException e2) {
                                        od2.a("illegal state", e2);
                                        return null;
                                    }
                                }
                                if (name.equals("com.carrotsearch.hppc.DoubleArrayList")) {
                                    try {
                                        return jd3.g(d(cls.getMethod("from", double[].class)));
                                    } catch (NoSuchMethodException | SecurityException e3) {
                                        od2.a("illegal state", e3);
                                        return null;
                                    }
                                }
                                if (name.equals("com.carrotsearch.hppc.ByteArrayList")) {
                                    try {
                                        return jd3.e(d(cls.getMethod("from", byte[].class)));
                                    } catch (NoSuchMethodException | SecurityException e4) {
                                        od2.a("illegal state", e4);
                                        return null;
                                    }
                                }
                                if (!name.equals("gnu.trove.set.hash.TLongHashSet")) {
                                    if (name.equals("gnu.trove.list.array.TCharArrayList")) {
                                        try {
                                            return jd3.f(c(cls.getConstructor(char[].class)));
                                        } catch (NoSuchMethodException | SecurityException e5) {
                                            od2.a("illegal state", e5);
                                            return null;
                                        }
                                    }
                                    if (name.equals("gnu.trove.list.array.TFloatArrayList")) {
                                        try {
                                            return jd3.h(c(cls.getConstructor(float[].class)));
                                        } catch (NoSuchMethodException | SecurityException e6) {
                                            od2.a("illegal state", e6);
                                            return null;
                                        }
                                    }
                                    if (!name.equals("gnu.trove.stack.array.TByteArrayStack")) {
                                        if (name.equals("com.carrotsearch.hppc.FloatArrayList")) {
                                            try {
                                                return jd3.h(d(cls.getMethod("from", float[].class)));
                                            } catch (NoSuchMethodException | SecurityException e7) {
                                                od2.a("illegal state", e7);
                                                return null;
                                            }
                                        }
                                        if (!name.equals("com.carrotsearch.hppc.IntHashSet")) {
                                            if (!name.equals("gnu.trove.list.array.TIntArrayList")) {
                                                if (!name.equals("gnu.trove.list.array.TByteArrayList")) {
                                                    if (name.equals("org.bson.types.Decimal128")) {
                                                        try {
                                                            return jd3.d(c(cls.getConstructor(BigDecimal.class)));
                                                        } catch (NoSuchMethodException | SecurityException e8) {
                                                            od2.a("illegal state", e8);
                                                            return null;
                                                        }
                                                    }
                                                    if (!name.equals("gnu.trove.set.hash.TByteHashSet")) {
                                                        if (!name.equals("com.carrotsearch.hppc.LongArrayList")) {
                                                            if (!name.equals("gnu.trove.list.array.TDoubleArrayList")) {
                                                                return null;
                                                            }
                                                            try {
                                                                return jd3.g(c(cls.getConstructor(double[].class)));
                                                            } catch (NoSuchMethodException | SecurityException e9) {
                                                                od2.a("illegal state", e9);
                                                                return null;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    try {
                                        return jd3.e(c(cls.getConstructor(byte[].class)));
                                    } catch (NoSuchMethodException | SecurityException e10) {
                                        od2.a("illegal state", e10);
                                        return null;
                                    }
                                }
                            }
                            try {
                                return jd3.i(c(cls.getConstructor(int[].class)));
                            } catch (NoSuchMethodException | SecurityException e11) {
                                od2.a("illegal state", e11);
                                return null;
                            }
                        }
                    }
                    try {
                        return jd3.j(c(cls.getConstructor(long[].class)));
                    } catch (NoSuchMethodException | SecurityException e12) {
                        od2.a("illegal state", e12);
                        return null;
                    }
                }
                try {
                    return jd3.i(d(cls.getMethod("from", int[].class)));
                } catch (NoSuchMethodException | SecurityException e13) {
                    od2.a("illegal state", e13);
                    return null;
                }
            }
            try {
                return jd3.k(c(cls.getConstructor(short[].class)));
            } catch (NoSuchMethodException | SecurityException e14) {
                od2.a("illegal state", e14);
                return null;
            }
        }
        try {
            return jd3.j(d(cls.getMethod("from", long[].class)));
        } catch (NoSuchMethodException | SecurityException e15) {
            od2.a("illegal state", e15);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cc, code lost:
    
        if (r10.equals("gnu.trove.list.array.TDoubleArrayList") == false) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static be3 k(Type type, Class cls) {
        if (a) {
            return null;
        }
        String name = cls.getName();
        if (!name.equals("com.carrotsearch.hppc.LongHashSet")) {
            if (!name.equals("gnu.trove.set.hash.TShortHashSet")) {
                if (!name.equals("com.carrotsearch.hppc.CharHashSet") && !name.equals("com.carrotsearch.hppc.CharArrayList")) {
                    if (!name.equals("com.carrotsearch.hppc.IntArrayList")) {
                        if (!name.equals("gnu.trove.list.array.TLongArrayList")) {
                            if (name.equals("com.carrotsearch.hppc.BitSet")) {
                                MethodHandles$Lookup methodHandles$LookupE = md2.e(cls);
                                try {
                                    return ai3.h(i(cls.getMethod("size", null)), (BiFunction) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", MethodType.methodType(BiFunction.class), MethodType.methodType(Object.class, Object.class, Object.class), methodHandles$LookupE.findVirtual(cls, "get", MethodType.methodType((Class<?>) Boolean.TYPE, (Class<?>) Integer.TYPE)), MethodType.methodType(Boolean.class, cls, Integer.class)).getTarget().invokeExact());
                                } catch (Throwable unused) {
                                    a = true;
                                }
                            } else if (!name.equals("gnu.trove.list.array.TShortArrayList")) {
                                if (!name.equals("gnu.trove.set.hash.TIntHashSet")) {
                                    if (!name.equals("com.carrotsearch.hppc.ShortArrayList")) {
                                        if (!name.equals("com.carrotsearch.hppc.DoubleArrayList")) {
                                            if (!name.equals("com.carrotsearch.hppc.ByteArrayList")) {
                                                if (!name.equals("gnu.trove.set.hash.TLongHashSet")) {
                                                    if (!name.equals("gnu.trove.list.array.TCharArrayList")) {
                                                        if (!name.equals("gnu.trove.list.array.TFloatArrayList")) {
                                                            if (!name.equals("gnu.trove.stack.array.TByteArrayStack")) {
                                                                if (!name.equals("com.carrotsearch.hppc.FloatArrayList")) {
                                                                    if (!name.equals("com.carrotsearch.hppc.IntHashSet") && !name.equals("gnu.trove.list.array.TIntArrayList")) {
                                                                        if (!name.equals("gnu.trove.list.array.TByteArrayList")) {
                                                                            if (name.equals("org.bson.types.Decimal128")) {
                                                                                try {
                                                                                    return ai3.g(d(cls.getMethod("bigDecimalValue", null)));
                                                                                } catch (NoSuchMethodException | SecurityException e) {
                                                                                    od2.a("illegal state", e);
                                                                                    return null;
                                                                                }
                                                                            }
                                                                            if (!name.equals("gnu.trove.set.hash.TByteHashSet")) {
                                                                                if (!name.equals("com.carrotsearch.hppc.LongArrayList")) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            return ai3.l(d(cls.getMethod("toArray", null)));
                                                        } catch (NoSuchMethodException | SecurityException e2) {
                                                            od2.a("illegal state", e2);
                                                            return null;
                                                        }
                                                    }
                                                }
                                            }
                                            try {
                                                return ai3.i(d(cls.getMethod("toArray", null)));
                                            } catch (NoSuchMethodException | SecurityException e3) {
                                                od2.a("illegal state", e3);
                                                return null;
                                            }
                                        }
                                        try {
                                            return ai3.k(d(cls.getMethod("toArray", null)));
                                        } catch (NoSuchMethodException | SecurityException e4) {
                                            od2.a("illegal state", e4);
                                            return null;
                                        }
                                    }
                                }
                            }
                            return null;
                        }
                    }
                    try {
                        return ai3.m(d(cls.getMethod("toArray", null)));
                    } catch (NoSuchMethodException | SecurityException e5) {
                        od2.a("illegal state", e5);
                        return null;
                    }
                }
                try {
                    return ai3.j(d(cls.getMethod("toArray", null)));
                } catch (NoSuchMethodException | SecurityException e6) {
                    od2.a("illegal state", e6);
                    return null;
                }
            }
            try {
                return ai3.o(d(cls.getMethod("toArray", null)));
            } catch (NoSuchMethodException | SecurityException e7) {
                od2.a("illegal state", e7);
                return null;
            }
        }
        try {
            return ai3.n(d(cls.getMethod("toArray", null)));
        } catch (NoSuchMethodException | SecurityException e8) {
            od2.a("illegal state", e8);
            return null;
        }
    }
}
