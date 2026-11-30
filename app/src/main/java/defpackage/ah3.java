package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ah3 extends xh3 {
    public static final ah3 i = new ah3(null, null, null, null, 0);
    public static final ah3 j = new ah3(vd2.class, null, null, null, 0);
    public static final ah3 k;
    public static final Class l;
    public static final String m;
    public static final byte[] n;
    public static final long o;
    public final Class b;
    public final Type c;
    public final Class d;
    public final Type e;
    public final long f;
    public final boolean g;
    public volatile be3 h;

    static {
        Class cls = c55.c;
        if (cls == null) {
            k = null;
        } else {
            k = new ah3(cls, null, null, null, 0L);
        }
        l = new ArrayList().subList(0, 0).getClass();
        String strO = c55.o(ArrayList.class);
        m = strO;
        n = wd2.b(strO);
        o = wq1.a(strO);
    }

    public ah3(Class cls, Type type, Class cls2, Type type2, long j2) {
        this.b = cls;
        this.c = type;
        this.d = cls2;
        this.e = type2;
        this.f = j2;
        this.g = (cls2 == null || yh3.n(cls2)) ? false : true;
    }

    public final List b(Object obj) {
        if (!(obj instanceof Iterable)) {
            return (List) obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j2) {
        be3 be3VarL;
        boolean zE0;
        be3 be3Var;
        boolean z;
        String strY0;
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        List listB = b(obj);
        Class<?> cls = null;
        if (ig2Var.d) {
            ig2Var.D0(listB.size());
            be3 be3VarV = null;
            for (int i2 = 0; i2 < listB.size(); i2++) {
                Object obj3 = listB.get(i2);
                if (obj3 == null) {
                    ig2Var.G1();
                } else {
                    Class<?> cls2 = obj3.getClass();
                    if (cls2 != cls) {
                        be3VarV = ig2Var.V(cls2);
                        cls = cls2;
                    }
                    be3VarV.writeJSONB(ig2Var, obj3, Integer.valueOf(i2), this.e, j2);
                }
            }
            return;
        }
        ig2$a ig2_a = ig2Var.a;
        yh3 yh3Var = ig2_a.a;
        ig2Var.C0();
        Class<?> cls3 = null;
        be3 be3Var2 = null;
        boolean z2 = true;
        for (int i3 = 0; i3 < listB.size(); i3++) {
            if (i3 != 0) {
                ig2Var.T0();
            }
            Object obj4 = listB.get(i3);
            if (obj4 == null) {
                ig2Var.G1();
            } else {
                Class<?> cls4 = obj4.getClass();
                if (cls4 == String.class) {
                    ig2Var.S1((String) obj4);
                } else if (cls4 == Integer.class) {
                    if ((yh3Var.g & 2) == 0) {
                        ig2Var.o1((Integer) obj4);
                    } else {
                        yh3Var.j(cls4, cls4, false).write(ig2Var, obj4, Integer.valueOf(i3), Integer.class, j2);
                    }
                } else if (cls4 == Long.class) {
                    if ((yh3Var.g & 4) == 0) {
                        ig2Var.r1((Long) obj4);
                    } else {
                        yh3Var.j(cls4, cls4, false).write(ig2Var, obj4, Integer.valueOf(i3), Long.class, j2);
                    }
                } else if (cls4 == Boolean.class) {
                    if ((yh3Var.g & 2) == 0) {
                        ig2Var.O0(((Boolean) obj4).booleanValue());
                    } else {
                        yh3Var.j(cls4, cls4, false).write(ig2Var, obj4, Integer.valueOf(i3), Boolean.class, j2);
                    }
                } else if (cls4 != BigDecimal.class) {
                    if (cls4 != this.d || this.h == null) {
                        if (cls4 == cls3) {
                            be3Var = be3Var2;
                        } else {
                            if (cls4 == ie2.class) {
                                be3VarL = hh3.s;
                                zE0 = ig2Var.d0();
                            } else if (cls4 == c55.a) {
                                be3VarL = hh3.t;
                                zE0 = ig2Var.d0();
                            } else if (cls4 == vd2.class) {
                                be3VarL = j;
                                zE0 = ig2Var.d0();
                            } else if (cls4 == c55.c) {
                                be3VarL = k;
                                zE0 = ig2Var.d0();
                            } else {
                                be3VarL = ig2_a.l(cls4);
                                zE0 = ig2Var.e0(obj4);
                            }
                            z2 = zE0;
                            if (cls4 == this.d) {
                                this.h = be3VarL;
                            }
                            cls3 = cls4;
                            be3Var = be3VarL;
                            be3Var2 = be3Var;
                        }
                        z = z2;
                    } else {
                        be3Var = this.h;
                        z = z2;
                        z2 = this.g && ig2Var.d0();
                    }
                    if (!z2 || (strY0 = ig2Var.y0(i3, obj4)) == null) {
                        be3Var.write(ig2Var, obj4, Integer.valueOf(i3), this.e, this.f);
                        if (z2) {
                            ig2Var.w0(obj4);
                        }
                    } else {
                        ig2Var.P1(strY0);
                        ig2Var.w0(obj4);
                    }
                    z2 = z;
                } else if ((yh3Var.g & 8) == 0) {
                    ig2Var.Z0((BigDecimal) obj4, j2, null);
                } else {
                    yh3Var.j(cls4, cls4, false).write(ig2Var, obj4, Integer.valueOf(i3), BigDecimal.class, j2);
                }
            }
        }
        ig2Var.e();
    }

    @Override // defpackage.xh3, defpackage.be3
    public void writeArrayMappingJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j2) {
        ig2 ig2Var2;
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        List listB = b(obj);
        ig2Var.D0(listB.size());
        Class<?> cls = null;
        int i2 = 0;
        be3 be3VarV = null;
        while (i2 < listB.size()) {
            Object obj3 = listB.get(i2);
            if (obj3 == null) {
                ig2Var.G1();
                ig2Var2 = ig2Var;
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 != cls) {
                    be3VarV = ig2Var.V(cls2);
                    cls = cls2;
                }
                be3 be3Var = be3VarV;
                ig2Var2 = ig2Var;
                be3Var.writeArrayMappingJSONB(ig2Var2, obj3, Integer.valueOf(i2), this.e, this.f | j2);
                be3VarV = be3Var;
            }
            i2++;
            ig2Var = ig2Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0138  */
    /* JADX WARN: Code duplicated, block: B:103:0x014b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00af  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00be  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:83:0x0107  */
    /* JADX WARN: Code duplicated, block: B:85:0x010b  */
    /* JADX WARN: Code duplicated, block: B:86:0x010e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0112  */
    /* JADX WARN: Code duplicated, block: B:89:0x0115  */
    /* JADX WARN: Code duplicated, block: B:91:0x0119  */
    /* JADX WARN: Code duplicated, block: B:92:0x011c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:98:0x012b  */
    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j2) {
        Class cls;
        Class cls2;
        Class<?> cls3;
        long j3;
        List listB;
        int size;
        ig2$a ig2_a;
        be3 be3VarL;
        int i2;
        Object obj3;
        Class<?> cls4;
        boolean zE0;
        Class<?> cls5;
        boolean z;
        String strY0;
        be3 be3VarV;
        Object obj4;
        Class<?> cls6;
        Class<?> cls7;
        ig2 ig2Var2 = ig2Var;
        if (obj == null) {
            ig2Var2.K0();
            return;
        }
        int i3 = 0;
        Class<?> cls8 = null;
        if (!(type instanceof Class)) {
            if (type == this.c) {
                cls = this.d;
            } else if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (actualTypeArguments.length == 1) {
                    Type type2 = actualTypeArguments[0];
                    if (type2 instanceof Class) {
                        cls2 = (Class) type2;
                    } else {
                        cls2 = null;
                    }
                } else {
                    cls2 = null;
                }
                Type rawType = parameterizedType.getRawType();
                cls = rawType instanceof Class ? (Class) rawType : null;
            } else {
                cls = null;
                cls2 = null;
            }
            cls3 = obj.getClass();
            j3 = j2;
            if (ig2Var2.l0(obj, cls, j3)) {
                if (cls3 != l || cls3 == ArrayList.class) {
                    ig2Var2.b2(n, o);
                } else {
                    ig2Var2.a2(c55.o(cls3));
                }
            }
            listB = b(obj);
            size = listB.size();
            if (size == 0) {
                ig2Var2.J1((byte) -108);
                return;
            }
            if (ig2Var2.Z()) {
                ig2Var2.D0(size);
                be3VarV = null;
                while (i3 < size) {
                    obj4 = listB.get(i3);
                    if (obj4 == null) {
                        ig2Var2.G1();
                    } else {
                        cls6 = obj4.getClass();
                        if (cls6 == cls8) {
                            cls7 = cls8;
                        } else {
                            be3VarV = ig2Var2.V(cls6);
                            cls7 = cls6;
                        }
                        be3VarV.writeArrayMappingJSONB(ig2Var2, obj4, Integer.valueOf(i3), cls2, j3);
                        cls8 = cls7;
                    }
                    i3++;
                    j3 = j2;
                }
                ig2Var2.e();
                return;
            }
            ig2_a = ig2Var2.a;
            ig2Var2.D0(size);
            be3VarL = null;
            for (i2 = 0; i2 < size; i2++) {
                obj3 = listB.get(i2);
                if (obj3 == null) {
                    ig2Var2.G1();
                } else {
                    cls4 = obj3.getClass();
                    if (cls4 == String.class) {
                        ig2Var2.S1((String) obj3);
                    } else {
                        if (cls4 == this.d) {
                            zE0 = ig2Var2.e0(obj3);
                        } else if (this.g || !ig2Var2.d0()) {
                            zE0 = false;
                        } else {
                            zE0 = true;
                        }
                        if (cls4 == this.d || this.h == null) {
                            if (cls4 != cls8) {
                                zE0 = ig2Var2.d0();
                                if (cls4 == ie2.class) {
                                    be3VarL = hh3.s;
                                } else if (cls4 == c55.a) {
                                    be3VarL = hh3.t;
                                } else if (cls4 == vd2.class) {
                                    be3VarL = j;
                                } else if (cls4 == c55.c) {
                                    be3VarL = k;
                                } else {
                                    be3VarL = ig2_a.l(cls4);
                                }
                                if (cls4 == this.d) {
                                    this.h = be3VarL;
                                }
                                be3VarL = be3VarL;
                                cls5 = cls4;
                            }
                            z = zE0;
                            if (z || (strY0 = ig2Var2.y0(i2, obj3)) == null) {
                                be3 be3Var = be3VarL;
                                ig2 ig2Var3 = ig2Var2;
                                be3Var.writeJSONB(ig2Var3, obj3, Integer.valueOf(i2), this.e, this.f);
                                ig2Var2 = ig2Var3;
                                if (z) {
                                    ig2Var2.w0(obj3);
                                }
                            } else {
                                ig2Var2.P1(strY0);
                                ig2Var2.w0(obj3);
                            }
                            be3VarL = be3VarL;
                            cls8 = cls5;
                        } else {
                            be3VarL = this.h;
                        }
                        cls5 = cls8;
                        z = zE0;
                        if (z) {
                            be3 be3Var2 = be3VarL;
                            ig2 ig2Var4 = ig2Var2;
                            be3Var2.writeJSONB(ig2Var4, obj3, Integer.valueOf(i2), this.e, this.f);
                            ig2Var2 = ig2Var4;
                            if (z) {
                                ig2Var2.w0(obj3);
                            }
                        } else {
                            be3 be3Var3 = be3VarL;
                            ig2 ig2Var5 = ig2Var2;
                            be3Var3.writeJSONB(ig2Var5, obj3, Integer.valueOf(i2), this.e, this.f);
                            ig2Var2 = ig2Var5;
                            if (z) {
                                ig2Var2.w0(obj3);
                            }
                        }
                        be3VarL = be3VarL;
                        cls8 = cls5;
                    }
                }
            }
            ig2Var2.e();
        }
        cls = (Class) type;
        cls2 = null;
        cls3 = obj.getClass();
        j3 = j2;
        if (ig2Var2.l0(obj, cls, j3)) {
            if (cls3 != l) {
                ig2Var2.b2(n, o);
            } else {
                ig2Var2.b2(n, o);
            }
        }
        listB = b(obj);
        size = listB.size();
        if (size == 0) {
            ig2Var2.J1((byte) -108);
            return;
        }
        if (ig2Var2.Z()) {
            ig2Var2.D0(size);
            be3VarV = null;
            while (i3 < size) {
                obj4 = listB.get(i3);
                if (obj4 == null) {
                    ig2Var2.G1();
                } else {
                    cls6 = obj4.getClass();
                    if (cls6 == cls8) {
                        cls7 = cls8;
                    } else {
                        be3VarV = ig2Var2.V(cls6);
                        cls7 = cls6;
                    }
                    be3VarV.writeArrayMappingJSONB(ig2Var2, obj4, Integer.valueOf(i3), cls2, j3);
                    cls8 = cls7;
                }
                i3++;
                j3 = j2;
            }
            ig2Var2.e();
            return;
        }
        ig2_a = ig2Var2.a;
        ig2Var2.D0(size);
        be3VarL = null;
        while (i2 < size) {
            obj3 = listB.get(i2);
            if (obj3 == null) {
                ig2Var2.G1();
            } else {
                cls4 = obj3.getClass();
                if (cls4 == String.class) {
                    ig2Var2.S1((String) obj3);
                } else {
                    if (cls4 == this.d) {
                        zE0 = ig2Var2.e0(obj3);
                    } else if (this.g) {
                        zE0 = false;
                    } else {
                        zE0 = false;
                    }
                    if (cls4 == this.d) {
                        if (cls4 != cls8) {
                            cls5 = cls8;
                        } else {
                            zE0 = ig2Var2.d0();
                            if (cls4 == ie2.class) {
                                be3VarL = hh3.s;
                            } else if (cls4 == c55.a) {
                                be3VarL = hh3.t;
                            } else if (cls4 == vd2.class) {
                                be3VarL = j;
                            } else if (cls4 == c55.c) {
                                be3VarL = k;
                            } else {
                                be3VarL = ig2_a.l(cls4);
                            }
                            if (cls4 == this.d) {
                                this.h = be3VarL;
                            }
                            be3VarL = be3VarL;
                            cls5 = cls4;
                        }
                    } else if (cls4 != cls8) {
                        cls5 = cls8;
                    } else {
                        zE0 = ig2Var2.d0();
                        if (cls4 == ie2.class) {
                            be3VarL = hh3.s;
                        } else if (cls4 == c55.a) {
                            be3VarL = hh3.t;
                        } else if (cls4 == vd2.class) {
                            be3VarL = j;
                        } else if (cls4 == c55.c) {
                            be3VarL = k;
                        } else {
                            be3VarL = ig2_a.l(cls4);
                        }
                        if (cls4 == this.d) {
                            this.h = be3VarL;
                        }
                        be3VarL = be3VarL;
                        cls5 = cls4;
                    }
                    z = zE0;
                    if (z) {
                        be3 be3Var4 = be3VarL;
                        ig2 ig2Var6 = ig2Var2;
                        be3Var4.writeJSONB(ig2Var6, obj3, Integer.valueOf(i2), this.e, this.f);
                        ig2Var2 = ig2Var6;
                        if (z) {
                            ig2Var2.w0(obj3);
                        }
                    } else {
                        be3 be3Var5 = be3VarL;
                        ig2 ig2Var7 = ig2Var2;
                        be3Var5.writeJSONB(ig2Var7, obj3, Integer.valueOf(i2), this.e, this.f);
                        ig2Var2 = ig2Var7;
                        if (z) {
                            ig2Var2.w0(obj3);
                        }
                    }
                    be3VarL = be3VarL;
                    cls8 = cls5;
                }
            }
        }
        ig2Var2.e();
    }
}
