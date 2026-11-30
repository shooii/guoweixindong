package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hh3 extends xh3 {
    public static final byte[] q = wd2.b("JO10");
    public static final long r = wq1.a("JO10");
    public static final hh3 s = new hh3(String.class, Object.class, ie2.class, ie2.class, 0);
    public static final hh3 t;
    public final Type b;
    public final Class c;
    public final Type d;
    public final Type e;
    public final boolean f;
    public volatile be3 g;
    public volatile be3 h;
    public final byte[] i;
    public final long j;
    public final long k;
    public final boolean l;
    public final Field m;
    public final long n;
    public final char[] o;
    public final byte[] p;

    static {
        Class cls = c55.a;
        if (cls == null) {
            t = null;
        } else {
            t = new hh3(String.class, Object.class, cls, cls, 0L);
        }
    }

    public hh3(Type type, Type type2, Class cls, Type type3, long j) {
        long jObjectFieldOffset;
        this.d = type;
        this.e = type2;
        this.c = cls;
        this.b = type3;
        this.k = j;
        if (type2 == null) {
            this.f = true;
        } else {
            this.f = !yh3.n(c55.j(type2));
        }
        String strO = c55.o(cls);
        String str = "\"@type\":\"" + cls.getName() + "\"";
        this.o = str.toCharArray();
        this.p = str.getBytes(StandardCharsets.UTF_8);
        boolean zEquals = "JO1".equals(strO);
        this.l = zEquals;
        this.i = wd2.b(strO);
        this.j = wq1.a(strO);
        if (zEquals) {
            Field fieldJ = xp.J(cls, "map");
            this.m = fieldJ;
            if (fieldJ != null) {
                fieldJ.setAccessible(true);
                jObjectFieldOffset = md2.a.objectFieldOffset(fieldJ);
            }
            this.n = jObjectFieldOffset;
        }
        this.m = null;
        jObjectFieldOffset = -1;
        this.n = jObjectFieldOffset;
    }

    public static hh3 b(Class cls) {
        if (cls == ie2.class) {
            return s;
        }
        return cls == c55.a ? t : new hh3(null, null, cls, cls, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static hh3 c(Type type, Class cls) {
        Type type2;
        Type type3;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (actualTypeArguments.length == 2) {
                Type type4 = actualTypeArguments[0];
                type3 = actualTypeArguments[1];
                type2 = type4;
            } else {
                type2 = null;
                type3 = null;
            }
        } else {
            type2 = null;
            type3 = null;
        }
        return new hh3(type2, type3, cls, type, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:101:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:102:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:106:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:115:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:116:0x0201  */
    /* JADX WARN: Code duplicated, block: B:129:0x0225 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x0227  */
    /* JADX WARN: Code duplicated, block: B:131:0x022e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0234  */
    /* JADX WARN: Code duplicated, block: B:134:0x023c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0247  */
    /* JADX WARN: Code duplicated, block: B:83:0x016e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0176  */
    /* JADX WARN: Code duplicated, block: B:86:0x017a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0182  */
    /* JADX WARN: Code duplicated, block: B:89:0x0186  */
    /* JADX WARN: Code duplicated, block: B:91:0x0190  */
    /* JADX WARN: Code duplicated, block: B:92:0x0198  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b7  */
    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        long j2;
        Object obj3;
        Object obj4;
        String string;
        Class<?> cls;
        boolean z;
        be3 be3VarV;
        boolean zO;
        boolean z2;
        String strA0;
        if (ig2Var.d) {
            writeJSONB(ig2Var, obj, obj2, type, j);
            return;
        }
        if (hasFilter(ig2Var)) {
            writeWithFilter(ig2Var, obj, obj2, type, j);
            return;
        }
        boolean zD0 = ig2Var.d0();
        ig2Var.E0();
        if ((type == this.b && ig2Var.g0(obj, this.c, j)) || ig2Var.n0(obj, type, j)) {
            writeTypeInfo(ig2Var);
        }
        Map treeMap = (Map) obj;
        long jT = j | ig2Var.T();
        long j3 = 0;
        if ((ig2$b.MapSortField.mask & jT) != 0 && !(treeMap instanceof SortedMap) && treeMap.getClass() != LinkedHashMap.class) {
            treeMap = new TreeMap(treeMap);
        }
        yh3 yh3Var = ig2Var.a.a;
        for (Map$Entry map$Entry : treeMap.entrySet()) {
            Object value = map$Entry.getValue();
            Object key = map$Entry.getKey();
            if (value != null) {
                j2 = j3;
                if ((ig2$b.NotWriteEmptyArray.mask & jT) == j2 || ((!(value instanceof Collection) || !((Collection) value).isEmpty()) && (!value.getClass().isArray() || Array.getLength(value) != 0))) {
                    if (this.g != null) {
                        obj3 = value;
                        obj4 = key;
                        this.g.write(ig2Var, obj4, null, null, 0L);
                    } else {
                        obj3 = value;
                        obj4 = key;
                        if (obj4 == null) {
                            ig2Var.B1("null");
                        } else {
                            if (obj4 instanceof String) {
                                string = (String) obj4;
                                ig2Var.B1(string);
                            } else if (((ig2$b.WriteNonStringKeyAsString.mask | ig2$b.BrowserCompatible.mask) & jT) != j2) {
                                string = obj4.toString();
                                ig2Var.B1(string);
                            } else if (obj4 instanceof Integer) {
                                ig2Var.z1(((Integer) obj4).intValue());
                            } else if (obj4 instanceof Long) {
                                ig2Var.A1(((Long) obj4).longValue());
                            } else {
                                ig2Var.C1(obj4);
                            }
                            ig2Var.S0();
                            cls = obj3.getClass();
                            if (cls == String.class) {
                                ig2Var.S1((String) obj3);
                            } else if (cls == Integer.class) {
                                ig2Var.o1((Integer) obj3);
                            } else if (cls == Long.class) {
                                if ((yh3Var.g & 4) == j2) {
                                    ig2Var.r1((Long) obj3);
                                } else {
                                    ig2Var.V(cls).write(ig2Var, obj3, string, Long.class, jT);
                                }
                            } else if (cls == Boolean.class) {
                                ig2Var.O0(((Boolean) obj3).booleanValue());
                            } else if (cls == BigDecimal.class) {
                                z = false;
                                if (cls == this.e) {
                                    if (this.h != null) {
                                        be3VarV = this.h;
                                    } else {
                                        be3VarV = ig2Var.V(cls);
                                        this.h = be3VarV;
                                    }
                                    zO = yh3.o(obj3.getClass());
                                } else {
                                    if (cls == ie2.class) {
                                        be3VarV = s;
                                    } else if (cls == c55.a) {
                                        be3VarV = t;
                                    } else if (cls == vd2.class && cls != c55.c) {
                                        be3VarV = ig2Var.V(cls);
                                        zO = yh3.o(obj3.getClass());
                                    } else {
                                        be3VarV = ah3.i;
                                    }
                                    zO = false;
                                }
                                if (zD0 && string != null && !zO) {
                                    z = true;
                                }
                                z2 = z;
                                if (!z2) {
                                    be3VarV.write(ig2Var, obj3, obj4, this.e, this.k);
                                    if (z2) {
                                        ig2Var.w0(obj3);
                                    }
                                } else if (obj3 == obj) {
                                    ig2Var.P1("..");
                                } else {
                                    strA0 = ig2Var.A0(string, obj3);
                                    if (strA0 != null) {
                                        ig2Var.P1(strA0);
                                        ig2Var.w0(obj3);
                                    } else {
                                        be3VarV.write(ig2Var, obj3, obj4, this.e, this.k);
                                        if (z2) {
                                            ig2Var.w0(obj3);
                                        }
                                    }
                                }
                            } else if ((yh3Var.g & 8) == j2) {
                                ig2Var.Z0((BigDecimal) obj3, jT, null);
                            } else {
                                ig2Var.V(cls).write(ig2Var, obj3, obj4, this.e, this.k);
                            }
                        }
                    }
                    string = null;
                    ig2Var.S0();
                    cls = obj3.getClass();
                    if (cls == String.class) {
                        ig2Var.S1((String) obj3);
                    } else if (cls == Integer.class) {
                        ig2Var.o1((Integer) obj3);
                    } else if (cls == Long.class) {
                        if ((yh3Var.g & 4) == j2) {
                            ig2Var.r1((Long) obj3);
                        } else {
                            ig2Var.V(cls).write(ig2Var, obj3, string, Long.class, jT);
                        }
                    } else if (cls == Boolean.class) {
                        ig2Var.O0(((Boolean) obj3).booleanValue());
                    } else if (cls == BigDecimal.class) {
                        z = false;
                        if (cls == this.e) {
                            if (this.h != null) {
                                be3VarV = this.h;
                            } else {
                                be3VarV = ig2Var.V(cls);
                                this.h = be3VarV;
                            }
                            zO = yh3.o(obj3.getClass());
                        } else {
                            if (cls == ie2.class) {
                                be3VarV = s;
                            } else if (cls == c55.a) {
                                be3VarV = t;
                            } else if (cls == vd2.class) {
                                be3VarV = ah3.i;
                            } else {
                                be3VarV = ig2Var.V(cls);
                                zO = yh3.o(obj3.getClass());
                            }
                            zO = false;
                        }
                        if (zD0) {
                            z = true;
                        }
                        z2 = z;
                        if (!z2) {
                            be3VarV.write(ig2Var, obj3, obj4, this.e, this.k);
                            if (z2) {
                                ig2Var.w0(obj3);
                            }
                        } else if (obj3 == obj) {
                            ig2Var.P1("..");
                        } else {
                            strA0 = ig2Var.A0(string, obj3);
                            if (strA0 != null) {
                                ig2Var.P1(strA0);
                                ig2Var.w0(obj3);
                            } else {
                                be3VarV.write(ig2Var, obj3, obj4, this.e, this.k);
                                if (z2) {
                                    ig2Var.w0(obj3);
                                }
                            }
                        }
                    } else if ((yh3Var.g & 8) == j2) {
                        ig2Var.Z0((BigDecimal) obj3, jT, null);
                    } else {
                        ig2Var.V(cls).write(ig2Var, obj3, obj4, this.e, this.k);
                    }
                }
            } else if ((ig2$b.WriteNulls.mask & jT) != j3) {
                if (key == null) {
                    ig2Var.B1("null");
                } else {
                    if (key instanceof String) {
                        ig2Var.B1((String) key);
                    } else {
                        j2 = j3;
                        if (((ig2$b.WriteNonStringKeyAsString.mask | ig2$b.BrowserCompatible.mask) & jT) != j2) {
                            ig2Var.B1(key.toString());
                        } else if (key instanceof Integer) {
                            ig2Var.z1(((Integer) key).intValue());
                        } else if (key instanceof Long) {
                            ig2Var.A1(((Long) key).longValue());
                        } else {
                            ig2Var.C1(key);
                        }
                    }
                    ig2Var.S0();
                    ig2Var.G1();
                }
                j2 = j3;
                ig2Var.S0();
                ig2Var.G1();
            }
            j3 = j2;
        }
        ig2Var.i();
    }

    @Override // defpackage.xh3, defpackage.be3
    public void writeArrayMappingJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        ig2 ig2Var2;
        ig2Var.E0();
        boolean zH0 = ig2Var.h0();
        for (Map$Entry map$Entry : ((Map) obj).entrySet()) {
            String str = (String) map$Entry.getKey();
            Object value = map$Entry.getValue();
            if (value != null) {
                ig2Var.S1(str);
                Class<?> cls = value.getClass();
                if (cls == String.class) {
                    ig2Var.S1((String) value);
                    ig2Var2 = ig2Var;
                } else {
                    ig2Var2 = ig2Var;
                    ig2Var.V(cls).writeJSONB(ig2Var2, value, str, this.e, this.k);
                }
                ig2Var = ig2Var2;
            } else if (zH0) {
                ig2Var.S1(str);
                ig2Var.G1();
            }
        }
        ig2Var.i();
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0230  */
    /* JADX WARN: Code duplicated, block: B:151:0x0294  */
    /* JADX WARN: Code duplicated, block: B:152:0x029b  */
    /* JADX WARN: Code duplicated, block: B:154:0x029e  */
    /* JADX WARN: Code duplicated, block: B:165:0x02a1 A[SYNTHETIC] */
    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        boolean z;
        int i;
        Class<?> cls;
        boolean z2;
        Type type2;
        yh3 yh3Var;
        int i2;
        boolean z3;
        boolean z4;
        be3 be3VarJ;
        Type type3;
        boolean z5;
        String strY0;
        String strA0;
        String strA1;
        Object obj3;
        Object obj4;
        yh3 yh3Var2;
        boolean z6;
        if ((type == this.b && ig2Var.g0(obj, this.c, j)) || ig2Var.n0(obj, type, j)) {
            Field field = this.m;
            if (field != null) {
                long j2 = this.n;
                if (j2 != -1) {
                    z6 = md2.a.getObject(obj, j2) instanceof LinkedHashMap;
                } else {
                    try {
                        z6 = field.get(obj) instanceof LinkedHashMap;
                    } catch (IllegalAccessException unused) {
                        z6 = false;
                    }
                }
            } else {
                z6 = false;
            }
            if (z6) {
                ig2Var.b2(q, r);
            } else {
                ig2Var.b2(this.i, this.j);
            }
        }
        Map map = (Map) obj;
        ig2$a ig2_a = ig2Var.a;
        ig2Var.E0();
        Type type4 = this.e;
        boolean z7 = true;
        if (type != this.b && (type instanceof ParameterizedType)) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 2) {
                type4 = actualTypeArguments[1];
            }
        }
        Type type5 = type4;
        long jI = ig2_a.i();
        long j3 = 0;
        boolean z8 = ((ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask) & jI) != 0;
        boolean z9 = (ig2$b.FieldBased.mask & jI) != 0;
        yh3 yh3Var3 = ig2_a.a;
        boolean z10 = (ig2$b.ReferenceDetection.mask & jI) != 0;
        Class<?> cls2 = null;
        be3 be3Var = null;
        int i3 = 0;
        for (Map$Entry map$Entry : map.entrySet()) {
            Object key = map$Entry.getKey();
            long j4 = j3;
            Object value = map$Entry.getValue();
            if (value == null) {
                if (z8) {
                    if (key instanceof String) {
                        ig2Var.S1((String) key);
                        z9 = z9;
                        yh3Var2 = yh3Var3;
                        i = i3;
                        cls = cls2;
                    } else {
                        Class<?> cls3 = key.getClass();
                        boolean z11 = (!z10 || yh3.n(cls3)) ? false : z7;
                        if (z11) {
                            ig2Var.y0(i3, map$Entry);
                            strA1 = ig2Var.A0("key", key);
                        } else {
                            strA1 = null;
                        }
                        if (strA1 != null) {
                            ig2Var.P1(strA1);
                            yh3Var2 = yh3Var3;
                            i = i3;
                            cls = cls2;
                            obj4 = map$Entry;
                            obj3 = key;
                        } else {
                            be3 be3VarJ2 = yh3Var3.j(cls3, cls3, z9);
                            yh3 yh3Var4 = yh3Var3;
                            obj3 = key;
                            cls = cls2;
                            obj4 = map$Entry;
                            yh3Var2 = yh3Var4;
                            i = i3;
                            be3VarJ2.writeJSONB(ig2Var, obj3, null, null, 0L);
                        }
                        if (z11) {
                            ig2Var.w0(obj4);
                            ig2Var.w0(obj3);
                        }
                    }
                    ig2Var.G1();
                    type2 = type5;
                    z = z9;
                    yh3Var = yh3Var2;
                    i2 = i;
                    z3 = false;
                } else {
                    cls = cls2;
                    z = z9;
                    i2 = i3;
                    type2 = type5;
                    z3 = false;
                    yh3Var = yh3Var3;
                }
                type3 = type2;
                i2 = i2;
                z5 = true;
            } else {
                z = z9;
                yh3 yh3Var5 = yh3Var3;
                i = i3;
                cls = cls2;
                boolean z12 = key instanceof String;
                if (z12 || (ig2$b.WriteClassName.mask & jI) == j4) {
                    z2 = z12;
                    type2 = type5;
                    yh3Var = yh3Var5;
                    ig2Var.S1(z2 ? (String) key : key.toString());
                } else if (key == null) {
                    ig2Var.G1();
                    z2 = z12;
                    type2 = type5;
                    yh3Var = yh3Var5;
                } else {
                    if (z10) {
                        ig2Var.a(ig2$b.ReferenceDetection, false);
                    }
                    Class<?> cls4 = key.getClass();
                    z2 = z12;
                    type2 = type5;
                    yh3Var = yh3Var5;
                    yh3Var5.j(cls4, cls4, z).writeJSONB(ig2Var, key, null, null, 0L);
                    if (z10) {
                        ig2Var.a(ig2$b.ReferenceDetection, true);
                    }
                }
                Class<?> cls5 = value.getClass();
                if (cls5 == String.class) {
                    ig2Var.S1((String) value);
                } else if (cls5 == Integer.class) {
                    ig2Var.o1((Integer) value);
                } else if (cls5 == Long.class) {
                    ig2Var.r1((Long) value);
                } else {
                    boolean z13 = cls5 != this.e ? !(!z10 || yh3.n(cls5)) : z10 && this.f;
                    if (z13) {
                        if (value == obj) {
                            ig2Var.P1("..");
                        } else {
                            if (z2) {
                                strA0 = ig2Var.A0((String) key, value);
                            } else {
                                if (yh3.o(key.getClass())) {
                                    strA0 = ig2Var.A0(key.toString(), value);
                                } else if (map.size() == 1 || (map instanceof SortedMap) || (map instanceof LinkedHashMap)) {
                                    z3 = false;
                                    i2 = i;
                                    strY0 = ig2Var.y0(i2, value);
                                    z4 = false;
                                } else {
                                    z3 = false;
                                    ig2Var.a(ig2$b.ReferenceDetection, false);
                                    z13 = false;
                                    strY0 = null;
                                    i2 = i;
                                    z4 = true;
                                }
                                if (strY0 != null) {
                                    ig2Var.P1(strY0);
                                    ig2Var.w0(value);
                                }
                            }
                            strY0 = strA0;
                            i2 = i;
                            z3 = false;
                            z4 = false;
                            if (strY0 != null) {
                                ig2Var.P1(strY0);
                                ig2Var.w0(value);
                            }
                        }
                        type3 = type2;
                        i2 = i2;
                        z5 = true;
                    } else {
                        i2 = i;
                        z3 = false;
                        z4 = false;
                    }
                    boolean z14 = z13;
                    if (cls5 != this.e || this.h == null) {
                        if (cls == cls5) {
                            be3VarJ = be3Var;
                        } else {
                            if (cls5 == ie2.class) {
                                be3VarJ = s;
                            } else if (cls5 == c55.a) {
                                be3VarJ = t;
                            } else {
                                be3VarJ = (cls5 == vd2.class || cls5 == c55.c) ? ah3.i : yh3Var.j(cls5, cls5, z);
                            }
                            if (be3Var == null) {
                                be3Var = be3VarJ;
                                cls = cls5;
                            }
                            if (cls5 == this.e) {
                                this.h = be3VarJ;
                            }
                        }
                        type3 = type2;
                        be3VarJ.writeJSONB(ig2Var, value, key, type3, this.k);
                        if (z4) {
                            z5 = true;
                            ig2Var.a(ig2$b.ReferenceDetection, true);
                        } else {
                            z5 = true;
                            if (z14) {
                                ig2Var.w0(value);
                            }
                        }
                    } else {
                        be3VarJ = this.h;
                    }
                    type3 = type2;
                    be3VarJ.writeJSONB(ig2Var, value, key, type3, this.k);
                    if (z4) {
                        z5 = true;
                        ig2Var.a(ig2$b.ReferenceDetection, true);
                    } else {
                        z5 = true;
                        if (z14) {
                            ig2Var.w0(value);
                        }
                    }
                }
                i2 = i;
                z3 = false;
                type3 = type2;
                i2 = i2;
                z5 = true;
            }
            j3 = j4;
            yh3Var3 = yh3Var;
            type5 = type3;
            cls2 = cls;
            z7 = z5;
            i3 = i2 + 1;
            z9 = z;
        }
        ig2Var.i();
    }

    @Override // defpackage.be3
    public boolean writeTypeInfo(ig2 ig2Var) {
        if (ig2Var.b) {
            ig2Var.D1(this.p);
            return true;
        }
        ig2Var.F1(this.o);
        return true;
    }

    @Override // defpackage.be3
    public void writeWithFilter(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        long j2;
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        ig2Var.E0();
        Map treeMap = (Map) obj;
        long jT = j | ig2Var.T();
        long j3 = 0;
        if ((ig2$b.MapSortField.mask & jT) != 0 && !(treeMap instanceof SortedMap) && treeMap.getClass() != LinkedHashMap.class) {
            treeMap = new TreeMap(treeMap);
        }
        ig2$a ig2_a = ig2Var.a;
        bq bqVarD = ig2_a.d();
        if (bqVarD != null) {
            bqVarD.writeBefore(ig2Var, obj);
        }
        ez3 ez3VarO = ig2_a.o();
        s33 s33VarK = ig2_a.k();
        m85 m85VarP = ig2_a.p();
        cz3 cz3VarN = ig2_a.n();
        y3 y3VarC = ig2_a.c();
        boolean zW = ig2_a.w(ig2$b.WriteNulls.mask);
        for (Map$Entry map$Entry : treeMap.entrySet()) {
            Object value = map$Entry.getValue();
            if (value != null || zW) {
                Object key = map$Entry.getKey();
                String string = key == null ? null : key.toString();
                if (ez3VarO == null || ez3VarO.process(ig2Var, obj, string)) {
                    if (s33VarK != null) {
                        string = s33VarK.process(obj, string, value);
                    }
                    if (cz3VarN == null || cz3VarN.apply(obj, string, value)) {
                        if (m85VarP != null) {
                            value = m85VarP.apply(obj, string, value);
                        }
                        if (value == null) {
                            j2 = j3;
                            if ((ig2Var.U(jT) & ig2$b.WriteNulls.mask) != j2) {
                            }
                            j3 = j2;
                        } else {
                            j2 = j3;
                        }
                        ig2Var.B1(string);
                        ig2Var.S0();
                        if (value == null) {
                            ig2Var.G1();
                        } else {
                            ig2Var.V(value.getClass()).write(ig2Var, value, obj2, type, this.k);
                        }
                        y3VarC = y3VarC;
                        j3 = j2;
                    }
                }
            }
        }
        y3 y3Var = y3VarC;
        if (y3Var != null) {
            y3Var.writeAfter(ig2Var, obj);
        }
        ig2Var.i();
    }
}
