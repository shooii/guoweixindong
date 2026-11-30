package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ce3 implements be3 {
    public boolean b;
    public ez3 c;
    public cz3 d;
    public s33 e;
    public m85 f;
    public final Class g;
    public final List h;
    public final gm1[] i;
    public final String j;
    public byte[] k;
    public final String l;
    public final long m;
    public final byte[] n;
    public byte[] o;
    public char[] p;
    public final long q;
    public final long[] r;
    public final short[] s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;

    public ce3(Class cls, String str, String str2, long j, List list) {
        if (str2 == null && cls != null) {
            str2 = (!Enum.class.isAssignableFrom(cls) || cls.isEnum()) ? c55.o(cls) : cls.getSuperclass().getName();
        }
        this.g = cls;
        this.j = (str == null || str.isEmpty()) ? "@type" : str;
        this.l = str2;
        this.m = str2 != null ? wq1.a(str2) : 0L;
        this.n = wd2.b(str2);
        this.q = j;
        this.h = list;
        this.u = cls == null || Serializable.class.isAssignableFrom(cls);
        this.w = "com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(str2) || "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(str2);
        gm1[] gm1VarArr = new gm1[list.size()];
        this.i = gm1VarArr;
        list.toArray(gm1VarArr);
        this.t = gm1VarArr.length == 1 && (gm1VarArr[0].d & 281474976710656L) != 0;
        int length = gm1VarArr.length;
        long[] jArr = new long[length];
        int i = 0;
        boolean z = false;
        while (true) {
            gm1[] gm1VarArr2 = this.i;
            if (i >= gm1VarArr2.length) {
                break;
            }
            gm1 gm1Var = gm1VarArr2[i];
            jArr[i] = wq1.a(gm1Var.a);
            if (gm1Var.j != null && (gm1Var.d & 4503599627370496L) == 0) {
                z = true;
            }
            i++;
        }
        this.v = z;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length);
        this.r = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.s = new short[jArrCopyOf.length];
        for (int i2 = 0; i2 < length; i2++) {
            this.s[Arrays.binarySearch(this.r, jArr[i2])] = (short) i2;
        }
    }

    public void a() {
        throw new ae2("not support none serializable class ".concat(this.g.getName()));
    }

    public ie2 b(Object obj) {
        ie2 ie2Var = new ie2();
        for (int i = 0; i < this.h.size(); i++) {
            gm1 gm1Var = (gm1) this.h.get(i);
            Object objA = gm1Var.a(obj);
            String str = gm1Var.f;
            Class cls = gm1Var.c;
            if (str != null) {
                if (cls == Date.class) {
                    objA = bo0.g((Date) objA, str);
                } else if (cls == LocalDate.class) {
                    objA = bo0.d((LocalDate) objA, str);
                } else if (cls == LocalDateTime.class) {
                    objA = bo0.e((LocalDateTime) objA, str);
                } else if (cls == LocalDate.class) {
                    objA = bo0.d((LocalDate) objA, str);
                }
            }
            if ((gm1Var.d & 562949953421312L) == 0) {
                ie2Var.put(gm1Var.a, objA);
            } else if (objA instanceof Map) {
                ie2Var.putAll((Map) objA);
            } else {
                be3 be3VarB = gm1Var.b();
                if (be3VarB == null) {
                    be3VarB = ce2.j().h(cls);
                }
                List fieldWriters = be3VarB.getFieldWriters();
                for (int i2 = 0; i2 < fieldWriters.size(); i2++) {
                    gm1 gm1Var2 = (gm1) fieldWriters.get(i2);
                    ie2Var.put(gm1Var2.a, gm1Var2.a(objA));
                }
            }
        }
        return ie2Var;
    }

    public Map c(Object obj) {
        ie2 ie2Var = new ie2(this.h.size());
        for (int i = 0; i < this.h.size(); i++) {
            gm1 gm1Var = (gm1) this.h.get(i);
            ie2Var.put(gm1Var.a, gm1Var.a(obj));
        }
        return ie2Var;
    }

    public final void d(ig2 ig2Var) {
        ig2Var.getClass();
        ig2Var.b2(this.n, this.m);
    }

    @Override // defpackage.be3
    public gm1 getFieldWriter(long j) {
        int iBinarySearch = Arrays.binarySearch(this.r, j);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.i[this.s[iBinarySearch]];
    }

    @Override // defpackage.be3
    public List getFieldWriters() {
        return this.h;
    }

    @Override // defpackage.be3
    public final boolean hasFilter(ig2 ig2Var) {
        return this.b || ig2Var.Y(this.v);
    }

    @Override // defpackage.be3
    public void setNameFilter(s33 s33Var) {
        this.e = s33Var;
        if (s33Var != null) {
            this.b = true;
        }
    }

    @Override // defpackage.be3
    public void setPropertyFilter(cz3 cz3Var) {
        this.d = cz3Var;
        if (cz3Var != null) {
            this.b = true;
        }
    }

    @Override // defpackage.be3
    public void setPropertyPreFilter(ez3 ez3Var) {
        this.c = ez3Var;
        if (ez3Var != null) {
            this.b = true;
        }
    }

    @Override // defpackage.be3
    public void setValueFilter(m85 m85Var) {
        this.f = m85Var;
        if (m85Var != null) {
            this.b = true;
        }
    }

    public String toString() {
        return this.g.getName();
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (this.t) {
            this.i[0].x(ig2Var, obj);
            return;
        }
        long jT = this.q | j | ig2Var.T();
        boolean z = (ig2$b.BeanToArray.mask & jT) != 0;
        if (ig2Var.d) {
            if (z) {
                writeArrayMappingJSONB(ig2Var, obj, obj2, type, j);
                return;
            } else {
                writeJSONB(ig2Var, obj, obj2, type, j);
                return;
            }
        }
        if (this.w) {
            fg3.d.write(ig2Var, (Collection) obj, obj2, type, j);
            return;
        }
        if (z) {
            writeArrayMapping(ig2Var, obj, obj2, type, j);
            return;
        }
        if (!this.u) {
            if ((ig2$b.ErrorOnNoneSerializable.mask & jT) != 0) {
                a();
                return;
            } else if ((jT & ig2$b.IgnoreNoneSerializable.mask) != 0) {
                ig2Var.G1();
                return;
            }
        }
        if (hasFilter(ig2Var)) {
            writeWithFilter(ig2Var, obj, obj2, type, j);
            return;
        }
        ig2Var.E0();
        if (((this.q | j) & ig2$b.WriteClassName.mask) != 0 || ig2Var.j0(obj, j)) {
            writeTypeInfo(ig2Var);
        }
        for (int i = 0; i < this.h.size(); i++) {
            ((gm1) this.h.get(i)).l(ig2Var, obj);
        }
        ig2Var.i();
    }

    @Override // defpackage.be3
    public void writeArrayMappingJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.n0(obj, type, j)) {
            d(ig2Var);
        }
        int size = this.h.size();
        ig2Var.D0(size);
        for (int i = 0; i < size; i++) {
            ((gm1) this.h.get(i)).x(ig2Var, obj);
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        long jT = this.q | j | ig2Var.T();
        if (!this.u) {
            if ((ig2$b.ErrorOnNoneSerializable.mask & jT) != 0) {
                a();
                return;
            } else if ((ig2$b.IgnoreNoneSerializable.mask & jT) != 0) {
                ig2Var.G1();
                return;
            }
        }
        if ((jT & ig2$b.IgnoreNoneSerializable.mask) != 0) {
            writeWithFilter(ig2Var, obj, obj2, type, j);
            return;
        }
        int length = this.i.length;
        if (ig2Var.n0(obj, type, j)) {
            d(ig2Var);
        }
        ig2Var.E0();
        for (int i = 0; i < length; i++) {
            ((gm1) this.h.get(i)).l(ig2Var, obj);
        }
        ig2Var.i();
    }

    @Override // defpackage.be3
    public boolean writeTypeInfo(ig2 ig2Var) {
        if (ig2Var.b) {
            byte[] bArr = this.o;
            if (bArr == null) {
                bArr = new byte[this.j.length() + this.l.length() + 5];
                bArr[0] = 34;
                String str = this.j;
                str.getBytes(0, str.length(), bArr, 1);
                bArr[this.j.length() + 1] = 34;
                bArr[this.j.length() + 2] = 58;
                bArr[this.j.length() + 3] = 34;
                String str2 = this.l;
                str2.getBytes(0, str2.length(), bArr, this.j.length() + 4);
                bArr[this.j.length() + this.l.length() + 4] = 34;
                this.o = bArr;
            }
            ig2Var.D1(bArr);
            return true;
        }
        if (!ig2Var.c) {
            if (!ig2Var.d) {
                ig2Var.S1(this.j);
                ig2Var.S0();
                ig2Var.S1(this.l);
                return true;
            }
            byte[] bArrB = this.k;
            if (bArrB == null) {
                bArrB = wd2.b(this.j);
                this.k = bArrB;
            }
            ig2Var.M1(bArrB);
            ig2Var.M1(this.n);
            return true;
        }
        char[] cArr = this.p;
        if (cArr == null) {
            cArr = new char[this.j.length() + this.l.length() + 5];
            cArr[0] = '\"';
            String str3 = this.j;
            str3.getChars(0, str3.length(), cArr, 1);
            cArr[this.j.length() + 1] = '\"';
            cArr[this.j.length() + 2] = ':';
            cArr[this.j.length() + 3] = '\"';
            String str4 = this.l;
            str4.getChars(0, str4.length(), cArr, this.j.length() + 4);
            cArr[this.j.length() + this.l.length() + 4] = '\"';
            this.p = cArr;
        }
        ig2Var.F1(cArr);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    @Override // defpackage.be3
    public void writeWithFilter(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        ez3 ez3Var;
        m85 m85Var;
        String str;
        ce3 ce3Var = this;
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        if (!ig2Var.n0(obj, type, j)) {
            ig2Var.E0();
        } else if (ig2Var.d) {
            d(ig2Var);
            ig2Var.E0();
        } else {
            ig2Var.E0();
            writeTypeInfo(ig2Var);
        }
        ig2$a ig2_a = ig2Var.a;
        boolean z = ((ig2_a.i() | j) & ig2$b.IgnoreNonFieldGetter.mask) != 0;
        bq bqVarD = ig2_a.d();
        if (bqVarD != null) {
            bqVarD.writeBefore(ig2Var, obj);
        }
        ez3 ez3VarO = ig2_a.o();
        if (ez3VarO == null) {
            ez3VarO = ce3Var.c;
        }
        ez3 ez3Var2 = ez3VarO;
        s33 s33VarK = ig2_a.k();
        s33 s33Var = ce3Var.e;
        if (s33VarK != null) {
            if (s33Var != null) {
                s33VarK = s33.b(s33Var, s33VarK);
            }
            s33Var = s33VarK;
        }
        ig2_a.e();
        m85 m85VarP = ig2_a.p();
        m85 m85Var2 = ce3Var.f;
        if (m85VarP != null) {
            if (m85Var2 != null) {
                m85VarP = m85.f(m85Var2, m85VarP);
            }
            m85Var2 = m85VarP;
        }
        qk0 qk0VarF = ig2_a.f();
        cz3 cz3VarN = ig2_a.n();
        if (cz3VarN == null) {
            cz3VarN = ce3Var.d;
        }
        cz3 cz3Var = cz3VarN;
        oi2 oi2VarJ = ig2_a.j();
        int i = 0;
        while (i < ce3Var.h.size()) {
            gm1 gm1Var = (gm1) ce3Var.h.get(i);
            Field field = gm1Var.i;
            if (z && gm1Var.j != null && (gm1Var.d & 4503599627370496L) == 0) {
                ez3Var = ez3Var2;
                s33Var = s33Var;
                m85Var = m85Var2;
            } else {
                String str2 = gm1Var.a;
                if ((ez3Var2 == null || ez3Var2.process(ig2Var, obj, str2)) && (oi2VarJ == null || (str = gm1Var.h) == null || str.isEmpty() || oi2VarJ.apply(str))) {
                    if (s33Var == null && cz3Var == null && qk0VarF == null && m85Var2 == null) {
                        gm1Var.l(ig2Var, obj);
                    } else {
                        try {
                            Object objA = gm1Var.a(obj);
                            if (objA != null || ig2Var.h0()) {
                                String strProcess = s33Var != null ? s33Var.process(obj, str2, objA) : str2;
                                if (cz3Var == null || cz3Var.apply(obj, str2, objA)) {
                                    boolean z2 = (strProcess == null || strProcess == str2) ? false : true;
                                    Object objApply = m85Var2 != null ? m85Var2.apply(obj, str2, objA) : objA;
                                    ez3Var = ez3Var2;
                                    if (qk0VarF != null) {
                                        objApply = qk0VarF.process(new hp(ce3Var.g, gm1Var.j, (field != null || gm1Var.j == null) ? field : xp.J(ce3Var.g, gm1Var.a), gm1Var.a, gm1Var.h, gm1Var.c, gm1Var.b, gm1Var.d, gm1Var.f), obj, strProcess, objApply);
                                    } else {
                                        s33Var = s33Var;
                                    }
                                    Object obj3 = objApply;
                                    if (obj3 != objA) {
                                        if (z2) {
                                            ig2Var.B1(strProcess);
                                            ig2Var.S0();
                                        } else {
                                            gm1Var.u(ig2Var);
                                        }
                                        if (obj3 == null) {
                                            ig2Var.G1();
                                        } else {
                                            m85Var = m85Var2;
                                            gm1Var.d(ig2Var, obj3.getClass()).write(ig2Var, obj3, obj2, type, j);
                                        }
                                    } else {
                                        m85Var = m85Var2;
                                        if (z2) {
                                            ig2Var.B1(strProcess);
                                            ig2Var.S0();
                                            if (objA == null) {
                                                gm1Var.d(ig2Var, gm1Var.c).write(ig2Var, null, obj2, type, j);
                                            } else {
                                                gm1Var.d(ig2Var, objA.getClass()).write(ig2Var, objA, obj2, type, j);
                                            }
                                        } else {
                                            gm1Var.l(ig2Var, obj);
                                        }
                                    }
                                }
                                m85Var = m85Var2;
                            }
                        } catch (Throwable th) {
                            ez3Var = ez3Var2;
                            s33Var = s33Var;
                            m85Var = m85Var2;
                            if ((ig2_a.i() & ig2$b.IgnoreErrorGetter.mask) == 0) {
                                throw th;
                            }
                        }
                    }
                    ez3Var = ez3Var2;
                    s33Var = s33Var;
                    m85Var = m85Var2;
                } else {
                    ez3Var = ez3Var2;
                    s33Var = s33Var;
                    m85Var = m85Var2;
                }
            }
            i++;
            m85Var2 = m85Var;
            ez3Var2 = ez3Var;
            s33Var = s33Var;
            ce3Var = this;
        }
        y3 y3VarC = ig2_a.c();
        if (y3VarC != null) {
            y3VarC.writeAfter(ig2Var, obj);
        }
        ig2Var.i();
    }
}
