package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class x63 extends m83 {
    public final String m;
    public final long n;
    public final ri1[] o;
    public final long[] p;
    public final short[] q;
    public final long[] r;
    public final short[] s;
    public final Constructor t;
    public volatile boolean u;
    public final Class[] v;
    public final String[] w;
    public final Class x;
    public final Map y;

    public x63(Class cls, String str, String str2, long j, eg2 eg2Var, Supplier supplier, Function function, Class[] clsArr, String[] strArr, Class cls2, ri1... ri1VarArr) {
        ri1 ri1Var;
        super(cls, supplier, str2, j, eg2Var, function);
        Constructor constructorK = cls == null ? null : xp.K(cls, true);
        this.t = constructorK;
        if (constructorK != null) {
            constructorK.setAccessible(true);
        }
        if (str == null || str.isEmpty()) {
            this.m = "@type";
            this.n = w63.a;
        } else {
            this.m = str;
            this.n = wq1.a(str);
        }
        this.o = ri1VarArr;
        int length = ri1VarArr.length;
        long[] jArr = new long[length];
        int length2 = ri1VarArr.length;
        long[] jArr2 = new long[length2];
        for (int i = 0; i < ri1VarArr.length; i++) {
            ri1 ri1Var2 = ri1VarArr[i];
            jArr[i] = ri1Var2.n;
            jArr2[i] = ri1Var2.o;
            if (ri1Var2.w() && ((ri1Var = this.h) == null || !(ri1Var instanceof si1))) {
                this.h = ri1Var2;
            }
            if (ri1Var2.j != null) {
                this.i = true;
            }
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, length);
        this.p = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.q = new short[jArrCopyOf.length];
        for (int i2 = 0; i2 < length; i2++) {
            this.q[Arrays.binarySearch(this.p, jArr[i2])] = (short) i2;
        }
        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, length2);
        this.r = jArrCopyOf2;
        Arrays.sort(jArrCopyOf2);
        this.s = new short[jArrCopyOf2.length];
        for (int i3 = 0; i3 < length2; i3++) {
            this.s[Arrays.binarySearch(this.r, jArr2[i3])] = (short) i3;
        }
        this.v = clsArr;
        if (clsArr != null) {
            this.y = new HashMap(clsArr.length);
            this.w = new String[clsArr.length];
            for (int i4 = 0; i4 < clsArr.length; i4++) {
                Class cls3 = clsArr[i4];
                String simpleName = (strArr == null || strArr.length < i4 + 1) ? null : strArr[i4];
                if (simpleName == null || simpleName.isEmpty()) {
                    simpleName = cls3.getSimpleName();
                }
                this.y.put(Long.valueOf(wq1.a(simpleName)), cls3);
                this.w[i4] = simpleName;
            }
        } else {
            this.y = null;
            this.w = null;
        }
        this.x = cls2;
    }

    @Override // defpackage.w63
    public w63 autoType(hd3 hd3Var, long j) {
        Map map = this.y;
        if (map == null || map.size() <= 0) {
            return hd3Var.n(j);
        }
        Class cls = (Class) this.y.get(Long.valueOf(j));
        if (cls == null) {
            return null;
        }
        return hd3Var.p(cls);
    }

    @Override // defpackage.m83
    public void b(Object obj) {
        int i = 0;
        while (true) {
            ri1[] ri1VarArr = this.o;
            if (i >= ri1VarArr.length) {
                return;
            }
            ri1 ri1Var = ri1VarArr[i];
            if (ri1Var.c == String.class) {
                ri1Var.c(obj, "");
            }
            i++;
        }
    }

    @Override // defpackage.w63
    public Object createInstance(Map map, long j) {
        long j2;
        hd3 hd3VarI = ce2.i();
        Object obj = map.get(this.m);
        long j3 = 0;
        if (obj instanceof String) {
            String str = (String) obj;
            w63 w63VarAutoType = ((xf2$d.SupportAutoType.mask & j) != 0 || (this instanceof id3)) ? autoType(hd3VarI, wq1.a(str)) : null;
            if (w63VarAutoType == null) {
                w63VarAutoType = hd3VarI.o(str, getObjectClass(), getFeatures() | j);
            }
            if (w63VarAutoType != this && w63VarAutoType != null) {
                return w63VarAutoType.createInstance(map, j);
            }
        }
        Object objCreateInstance = createInstance(0L);
        if (this.h == null && ((this.e | j) & xf2$d.SupportSmartMatch.mask) == 0) {
            int i = 0;
            while (true) {
                ri1[] ri1VarArr = this.o;
                if (i >= ri1VarArr.length) {
                    break;
                }
                ri1 ri1Var = ri1VarArr[i];
                Object obj2 = map.get(ri1Var.b);
                if (obj2 == null) {
                    j2 = j3;
                } else {
                    Class<?> cls = obj2.getClass();
                    Type type = ri1Var.d;
                    if (cls == type) {
                        ri1Var.c(objCreateInstance, obj2);
                    } else if ((ri1Var instanceof ml1) && (obj2 instanceof vd2)) {
                        ri1Var.c(objCreateInstance, ri1Var.u(hd3VarI).createInstance((vd2) obj2));
                    } else if (!(obj2 instanceof ie2) || type == ie2.class) {
                        j2 = j3;
                        ri1Var.d(objCreateInstance, obj2, j);
                    } else {
                        j2 = j3;
                        ri1Var.c(objCreateInstance, hd3VarI.q(type, (xf2$d.FieldBased.mask & (this.e | j)) != j2).createInstance((ie2) obj2, j));
                    }
                    j2 = j3;
                }
                i++;
                j3 = j2;
            }
        } else {
            for (Map$Entry map$Entry : map.entrySet()) {
                String string = map$Entry.getKey().toString();
                Object value = map$Entry.getValue();
                ri1 fieldReader = getFieldReader(string);
                if (fieldReader == null) {
                    acceptExtra(objCreateInstance, string, map$Entry.getValue());
                } else if (value == null || value.getClass() != fieldReader.d) {
                    fieldReader.d(objCreateInstance, value, j);
                } else {
                    fieldReader.c(objCreateInstance, value);
                }
            }
        }
        Function buildFunction = getBuildFunction();
        return buildFunction != null ? buildFunction.apply(objCreateInstance) : objCreateInstance;
    }

    public Object g(long j) {
        Constructor constructor;
        if ((j & xf2$d.UseDefaultConstructorAsPossible.mask) == 0 || (constructor = this.t) == null || constructor.getParameterCount() != 0) {
            Supplier supplier = this.c;
            if (supplier != null) {
                return supplier.get();
            }
            le2.a("create instance error, ", this.b);
            return null;
        }
        try {
            Object objNewInstance = this.t.newInstance(null);
            if (this.i) {
                h(objNewInstance);
            }
            return objNewInstance;
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            fm1.a("create instance error, ", this.b, e);
            return null;
        }
    }

    @Override // defpackage.w63
    public final Function getBuildFunction() {
        return this.d;
    }

    @Override // defpackage.w63
    public final long getFeatures() {
        return this.e;
    }

    @Override // defpackage.w63
    public ri1 getFieldReader(long j) {
        int iBinarySearch = Arrays.binarySearch(this.p, j);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.o[this.q[iBinarySearch]];
    }

    @Override // defpackage.w63
    public ri1 getFieldReaderLCase(long j) {
        int iBinarySearch = Arrays.binarySearch(this.r, j);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.o[this.s[iBinarySearch]];
    }

    @Override // defpackage.w63
    public final String getTypeKey() {
        return this.m;
    }

    @Override // defpackage.w63
    public final long getTypeKeyHash() {
        return this.n;
    }

    public void h(Object obj) {
        int i = 0;
        while (true) {
            ri1[] ri1VarArr = this.o;
            if (i >= ri1VarArr.length) {
                return;
            }
            ri1 ri1Var = ri1VarArr[i];
            Object obj2 = ri1Var.j;
            if (obj2 != null) {
                ri1Var.c(obj, obj2);
            }
            i++;
        }
    }

    @Override // defpackage.w63
    public Object readArrayMappingJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        ri1[] ri1VarArr;
        if (!this.j) {
            xf2Var.X(this.b);
        }
        w63 w63VarA = a(xf2Var, this.b, this.e | j);
        if (w63VarA != null && w63VarA != this && w63VarA.getObjectClass() != this.b) {
            return w63VarA.readArrayMappingJSONBObject(xf2Var, type, obj, j);
        }
        int iQ2 = xf2Var.Q2();
        Object objCreateInstance = createInstance(0L);
        int i = 0;
        while (true) {
            ri1VarArr = this.o;
            if (i >= ri1VarArr.length) {
                break;
            }
            if (i < iQ2) {
                ri1VarArr[i].z(xf2Var, objCreateInstance);
            }
            i++;
        }
        for (int length = ri1VarArr.length; length < iQ2; length++) {
            xf2Var.P2();
        }
        Function function = this.d;
        return function != null ? function.apply(objCreateInstance) : objCreateInstance;
    }

    @Override // defpackage.w63
    public Object readArrayMappingObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (!this.j) {
            xf2Var.X(this.b);
        }
        xf2Var.P0();
        Object obj2 = this.c.get();
        int i = 0;
        while (true) {
            ri1[] ri1VarArr = this.o;
            if (i >= ri1VarArr.length) {
                break;
            }
            ri1VarArr[i].z(xf2Var, obj2);
            i++;
        }
        if (!xf2Var.O0()) {
            he2.a(xf2Var.s0("array to bean end error"));
            return null;
        }
        xf2Var.Q0();
        Function function = this.d;
        return function != null ? function.apply(obj2) : obj2;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Z0()) {
            return null;
        }
        w63 w63VarT = xf2Var.T(this.b, this.g, this.e | j);
        if (w63VarT != null && w63VarT.getObjectClass() != this.b) {
            return w63VarT.readJSONBObject(xf2Var, type, obj, j);
        }
        if (!this.j) {
            xf2Var.X(this.b);
        }
        if (xf2Var.t0()) {
            if (xf2Var.H0()) {
                return readArrayMappingJSONBObject(xf2Var, type, obj, j);
            }
            he2.a(xf2Var.s0("expect object, but " + wd2.a(xf2Var.o0())));
            return null;
        }
        xf2Var.c1();
        int i = 0;
        Object objCreateInstance = null;
        while (!xf2Var.b1()) {
            long jK1 = xf2Var.K1();
            if (jK1 == this.n && i == 0) {
                long jI2 = xf2Var.I2();
                xf2$c xf2_cB0 = xf2Var.b0();
                w63 w63VarAutoType = autoType(xf2_cB0, jI2);
                if (w63VarAutoType == null) {
                    String strM0 = xf2Var.m0();
                    w63 w63VarL = xf2_cB0.l(strM0, null);
                    if (w63VarL == null) {
                        he2.a(xf2Var.s0("auotype not support : " + strM0));
                        return null;
                    }
                    w63VarAutoType = w63VarL;
                }
                if (w63VarAutoType != this) {
                    xf2Var.M2(true);
                    return w63VarAutoType.readJSONBObject(xf2Var, type, obj, j);
                }
            } else if (jK1 != 0) {
                ri1 fieldReader = getFieldReader(jK1);
                if (fieldReader == null && xf2Var.K0(this.e | j)) {
                    fieldReader = getFieldReaderLCase(xf2Var.h0());
                }
                if (fieldReader == null) {
                    c(xf2Var, objCreateInstance);
                } else {
                    if (objCreateInstance == null) {
                        objCreateInstance = createInstance(xf2Var.b0().h() | j);
                    }
                    fieldReader.z(xf2Var, objCreateInstance);
                }
            }
            i++;
        }
        if (objCreateInstance == null) {
            objCreateInstance = createInstance(xf2Var.b0().h() | j);
        }
        eg2 eg2Var = this.k;
        if (eg2Var != null) {
            eg2Var.j(objCreateInstance);
        }
        return objCreateInstance;
    }

    @Override // defpackage.w63
    public w63 autoType(xf2$c xf2_c, long j) {
        Map map = this.y;
        if (map != null && map.size() > 0) {
            Class cls = (Class) this.y.get(Long.valueOf(j));
            if (cls == null) {
                return null;
            }
            return xf2_c.j(cls);
        }
        return xf2_c.k(j);
    }

    public x63(Class cls, String str, String str2, long j, eg2 eg2Var, Supplier supplier, Function function, Class[] clsArr, String[] strArr, ri1... ri1VarArr) {
        this(cls, str, str2, j, eg2Var, supplier, function, clsArr, strArr, null, ri1VarArr);
    }

    public x63(Class cls, String str, String str2, long j, eg2 eg2Var, Supplier supplier, Function function, ri1... ri1VarArr) {
        this(cls, str, str2, j, eg2Var, supplier, function, null, null, null, ri1VarArr);
    }

    @Override // defpackage.w63
    public Object createInstance(long j) {
        Constructor constructor;
        if (this.u && (constructor = this.t) != null) {
            try {
                Object objNewInstance = constructor.newInstance(null);
                if (this.i) {
                    h(objNewInstance);
                }
                return objNewInstance;
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
                fm1.a("create instance error, ", this.b, e);
                return null;
            }
        }
        try {
            Object objG = g(j);
            if (!this.i) {
                return objG;
            }
            h(objG);
            return objG;
        } catch (Exception e2) {
            this.u = true;
            Constructor constructor2 = this.t;
            if (constructor2 != null) {
                try {
                    Object objNewInstance2 = constructor2.newInstance(null);
                    if (this.i) {
                        h(objNewInstance2);
                    }
                    return objNewInstance2;
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
                    fm1.a("create instance error, ", this.b, e3);
                    return null;
                }
            }
            fm1.a("create instance error, ", this.b, e2);
            return null;
        }
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        Object objCreateInstance = createInstance(0L);
        int i = 0;
        for (Object obj : collection) {
            ri1[] ri1VarArr = this.o;
            if (i >= ri1VarArr.length) {
                break;
            }
            ri1VarArr[i].c(objCreateInstance, obj);
            i++;
        }
        return objCreateInstance;
    }
}
