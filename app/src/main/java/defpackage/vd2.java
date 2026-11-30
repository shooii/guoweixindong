package defpackage;

import cn.jpush.android.service.WakedResultReceiver;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vd2 extends ArrayList {
    static be3 arrayWriter = null;
    private static final long serialVersionUID = 1;

    public vd2(Object... objArr) {
        super(objArr.length);
        super.addAll(Arrays.asList(objArr));
    }

    public static vd2 copyOf(Collection collection) {
        return new vd2((Collection<?>) collection);
    }

    public static vd2 from(Object obj) {
        return (vd2) td2.g(obj);
    }

    public static vd2 of(Object obj, Object obj2, Object obj3) {
        vd2 vd2Var = new vd2(3);
        vd2Var.add(obj);
        vd2Var.add(obj2);
        vd2Var.add(obj3);
        return vd2Var;
    }

    public static vd2 parse(String str, xf2$d... xf2_dArr) {
        return td2.l(str, xf2_dArr);
    }

    public static vd2 parseArray(String str, xf2$d... xf2_dArr) {
        return td2.l(str, xf2_dArr);
    }

    public vd2 addArray() {
        vd2 vd2Var = new vd2();
        add(vd2Var);
        return vd2Var;
    }

    public ie2 addObject() {
        ie2 ie2Var = new ie2();
        add(ie2Var);
        return ie2Var;
    }

    @Override // java.util.ArrayList
    public Object clone() {
        return new vd2(this);
    }

    public vd2 fluentAdd(Object obj) {
        add(obj);
        return this;
    }

    public vd2 fluentAddAll(Collection<?> collection) {
        addAll(collection);
        return this;
    }

    public vd2 fluentClear() {
        clear();
        return this;
    }

    public vd2 fluentRemove(int i) {
        remove(i);
        return this;
    }

    public vd2 fluentRemoveAll(Collection<?> collection) {
        removeAll(collection);
        return this;
    }

    public vd2 fluentSet(int i, Object obj) {
        set(i, obj);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BigDecimal getBigDecimal(int i) {
        E e = get(i);
        if (e == 0) {
            return null;
        }
        if (!(e instanceof Number)) {
            if (e instanceof String) {
                return c55.M((String) e);
            }
            if (e instanceof Boolean) {
                return ((Boolean) e).booleanValue() ? BigDecimal.ONE : BigDecimal.ZERO;
            }
            ge2.a("Can not cast '", e.getClass(), "' to BigDecimal");
            return null;
        }
        if (e instanceof BigDecimal) {
            return (BigDecimal) e;
        }
        if (e instanceof BigInteger) {
            return new BigDecimal((BigInteger) e);
        }
        if (e instanceof Float) {
            return c55.K(((Float) e).floatValue());
        }
        return e instanceof Double ? c55.J(((Double) e).doubleValue()) : BigDecimal.valueOf(((Number) e).longValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BigInteger getBigInteger(int i) {
        E e = get(i);
        if (e == 0) {
            return null;
        }
        if (e instanceof Number) {
            if (e instanceof BigInteger) {
                return (BigInteger) e;
            }
            return e instanceof BigDecimal ? ((BigDecimal) e).toBigInteger() : BigInteger.valueOf(((Number) e).longValue());
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to BigInteger");
            return null;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return null;
        }
        return new BigInteger(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Boolean getBoolean(int i) {
        E e = get(i);
        if (e == 0) {
            return null;
        }
        if (e instanceof Boolean) {
            return (Boolean) e;
        }
        if (e instanceof Number) {
            return Boolean.valueOf(((Number) e).intValue() == 1);
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to Boolean");
            return null;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return null;
        }
        return Boolean.valueOf("true".equalsIgnoreCase(str) || WakedResultReceiver.CONTEXT_KEY.equals(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean getBooleanValue(int i) {
        E e = get(i);
        if (e == 0) {
            return false;
        }
        if (e instanceof Boolean) {
            return ((Boolean) e).booleanValue();
        }
        if (e instanceof Number) {
            return ((Number) e).intValue() == 1;
        }
        if (e instanceof String) {
            String str = (String) e;
            return "true".equalsIgnoreCase(str) || WakedResultReceiver.CONTEXT_KEY.equals(str);
        }
        ge2.a("Can not cast '", e.getClass(), "' to boolean value");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Byte getByte(int i) {
        E e = get(i);
        if (e == 0) {
            return null;
        }
        if (e instanceof Number) {
            return Byte.valueOf(((Number) e).byteValue());
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to Byte");
            return null;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return null;
        }
        return Byte.valueOf(Byte.parseByte(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public byte getByteValue(int i) {
        E e = get(i);
        if (e == 0) {
            return (byte) 0;
        }
        if (e instanceof Number) {
            return ((Number) e).byteValue();
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to byte value");
            return (byte) 0;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return (byte) 0;
        }
        return Byte.parseByte(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Date getDate(int i) {
        E e = get(i);
        if (e == 0) {
            return null;
        }
        if (e instanceof Date) {
            return (Date) e;
        }
        if (!(e instanceof Number)) {
            return c55.S(e);
        }
        long jLongValue = ((Number) e).longValue();
        if (jLongValue == 0) {
            return null;
        }
        return new Date(jLongValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Double getDouble(int i) {
        E e = get(i);
        if (e == 0) {
            return null;
        }
        if (e instanceof Double) {
            return (Double) e;
        }
        if (e instanceof Number) {
            return Double.valueOf(((Number) e).doubleValue());
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to Double");
            return null;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return null;
        }
        return Double.valueOf(Double.parseDouble(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public double getDoubleValue(int i) {
        E e = get(i);
        if (e == 0) {
            return 0.0d;
        }
        if (e instanceof Number) {
            return ((Number) e).doubleValue();
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to double value");
            return 0.0d;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return 0.0d;
        }
        return Double.parseDouble(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Float getFloat(int i) {
        E e = get(i);
        if (e == 0) {
            return null;
        }
        if (e instanceof Float) {
            return (Float) e;
        }
        if (e instanceof Number) {
            return Float.valueOf(((Number) e).floatValue());
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to Float");
            return null;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return null;
        }
        return Float.valueOf(Float.parseFloat(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float getFloatValue(int i) {
        E e = get(i);
        if (e == 0) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        if (e instanceof Number) {
            return ((Number) e).floatValue();
        }
        if (e instanceof String) {
            String str = (String) e;
            return (str.isEmpty() || "null".equalsIgnoreCase(str)) ? BitmapDescriptorFactory.HUE_RED : Float.parseFloat(str);
        }
        ge2.a("Can not cast '", e.getClass(), "' to float value");
        return BitmapDescriptorFactory.HUE_RED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Instant getInstant(int i) {
        E e = get(i);
        if (e == 0) {
            return null;
        }
        if (e instanceof Instant) {
            return (Instant) e;
        }
        if (!(e instanceof Number)) {
            return c55.X(e);
        }
        long jLongValue = ((Number) e).longValue();
        if (jLongValue == 0) {
            return null;
        }
        return Instant.ofEpochMilli(jLongValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getIntValue(int i) {
        E e = get(i);
        if (e == 0) {
            return 0;
        }
        if (e instanceof Number) {
            return ((Number) e).intValue();
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to int value");
            return 0;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Integer getInteger(int i) {
        E e = get(i);
        if (e == 0) {
            return null;
        }
        if (e instanceof Integer) {
            return (Integer) e;
        }
        if (e instanceof Number) {
            return Integer.valueOf(((Number) e).intValue());
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to Integer");
            return null;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(str));
    }

    public vd2 getJSONArray(int i) {
        Object obj = get(i);
        if (obj == null) {
            return null;
        }
        if (obj instanceof vd2) {
            return (vd2) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            return (vd2) ce2.J.readObject(xf2.g1(str), null, null, 0L);
        }
        if (obj instanceof Collection) {
            vd2 vd2Var = new vd2((Collection<?>) obj);
            set(i, vd2Var);
            return vd2Var;
        }
        if (obj instanceof Object[]) {
            return of((Object[]) obj);
        }
        if (!obj.getClass().isArray()) {
            return null;
        }
        int length = Array.getLength(obj);
        vd2 vd2Var2 = new vd2(length);
        for (int i2 = 0; i2 < length; i2++) {
            vd2Var2.add(Array.get(obj, i2));
        }
        return vd2Var2;
    }

    public ie2 getJSONObject(int i) {
        Object obj = get(i);
        if (obj == null) {
            return null;
        }
        if (obj instanceof ie2) {
            return (ie2) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            return (ie2) ce2.K.readObject(xf2.g1(str), null, null, 0L);
        }
        if (obj instanceof Map) {
            ie2 ie2Var = new ie2((Map) obj);
            set(i, ie2Var);
            return ie2Var;
        }
        be3 be3VarH = ce2.j().h(obj.getClass());
        if (be3VarH instanceof ce3) {
            return ((ce3) be3VarH).b(obj);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Long getLong(int i) {
        E e = get(i);
        if (e == 0) {
            return null;
        }
        if (e instanceof Long) {
            return (Long) e;
        }
        if (e instanceof Number) {
            return Long.valueOf(((Number) e).longValue());
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to Long");
            return null;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return null;
        }
        return Long.valueOf(Long.parseLong(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long getLongValue(int i) {
        E e = get(i);
        if (e == 0) {
            return 0L;
        }
        if (e instanceof Number) {
            return ((Number) e).longValue();
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to long value");
            return 0L;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return 0L;
        }
        return Long.parseLong(str);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getObject(int i, Class<T> cls, xf2$d... xf2_dArr) {
        w63 w63VarQ;
        T t = (T) get(i);
        if (t == 0) {
            return null;
        }
        Type type = t.getClass();
        hd3 hd3VarI = ce2.i();
        Function functionT = hd3VarI.t(type, cls);
        if (functionT != null) {
            return (T) functionT.apply(t);
        }
        long j = 0;
        boolean z = false;
        for (xf2$d xf2_d : xf2_dArr) {
            j |= xf2_d.mask;
            if (xf2_d == xf2$d.FieldBased) {
                z = true;
            }
        }
        if (t instanceof Map) {
            return (T) hd3VarI.q(cls, z).createInstance((Map) t, j);
        }
        if (t instanceof Collection) {
            return (T) hd3VarI.q(cls, z).createInstance((Collection) t);
        }
        Class clsN = c55.n(cls);
        if (clsN.isInstance(t)) {
            return t;
        }
        if (t instanceof String) {
            String str = (String) t;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            if (clsN.isEnum()) {
                w63VarQ = hd3VarI.q(clsN, z);
                if (w63VarQ instanceof x93) {
                    return (T) ((x93) w63VarQ).b(wq1.a(str));
                }
            } else {
                w63VarQ = null;
            }
        } else {
            w63VarQ = null;
        }
        String strS = td2.s(t);
        xf2 xf2VarG1 = xf2.g1(strS);
        xf2VarG1.a.c(xf2_dArr);
        if (w63VarQ == null) {
            w63VarQ = hd3VarI.q(clsN, z);
        }
        T t2 = (T) w63VarQ.readObject(xf2VarG1, null, null, 0L);
        if (xf2VarG1.w0()) {
            return t2;
        }
        me2.a("not support input ", strS);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Short getShort(int i) {
        E e = get(i);
        if (e == 0) {
            return null;
        }
        if (e instanceof Short) {
            return (Short) e;
        }
        if (e instanceof Number) {
            return Short.valueOf(((Number) e).shortValue());
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to Short");
            return null;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return null;
        }
        return Short.valueOf(Short.parseShort(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public short getShortValue(int i) {
        E e = get(i);
        if (e == 0) {
            return (short) 0;
        }
        if (e instanceof Number) {
            return ((Number) e).shortValue();
        }
        if (!(e instanceof String)) {
            ge2.a("Can not cast '", e.getClass(), "' to short value");
            return (short) 0;
        }
        String str = (String) e;
        if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
            return (short) 0;
        }
        return Short.parseShort(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getString(int i) {
        E e = get(i);
        if (e == 0) {
            return null;
        }
        if (e instanceof String) {
            return (String) e;
        }
        if (e instanceof Date) {
            return bo0.O0(((Date) e).getTime(), false, bo0.a);
        }
        return ((e instanceof Boolean) || (e instanceof Character) || (e instanceof Number) || (e instanceof UUID) || (e instanceof Enum) || (e instanceof TemporalAccessor)) ? e.toString() : td2.s(e);
    }

    public boolean isValid(eg2 eg2Var) {
        return eg2Var.z(this).b();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        int size = super.size();
        if (i < 0) {
            int i2 = i + size;
            if (i2 >= 0) {
                return super.set(i2, obj);
            }
            super.add(0, obj);
            return null;
        }
        if (i < size) {
            return super.set(i, obj);
        }
        if (i < size + 4096) {
            while (true) {
                int i3 = i - 1;
                if (i == size) {
                    break;
                }
                super.add(null);
                i = i3;
            }
            super.add(obj);
        }
        return null;
    }

    public <T> T to(Type type) {
        return type == String.class ? (T) toString() : (T) ce2.i().p(type).createInstance(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T[] toArray(Class<T> cls, xf2$d... xf2_dArr) {
        long j = 0;
        boolean z = false;
        for (xf2$d xf2_d : xf2_dArr) {
            j |= xf2_d.mask;
            if (xf2_d == xf2$d.FieldBased) {
                z = true;
            }
        }
        hd3 hd3VarI = ce2.i();
        w63 w63VarQ = hd3VarI.q(cls, z);
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, size()));
        for (int i = 0; i < size(); i++) {
            Object objCreateInstance = get(i);
            if ((objCreateInstance instanceof ie2) || (objCreateInstance instanceof Map)) {
                objCreateInstance = w63VarQ.createInstance((Map) objCreateInstance, j);
            } else {
                if (objCreateInstance != null && !cls.isInstance(objCreateInstance)) {
                    Class<?> cls2 = objCreateInstance.getClass();
                    Function functionT = hd3VarI.t(cls2, cls);
                    if (functionT == null) {
                        throw new ae2(cls2 + " cannot be converted to " + cls);
                    }
                    tArr[i] = functionT.apply(objCreateInstance);
                }
            }
            tArr[i] = objCreateInstance;
        }
        return tArr;
    }

    public byte[] toJSONBBytes(ig2$b... ig2_bArr) {
        ig2 ig2VarT0 = ig2.t0(ig2_bArr);
        try {
            ig2VarT0.B0(this);
            ig2VarT0.G0(this);
            byte[] bArrL = ig2VarT0.l();
            ig2VarT0.close();
            return bArrL;
        } catch (Throwable th) {
            if (ig2VarT0 != null) {
                try {
                    ig2VarT0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public String toJSONString(ig2$b... ig2_bArr) {
        return toString(ig2_bArr);
    }

    public <T> List<T> toJavaList(Class<T> cls, xf2$d... xf2_dArr) {
        return toList(cls, xf2_dArr);
    }

    @Deprecated
    public <T> T toJavaObject(Type type) {
        return (T) to(type);
    }

    public <T> List<T> toList(Class<T> cls, xf2$d... xf2_dArr) {
        long j = 0;
        boolean z = false;
        for (xf2$d xf2_d : xf2_dArr) {
            j |= xf2_d.mask;
            if (xf2_d == xf2$d.FieldBased) {
                z = true;
            }
        }
        hd3 hd3VarI = ce2.i();
        w63 w63VarQ = hd3VarI.q(cls, z);
        ArrayList arrayList = new ArrayList(size());
        for (int i = 0; i < size(); i++) {
            Object objCreateInstance = get(i);
            if ((objCreateInstance instanceof ie2) || (objCreateInstance instanceof Map)) {
                objCreateInstance = w63VarQ.createInstance((Map) objCreateInstance, j);
            } else {
                if (objCreateInstance != null && !cls.isInstance(objCreateInstance)) {
                    Class<?> cls2 = objCreateInstance.getClass();
                    Function functionT = hd3VarI.t(cls2, cls);
                    if (functionT == null) {
                        throw new ae2(cls2 + " cannot be converted to " + cls);
                    }
                    arrayList.add(functionT.apply(objCreateInstance));
                }
            }
            arrayList.add(objCreateInstance);
        }
        return arrayList;
    }

    public String toString(ig2$b... ig2_bArr) {
        ig2 ig2VarS0 = ig2.s0(ig2_bArr);
        try {
            if ((ig2VarS0.a.k & ie2.NONE_DIRECT_FEATURES) == 0) {
                ig2VarS0.G0(this);
            } else {
                ig2VarS0.B0(this);
                be3 be3VarW = arrayWriter;
                if (be3VarW == null) {
                    be3VarW = ig2VarS0.W(vd2.class, vd2.class);
                    arrayWriter = be3VarW;
                }
                be3VarW.write(ig2VarS0, this, null, null, 0L);
            }
            String string = ig2VarS0.toString();
            ig2VarS0.close();
            return string;
        } catch (Throwable th) {
            if (ig2VarS0 == null) {
                throw th;
            }
            try {
                ig2VarS0.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public vd2 fluentRemove(Object obj) {
        remove(obj);
        return this;
    }

    public static <T> List<T> parseArray(String str, Class<T> cls, xf2$d... xf2_dArr) {
        return td2.b(str, cls, xf2_dArr);
    }

    public static String toJSONString(Object obj, ig2$b... ig2_bArr) {
        return td2.u(obj, ig2_bArr);
    }

    public static <T> List<T> parseArray(String str, Class<T> cls) {
        return td2.t(str, cls);
    }

    public static vd2 from(Object obj, ig2$b... ig2_bArr) {
        return (vd2) td2.h(obj, ig2_bArr);
    }

    public vd2(int i) {
        super(i);
    }

    public vd2(Collection<?> collection) {
        super(collection);
    }

    public vd2() {
    }

    public static vd2 of(Object obj) {
        vd2 vd2Var = new vd2(1);
        vd2Var.add(obj);
        return vd2Var;
    }

    public static vd2 of(Object obj, Object obj2) {
        vd2 vd2Var = new vd2(2);
        vd2Var.add(obj);
        vd2Var.add(obj2);
        return vd2Var;
    }

    public static vd2 of(Object... objArr) {
        return new vd2(objArr);
    }

    public <T> T to(Class<T> cls) {
        if (cls == String.class) {
            return (T) toString();
        }
        return (T) ce2.i().p(cls).createInstance(this);
    }

    public Date getDate(int i, Date date) {
        Date date2 = getDate(i);
        return date2 == null ? date : date2;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        ig2 ig2VarQ0 = ig2.q0();
        try {
            ig2VarQ0.B0(this);
            ig2VarQ0.G0(this);
            String string = ig2VarQ0.toString();
            ig2VarQ0.close();
            return string;
        } catch (Throwable th) {
            if (ig2VarQ0 != null) {
                try {
                    ig2VarQ0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public <T> T getObject(int i, Type type, xf2$d... xf2_dArr) {
        T t = (T) get(i);
        if (t == null) {
            return null;
        }
        Class<?> cls = t.getClass();
        hd3 hd3VarI = ce2.i();
        Function functionT = hd3VarI.t(cls, type);
        if (functionT != null) {
            return (T) functionT.apply(t);
        }
        long j = 0;
        boolean z = false;
        for (xf2$d xf2_d : xf2_dArr) {
            j |= xf2_d.mask;
            if (xf2_d == xf2$d.FieldBased) {
                z = true;
            }
        }
        if (t instanceof Map) {
            return (T) hd3VarI.q(type, z).createInstance((Map) t, j);
        }
        if (t instanceof Collection) {
            return (T) hd3VarI.q(type, z).createInstance((Collection) t);
        }
        Class clsN = c55.n(type);
        if (clsN.isInstance(t)) {
            return t;
        }
        xf2 xf2VarG1 = xf2.g1(td2.s(t));
        xf2VarG1.a.c(xf2_dArr);
        return (T) hd3VarI.q(clsN, z).readObject(xf2VarG1, null, null, 0L);
    }

    public <T> T getObject(int i, Function<ie2, T> function) {
        ie2 jSONObject = getJSONObject(i);
        if (jSONObject == null) {
            return null;
        }
        return function.apply(jSONObject);
    }
}
