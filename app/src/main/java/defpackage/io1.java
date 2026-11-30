package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class io1 extends gm1 {
    public final boolean A;
    public be3 B;
    public be3 C;
    public final Type y;
    public final Class z;

    public io1(String str, Type type, int i, long j, String str2, String str3, Type type2, Class cls, Field field, Method method) {
        Class clsN;
        super(str, i, j, str2, str3, type2, cls, field, method);
        Type type3 = type == null ? Object.class : type;
        this.y = type3;
        if (type3 instanceof Class) {
            clsN = (Class) type;
            this.z = clsN;
            if (clsN != null) {
                if (Enum.class.isAssignableFrom(clsN)) {
                    this.B = new bh3(cls, clsN, j);
                } else if (clsN == String.class) {
                    this.B = ch3.b;
                } else {
                    this.B = new ah3(cls, type2, clsN, type, j);
                }
            }
        } else {
            clsN = c55.n(type);
            this.z = clsN;
        }
        this.A = clsN != null && yh3.n(clsN);
        if (str2 == null || clsN != Date.class) {
            return;
        }
        this.C = new hg3(str2, null);
    }

    public final void A(ig2 ig2Var, List list) {
        boolean z;
        Class<?> cls;
        be3 be3Var;
        ig2 ig2Var2;
        be3 be3VarY;
        long jU = ig2Var.U(this.d);
        int i = 0;
        boolean z2 = (ig2$b.BeanToArray.mask & jU) != 0;
        int size = list.size();
        if ((ig2$b.NotWriteEmptyArray.mask & jU) == 0 || size != 0) {
            u(ig2Var);
            boolean z3 = (ig2$b.ReferenceDetection.mask & jU) != 0;
            if (ig2Var.k0(list, this.c)) {
                ig2Var.a2(c55.o(list.getClass()));
            }
            ig2Var.D0(size);
            Class<?> cls2 = null;
            be3 be3Var2 = null;
            while (i < size) {
                be3 be3Var3 = be3Var2;
                Object obj = list.get(i);
                if (obj == null) {
                    ig2Var.G1();
                    cls = cls2;
                    be3Var2 = be3Var3;
                    ig2Var2 = ig2Var;
                } else {
                    Class<?> cls3 = obj.getClass();
                    if (cls3 != cls2) {
                        boolean zD0 = ig2Var.d0();
                        if (cls3 != this.y || (be3VarY = this.C) == null) {
                            be3VarY = y(ig2Var, cls3);
                        }
                        if (zD0) {
                            zD0 = !(cls3 == this.z ? this.A : yh3.n(cls3));
                        }
                        z = zD0;
                        be3Var = be3VarY;
                        cls = cls3;
                    } else {
                        z = z3;
                        cls = cls2;
                        be3Var = be3Var3;
                    }
                    if (z && ig2Var.Q1(i, obj)) {
                        ig2Var2 = ig2Var;
                    } else {
                        Type type = this.y;
                        if (z2) {
                            ig2Var2 = ig2Var;
                            be3Var.writeArrayMappingJSONB(ig2Var2, obj, Integer.valueOf(i), type, jU);
                        } else {
                            ig2Var2 = ig2Var;
                            be3Var.writeJSONB(ig2Var2, obj, Integer.valueOf(i), type, jU);
                        }
                        if (z) {
                            ig2Var2.w0(obj);
                        }
                    }
                    be3Var2 = be3Var;
                    z3 = z;
                }
                i++;
                ig2Var = ig2Var2;
                cls2 = cls;
            }
        }
    }

    public void B(ig2 ig2Var, boolean z, List list) {
        if (z) {
            u(ig2Var);
        }
        if (ig2Var.d && ig2Var.k0(list, this.c)) {
            ig2Var.a2(c55.o(list.getClass()));
        }
        ig2Var.T1(list);
    }

    public void C(ig2 ig2Var, List list) {
        Class<?> cls;
        ig2 ig2Var2;
        be3 be3Var;
        if (ig2Var.d) {
            A(ig2Var, list);
            return;
        }
        long jU = ig2Var.U(this.d);
        int i = 0;
        boolean zD0 = (ig2$b.ReferenceDetection.mask & jU) != 0;
        u(ig2Var);
        ig2Var.C0();
        Class<?> cls2 = null;
        be3 be3VarY = null;
        while (i < list.size()) {
            if (i != 0) {
                ig2Var.T0();
            }
            Object obj = list.get(i);
            if (obj == null) {
                ig2Var.G1();
            } else {
                Class<?> cls3 = obj.getClass();
                if (cls3 == String.class) {
                    ig2Var.S1((String) obj);
                } else {
                    if (cls3 == cls2) {
                        cls = cls2;
                    } else {
                        zD0 = ig2Var.d0();
                        be3VarY = y(ig2Var, cls3);
                        if (zD0) {
                            zD0 = !yh3.n(cls3);
                        }
                        cls = cls3;
                    }
                    be3 be3Var2 = be3VarY;
                    if (zD0 && ig2Var.Q1(i, obj)) {
                        ig2Var2 = ig2Var;
                    } else {
                        ig2Var2 = ig2Var;
                        be3Var2.write(ig2Var2, obj, null, this.y, jU);
                        if (zD0) {
                            ig2Var2.w0(obj);
                        }
                    }
                    be3Var = be3Var2;
                    cls2 = cls;
                }
                i++;
                ig2 ig2Var3 = ig2Var2;
                be3VarY = be3Var;
                ig2Var = ig2Var3;
            }
            be3 be3Var3 = be3VarY;
            ig2Var2 = ig2Var;
            be3Var = be3Var3;
            i++;
            ig2 ig2Var4 = ig2Var2;
            be3VarY = be3Var;
            ig2Var = ig2Var4;
        }
        ig2Var.e();
    }

    @Override // defpackage.gm1
    public Class c() {
        return this.z;
    }

    @Override // defpackage.gm1
    public be3 d(ig2 ig2Var, Class cls) {
        be3 be3Var = this.B;
        if (be3Var != null && this.c.isAssignableFrom(cls)) {
            return be3Var;
        }
        if (be3Var != null || cls != this.c) {
            return ig2Var.V(cls);
        }
        be3 be3VarV = ig2Var.V(cls);
        this.B = be3VarV;
        return be3VarV;
    }

    public be3 y(ig2 ig2Var, Type type) {
        if (type != null && type != this.y) {
            return ig2Var.W(type, c55.j(type));
        }
        be3 be3Var = this.C;
        if (be3Var != null) {
            return be3Var;
        }
        if (this.f != null) {
            if (type == Double.class) {
                ig3 ig3Var = new ig3(new DecimalFormat(this.f));
                this.C = ig3Var;
                return ig3Var;
            }
            if (type == Float.class) {
                lg3 lg3Var = new lg3(new DecimalFormat(this.f));
                this.C = lg3Var;
                return lg3Var;
            }
            if (type == BigDecimal.class) {
                wf3 wf3Var = new wf3(new DecimalFormat(this.f), null);
                this.C = wf3Var;
                return wf3Var;
            }
        }
        be3 be3VarW = ig2Var.W(this.y, this.z);
        this.C = be3VarW;
        return be3VarW;
    }

    public void z(ig2 ig2Var, List list) {
        Class<?> cls;
        ig2 ig2Var2;
        be3 be3Var;
        if (ig2Var.d) {
            A(ig2Var, list);
            return;
        }
        long jU = ig2Var.U(this.d);
        if ((ig2$b.NotWriteEmptyArray.mask & jU) == 0 || !list.isEmpty()) {
            u(ig2Var);
            int i = 0;
            boolean zD0 = (ig2$b.ReferenceDetection.mask & jU) != 0;
            ig2Var.C0();
            Class<?> cls2 = null;
            be3 be3VarY = null;
            while (i < list.size()) {
                if (i != 0) {
                    ig2Var.T0();
                }
                Object obj = list.get(i);
                if (obj == null) {
                    ig2Var.G1();
                } else {
                    Class<?> cls3 = obj.getClass();
                    if (cls3 == String.class) {
                        ig2Var.S1((String) obj);
                    } else {
                        if (cls3 == cls2) {
                            cls = cls2;
                        } else {
                            zD0 = ig2Var.d0();
                            be3VarY = y(ig2Var, cls3);
                            if (zD0) {
                                zD0 = !yh3.n(cls3);
                            }
                            cls = cls3;
                        }
                        be3 be3Var2 = be3VarY;
                        if (zD0 && ig2Var.Q1(i, obj)) {
                            ig2Var2 = ig2Var;
                        } else {
                            ig2Var2 = ig2Var;
                            be3Var2.write(ig2Var2, obj, null, this.y, jU);
                            if (zD0) {
                                ig2Var2.w0(obj);
                            }
                        }
                        be3Var = be3Var2;
                        cls2 = cls;
                    }
                    i++;
                    ig2 ig2Var3 = ig2Var2;
                    be3VarY = be3Var;
                    ig2Var = ig2Var3;
                }
                be3 be3Var3 = be3VarY;
                ig2Var2 = ig2Var;
                be3Var = be3Var3;
                i++;
                ig2 ig2Var4 = ig2Var2;
                be3VarY = be3Var;
                ig2Var = ig2Var4;
            }
            ig2Var.e();
        }
    }
}
