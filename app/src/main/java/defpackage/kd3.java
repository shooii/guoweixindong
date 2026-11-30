package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kd3 extends eg2 {
    public final Map A;
    public final Map B;
    public final Map C;
    public final Map D;
    public final eg2 E;
    public final eg2 F;
    public final eg2 G;
    public final a9 H;
    public final la I;
    public final rm3 J;
    public final boolean o;
    public final Map p;
    public final Map q;
    public final Map r;
    public final Set s;
    public final boolean t;
    public final eg2 u;
    public final long[] v;
    public final kd3$a[] w;
    public final eg2 x;
    public final int y;
    public final int z;

    public kd3(ie2 ie2Var, eg2 eg2Var) {
        Set set;
        Object objN;
        super(ie2Var);
        this.o = "object".equalsIgnoreCase(ie2Var.getString("type"));
        this.r = new LinkedHashMap();
        this.p = new LinkedHashMap();
        this.q = new LinkedHashMap();
        ie2 jSONObject = ie2Var.getJSONObject("definitions");
        if (jSONObject != null) {
            Iterator it = jSONObject.entrySet().iterator();
            while (it.hasNext()) {
                Map$Entry map$Entry = (Map$Entry) it.next();
                this.p.put((String) map$Entry.getKey(), eg2.n((ie2) map$Entry.getValue(), eg2Var == null ? this : eg2Var));
            }
        }
        ie2 jSONObject2 = ie2Var.getJSONObject("$defs");
        if (jSONObject2 != null) {
            Iterator it2 = jSONObject2.entrySet().iterator();
            while (it2.hasNext()) {
                Map$Entry map$Entry2 = (Map$Entry) it2.next();
                this.q.put((String) map$Entry2.getKey(), eg2.n((ie2) map$Entry2.getValue(), eg2Var == null ? this : eg2Var));
            }
        }
        ie2 jSONObject3 = ie2Var.getJSONObject("properties");
        if (jSONObject3 != null) {
            Iterator it3 = jSONObject3.entrySet().iterator();
            while (it3.hasNext()) {
                Map$Entry map$Entry3 = (Map$Entry) it3.next();
                String str = (String) map$Entry3.getKey();
                Object value = map$Entry3.getValue();
                if (value instanceof Boolean) {
                    objN = ((Boolean) value).booleanValue() ? ja.o : ja.p;
                } else if (value instanceof eg2) {
                    objN = (eg2) value;
                } else {
                    objN = eg2.n((ie2) value, eg2Var == null ? this : eg2Var);
                }
                this.r.put(str, objN);
            }
        }
        ie2 jSONObject4 = ie2Var.getJSONObject("patternProperties");
        if (jSONObject4 != null) {
            this.w = new kd3$a[jSONObject4.size()];
            Iterator it4 = jSONObject4.entrySet().iterator();
            int i = 0;
            while (it4.hasNext()) {
                Map$Entry map$Entry4 = (Map$Entry) it4.next();
                String str2 = (String) map$Entry4.getKey();
                Object value2 = map$Entry4.getValue();
                this.w[i] = new kd3$a(Pattern.compile(str2), value2 instanceof Boolean ? ((Boolean) value2).booleanValue() ? ja.o : ja.p : eg2.n((ie2) value2, eg2Var == null ? this : eg2Var));
                i++;
            }
        } else {
            this.w = new kd3$a[0];
        }
        vd2 jSONArray = ie2Var.getJSONArray("required");
        if (jSONArray == null || jSONArray.isEmpty()) {
            this.s = Collections.EMPTY_SET;
            this.v = new long[0];
        } else {
            this.s = new LinkedHashSet(jSONArray.size());
            int i2 = 0;
            while (true) {
                int size = jSONArray.size();
                set = this.s;
                if (i2 >= size) {
                    break;
                }
                set.add(jSONArray.getString(i2));
                i2++;
            }
            this.v = new long[set.size()];
            Iterator it5 = this.s.iterator();
            int i3 = 0;
            while (it5.hasNext()) {
                this.v[i3] = wq1.a((String) it5.next());
                i3++;
            }
        }
        Object obj = ie2Var.get("additionalProperties");
        if (obj instanceof Boolean) {
            this.u = null;
            this.t = ((Boolean) obj).booleanValue();
        } else if (obj instanceof ie2) {
            this.u = eg2.n((ie2) obj, eg2Var);
            this.t = false;
        } else {
            this.u = null;
            this.t = true;
        }
        Object obj2 = ie2Var.get("propertyNames");
        if (obj2 == null) {
            this.x = null;
        } else if (obj2 instanceof Boolean) {
            this.x = ((Boolean) obj2).booleanValue() ? ja.o : ja.p;
        } else {
            this.x = new mo4((ie2) obj2);
        }
        this.y = ie2Var.getIntValue("minProperties", -1);
        this.z = ie2Var.getIntValue("maxProperties", -1);
        ie2 jSONObject5 = ie2Var.getJSONObject("dependentRequired");
        if (jSONObject5 == null || jSONObject5.isEmpty()) {
            this.A = null;
            this.B = null;
        } else {
            this.A = new LinkedHashMap(jSONObject5.size());
            this.B = new LinkedHashMap(jSONObject5.size());
            for (K k : jSONObject5.keySet()) {
                String[] strArr = (String[]) jSONObject5.getObject(k, String[].class, new xf2$d[0]);
                long[] jArr = new long[strArr.length];
                for (int i4 = 0; i4 < strArr.length; i4++) {
                    jArr[i4] = wq1.a(strArr[i4]);
                }
                this.A.put(k, strArr);
                this.B.put(Long.valueOf(wq1.a(k)), jArr);
            }
        }
        ie2 jSONObject6 = ie2Var.getJSONObject("dependentSchemas");
        if (jSONObject6 == null || jSONObject6.isEmpty()) {
            this.C = null;
            this.D = null;
        } else {
            this.C = new LinkedHashMap(jSONObject6.size());
            this.D = new LinkedHashMap(jSONObject6.size());
            for (K k2 : jSONObject6.keySet()) {
                eg2 eg2Var2 = (eg2) jSONObject6.getObject(k2, new rd());
                this.C.put(k2, eg2Var2);
                this.D.put(Long.valueOf(wq1.a(k2)), eg2Var2);
            }
        }
        this.E = (eg2) ie2Var.getObject("if", new rd());
        this.G = (eg2) ie2Var.getObject("else", new rd());
        this.F = (eg2) ie2Var.getObject("then", new rd());
        this.H = eg2.a(ie2Var, null);
        this.I = eg2.c(ie2Var, null);
        this.J = eg2.r(ie2Var, null);
    }

    public h85 A(Map map) {
        for (String str : this.s) {
            if (!map.containsKey(str)) {
                return new h85(false, "required %s", str);
            }
        }
        for (Map$Entry map$Entry : this.r.entrySet()) {
            String str2 = (String) map$Entry.getKey();
            eg2 eg2Var = (eg2) map$Entry.getValue();
            Object obj = map.get(str2);
            if (obj != null || map.containsKey(str2)) {
                h85 h85VarZ = eg2Var.z(obj);
                if (!h85VarZ.b()) {
                    return new h85(h85VarZ, "property %s invalid", str2);
                }
            }
        }
        for (kd3$a kd3_a : this.w) {
            for (Map$Entry map$Entry2 : map.entrySet()) {
                Object key = map$Entry2.getKey();
                if (key instanceof String) {
                    if (kd3_a.a.matcher((String) key).find()) {
                        h85 h85VarZ2 = kd3_a.b.z(map$Entry2.getValue());
                        if (!h85VarZ2.b()) {
                            return h85VarZ2;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (!this.t) {
            for (Map$Entry map$Entry3 : map.entrySet()) {
                Object key2 = map$Entry3.getKey();
                if (!this.r.containsKey(key2)) {
                    kd3$a[] kd3_aArr = this.w;
                    int length = kd3_aArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            eg2 eg2Var2 = this.u;
                            if (eg2Var2 == null) {
                                return new h85(false, "add additionalProperties %s", key2);
                            }
                            h85 h85VarZ3 = eg2Var2.z(map$Entry3.getValue());
                            if (h85VarZ3.b()) {
                                break;
                            }
                            return h85VarZ3;
                        }
                        kd3$a kd3_a2 = kd3_aArr[i];
                        if (key2 instanceof String) {
                            if (kd3_a2.a.matcher((String) key2).find()) {
                                break;
                            }
                        }
                        i++;
                    }
                }
            }
        }
        if (this.x != null) {
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                if (!this.x.z(it.next()).b()) {
                    return eg2.k;
                }
            }
        }
        if (this.y >= 0) {
            int size = map.size();
            int i2 = this.y;
            if (size < i2) {
                return new h85(false, "minProperties not match, expect %s, but %s", Integer.valueOf(i2), Integer.valueOf(map.size()));
            }
        }
        if (this.z >= 0) {
            int size2 = map.size();
            int i3 = this.z;
            if (size2 > i3) {
                return new h85(false, "maxProperties not match, expect %s, but %s", Integer.valueOf(i3), Integer.valueOf(map.size()));
            }
        }
        Map map2 = this.A;
        if (map2 != null) {
            for (Map$Entry map$Entry4 : map2.entrySet()) {
                String str3 = (String) map$Entry4.getKey();
                if (map.get(str3) != null) {
                    for (String str4 : (String[]) map$Entry4.getValue()) {
                        if (!map.containsKey(str4)) {
                            return new h85(false, "property %s, dependentRequired property %s", str3, str4);
                        }
                    }
                }
            }
        }
        Map map3 = this.C;
        if (map3 != null) {
            for (Map$Entry map$Entry5 : map3.entrySet()) {
                if (map.get((String) map$Entry5.getKey()) != null) {
                    h85 h85VarZ4 = ((eg2) map$Entry5.getValue()).z(map);
                    if (!h85VarZ4.b()) {
                        return h85VarZ4;
                    }
                }
            }
        }
        eg2 eg2Var3 = this.E;
        if (eg2Var3 != null) {
            if (eg2Var3.z(map) == eg2.e) {
                eg2 eg2Var4 = this.F;
                if (eg2Var4 != null) {
                    h85 h85VarZ5 = eg2Var4.z(map);
                    if (!h85VarZ5.b()) {
                        return h85VarZ5;
                    }
                }
            } else {
                eg2 eg2Var5 = this.G;
                if (eg2Var5 != null) {
                    h85 h85VarZ6 = eg2Var5.z(map);
                    if (!h85VarZ6.b()) {
                        return h85VarZ6;
                    }
                }
            }
        }
        a9 a9Var = this.H;
        if (a9Var != null) {
            h85 h85VarZ7 = a9Var.z(map);
            if (!h85VarZ7.b()) {
                return h85VarZ7;
            }
        }
        la laVar = this.I;
        if (laVar != null) {
            h85 h85VarZ8 = laVar.z(map);
            if (!h85VarZ8.b()) {
                return h85VarZ8;
            }
        }
        rm3 rm3Var = this.J;
        if (rm3Var != null) {
            h85 h85VarZ9 = rm3Var.z(map);
            if (!h85VarZ9.b()) {
                return h85VarZ9;
            }
        }
        return eg2.e;
    }

    @Override // defpackage.eg2
    public eg2$b k() {
        return eg2$b.Object;
    }

    @Override // defpackage.eg2
    public ie2 s() {
        ie2 ie2Var = new ie2();
        ie2Var.put("type", "object");
        String str = this.a;
        if (str != null) {
            ie2Var.put("title", str);
        }
        String str2 = this.b;
        if (str2 != null) {
            ie2Var.put("description", str2);
        }
        if (!this.p.isEmpty()) {
            ie2Var.put("definitions", this.p);
        }
        if (!this.q.isEmpty()) {
            ie2Var.put("defs", this.q);
        }
        if (!this.r.isEmpty()) {
            ie2Var.put("properties", this.r);
        }
        if (!this.s.isEmpty()) {
            ie2Var.put("required", this.s);
        }
        boolean z = this.t;
        if (!z) {
            eg2 eg2Var = this.u;
            if (eg2Var != null) {
                ie2Var.put("additionalProperties", eg2Var);
            } else {
                ie2Var.put("additionalProperties", Boolean.valueOf(z));
            }
        }
        kd3$a[] kd3_aArr = this.w;
        if (kd3_aArr != null && kd3_aArr.length != 0) {
            ie2Var.put("patternProperties", kd3_aArr);
        }
        eg2 eg2Var2 = this.x;
        if (eg2Var2 != null) {
            ie2Var.put("propertyNames", eg2Var2);
        }
        int i = this.y;
        if (i != -1) {
            ie2Var.put("minProperties", Integer.valueOf(i));
        }
        int i2 = this.z;
        if (i2 != -1) {
            ie2Var.put("maxProperties", Integer.valueOf(i2));
        }
        Map map = this.A;
        if (map != null && !map.isEmpty()) {
            ie2Var.put("dependentRequired", this.A);
        }
        Map map2 = this.C;
        if (map2 != null && !map2.isEmpty()) {
            ie2Var.put("dependentSchemas", this.C);
        }
        eg2 eg2Var3 = this.E;
        if (eg2Var3 != null) {
            ie2Var.put("if", eg2Var3);
        }
        eg2 eg2Var4 = this.F;
        if (eg2Var4 != null) {
            ie2Var.put("then", eg2Var4);
        }
        eg2 eg2Var5 = this.G;
        if (eg2Var5 != null) {
            ie2Var.put("else", eg2Var5);
        }
        a9 a9Var = this.H;
        if (a9Var != null) {
            ie2Var.put("allOf", a9Var);
        }
        la laVar = this.I;
        if (laVar != null) {
            ie2Var.put("anyOf", laVar);
        }
        rm3 rm3Var = this.J;
        if (rm3Var != null) {
            ie2Var.put("oneOf", rm3Var);
        }
        return ie2Var;
    }

    @Override // defpackage.eg2
    public h85 z(Object obj) {
        Object objA;
        if (obj == null) {
            return this.o ? eg2.f : eg2.e;
        }
        if (obj instanceof Map) {
            return A((Map) obj);
        }
        Class<?> cls = obj.getClass();
        be3 be3VarH = ce2.j().h(cls);
        if (!(be3VarH instanceof ce3)) {
            return this.o ? new h85(false, "expect type %s, but %s", eg2$b.Object, cls) : eg2.e;
        }
        int i = 0;
        while (true) {
            long[] jArr = this.v;
            String str = null;
            if (i >= jArr.length) {
                for (Map$Entry map$Entry : this.r.entrySet()) {
                    long jA = wq1.a((String) map$Entry.getKey());
                    eg2 eg2Var = (eg2) map$Entry.getValue();
                    gm1 fieldWriter = be3VarH.getFieldWriter(jA);
                    if (fieldWriter != null && (objA = fieldWriter.a(obj)) != null) {
                        h85 h85VarZ = eg2Var.z(objA);
                        if (!h85VarZ.b()) {
                            return h85VarZ;
                        }
                    }
                }
                if (this.y >= 0 || this.z >= 0) {
                    Iterator it = be3VarH.getFieldWriters().iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        if (((gm1) it.next()).a(obj) != null) {
                            i2++;
                        }
                    }
                    int i3 = this.y;
                    if (i3 >= 0 && i2 < i3) {
                        return new h85(false, "minProperties not match, expect %s, but %s", Integer.valueOf(i3), Integer.valueOf(i2));
                    }
                    int i4 = this.z;
                    if (i4 >= 0 && i2 > i4) {
                        return new h85(false, "maxProperties not match, expect %s, but %s", Integer.valueOf(i4), Integer.valueOf(i2));
                    }
                }
                Map map = this.B;
                if (map != null) {
                    int i5 = 0;
                    for (Map$Entry map$Entry2 : map.entrySet()) {
                        Long l = (Long) map$Entry2.getKey();
                        long[] jArr2 = (long[]) map$Entry2.getValue();
                        if (be3VarH.getFieldWriter(l.longValue()).a(obj) != null) {
                            for (int i6 = 0; i6 < jArr2.length; i6++) {
                                gm1 fieldWriter2 = be3VarH.getFieldWriter(jArr2[i6]);
                                if (fieldWriter2 == null || fieldWriter2.a(obj) == null) {
                                    int i7 = 0;
                                    String str2 = null;
                                    for (Map$Entry map$Entry3 : this.A.entrySet()) {
                                        if (i5 == i7) {
                                            String str3 = (String) map$Entry3.getKey();
                                            str2 = ((String[]) map$Entry3.getValue())[i6];
                                            str = str3;
                                        }
                                        i7++;
                                    }
                                    return new h85(false, "property %s, dependentRequired property %s", str, str2);
                                }
                            }
                        }
                        i5++;
                    }
                }
                Map map2 = this.D;
                if (map2 != null) {
                    for (Map$Entry map$Entry4 : map2.entrySet()) {
                        gm1 fieldWriter3 = be3VarH.getFieldWriter(((Long) map$Entry4.getKey()).longValue());
                        if (fieldWriter3 != null && fieldWriter3.a(obj) != null) {
                            h85 h85VarZ2 = ((eg2) map$Entry4.getValue()).z(obj);
                            if (!h85VarZ2.b()) {
                                return h85VarZ2;
                            }
                        }
                    }
                }
                eg2 eg2Var2 = this.E;
                if (eg2Var2 != null) {
                    if (eg2Var2.z(obj).b()) {
                        eg2 eg2Var3 = this.F;
                        if (eg2Var3 != null) {
                            h85 h85VarZ3 = eg2Var3.z(obj);
                            if (!h85VarZ3.b()) {
                                return h85VarZ3;
                            }
                        }
                    } else {
                        eg2 eg2Var4 = this.G;
                        if (eg2Var4 != null) {
                            h85 h85VarZ4 = eg2Var4.z(obj);
                            if (!h85VarZ4.b()) {
                                return h85VarZ4;
                            }
                        }
                    }
                }
                a9 a9Var = this.H;
                if (a9Var != null) {
                    h85 h85VarZ5 = a9Var.z(obj);
                    if (!h85VarZ5.b()) {
                        return h85VarZ5;
                    }
                }
                la laVar = this.I;
                if (laVar != null) {
                    h85 h85VarZ6 = laVar.z(obj);
                    if (!h85VarZ6.b()) {
                        return h85VarZ6;
                    }
                }
                rm3 rm3Var = this.J;
                if (rm3Var != null) {
                    h85 h85VarZ7 = rm3Var.z(obj);
                    if (!h85VarZ7.b()) {
                        return h85VarZ7;
                    }
                }
                return eg2.e;
            }
            gm1 fieldWriter4 = be3VarH.getFieldWriter(jArr[i]);
            if ((fieldWriter4 != null ? fieldWriter4.a(obj) : null) == null) {
                int i8 = 0;
                for (String str4 : this.s) {
                    if (i8 == i) {
                        str = str4;
                    }
                    i8++;
                }
                return new h85(false, "required property %s", str);
            }
            i++;
        }
    }

    public kd3(ie2 ie2Var) {
        this(ie2Var, null);
    }
}
