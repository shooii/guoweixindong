package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Parameter;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uj0 implements Function {
    public final Constructor a;
    public final Function b;
    public final BiFunction c;
    public final Parameter[] d;
    public final String[] e;
    public final boolean f;
    public final long[] g;
    public final List h;
    public Map i;
    public Map j;
    public Map k;
    public Map l;

    public uj0(List list, Constructor constructor, Function function, BiFunction biFunction, Constructor constructor2, String... strArr) {
        boolean z = constructor2 != null;
        this.f = z;
        this.b = function;
        this.c = biFunction;
        this.a = z ? constructor2 : constructor;
        Parameter[] parameters = constructor.getParameters();
        this.d = parameters;
        this.e = strArr;
        this.g = new long[parameters.length];
        int i = 0;
        while (true) {
            Parameter[] parameterArr = this.d;
            if (i >= parameterArr.length) {
                break;
            }
            String name = i < strArr.length ? strArr[i] : parameterArr[i].getName();
            if (name == null) {
                name = "arg" + i;
            }
            this.g[i] = wq1.a(name);
            i++;
        }
        this.h = list;
        if (list != null) {
            this.i = new HashMap(list.size());
            this.j = new HashMap(list.size());
            this.l = new HashMap(list.size());
            this.k = new HashMap(list.size());
            for (int i2 = 0; i2 < list.size(); i2++) {
                Constructor constructor3 = (Constructor) list.get(i2);
                constructor3.setAccessible(true);
                String[] strArrB = b0.b(constructor3);
                Parameter[] parameters2 = constructor3.getParameters();
                pi1 pi1Var = new pi1();
                hd3 hd3VarI = ce2.i();
                for (int i3 = 0; i3 < parameters2.length && i3 < strArrB.length; i3++) {
                    pi1Var.b();
                    hd3VarI.j(pi1Var, constructor3.getDeclaringClass(), constructor3, i3, parameters2[i3]);
                    String str = pi1Var.a;
                    if (str != null) {
                        strArrB[i3] = str;
                    }
                }
                long[] jArr = new long[strArrB.length];
                Type[] genericParameterTypes = constructor3.getGenericParameterTypes();
                HashSet hashSet = new HashSet(strArrB.length);
                for (int i4 = 0; i4 < strArrB.length; i4++) {
                    long jA = wq1.a(strArrB[i4]);
                    jArr[i4] = jA;
                    hashSet.add(Long.valueOf(jA));
                }
                this.i.put(hashSet, constructor3);
                this.j.put(hashSet, strArrB);
                this.k.put(hashSet, jArr);
                this.l.put(hashSet, genericParameterTypes);
            }
        }
    }

    public Object a(Map map) {
        int i = 0;
        for (long j : this.g) {
            if (!map.containsKey(Long.valueOf(j))) {
                if (this.i == null) {
                    break;
                }
                Set setKeySet = map.keySet();
                Constructor constructor = (Constructor) this.i.get(setKeySet);
                if (constructor == null) {
                    break;
                }
                long[] jArr = (long[]) this.k.get(setKeySet);
                Type[] typeArr = (Type[]) this.l.get(setKeySet);
                Object[] objArr = new Object[jArr.length];
                while (i < jArr.length) {
                    Object objK = map.get(Long.valueOf(jArr[i]));
                    Type type = typeArr[i];
                    if (objK == null) {
                        objK = c55.k(type);
                    }
                    objArr[i] = objK;
                    i++;
                }
                try {
                    return constructor.newInstance(objArr);
                } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException e) {
                    b55.a("invoke constructor error, ", constructor, e);
                    return null;
                }
            }
        }
        if (this.b != null) {
            Parameter[] parameterArr = this.d;
            if (parameterArr.length == 1) {
                Parameter parameter = parameterArr[0];
                Object objA = map.get(Long.valueOf(this.g[0]));
                Class<?> type2 = parameter.getType();
                if (objA == null) {
                    objA = c55.k(type2);
                } else if (!type2.isInstance(objA)) {
                    objA = c55.a(objA, type2);
                }
                return this.b.apply(objA);
            }
        }
        if (this.c != null && this.d.length == 2) {
            Object objA2 = map.get(Long.valueOf(this.g[0]));
            Class<?> type3 = this.d[0].getType();
            if (objA2 == null) {
                objA2 = c55.k(type3);
            } else if (!type3.isInstance(objA2)) {
                objA2 = c55.a(objA2, type3);
            }
            Object objA3 = map.get(Long.valueOf(this.g[1]));
            Class<?> type4 = this.d[1].getType();
            if (objA3 == null) {
                objA3 = c55.k(type4);
            } else if (!type4.isInstance(objA3)) {
                objA3 = c55.a(objA3, type4);
            }
            return this.c.apply(objA2, objA3);
        }
        int length = this.d.length;
        Object[] objArr2 = new Object[this.a.getParameterCount()];
        if (this.f) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                Object obj = map.get(Long.valueOf(this.g[i2]));
                if (obj != null) {
                    objArr2[i2] = obj;
                } else {
                    i3 |= 1 << i2;
                    Class<?> type5 = this.d[i2].getType();
                    if (type5.isPrimitive()) {
                        objArr2[i2] = c55.k(type5);
                    }
                }
                int i4 = i2 + 1;
                if (i4 % 32 == 0 || i4 == length) {
                    objArr2[(i2 / 32) + length] = Integer.valueOf(i3);
                    i3 = 0;
                }
                i2 = i4;
            }
        } else {
            while (i < length) {
                Class<?> type6 = this.d[i].getType();
                Object objA4 = map.get(Long.valueOf(this.g[i]));
                if (objA4 == null) {
                    objA4 = c55.k(type6);
                } else if (!type6.isInstance(objA4)) {
                    objA4 = c55.a(objA4, type6);
                }
                objArr2[i] = objA4;
                i++;
            }
        }
        try {
            return this.a.newInstance(objArr2);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException e2) {
            fm1.a("invoke constructor error, ", this.a, e2);
            return null;
        }
    }

    @Override // java.util.function.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((Map) obj);
    }
}
