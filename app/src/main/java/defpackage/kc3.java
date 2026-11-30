package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class kc3 implements w63 {
    public final Class b;
    public final Class c;
    public final Type d;
    public final Type e;
    public final Class f;
    public final long g;
    public final Function h;
    public final Constructor i;
    public w63 j;
    public w63 k;

    public kc3(Class cls, Class cls2, Type type, Type type2, long j, Function function) {
        Constructor<?> constructor = null;
        type = type == Object.class ? null : type;
        this.b = cls;
        this.c = cls2;
        this.d = type;
        this.e = type2;
        this.f = c55.j(type2);
        this.g = j;
        this.h = function;
        for (Constructor<?> constructor2 : cls2.getDeclaredConstructors()) {
            if (constructor2.getParameterCount() == 0 && !Modifier.isPublic(constructor2.getModifiers())) {
                constructor2.setAccessible(true);
                constructor = constructor2;
                break;
            }
        }
        this.i = constructor;
    }

    @Override // defpackage.w63
    public Object createInstance(Map map, long j) {
        hd3 hd3VarI = ce2.i();
        Class cls = this.c;
        Map map2 = (cls == Map.class || cls == HashMap.class) ? new HashMap() : (Map) createInstance(j);
        for (Map$Entry map$Entry : map.entrySet()) {
            Object key = map$Entry.getKey();
            Object value = map$Entry.getValue();
            Type type = this.d;
            Object string = (type == null || type == String.class) ? key.toString() : c55.c(key, type);
            if (value != null) {
                Class<?> cls2 = value.getClass();
                Type type2 = this.e;
                if (type2 == Object.class) {
                    continue;
                } else if (cls2 == ie2.class || cls2 == c55.a) {
                    w63 w63VarP = this.j;
                    if (w63VarP == null) {
                        w63VarP = hd3VarI.p(type2);
                        this.j = w63VarP;
                    }
                    value = w63VarP.createInstance((ie2) value, j);
                } else if ((cls2 == vd2.class || cls2 == c55.c) && this.f == List.class) {
                    w63 w63VarP2 = this.j;
                    if (w63VarP2 == null) {
                        w63VarP2 = hd3VarI.p(type2);
                        this.j = w63VarP2;
                    }
                    value = w63VarP2.createInstance((vd2) value);
                } else {
                    Function functionT = hd3VarI.t(cls2, type2);
                    if (functionT != null) {
                        value = functionT.apply(value);
                    } else if (value instanceof Map) {
                        Map map3 = (Map) value;
                        w63 w63VarP3 = this.j;
                        if (w63VarP3 == null) {
                            w63VarP3 = hd3VarI.p(this.e);
                            this.j = w63VarP3;
                        }
                        try {
                            value = w63VarP3.createInstance(map3, j);
                        } catch (Exception unused) {
                        }
                    } else if (value instanceof Collection) {
                        w63 w63VarP4 = this.j;
                        if (w63VarP4 == null) {
                            w63VarP4 = hd3VarI.p(this.e);
                            this.j = w63VarP4;
                        }
                        value = w63VarP4.createInstance((Collection) value);
                    } else if (!cls2.isInstance(value)) {
                        StringBuilder sb = new StringBuilder("can not convert from ");
                        sb.append(cls2);
                        mf2.a(sb, " to ", this.e);
                        return null;
                    }
                }
            }
            map2.put(string, value);
        }
        Function function = this.h;
        return function != null ? function.apply(map2) : map2;
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return this.b;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        w63 w63Var;
        Map map;
        Object objJ1;
        Object obj2;
        Object jSONBObject;
        Type type2;
        Function buildFunction = this.h;
        if (xf2Var.o0() == -110) {
            w63 w63VarT = xf2Var.T(this.b, 0L, this.g | j);
            if (w63VarT != null && w63VarT != this) {
                buildFunction = w63VarT.getBuildFunction();
                if (!(w63VarT instanceof hc3) && !(w63VarT instanceof kc3)) {
                    return w63VarT.readJSONBObject(xf2Var, type, obj, j);
                }
            }
            w63Var = w63VarT;
        } else {
            w63Var = null;
        }
        byte bO0 = xf2Var.o0();
        if (bO0 == -81) {
            xf2Var.N0();
            return null;
        }
        if (bO0 == -90) {
            xf2Var.N0();
        }
        long jH = j | xf2Var.b0().h();
        if (w63Var != null) {
            map = (Map) w63Var.createInstance(jH);
        } else {
            map = this.c == HashMap.class ? new HashMap() : (Map) createInstance();
        }
        Map map2 = map;
        int i = 0;
        while (xf2Var.o0() != -91) {
            if (this.d == String.class || xf2Var.F0()) {
                objJ1 = xf2Var.J1();
            } else if (xf2Var.E0()) {
                String strD2 = xf2Var.D2();
                objJ1 = new q44(i);
                xf2Var.e(map2, objJ1, oe2.j(strD2));
            } else {
                w63 w63VarJ0 = this.k;
                if (w63VarJ0 == null && (type2 = this.d) != null) {
                    w63VarJ0 = xf2Var.j0(type2);
                    this.k = w63VarJ0;
                }
                objJ1 = w63VarJ0 == null ? xf2Var.w1() : w63VarJ0.readJSONBObject(xf2Var, null, null, j);
            }
            Object obj3 = objJ1;
            if (xf2Var.E0()) {
                String strD3 = xf2Var.D2();
                if ("..".equals(strD3)) {
                    map2.put(obj3, map2);
                } else {
                    xf2Var.e(map2, obj3, oe2.j(strD3));
                    if (!(map2 instanceof ConcurrentMap)) {
                        map2.put(obj3, null);
                    }
                }
            } else if (xf2Var.Z0()) {
                map2.put(obj3, null);
            } else {
                if (this.e == Object.class) {
                    jSONBObject = xf2Var.w1();
                    obj2 = obj3;
                } else {
                    w63 w63VarT2 = xf2Var.T(this.f, 0L, j);
                    if (w63VarT2 == null || w63VarT2 == this) {
                        obj2 = obj3;
                        w63 w63VarJ1 = this.j;
                        if (w63VarJ1 == null) {
                            w63VarJ1 = xf2Var.j0(this.e);
                            this.j = w63VarJ1;
                        }
                        jSONBObject = w63VarJ1.readJSONBObject(xf2Var, this.e, obj2, j);
                    } else {
                        obj2 = obj3;
                        jSONBObject = w63VarT2.readJSONBObject(xf2Var, this.e, obj2, j);
                    }
                }
                map2.put(obj2, jSONBObject);
            }
            i++;
        }
        xf2Var.N0();
        return buildFunction != null ? buildFunction.apply(map2) : map2;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x012b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0173  */
    /* JADX WARN: Code duplicated, block: B:80:0x017e  */
    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Map map;
        Map map2;
        w63 w63Var;
        xf2 xf2Var2;
        Object objR1;
        Object objC;
        Map map3;
        Map mapL;
        xf2 xf2Var3 = xf2Var;
        int i = 0;
        if (!xf2Var3.c1()) {
            if (!xf2Var3.L0()) {
                if (xf2Var3.a1()) {
                    return null;
                }
                he2.a(xf2Var3.s0("expect '{', but '" + xf2Var3.U() + "'"));
                return null;
            }
            xf2Var3.M2(false);
            i = 1;
        }
        xf2$c xf2_cB0 = xf2Var3.b0();
        long jH = xf2_cB0.h() | j;
        if (this.c == HashMap.class) {
            Supplier supplierN = xf2_cB0.n();
            if (this.b != Map.class || supplierN == null) {
                map3 = new HashMap();
                mapL = null;
            } else {
                map3 = (Map) supplierN.get();
                mapL = c55.l(map3);
            }
            map = map3;
            map2 = mapL;
        } else {
            map = (Map) createInstance(jH);
            map2 = null;
        }
        while (!xf2Var3.b1() && !xf2Var3.w0()) {
            if (!xf2Var3.Z0()) {
                if (this.d == String.class) {
                    String strJ1 = xf2Var3.J1();
                    if (i == 0 && (xf2$d.SupportAutoType.mask & jH) != 0 && strJ1.equals(getTypeKey())) {
                        w63 w63VarK0 = xf2Var3.k0(xf2Var3.G2(), this.b, j);
                        if (w63VarK0 != null && (w63VarK0 instanceof hc3) && !map.getClass().equals(((hc3) w63VarK0).e)) {
                            map = (Map) w63VarK0.createInstance(j);
                        }
                    } else {
                        if (strJ1 == null) {
                            strJ1 = xf2Var3.E2();
                            if (!xf2Var3.T0(':')) {
                                he2.a(xf2Var3.s0("illegal json"));
                                return null;
                            }
                        }
                        objC = strJ1;
                        xf2Var2 = xf2Var3;
                    }
                } else if (i == 0 && xf2Var3.v0(xf2$d.SupportAutoType) && xf2Var3.U() == '\"') {
                    Type type2 = this.d;
                    if ((type2 instanceof Class) && Enum.class.isAssignableFrom((Class) type2)) {
                        w63Var = this.k;
                        if (w63Var != null) {
                            xf2Var2 = xf2Var;
                            objR1 = w63Var.readObject(xf2Var2, null, null, 0L);
                        } else {
                            xf2Var2 = xf2Var;
                            objR1 = xf2Var2.r1(this.d);
                        }
                        if (i == 0) {
                        }
                        xf2Var2.T0(':');
                        objC = objR1;
                    } else {
                        String strJ2 = xf2Var3.J1();
                        if (strJ2.equals(getTypeKey())) {
                            w63 w63VarK1 = xf2Var3.k0(xf2Var3.G2(), this.b, j);
                            if (w63VarK1 != null && (w63VarK1 instanceof hc3) && !map.getClass().equals(((hc3) w63VarK1).e)) {
                                map = (Map) w63VarK1.createInstance(j);
                            }
                        } else {
                            objC = c55.c(strJ2, this.d);
                            xf2Var2 = xf2Var;
                        }
                    }
                } else {
                    w63Var = this.k;
                    if (w63Var != null) {
                        xf2Var2 = xf2Var;
                        objR1 = w63Var.readObject(xf2Var2, null, null, 0L);
                    } else {
                        xf2Var2 = xf2Var;
                        objR1 = xf2Var2.r1(this.d);
                    }
                    if (i == 0 || (xf2$d.SupportAutoType.mask & jH) == 0 || !objR1.equals(getTypeKey())) {
                        xf2Var2.T0(':');
                        objC = objR1;
                    }
                }
                i++;
                xf2Var3 = xf2Var;
            } else {
                if (!xf2Var3.T0(':')) {
                    he2.a(xf2Var3.s0("illegal json"));
                    return null;
                }
                xf2Var2 = xf2Var3;
                objC = null;
            }
            w63 w63VarJ0 = this.j;
            if (w63VarJ0 == null) {
                w63VarJ0 = xf2Var2.j0(this.e);
                this.j = w63VarJ0;
            }
            Object object = w63VarJ0.readObject(xf2Var2, this.e, obj, 0L);
            Object objPut = map2 != null ? map2.put(objC, object) : map.put(objC, object);
            if (objPut != null && (xf2$d.DuplicateKeyValueAsArray.mask & jH) != 0) {
                if (objPut instanceof Collection) {
                    ((Collection) objPut).add(object);
                    map.put(objC, objPut);
                } else {
                    map.put(objC, vd2.of(objPut, object));
                }
            }
            i++;
            xf2Var3 = xf2Var;
        }
        xf2Var.Q0();
        Function function = this.h;
        return function != null ? function.apply(map) : map;
    }

    @Override // defpackage.w63
    public Object createInstance(long j) {
        Class cls = this.c;
        if (cls != null && !cls.isInterface()) {
            try {
                Constructor constructor = this.i;
                if (constructor != null) {
                    return constructor.newInstance(null);
                }
                return this.c.newInstance();
            } catch (Exception e) {
                od2.a("create map error", e);
                return null;
            }
        }
        return new HashMap();
    }
}
