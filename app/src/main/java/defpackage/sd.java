package defpackage;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sd extends eg2 {
    public final boolean A;
    public final a9 B;
    public final la C;
    public final rm3 D;
    public final Map o;
    public final Map p;
    public final boolean q;
    public final int r;
    public final int s;
    public eg2 t;
    public final eg2[] u;
    public final boolean v;
    public final eg2 w;
    public final eg2 x;
    public final int y;
    public final int z;

    /* JADX WARN: Code duplicated, block: B:42:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:63:0x011f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0124  */
    /* JADX WARN: Code duplicated, block: B:67:0x0132  */
    /* JADX WARN: Code duplicated, block: B:69:0x013a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0142  */
    /* JADX WARN: Code duplicated, block: B:72:0x0145  */
    /* JADX WARN: Code duplicated, block: B:73:0x0148  */
    /* JADX WARN: Code duplicated, block: B:75:0x014c  */
    /* JADX WARN: Code duplicated, block: B:76:0x014e  */
    /* JADX WARN: Multi-variable type inference failed */
    public sd(ie2 ie2Var, eg2 eg2Var) {
        boolean zBooleanValue;
        eg2 eg2Var2;
        int i;
        E e;
        eg2 eg2Var3;
        eg2 eg2VarN;
        eg2 eg2Var4;
        super(ie2Var);
        this.q = "array".equals(ie2Var.get("type"));
        this.o = new LinkedHashMap();
        this.p = new LinkedHashMap();
        ie2 jSONObject = ie2Var.getJSONObject("definitions");
        if (jSONObject != null) {
            Iterator it = jSONObject.entrySet().iterator();
            while (it.hasNext()) {
                Map$Entry map$Entry = (Map$Entry) it.next();
                this.o.put((String) map$Entry.getKey(), eg2.n((ie2) map$Entry.getValue(), eg2Var == null ? this : eg2Var));
            }
        }
        ie2 jSONObject2 = ie2Var.getJSONObject("$defs");
        if (jSONObject2 != null) {
            Iterator it2 = jSONObject2.entrySet().iterator();
            while (it2.hasNext()) {
                Map$Entry map$Entry2 = (Map$Entry) it2.next();
                this.p.put((String) map$Entry2.getKey(), eg2.n((ie2) map$Entry2.getValue(), eg2Var == null ? this : eg2Var));
            }
        }
        this.s = ie2Var.getIntValue("minItems", -1);
        this.r = ie2Var.getIntValue("maxItems", -1);
        Object obj = ie2Var.get("items");
        Object obj2 = ie2Var.get("additionalItems");
        vd2 jSONArray = ie2Var.getJSONArray("prefixItems");
        boolean z = true;
        if (obj != null) {
            if (obj instanceof Boolean) {
                zBooleanValue = ((Boolean) obj).booleanValue();
                this.t = null;
            } else if (!(obj instanceof vd2)) {
                this.t = eg2.n((ie2) obj, eg2Var != null ? eg2Var : this);
            } else {
                if (jSONArray != null) {
                    me2.a("schema error, items : ", obj);
                    throw null;
                }
                jSONArray = (vd2) obj;
                this.t = null;
            }
            if (obj2 instanceof ie2) {
                ie2 ie2Var2 = (ie2) obj2;
                if (eg2Var == null) {
                    eg2Var4 = this;
                } else {
                    eg2Var4 = eg2Var;
                }
                this.w = eg2.n(ie2Var2, eg2Var4);
                zBooleanValue = true;
            } else if (obj2 instanceof Boolean) {
                zBooleanValue = ((Boolean) obj2).booleanValue();
                this.w = null;
            } else {
                this.w = null;
            }
            eg2Var2 = this.t;
            if ((eg2Var2 != null || (eg2Var2 instanceof ja)) && (jSONArray != null || (obj instanceof Boolean))) {
            }
            this.v = z;
            if (jSONArray == null) {
                this.u = new eg2[0];
            } else {
                this.u = new eg2[jSONArray.size()];
                for (i = 0; i < jSONArray.size(); i++) {
                    e = jSONArray.get(i);
                    if (e instanceof Boolean) {
                        ie2 ie2Var3 = (ie2) e;
                        if (eg2Var == null) {
                            eg2Var3 = this;
                        } else {
                            eg2Var3 = eg2Var;
                        }
                        eg2VarN = eg2.n(ie2Var3, eg2Var3);
                    } else if (((Boolean) e).booleanValue()) {
                        eg2VarN = ja.o;
                    } else {
                        eg2VarN = ja.p;
                    }
                    this.u[i] = eg2VarN;
                }
            }
            this.x = (eg2) ie2Var.getObject("contains", new rd());
            this.y = ie2Var.getIntValue("minContains", -1);
            this.z = ie2Var.getIntValue("maxContains", -1);
            this.A = ie2Var.getBooleanValue("uniqueItems");
            this.B = eg2.a(ie2Var, null);
            this.C = eg2.c(ie2Var, null);
            this.D = eg2.r(ie2Var, null);
        }
        this.t = null;
        zBooleanValue = true;
        if (obj2 instanceof ie2) {
            ie2 ie2Var4 = (ie2) obj2;
            if (eg2Var == null) {
                eg2Var4 = this;
            } else {
                eg2Var4 = eg2Var;
            }
            this.w = eg2.n(ie2Var4, eg2Var4);
            zBooleanValue = true;
        } else if (obj2 instanceof Boolean) {
            zBooleanValue = ((Boolean) obj2).booleanValue();
            this.w = null;
        } else {
            this.w = null;
        }
        eg2Var2 = this.t;
        z = eg2Var2 != null ? zBooleanValue : zBooleanValue;
        this.v = z;
        if (jSONArray == null) {
            this.u = new eg2[0];
        } else {
            this.u = new eg2[jSONArray.size()];
            while (i < jSONArray.size()) {
                e = jSONArray.get(i);
                if (e instanceof Boolean) {
                    ie2 ie2Var5 = (ie2) e;
                    if (eg2Var == null) {
                        eg2Var3 = this;
                    } else {
                        eg2Var3 = eg2Var;
                    }
                    eg2VarN = eg2.n(ie2Var5, eg2Var3);
                } else if (((Boolean) e).booleanValue()) {
                    eg2VarN = ja.o;
                } else {
                    eg2VarN = ja.p;
                }
                this.u[i] = eg2VarN;
            }
        }
        this.x = (eg2) ie2Var.getObject("contains", new rd());
        this.y = ie2Var.getIntValue("minContains", -1);
        this.z = ie2Var.getIntValue("maxContains", -1);
        this.A = ie2Var.getBooleanValue("uniqueItems");
        this.B = eg2.a(ie2Var, null);
        this.C = eg2.c(ie2Var, null);
        this.D = eg2.r(ie2Var, null);
    }

    @Override // defpackage.eg2
    public eg2$b k() {
        return eg2$b.Array;
    }

    @Override // defpackage.eg2
    public ie2 s() {
        ie2 ie2Var = new ie2();
        ie2Var.put("type", "array");
        int i = this.r;
        if (i != -1) {
            ie2Var.put("maxLength", Integer.valueOf(i));
        }
        int i2 = this.s;
        if (i2 != -1) {
            ie2Var.put("minLength", Integer.valueOf(i2));
        }
        eg2 eg2Var = this.t;
        if (eg2Var != null) {
            ie2Var.put("items", eg2Var);
        }
        eg2[] eg2VarArr = this.u;
        if (eg2VarArr != null && eg2VarArr.length != 0) {
            ie2Var.put("prefixItems", eg2VarArr);
        }
        boolean z = this.v;
        if (!z) {
            ie2Var.put("additionalItems", Boolean.valueOf(z));
        }
        eg2 eg2Var2 = this.w;
        if (eg2Var2 != null) {
            ie2Var.put("additionalItem", eg2Var2);
        }
        eg2 eg2Var3 = this.x;
        if (eg2Var3 != null) {
            ie2Var.put("contains", eg2Var3);
        }
        int i3 = this.y;
        if (i3 != -1) {
            ie2Var.put("minContains", Integer.valueOf(i3));
        }
        int i4 = this.z;
        if (i4 != -1) {
            ie2Var.put("maxContains", Integer.valueOf(i4));
        }
        boolean z2 = this.A;
        if (z2) {
            ie2Var.put("uniqueItems", Boolean.valueOf(z2));
        }
        a9 a9Var = this.B;
        if (a9Var != null) {
            ie2Var.put("allOf", a9Var);
        }
        la laVar = this.C;
        if (laVar != null) {
            ie2Var.put("anyOf", laVar);
        }
        rm3 rm3Var = this.D;
        if (rm3Var != null) {
            ie2Var.put("oneOf", rm3Var);
        }
        return ie2Var;
    }

    @Override // defpackage.eg2
    public h85 z(Object obj) {
        eg2 eg2Var;
        if (obj == null) {
            return this.q ? eg2.f : eg2.e;
        }
        HashSet hashSet = null;
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            int i = this.s;
            if (i >= 0 && length < i) {
                return new h85(false, "minLength not match, expect >= %s, but %s", Integer.valueOf(i), Integer.valueOf(length));
            }
            int i2 = this.r;
            if (i2 >= 0 && length > i2) {
                return new h85(false, "maxLength not match, expect <= %s, but %s", Integer.valueOf(i2), Integer.valueOf(length));
            }
            int i3 = 0;
            for (int i4 = 0; i4 < objArr.length; i4++) {
                Object objStripTrailingZeros = objArr[i4];
                eg2[] eg2VarArr = this.u;
                if (i4 < eg2VarArr.length) {
                    h85 h85VarZ = eg2VarArr[i4].z(objStripTrailingZeros);
                    if (!h85VarZ.b()) {
                        return h85VarZ;
                    }
                } else {
                    eg2 eg2Var2 = this.t;
                    if (eg2Var2 != null) {
                        h85 h85VarZ2 = eg2Var2.z(objStripTrailingZeros);
                        if (!h85VarZ2.b()) {
                            return h85VarZ2;
                        }
                    }
                }
                eg2 eg2Var3 = this.x;
                if (eg2Var3 != null && ((this.y > 0 || this.z > 0 || i3 == 0) && eg2Var3.z(objStripTrailingZeros) == eg2.e)) {
                    i3++;
                }
                if (this.A) {
                    if (hashSet == null) {
                        hashSet = new HashSet(length);
                    }
                    if (objStripTrailingZeros instanceof BigDecimal) {
                        objStripTrailingZeros = ((BigDecimal) objStripTrailingZeros).stripTrailingZeros();
                    }
                    if (!hashSet.add(objStripTrailingZeros)) {
                        return eg2.m;
                    }
                }
            }
            if (this.x != null && i3 == 0) {
                return eg2.l;
            }
            int i5 = this.y;
            if (i5 >= 0 && i3 < i5) {
                return new h85(false, "minContains not match, expect %s, but %s", Integer.valueOf(i5), Integer.valueOf(i3));
            }
            int i6 = this.z;
            if (i6 >= 0 && i3 > i6) {
                return new h85(false, "maxContains not match, expect %s, but %s", Integer.valueOf(i6), Integer.valueOf(i3));
            }
            if (!this.v) {
                eg2[] eg2VarArr2 = this.u;
                if (length > eg2VarArr2.length) {
                    return new h85(false, "additional items not match, max size %s, but %s", Integer.valueOf(eg2VarArr2.length), Integer.valueOf(length));
                }
            }
            a9 a9Var = this.B;
            if (a9Var != null) {
                h85 h85VarZ3 = a9Var.z(obj);
                if (!h85VarZ3.b()) {
                    return h85VarZ3;
                }
            }
            la laVar = this.C;
            if (laVar != null) {
                h85 h85VarZ4 = laVar.z(obj);
                if (!h85VarZ4.b()) {
                    return h85VarZ4;
                }
            }
            rm3 rm3Var = this.D;
            if (rm3Var != null) {
                h85 h85VarZ5 = rm3Var.z(obj);
                if (!h85VarZ5.b()) {
                    return h85VarZ5;
                }
            }
            return eg2.e;
        }
        if (obj.getClass().isArray()) {
            int length2 = Array.getLength(obj);
            int i7 = this.s;
            if (i7 >= 0 && length2 < i7) {
                return new h85(false, "minLength not match, expect >= %s, but %s", Integer.valueOf(i7), Integer.valueOf(length2));
            }
            int i8 = this.r;
            if (i8 >= 0 && length2 > i8) {
                return new h85(false, "maxLength not match, expect <= %s, but %s", Integer.valueOf(i8), Integer.valueOf(length2));
            }
            int i9 = 0;
            for (int i10 = 0; i10 < length2; i10++) {
                Object objStripTrailingZeros2 = Array.get(obj, i10);
                eg2[] eg2VarArr3 = this.u;
                if (i10 < eg2VarArr3.length) {
                    h85 h85VarZ6 = eg2VarArr3[i10].z(objStripTrailingZeros2);
                    if (!h85VarZ6.b()) {
                        return h85VarZ6;
                    }
                } else {
                    eg2 eg2Var4 = this.t;
                    if (eg2Var4 != null) {
                        h85 h85VarZ7 = eg2Var4.z(objStripTrailingZeros2);
                        if (!h85VarZ7.b()) {
                            return h85VarZ7;
                        }
                    }
                }
                eg2 eg2Var5 = this.x;
                if (eg2Var5 != null && ((this.y > 0 || this.z > 0 || i9 == 0) && eg2Var5.z(objStripTrailingZeros2) == eg2.e)) {
                    i9++;
                }
                if (this.A) {
                    if (hashSet == null) {
                        hashSet = new HashSet(length2);
                    }
                    if (objStripTrailingZeros2 instanceof BigDecimal) {
                        objStripTrailingZeros2 = ((BigDecimal) objStripTrailingZeros2).stripTrailingZeros();
                    }
                    if (!hashSet.add(objStripTrailingZeros2)) {
                        return eg2.m;
                    }
                }
            }
            if (this.x != null && i9 == 0) {
                return eg2.l;
            }
            int i11 = this.y;
            if (i11 >= 0 && i9 < i11) {
                return new h85(false, "minContains not match, expect %s, but %s", Integer.valueOf(i11), Integer.valueOf(i9));
            }
            int i12 = this.z;
            if (i12 >= 0 && i9 > i12) {
                return new h85(false, "maxContains not match, expect %s, but %s", Integer.valueOf(i12), Integer.valueOf(i9));
            }
            if (!this.v) {
                eg2[] eg2VarArr4 = this.u;
                if (length2 > eg2VarArr4.length) {
                    return new h85(false, "additional items not match, max size %s, but %s", Integer.valueOf(eg2VarArr4.length), Integer.valueOf(length2));
                }
            }
            a9 a9Var2 = this.B;
            if (a9Var2 != null) {
                h85 h85VarZ8 = a9Var2.z(obj);
                if (!h85VarZ8.b()) {
                    return h85VarZ8;
                }
            }
            la laVar2 = this.C;
            if (laVar2 != null) {
                h85 h85VarZ9 = laVar2.z(obj);
                if (!h85VarZ9.b()) {
                    return h85VarZ9;
                }
            }
            rm3 rm3Var2 = this.D;
            if (rm3Var2 != null) {
                h85 h85VarZ10 = rm3Var2.z(obj);
                if (!h85VarZ10.b()) {
                    return h85VarZ10;
                }
            }
            return eg2.e;
        }
        if (!(obj instanceof Collection)) {
            return this.q ? eg2.j : eg2.e;
        }
        int size = ((Collection) obj).size();
        int i13 = this.s;
        if (i13 >= 0 && size < i13) {
            return new h85(false, "minLength not match, expect >= %s, but %s", Integer.valueOf(i13), Integer.valueOf(size));
        }
        int i14 = this.r;
        if (i14 >= 0 && size > i14) {
            return new h85(false, "maxLength not match, expect <= %s, but %s", Integer.valueOf(i14), Integer.valueOf(size));
        }
        if (!this.v) {
            eg2[] eg2VarArr5 = this.u;
            if (size > eg2VarArr5.length) {
                return new h85(false, "additional items not match, max size %s, but %s", Integer.valueOf(eg2VarArr5.length), Integer.valueOf(size));
            }
        }
        Iterator it = ((Iterable) obj).iterator();
        int i15 = 0;
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            eg2[] eg2VarArr6 = this.u;
            if (i15 < eg2VarArr6.length) {
                h85 h85VarZ11 = eg2VarArr6[i15].z(next);
                if (!h85VarZ11.b()) {
                    return h85VarZ11;
                }
            } else {
                if (this.t == null && (eg2Var = this.w) != null) {
                    h85 h85VarZ12 = eg2Var.z(next);
                    if (!h85VarZ12.b()) {
                        return h85VarZ12;
                    }
                }
                eg2 eg2Var6 = this.t;
                if (eg2Var6 != null) {
                    h85 h85VarZ13 = eg2Var6.z(next);
                    if (!h85VarZ13.b()) {
                        return h85VarZ13;
                    }
                }
            }
            eg2 eg2Var7 = this.x;
            if (eg2Var7 != null && ((this.y > 0 || this.z > 0 || i16 == 0) && eg2Var7.z(next) == eg2.e)) {
                i16++;
            }
            if (this.A) {
                if (hashSet == null) {
                    hashSet = new HashSet();
                }
                if (next instanceof BigDecimal) {
                    next = ((BigDecimal) next).stripTrailingZeros();
                }
                if (!hashSet.add(next)) {
                    return eg2.m;
                }
            }
            i15++;
        }
        if (this.x != null) {
            int i17 = this.y;
            if (i17 >= 0 && i16 < i17) {
                return new h85(false, "minContains not match, expect %s, but %s", Integer.valueOf(i17), Integer.valueOf(i16));
            }
            if (i16 == 0 && i17 != 0) {
                return eg2.l;
            }
            int i18 = this.z;
            if (i18 >= 0 && i16 > i18) {
                return new h85(false, "maxContains not match, expect %s, but %s", Integer.valueOf(i18), Integer.valueOf(i16));
            }
        }
        a9 a9Var3 = this.B;
        if (a9Var3 != null) {
            h85 h85VarZ14 = a9Var3.z(obj);
            if (!h85VarZ14.b()) {
                return h85VarZ14;
            }
        }
        la laVar3 = this.C;
        if (laVar3 != null) {
            h85 h85VarZ15 = laVar3.z(obj);
            if (!h85VarZ15.b()) {
                return h85VarZ15;
            }
        }
        rm3 rm3Var3 = this.D;
        if (rm3Var3 != null) {
            h85 h85VarZ16 = rm3Var3.z(obj);
            if (!h85VarZ16.b()) {
                return h85VarZ16;
            }
        }
        return eg2.e;
    }
}
