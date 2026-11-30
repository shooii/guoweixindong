package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class te3$b implements de3 {
    public final /* synthetic */ te3 a;

    public te3$b(te3 te3Var) {
        this.a = te3Var;
    }

    public static /* synthetic */ void c(ip ipVar, Annotation annotation, Method method) {
        xp.n0(ipVar, annotation, method);
    }

    public static /* synthetic */ void d(Annotation annotation, pi1 pi1Var, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            int iHashCode = name.hashCode();
            if (iHashCode == -1423461020) {
                if (name.equals("access")) {
                    pi1Var.f = ((Enum) objInvoke).name().equals("WRITE_ONLY");
                }
            } else if (iHashCode == 111972721 && name.equals("value")) {
                String str = (String) objInvoke;
                if (str.isEmpty()) {
                    return;
                }
                pi1Var.a = str;
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void e(Annotation annotation, ip ipVar, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.equals("property")) {
                String str = (String) objInvoke;
                if (str.isEmpty()) {
                    return;
                }
                ipVar.a = str;
                ipVar.n |= ig2$b.WriteClassName.mask;
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void f(Annotation annotation, ip ipVar, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.equals("value")) {
                String[] strArr = (String[]) objInvoke;
                if (strArr.length != 0) {
                    ipVar.q = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void g(te3$b te3_b, Annotation annotation, pi1 pi1Var, Method method) {
        Class clsX;
        Class clsX2;
        Class clsX3;
        te3_b.getClass();
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            int iHashCode = name.hashCode();
            if (iHashCode == 111582340) {
                if (!name.equals("using") || (clsX = te3_b.x((Class) objInvoke)) == null) {
                    return;
                }
                pi1Var.h = clsX;
                return;
            }
            if (iHashCode == 491860325) {
                if (!name.equals("keyUsing") || (clsX2 = te3_b.x((Class) objInvoke)) == null) {
                    return;
                }
                pi1Var.i = clsX2;
                return;
            }
            if (iHashCode == 2034063763 && name.equals("valueUsing") && (clsX3 = te3_b.x((Class) objInvoke)) != null) {
                pi1Var.j = clsX3;
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void h(Annotation annotation, ip ipVar, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.equals("value")) {
                String[] strArr = (String[]) objInvoke;
                if (strArr.length != 0) {
                    ipVar.r = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void i(te3$b te3_b, Annotation annotation, ip ipVar, Method method) {
        Class clsX;
        Class clsX2;
        te3_b.getClass();
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            int iHashCode = name.hashCode();
            if (iHashCode == 111582340) {
                if (!name.equals("using") || (clsX = te3_b.x((Class) objInvoke)) == null) {
                    return;
                }
                ipVar.v = clsX;
                return;
            }
            if (iHashCode == 491860325 && name.equals("keyUsing") && (clsX2 = te3_b.x((Class) objInvoke)) != null) {
                ipVar.v = clsX2;
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void j(Annotation annotation, ip ipVar, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.equals("value")) {
                Annotation[] annotationArr = (Annotation[]) objInvoke;
                if (annotationArr.length != 0) {
                    ipVar.f = new Class[annotationArr.length];
                    ipVar.g = new String[annotationArr.length];
                    for (int i = 0; i < annotationArr.length; i++) {
                        xp.s0(ipVar, i, annotationArr[i]);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* synthetic */ void k(te3$b te3_b, Annotation annotation, pi1 pi1Var, Method method) {
        int iIntValue;
        te3_b.getClass();
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            switch (name.hashCode()) {
                case -1371565692:
                    if (name.equals("serializeUsing")) {
                        Class cls = (Class) objInvoke;
                        if (be3.class.isAssignableFrom(cls)) {
                            pi1Var.h = cls;
                        }
                    }
                    break;
                case -1268779017:
                    if (name.equals("format")) {
                        te3_b.n(pi1Var, (String) objInvoke);
                    }
                    break;
                case -1206994319:
                    if (name.equals("ordinal") && (iIntValue = ((Integer) objInvoke).intValue()) != 0) {
                        pi1Var.d = iIntValue;
                        break;
                    }
                    break;
                case -987658292:
                    if (name.equals("unwrapped") && ((Boolean) objInvoke).booleanValue()) {
                        pi1Var.e |= 562949953421312L;
                        break;
                    }
                    break;
                case -940893828:
                    if (name.equals("serialzeFeatures")) {
                        te3_b.l(pi1Var, (Enum[]) objInvoke);
                    }
                    break;
                case -659125328:
                    if (name.equals("defaultValue")) {
                        String str = (String) objInvoke;
                        if (!str.isEmpty()) {
                            pi1Var.n = str;
                        }
                    }
                    break;
                case -573479200:
                    if (name.equals("serialize") && !((Boolean) objInvoke).booleanValue()) {
                        pi1Var.f = true;
                        break;
                    }
                    break;
                case 3373707:
                    if (name.equals("name")) {
                        String str2 = (String) objInvoke;
                        if (!str2.isEmpty()) {
                            pi1Var.a = str2;
                        }
                    }
                    break;
                case 12396273:
                    if (name.equals("jsonDirect") && ((Boolean) objInvoke).booleanValue()) {
                        pi1Var.e |= 1125899906842624L;
                        break;
                    }
                    break;
                case 102727412:
                    if (name.equals("label")) {
                        String str3 = (String) objInvoke;
                        if (!str3.isEmpty()) {
                            pi1Var.c = str3;
                        }
                    }
                    break;
                default:
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.de3
    public void a(ip ipVar, pi1 pi1Var, Class cls, Method method) {
        Field fieldN;
        Method declaredMethod;
        Class cls2 = (Class) this.a.a.c.get(cls);
        String name = method.getName();
        if (name.equals("getTargetSql") && cls != null && cls.getName().startsWith("com.baomidou.mybatisplus.")) {
            pi1Var.e |= ig2$b.IgnoreErrorGetter.mask;
        }
        if (cls2 != null && cls2 != cls) {
            try {
                declaredMethod = cls2.getDeclaredMethod(name, method.getParameterTypes());
            } catch (Exception unused) {
                declaredMethod = null;
            }
            if (declaredMethod != null) {
                a(ipVar, pi1Var, cls2, declaredMethod);
            }
        }
        if (((Class) this.a.a.c.get(method.getReturnType())) != null) {
            pi1Var.l = true;
        }
        Class cls3 = md2.s;
        if (cls3 != null && method.getAnnotation(cls3) != null) {
            pi1Var.f = true;
        }
        int i = 0;
        if (cls != null) {
            Class superclass = cls.getSuperclass();
            Method methodT = xp.T(superclass, method);
            boolean z = pi1Var.f;
            if (methodT != null) {
                a(ipVar, pi1Var, superclass, methodT);
                int modifiers = methodT.getModifiers();
                if (z != pi1Var.f && !Modifier.isAbstract(modifiers) && !methodT.equals(method)) {
                    pi1Var.f = z;
                }
            }
            for (Class<?> cls4 : cls.getInterfaces()) {
                Method methodT2 = xp.T(cls4, method);
                if (methodT2 != null) {
                    a(ipVar, pi1Var, superclass, methodT2);
                }
            }
        }
        o(pi1Var, xp.H(method));
        if (!cls.getName().startsWith("java.lang") && !xp.i0(cls) && (fieldN = xp.N(cls, method)) != null) {
            pi1Var.e |= 4503599627370496L;
            b(ipVar, pi1Var, cls, fieldN);
        }
        if (!ipVar.u || ipVar.i == null || ipVar.l == null) {
            return;
        }
        String strZ = xp.Z(method, null);
        while (true) {
            String[] strArr = ipVar.l;
            if (i >= strArr.length) {
                return;
            }
            if (strZ.equals(strArr[i])) {
                Annotation[][] parameterAnnotations = ipVar.i.getParameterAnnotations();
                if (i < parameterAnnotations.length) {
                    o(pi1Var, parameterAnnotations[i]);
                    return;
                }
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x010a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0112  */
    /* JADX WARN: Code duplicated, block: B:70:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0118  */
    /* JADX WARN: Code duplicated, block: B:73:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0122  */
    /* JADX WARN: Code duplicated, block: B:75:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0128  */
    /* JADX WARN: Code duplicated, block: B:77:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x012e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0134  */
    @Override // defpackage.de3
    public void b(ip ipVar, pi1 pi1Var, Class cls, Field field) {
        Class cls2;
        Field declaredField;
        de2 de2Var = null;
        if (cls != null && (cls2 = (Class) this.a.a.c.get(cls)) != null && cls2 != cls) {
            try {
                declaredField = cls2.getDeclaredField(field.getName());
            } catch (Exception unused) {
                declaredField = null;
            }
            if (declaredField != null) {
                b(ipVar, pi1Var, cls2, declaredField);
            }
        }
        if (((Class) this.a.a.c.get(field.getType())) != null) {
            pi1Var.l = true;
        }
        if (Modifier.isTransient(field.getModifiers())) {
            pi1Var.f = true;
        }
        for (Annotation annotation : xp.H(field)) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            if (de2Var != null || (de2Var = (de2) xp.D(annotation, de2.class)) != annotation) {
                String name = clsAnnotationType.getName();
                boolean zL = ce2.l();
                if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonValue")) {
                    if (zL) {
                        pi1Var.e |= 281474976710656L;
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonFormat")) {
                    if (zL) {
                        xp.p0(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonIgnore")) {
                    if (zL) {
                        xp.q0(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonProperty")) {
                    if (zL) {
                        r(pi1Var, annotation);
                    }
                } else if (name.equals("com.google.gson.annotations.SerializedName")) {
                    xp.m0(pi1Var, annotation);
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonInclude")) {
                    if (zL) {
                        xp.r0(ipVar, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.databind.annotation.JsonSerialize")) {
                    if (zL) {
                        u(pi1Var, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonFormat")) {
                    if (zL) {
                        xp.p0(pi1Var, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                    if (zL) {
                        xp.q0(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonRawValue")) {
                    if (zL) {
                        pi1Var.e = 1125899906842624L | pi1Var.e;
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.databind.annotation.JsonSerialize")) {
                    if (zL) {
                        u(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonAnyGetter")) {
                    if (zL) {
                        pi1Var.e |= 562949953421312L;
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonValue")) {
                    if (zL) {
                        pi1Var.e |= 281474976710656L;
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonAnyGetter")) {
                    if (zL) {
                        pi1Var.e |= 562949953421312L;
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                    if (zL) {
                        r(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson.annotation.JSONField")) {
                    p(pi1Var, annotation);
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonInclude")) {
                    if (zL) {
                        xp.r0(ipVar, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonRawValue")) {
                    if (zL) {
                        pi1Var.e = 1125899906842624L | pi1Var.e;
                    }
                }
            }
        }
        if (de2Var == null) {
            return;
        }
        m(pi1Var, de2Var);
        Class clsWriteUsing = de2Var.writeUsing();
        if (be3.class.isAssignableFrom(clsWriteUsing)) {
            pi1Var.h = clsWriteUsing;
        }
        Class clsSerializeUsing = de2Var.serializeUsing();
        if (be3.class.isAssignableFrom(clsSerializeUsing)) {
            pi1Var.h = clsSerializeUsing;
        }
        if (de2Var.jsonDirect()) {
            pi1Var.e |= 1125899906842624L;
        }
        if ((pi1Var.e & ig2$b.WriteNonStringValueAsString.mask) == 0 || String.class.equals(field.getType()) || pi1Var.h != null) {
            return;
        }
        pi1Var.h = sh3.class;
    }

    /* JADX WARN: Code duplicated, block: B:179:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x011d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0123  */
    /* JADX WARN: Code duplicated, block: B:79:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0129  */
    /* JADX WARN: Code duplicated, block: B:85:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x013b  */
    /* JADX WARN: Code duplicated, block: B:87:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0141  */
    /* JADX WARN: Code duplicated, block: B:89:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0147  */
    /* JADX WARN: Code duplicated, block: B:91:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x014d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0153  */
    @Override // defpackage.de3
    public void getBeanInfo(ip ipVar, Class cls) {
        Class cls2;
        Class superclass;
        String str;
        if (cls != null && (superclass = cls.getSuperclass()) != Object.class && superclass != null && superclass != Enum.class) {
            getBeanInfo(ipVar, superclass);
            if (ipVar.f != null && ipVar.g != null) {
                int i = 0;
                while (true) {
                    Class[] clsArr = ipVar.f;
                    if (i >= clsArr.length) {
                        break;
                    }
                    if (clsArr[i] == cls) {
                        String[] strArr = ipVar.g;
                        if (i < strArr.length && (str = strArr[i]) != null && str.length() != 0) {
                            ipVar.b = str;
                            break;
                        }
                    }
                    i++;
                }
            }
        }
        Annotation[] annotationArrH = xp.H(cls);
        gg2 gg2Var = null;
        int i2 = 0;
        Annotation annotation = null;
        while (i2 < annotationArrH.length) {
            Annotation annotation2 = annotationArrH[i2];
            Class<? extends Annotation> clsAnnotationType = annotation2.annotationType();
            gg2 gg2Var2 = (gg2) xp.D(annotation2, gg2.class);
            if (gg2Var2 != annotation2) {
                if (clsAnnotationType == yd2.class && ((yd2) annotation2).value() == yd2$a.LAMBDA) {
                    ipVar.n |= 18014398509481984L;
                }
                boolean zL = ce2.l();
                String name = clsAnnotationType.getName();
                if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonFormat")) {
                    if (zL) {
                        xp.o0(ipVar, annotation2);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonTypeInfo")) {
                    if (zL) {
                        w(ipVar, annotation2);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonTypeName")) {
                    if (zL) {
                        xp.t0(ipVar, annotation2);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonInclude")) {
                    if (zL) {
                        xp.r0(ipVar, annotation2);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonIgnoreProperties")) {
                    if (zL) {
                        q(ipVar, annotation2);
                    }
                } else if (name.equals("com.fasterxml.jackson.databind.annotation.JsonSerialize")) {
                    if (zL) {
                        t(ipVar, annotation2);
                        if (ipVar.v == null && Enum.class.isAssignableFrom(cls)) {
                            ipVar.o = true;
                        }
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonFormat")) {
                    if (zL) {
                        xp.o0(ipVar, annotation2);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonSubTypes")) {
                    if (zL) {
                        v(ipVar, annotation2);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonPropertyOrder")) {
                    if (zL) {
                        s(ipVar, annotation2);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.databind.annotation.JsonSerialize")) {
                    if (zL) {
                        t(ipVar, annotation2);
                        if (ipVar.v == null) {
                        }
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonPropertyOrder")) {
                    if (zL) {
                        s(ipVar, annotation2);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeInfo")) {
                    if (zL) {
                        w(ipVar, annotation2);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeName")) {
                    if (zL) {
                        xp.t0(ipVar, annotation2);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonSubTypes")) {
                    if (zL) {
                        v(ipVar, annotation2);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonIgnoreProperties")) {
                    if (zL) {
                        q(ipVar, annotation2);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonInclude")) {
                    if (zL) {
                        xp.r0(ipVar, annotation2);
                    }
                } else if (name.equals("xx2")) {
                    ipVar.u = true;
                    xp.Q(cls, ipVar);
                    ipVar.l = xp.R(cls);
                } else if (name.equals("com.alibaba.fastjson.annotation.JSONType")) {
                    annotation = annotation2;
                }
            }
            i2++;
            gg2Var = gg2Var2;
        }
        if (gg2Var == null && (cls2 = (Class) this.a.a.c.get(cls)) != null) {
            ipVar.t = true;
            Annotation[] annotationArrH2 = xp.H(cls2);
            int i3 = 0;
            while (i3 < annotationArrH2.length) {
                Annotation annotation3 = annotationArrH2[i3];
                Class<? extends Annotation> clsAnnotationType2 = annotation3.annotationType();
                gg2 gg2Var3 = (gg2) xp.D(annotation3, gg2.class);
                if (gg2Var3 != annotation3 && clsAnnotationType2.getName().equals("com.alibaba.fastjson.annotation.JSONType")) {
                    annotation = annotation3;
                }
                i3++;
                gg2Var = gg2Var3;
            }
        }
        if (gg2Var != null) {
            Class[] clsArrSeeAlso = gg2Var.seeAlso();
            if (clsArrSeeAlso.length != 0) {
                ipVar.f = clsArrSeeAlso;
            }
            String strTypeKey = gg2Var.typeKey();
            if (!strTypeKey.isEmpty()) {
                ipVar.a = strTypeKey;
            }
            String strTypeName = gg2Var.typeName();
            if (!strTypeName.isEmpty()) {
                ipVar.b = strTypeName;
            }
            for (ig2$b ig2_b : gg2Var.serializeFeatures()) {
                ipVar.n |= ig2_b.mask;
            }
            ipVar.p = gg2Var.naming().name();
            String[] strArrIgnores = gg2Var.ignores();
            if (strArrIgnores.length > 0) {
                ipVar.q = strArrIgnores;
            }
            String[] strArrIncludes = gg2Var.includes();
            if (strArrIncludes.length > 0) {
                ipVar.s = strArrIncludes;
            }
            String[] strArrOrders = gg2Var.orders();
            if (strArrOrders.length > 0) {
                ipVar.r = strArrOrders;
            }
            Class clsSerializer = gg2Var.serializer();
            if (be3.class.isAssignableFrom(clsSerializer)) {
                ipVar.v = clsSerializer;
            }
            Class[] clsArrSerializeFilters = gg2Var.serializeFilters();
            if (clsArrSerializeFilters.length != 0) {
                ipVar.x = clsArrSerializeFilters;
            }
            String str2 = gg2Var.format();
            if (!str2.isEmpty()) {
                ipVar.z = str2;
            }
            String strLocale = gg2Var.locale();
            if (!strLocale.isEmpty()) {
                String[] strArrSplit = strLocale.split("_");
                if (strArrSplit.length == 2) {
                    ipVar.A = new Locale(strArrSplit[0], strArrSplit[1]);
                }
            }
            if (!gg2Var.alphabetic()) {
                ipVar.B = false;
            }
            if (gg2Var.writeEnumAsJavaBean()) {
                ipVar.o = true;
            }
        } else if (annotation != null) {
            xp.o(annotation.annotationType(), new we3(ipVar, annotation));
        }
        Class[] clsArr2 = ipVar.f;
        if (clsArr2 == null || clsArr2.length == 0) {
            return;
        }
        String str3 = ipVar.b;
        if (str3 == null || str3.length() == 0) {
            for (Class cls3 : ipVar.f) {
                if (cls3 == cls) {
                    ipVar.b = cls.getSimpleName();
                    return;
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void l(pi1 pi1Var, Enum[] enumArr) {
        for (Enum r0 : enumArr) {
            String strName = r0.name();
            strName.getClass();
            byte b = -1;
            switch (strName.hashCode()) {
                case -1937516631:
                    if (strName.equals("WriteNullNumberAsZero")) {
                        b = 0;
                    }
                    break;
                case -1779797023:
                    if (strName.equals("IgnoreErrorGetter")) {
                        b = 1;
                    }
                    break;
                case -527123134:
                    if (strName.equals("UseISO8601DateFormat")) {
                        b = 2;
                    }
                    break;
                case -348914872:
                    if (strName.equals("WriteBigDecimalAsPlain")) {
                        b = 3;
                    }
                    break;
                case -335314544:
                    if (strName.equals("WriteEnumUsingToString")) {
                        b = 4;
                    }
                    break;
                case -211922948:
                    if (strName.equals("BrowserCompatible")) {
                        b = 5;
                    }
                    break;
                case -102443356:
                    if (strName.equals("WriteNullStringAsEmpty")) {
                        b = 6;
                    }
                    break;
                case -62964779:
                    if (strName.equals("NotWriteRootClassName")) {
                        b = 7;
                    }
                    break;
                case 1009181687:
                    if (strName.equals("WriteNullListAsEmpty")) {
                        b = 8;
                    }
                    break;
                case 1519175029:
                    if (strName.equals("WriteNonStringValueAsString")) {
                        b = 9;
                    }
                    break;
                case 1808123471:
                    if (strName.equals("WriteNullBooleanAsFalse")) {
                        b = 10;
                    }
                    break;
                case 1879776036:
                    if (strName.equals("WriteClassName")) {
                        b = Command.INFO_AUTO_ANSWER;
                    }
                    break;
                case 2049970061:
                    if (strName.equals("WriteMapNullValue")) {
                        b = 12;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    pi1Var.e |= ig2$b.WriteNullNumberAsZero.mask;
                    break;
                case 1:
                    pi1Var.e |= ig2$b.IgnoreErrorGetter.mask;
                    break;
                case 2:
                    pi1Var.b = "iso8601";
                    break;
                case 3:
                    pi1Var.e |= ig2$b.WriteBigDecimalAsPlain.mask;
                    break;
                case 4:
                    pi1Var.e |= ig2$b.WriteEnumUsingToString.mask;
                    break;
                case 5:
                    pi1Var.e |= ig2$b.BrowserCompatible.mask;
                    break;
                case 6:
                    pi1Var.e |= ig2$b.WriteNullStringAsEmpty.mask;
                    break;
                case 7:
                    pi1Var.e |= ig2$b.NotWriteRootClassName.mask;
                    break;
                case 8:
                    pi1Var.e |= ig2$b.WriteNullListAsEmpty.mask;
                    break;
                case 9:
                    pi1Var.e |= ig2$b.WriteNonStringValueAsString.mask;
                    break;
                case 10:
                    pi1Var.e |= ig2$b.WriteNullBooleanAsFalse.mask;
                    break;
                case 11:
                    pi1Var.e |= ig2$b.WriteClassName.mask;
                    break;
                case 12:
                    pi1Var.e |= ig2$b.WriteNulls.mask;
                    break;
            }
        }
    }

    public final void m(pi1 pi1Var, de2 de2Var) {
        String strName = de2Var.name();
        if (!strName.isEmpty()) {
            pi1Var.a = strName;
        }
        String strDefaultValue = de2Var.defaultValue();
        if (!strDefaultValue.isEmpty()) {
            pi1Var.n = strDefaultValue;
        }
        n(pi1Var, de2Var.format());
        String strLabel = de2Var.label();
        if (!strLabel.isEmpty()) {
            pi1Var.c = strLabel;
        }
        if (!pi1Var.f) {
            pi1Var.f = !de2Var.serialize();
        }
        if (de2Var.unwrapped()) {
            pi1Var.e |= 562949953421312L;
        }
        for (ig2$b ig2_b : de2Var.serializeFeatures()) {
            pi1Var.e |= ig2_b.mask;
        }
        int iOrdinal = de2Var.ordinal();
        if (iOrdinal != 0) {
            pi1Var.d = iOrdinal;
        }
        if (de2Var.value()) {
            pi1Var.e |= 281474976710656L;
        }
        if (de2Var.jsonDirect()) {
            pi1Var.e |= 1125899906842624L;
        }
        Class clsSerializeUsing = de2Var.serializeUsing();
        if (be3.class.isAssignableFrom(clsSerializeUsing)) {
            pi1Var.h = clsSerializeUsing;
        }
    }

    public final void n(pi1 pi1Var, String str) {
        if (str.isEmpty()) {
            return;
        }
        String strTrim = str.trim();
        if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
            strTrim = strTrim.replaceAll("T", "'T'");
        }
        if (strTrim.isEmpty()) {
            return;
        }
        pi1Var.b = strTrim;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00de  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7 A[SYNTHETIC] */
    public final void o(pi1 pi1Var, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            de2 de2Var = (de2) xp.D(annotation, de2.class);
            if (de2Var != null) {
                m(pi1Var, de2Var);
            } else {
                if (clsAnnotationType == yd2.class && ((yd2) annotation).value() == yd2$a.LAMBDA) {
                    pi1Var.e |= 18014398509481984L;
                }
                boolean zL = ce2.l();
                String name = clsAnnotationType.getName();
                if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonValue")) {
                    if (zL) {
                        pi1Var.e |= 281474976710656L;
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonFormat")) {
                    if (zL) {
                        xp.p0(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonIgnore")) {
                    if (zL) {
                        xp.q0(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonProperty")) {
                    if (zL) {
                        r(pi1Var, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.databind.annotation.JsonSerialize")) {
                    if (zL) {
                        u(pi1Var, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonFormat")) {
                    if (zL) {
                        xp.p0(pi1Var, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                    if (zL) {
                        xp.q0(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonRawValue")) {
                    if (zL) {
                        pi1Var.e |= 1125899906842624L;
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.databind.annotation.JsonSerialize")) {
                    if (zL) {
                        u(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonAnyGetter")) {
                    if (zL) {
                        pi1Var.e |= 562949953421312L;
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonValue")) {
                    if (zL) {
                        pi1Var.e |= 281474976710656L;
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonAnyGetter")) {
                    if (zL) {
                        pi1Var.e |= 562949953421312L;
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                    if (zL) {
                        r(pi1Var, annotation);
                    }
                } else if (name.equals("java.beans.Transient")) {
                    pi1Var.f = true;
                    pi1Var.m = true;
                } else if (name.equals("com.alibaba.fastjson.annotation.JSONField")) {
                    p(pi1Var, annotation);
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonRawValue")) {
                    if (zL) {
                        pi1Var.e |= 1125899906842624L;
                    }
                }
            }
        }
    }

    public final void p(pi1 pi1Var, Annotation annotation) {
        xp.o(annotation.getClass(), new ve3(this, annotation, pi1Var));
    }

    public final void q(ip ipVar, Annotation annotation) {
        xp.o(annotation.getClass(), new ze3(annotation, ipVar));
    }

    public final void r(pi1 pi1Var, Annotation annotation) {
        xp.o(annotation.getClass(), new xe3(annotation, pi1Var));
    }

    public final void s(ip ipVar, Annotation annotation) {
        xp.o(annotation.getClass(), new cf3(annotation, ipVar));
    }

    public final void t(ip ipVar, Annotation annotation) {
        xp.o(annotation.getClass(), new ye3(this, annotation, ipVar));
    }

    public final void u(pi1 pi1Var, Annotation annotation) {
        xp.o(annotation.getClass(), new ue3(this, annotation, pi1Var));
    }

    public final void v(ip ipVar, Annotation annotation) {
        xp.o(annotation.getClass(), new af3(annotation, ipVar));
    }

    public final void w(ip ipVar, Annotation annotation) {
        xp.o(annotation.getClass(), new bf3(annotation, ipVar));
    }

    public final Class x(Class cls) {
        if ("com.alibaba.fastjson2.adapter.jackson.databind.JsonSerializer$None".equals(cls.getName()) || !be3.class.isAssignableFrom(cls)) {
            return null;
        }
        return cls;
    }
}
