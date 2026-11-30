package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l83$a implements y63 {
    public final /* synthetic */ l83 a;

    public l83$a(l83 l83Var) {
        this.a = l83Var;
    }

    public static /* synthetic */ void d(Annotation annotation, ip ipVar, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.equals("property")) {
                String str = (String) objInvoke;
                if (str.isEmpty()) {
                    return;
                }
                ipVar.a = str;
                ipVar.m |= xf2$d.SupportAutoType.mask;
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void e(l83$a l83_a, Annotation annotation, ip ipVar, Method method) {
        Class clsE;
        l83_a.getClass();
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (!name.equals("using") || (clsE = l83_a.E((Class) objInvoke)) == null) {
                return;
            }
            ipVar.w = clsE;
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void f(Annotation annotation, ip ipVar, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.equals("value")) {
                Object[] objArr = (Object[]) objInvoke;
                if (objArr.length != 0) {
                    ipVar.f = new Class[objArr.length];
                    ipVar.g = new String[objArr.length];
                    for (int i = 0; i < objArr.length; i++) {
                        xp.s0(ipVar, i, (Annotation) objArr[i]);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void g(l83$a l83_a, ip ipVar, Class cls, Method method) {
        l83.m(l83_a.a, ipVar, cls, method);
    }

    public static /* synthetic */ void h(l83$a l83_a, Annotation annotation, pi1 pi1Var, Method method) {
        Class clsE;
        Class clsE2;
        Class clsE3;
        l83_a.getClass();
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            int iHashCode = name.hashCode();
            if (iHashCode == 111582340) {
                if (!name.equals("using") || (clsE = l83_a.E((Class) objInvoke)) == null) {
                    return;
                }
                pi1Var.k = clsE;
                return;
            }
            if (iHashCode == 491860325) {
                if (!name.equals("keyUsing") || (clsE2 = l83_a.E((Class) objInvoke)) == null) {
                    return;
                }
                pi1Var.i = clsE2;
                return;
            }
            if (iHashCode == 2034063763 && name.equals("valueUsing") && (clsE3 = l83_a.E((Class) objInvoke)) != null) {
                pi1Var.i = clsE3;
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void i(Annotation annotation, pi1 pi1Var, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.equals("value")) {
                String[] strArr = (String[]) objInvoke;
                if (strArr.length != 0) {
                    pi1Var.g = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void j(Annotation annotation, pi1 pi1Var, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            int iHashCode = name.hashCode();
            if (iHashCode == -1423461020) {
                if (name.equals("access")) {
                    pi1Var.f = ((Enum) objInvoke).name().equals("READ_ONLY");
                }
            } else {
                if (iHashCode == -393139297) {
                    if (name.equals("required") && ((Boolean) objInvoke).booleanValue()) {
                        pi1Var.q = true;
                        return;
                    }
                    return;
                }
                if (iHashCode == 111972721 && name.equals("value")) {
                    String str = (String) objInvoke;
                    if (str.isEmpty()) {
                        return;
                    }
                    pi1Var.a = str;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void k(l83$a l83_a, String str, pi1 pi1Var, Class cls, String str2, String str3, Field field) {
        l83_a.getClass();
        if (field.getName().equals(str)) {
            int modifiers = field.getModifiers();
            if (!Modifier.isPublic(modifiers) && !Modifier.isStatic(modifiers)) {
                l83_a.getFieldInfo(pi1Var, cls, field);
            }
            pi1Var.e |= 4503599627370496L;
            return;
        }
        if (field.getName().equals(str2)) {
            int modifiers2 = field.getModifiers();
            if (!Modifier.isPublic(modifiers2) && !Modifier.isStatic(modifiers2)) {
                l83_a.getFieldInfo(pi1Var, cls, field);
            }
            pi1Var.e |= 4503599627370496L;
            return;
        }
        if (field.getName().equals(str3)) {
            int modifiers3 = field.getModifiers();
            if (!Modifier.isPublic(modifiers3) && !Modifier.isStatic(modifiers3)) {
                l83_a.getFieldInfo(pi1Var, cls, field);
            }
            pi1Var.e |= 4503599627370496L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x011d A[Catch: all -> 0x01fa, TryCatch #0 {all -> 0x01fa, blocks: (B:3:0x0008, B:7:0x001a, B:9:0x0022, B:11:0x0027, B:12:0x002e, B:14:0x0031, B:16:0x003f, B:19:0x0049, B:18:0x0045, B:20:0x0050, B:22:0x005a, B:24:0x0062, B:26:0x0067, B:28:0x006a, B:66:0x0113, B:68:0x011d, B:31:0x0074, B:33:0x007c, B:35:0x0081, B:36:0x008d, B:38:0x0095, B:40:0x009d, B:42:0x00a0, B:44:0x00a8, B:47:0x00b0, B:49:0x00b9, B:51:0x00cb, B:57:0x00f1, B:52:0x00d1, B:54:0x00db, B:56:0x00ef, B:58:0x00f4, B:60:0x00f8, B:62:0x0102, B:64:0x010b, B:70:0x0120, B:72:0x0128, B:74:0x012d, B:83:0x014b, B:85:0x0153, B:75:0x0130, B:77:0x0138, B:79:0x0140, B:81:0x0143, B:87:0x0156, B:89:0x015e, B:91:0x016a, B:93:0x016d, B:95:0x0175, B:97:0x017a, B:99:0x017d, B:101:0x0185, B:103:0x018e, B:105:0x0196, B:107:0x019b, B:108:0x01a5, B:120:0x01e5, B:110:0x01a9, B:112:0x01b1, B:113:0x01bb, B:115:0x01c3, B:116:0x01cd, B:118:0x01d5, B:119:0x01df, B:121:0x01e8, B:123:0x01f0, B:125:0x01f8), top: B:128:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0153 A[Catch: all -> 0x01fa, TryCatch #0 {all -> 0x01fa, blocks: (B:3:0x0008, B:7:0x001a, B:9:0x0022, B:11:0x0027, B:12:0x002e, B:14:0x0031, B:16:0x003f, B:19:0x0049, B:18:0x0045, B:20:0x0050, B:22:0x005a, B:24:0x0062, B:26:0x0067, B:28:0x006a, B:66:0x0113, B:68:0x011d, B:31:0x0074, B:33:0x007c, B:35:0x0081, B:36:0x008d, B:38:0x0095, B:40:0x009d, B:42:0x00a0, B:44:0x00a8, B:47:0x00b0, B:49:0x00b9, B:51:0x00cb, B:57:0x00f1, B:52:0x00d1, B:54:0x00db, B:56:0x00ef, B:58:0x00f4, B:60:0x00f8, B:62:0x0102, B:64:0x010b, B:70:0x0120, B:72:0x0128, B:74:0x012d, B:83:0x014b, B:85:0x0153, B:75:0x0130, B:77:0x0138, B:79:0x0140, B:81:0x0143, B:87:0x0156, B:89:0x015e, B:91:0x016a, B:93:0x016d, B:95:0x0175, B:97:0x017a, B:99:0x017d, B:101:0x0185, B:103:0x018e, B:105:0x0196, B:107:0x019b, B:108:0x01a5, B:120:0x01e5, B:110:0x01a9, B:112:0x01b1, B:113:0x01bb, B:115:0x01c3, B:116:0x01cd, B:118:0x01d5, B:119:0x01df, B:121:0x01e8, B:123:0x01f0, B:125:0x01f8), top: B:128:0x0008 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* synthetic */ void l(l83$a l83_a, Annotation annotation, ip ipVar, Method method) {
        String str;
        Class cls;
        Class cls2;
        l83_a.getClass();
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            int i = 0;
            switch (name.hashCode()) {
                case -1678076717:
                    if (name.equals("deserializer")) {
                        Class cls3 = (Class) objInvoke;
                        if (w63.class.isAssignableFrom(cls3)) {
                            ipVar.w = cls3;
                        }
                    }
                    break;
                case -1073807344:
                    if (name.equals("parseFeatures")) {
                        Enum[] enumArr = (Enum[]) objInvoke;
                        int length = enumArr.length;
                        while (i < length) {
                            String strName = enumArr[i].name();
                            switch (strName.hashCode()) {
                                case -1604251670:
                                    strName.equals("TrimStringFieldValue");
                                    break;
                                case -894003883:
                                    if (strName.equals("SupportArrayToBean")) {
                                        ipVar.m |= xf2$d.SupportArrayToBean.mask;
                                    }
                                    break;
                                case -200815016:
                                    if (strName.equals("SupportAutoType")) {
                                        ipVar.m |= xf2$d.SupportAutoType.mask;
                                    }
                                    break;
                                case 2005790178:
                                    if (strName.equals("InitStringFieldAsEmpty")) {
                                        ipVar.m |= xf2$d.InitStringFieldAsEmpty.mask;
                                    }
                                    break;
                            }
                            i++;
                        }
                    }
                    break;
                case -1052827512:
                    if (name.equals("naming")) {
                        ipVar.p = ((Enum) objInvoke).name();
                    }
                    break;
                case -1008770331:
                    if (name.equals("orders")) {
                        String[] strArr = (String[]) objInvoke;
                        if (strArr.length != 0) {
                            ipVar.r = strArr;
                        }
                    }
                    break;
                case -907987551:
                    if (name.equals("schema")) {
                        String strTrim = ((String) objInvoke).trim();
                        if (!strTrim.isEmpty()) {
                            ipVar.y = strTrim;
                        }
                    }
                    break;
                case -853109563:
                    if (!name.equals("typeKey")) {
                    }
                    str = (String) objInvoke;
                    if (!str.isEmpty()) {
                        ipVar.a = str;
                    }
                    break;
                case -676507419:
                    if (name.equals("typeName")) {
                        String str2 = (String) objInvoke;
                        if (!str2.isEmpty()) {
                            ipVar.b = str2;
                        }
                    }
                    break;
                case -618447321:
                    if (name.equals("seeAlsoDefault")) {
                        Class cls4 = (Class) objInvoke;
                        if (cls4 != Void.class) {
                            ipVar.h = cls4;
                        }
                        str = (String) objInvoke;
                        if (!str.isEmpty()) {
                            ipVar.a = str;
                        }
                    }
                    break;
                case -432515134:
                    if (!name.equals("autoTypeBeforeHandler")) {
                    }
                    cls2 = (Class) objInvoke;
                    if (xf2$a.class.isAssignableFrom(cls2)) {
                        ipVar.C = cls2;
                    }
                    break;
                case 230944667:
                    if (name.equals("builder") && (cls = (Class) objInvoke) != Void.TYPE && cls != Void.class) {
                        ipVar.c = cls;
                        Annotation[] annotationArrH = xp.H(cls);
                        int length2 = annotationArrH.length;
                        while (i < length2) {
                            Annotation annotation2 = annotationArrH[i];
                            Class<? extends Annotation> clsAnnotationType = annotation2.annotationType();
                            if (clsAnnotationType.getName().equals("com.alibaba.fastjson.annotation.JSONPOJOBuilder")) {
                                l83.k(l83_a.a, ipVar, cls, annotation2, clsAnnotationType);
                            } else {
                                xd2 xd2Var = (xd2) xp.E(cls, xd2.class);
                                if (xd2Var != null) {
                                    ipVar.d = xp.q(cls, xd2Var.buildMethod());
                                    String strWithPrefix = xd2Var.withPrefix();
                                    if (!strWithPrefix.isEmpty()) {
                                        ipVar.e = strWithPrefix;
                                    }
                                }
                            }
                            i++;
                        }
                        Method methodQ = ipVar.d;
                        if (methodQ == null) {
                            methodQ = xp.q(cls, "build");
                            ipVar.d = methodQ;
                        }
                        if (methodQ == null) {
                            ipVar.d = xp.q(cls, "create");
                        }
                        break;
                    }
                    break;
                case 1053501509:
                    if (name.equals("deserializeUsing")) {
                        Class cls5 = (Class) objInvoke;
                        if (w63.class.isAssignableFrom(cls5)) {
                            ipVar.w = cls5;
                        }
                    }
                    break;
                case 1401959644:
                    if (name.equals("deserializeFeatures")) {
                        xf2$d[] xf2_dArr = (xf2$d[]) objInvoke;
                        int length3 = xf2_dArr.length;
                        while (i < length3) {
                            ipVar.m |= xf2_dArr[i].mask;
                            i++;
                        }
                    }
                    break;
                case 1706529099:
                    if (name.equals("autoTypeCheckHandler")) {
                        cls2 = (Class) objInvoke;
                        if (xf2$a.class.isAssignableFrom(cls2)) {
                            ipVar.C = cls2;
                        }
                    }
                    break;
                case 1752415457:
                    if (name.equals("ignores")) {
                        String[] strArr2 = (String[]) objInvoke;
                        if (strArr2.length > 0) {
                            ipVar.q = strArr2;
                        }
                    }
                    break;
                case 1970571962:
                    if (name.equals("seeAlso")) {
                        Class[] clsArr = (Class[]) objInvoke;
                        if (clsArr.length != 0) {
                            ipVar.f = clsArr;
                            ipVar.g = new String[clsArr.length];
                            while (i < clsArr.length) {
                                Class cls6 = clsArr[i];
                                ip ipVar2 = new ip();
                                l83_a.C(ipVar2, cls6);
                                String simpleName = ipVar2.b;
                                if (simpleName == null || simpleName.isEmpty()) {
                                    simpleName = cls6.getSimpleName();
                                }
                                ipVar.g[i] = simpleName;
                                i++;
                            }
                            ipVar.m |= xf2$d.SupportAutoType.mask;
                        }
                    }
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* synthetic */ void m(Annotation annotation, pi1 pi1Var, Method method) {
        int iIntValue;
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            switch (name.hashCode()) {
                case -1268779017:
                    if (name.equals("format")) {
                        String str = (String) objInvoke;
                        if (!str.isEmpty()) {
                            String strTrim = str.trim();
                            if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
                                strTrim = strTrim.replaceAll("T", "'T'");
                            }
                            pi1Var.b = strTrim;
                        }
                    }
                    break;
                case -1206994319:
                    if (name.equals("ordinal") && (iIntValue = ((Integer) objInvoke).intValue()) != 0) {
                        pi1Var.d = iIntValue;
                        break;
                    }
                    break;
                case -1073807344:
                    if (name.equals("parseFeatures")) {
                        for (Enum r0 : (Enum[]) objInvoke) {
                            String strName = r0.name();
                            int iHashCode = strName.hashCode();
                            if (iHashCode != -894003883) {
                                if (iHashCode != -200815016) {
                                    if (iHashCode == 2005790178 && strName.equals("InitStringFieldAsEmpty")) {
                                        pi1Var.e |= xf2$d.InitStringFieldAsEmpty.mask;
                                    }
                                } else if (strName.equals("SupportAutoType")) {
                                    pi1Var.e |= xf2$d.SupportAutoType.mask;
                                }
                            } else if (strName.equals("SupportArrayToBean")) {
                                pi1Var.e |= xf2$d.SupportArrayToBean.mask;
                            }
                        }
                    }
                    break;
                case -659125328:
                    if (name.equals("defaultValue")) {
                        String str2 = (String) objInvoke;
                        if (!str2.isEmpty()) {
                            pi1Var.n = str2;
                        }
                    }
                    break;
                case -224599314:
                    if (name.equals("alternateNames")) {
                        String[] strArr = (String[]) objInvoke;
                        if (strArr.length != 0) {
                            if (pi1Var.g == null) {
                                pi1Var.g = strArr;
                            } else {
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                linkedHashSet.addAll(Arrays.asList(strArr));
                                linkedHashSet.addAll(Arrays.asList(pi1Var.g));
                                pi1Var.g = (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
                            }
                        }
                    }
                    break;
                case 3373707:
                    if (name.equals("name")) {
                        String str3 = (String) objInvoke;
                        if (!str3.isEmpty()) {
                            pi1Var.a = str3;
                        }
                    }
                    break;
                case 102727412:
                    if (name.equals("label")) {
                        String str4 = (String) objInvoke;
                        if (!str4.isEmpty()) {
                            pi1Var.c = str4;
                        }
                    }
                    break;
                case 1053501509:
                    if (name.equals("deserializeUsing")) {
                        Class cls = (Class) objInvoke;
                        if (w63.class.isAssignableFrom(cls)) {
                            pi1Var.k = cls;
                        }
                    }
                    break;
                case 1746983807:
                    if (name.equals("deserialize") && !((Boolean) objInvoke).booleanValue()) {
                        pi1Var.f = true;
                        break;
                    }
                    break;
                default:
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void n(Annotation annotation, ip ipVar, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.equals("typeName")) {
                String str = (String) objInvoke;
                if (str.isEmpty()) {
                    return;
                }
                ipVar.b = str;
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void o(l83$a l83_a, ip ipVar, Class cls, Method method) {
        l83.m(l83_a.a, ipVar, cls, method);
    }

    public static /* synthetic */ void p(l83$a l83_a, ip ipVar, Class cls, Constructor constructor) {
        l83.l(l83_a.a, ipVar, cls, constructor);
    }

    public static /* synthetic */ void q(l83$a l83_a, ip ipVar, Class cls, Constructor constructor) {
        l83.l(l83_a.a, ipVar, cls, constructor);
    }

    public final void A(ip ipVar, Annotation annotation) {
        xp.o(annotation.getClass(), new z73(annotation, ipVar));
    }

    public final void B(ip ipVar, Annotation annotation) {
        xp.o(annotation.getClass(), new j83(annotation, ipVar));
    }

    public final void C(ip ipVar, Class cls) {
        Class cls2 = (Class) this.a.a.e.get(cls);
        if (cls2 == null && cls.getName().equals("org.apache.commons.lang3.tuple.Triple")) {
            this.a.a.v(cls, oa.class);
            cls2 = oa.class;
        }
        if (cls2 != null && cls2 != cls) {
            ipVar.t = true;
            D(ipVar, xp.H(cls2));
        }
        D(ipVar, xp.H(cls));
    }

    public final void D(ip ipVar, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            xp.o(annotation.annotationType(), new b83(annotation, ipVar));
        }
    }

    public final Class E(Class cls) {
        if ("com.alibaba.fastjson2.adapter.jackson.databind.JsonDeserializer$None".equals(cls.getName()) || !w63.class.isAssignableFrom(cls)) {
            return null;
        }
        return cls;
    }

    @Override // defpackage.y63
    public void a(pi1 pi1Var, Class cls, Method method, int i, Parameter parameter) {
        Class cls2;
        Method method2;
        if (cls != null && (cls2 = (Class) this.a.a.e.get(cls)) != null && cls2 != cls) {
            try {
                method2 = cls2.getMethod(method.getName(), method.getParameterTypes());
            } catch (NoSuchMethodException unused) {
                method2 = null;
            }
            if (method2 != null) {
                u(pi1Var, xp.H(method2.getParameters()[i]));
            }
        }
        u(pi1Var, xp.H(parameter));
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[PHI: r9
  0x007b: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v4 java.lang.String) binds: [B:27:0x006e, B:29:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:0x010a  */
    /* JADX WARN: Code duplicated, block: B:66:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0110  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x011a  */
    /* JADX WARN: Code duplicated, block: B:70:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0120  */
    /* JADX WARN: Code duplicated, block: B:72:0x0124  */
    /* JADX WARN: Code duplicated, block: B:73:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x012a  */
    /* JADX WARN: Code duplicated, block: B:75:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0130  */
    /* JADX WARN: Code duplicated, block: B:77:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0136  */
    @Override // defpackage.y63
    public void b(pi1 pi1Var, Class cls, Method method) {
        String str;
        char cCharAt;
        char cCharAt2;
        boolean zL;
        String name;
        Method declaredMethod;
        Method methodT;
        String name2 = method.getName();
        String str2 = null;
        if (cls != null) {
            Class superclass = cls.getSuperclass();
            Method methodT2 = xp.T(superclass, method);
            if (methodT2 != null) {
                b(pi1Var, superclass, methodT2);
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (cls2 != Serializable.class && (methodT = xp.T(cls2, method)) != null) {
                    b(pi1Var, superclass, methodT);
                }
            }
            Class cls3 = (Class) this.a.a.e.get(cls);
            if (cls3 != null && cls3 != cls) {
                try {
                    declaredMethod = cls3.getDeclaredMethod(name2, method.getParameterTypes());
                } catch (Exception unused) {
                    declaredMethod = null;
                }
                if (declaredMethod != null) {
                    b(pi1Var, cls3, declaredMethod);
                }
            }
        }
        String strName = null;
        for (Annotation annotation : xp.H(method)) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            de2 de2Var = (de2) xp.D(annotation, de2.class);
            if (de2Var != null) {
                t(pi1Var, de2Var);
                strName = de2Var.name();
                if (de2Var != annotation) {
                    if (clsAnnotationType == yd2.class && ((yd2) annotation).value() == yd2$a.LAMBDA) {
                        pi1Var.e |= 18014398509481984L;
                    }
                    zL = ce2.l();
                    name = clsAnnotationType.getName();
                    if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonFormat")) {
                        if (zL) {
                            xp.p0(pi1Var, annotation);
                        }
                    } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonIgnore")) {
                        if (zL) {
                            xp.q0(pi1Var, annotation);
                        }
                    } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonProperty")) {
                        if (zL) {
                            z(pi1Var, annotation);
                        }
                    } else if (!name.equals("com.google.gson.annotations.SerializedName")) {
                        xp.m0(pi1Var, annotation);
                    } else if (name.equals("com.fasterxml.jackson.databind.annotation.JsonDeserialize")) {
                        if (zL) {
                            x(pi1Var, annotation);
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonFormat")) {
                        if (zL) {
                            xp.p0(pi1Var, annotation);
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                        if (zL) {
                            xp.q0(pi1Var, annotation);
                        }
                    } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.databind.annotation.JsonDeserialize")) {
                        if (zL) {
                            x(pi1Var, annotation);
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonAlias")) {
                        if (zL) {
                            w(pi1Var, annotation);
                        }
                    } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonAnySetter")) {
                        if (zL) {
                            pi1Var.e |= 562949953421312L;
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                        if (zL) {
                            z(pi1Var, annotation);
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonAnySetter")) {
                        if (zL) {
                            pi1Var.e |= 562949953421312L;
                        }
                    } else if (!name.equals("com.alibaba.fastjson.annotation.JSONField")) {
                        v(pi1Var, annotation);
                    } else if (!name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonAlias")) {
                        if (zL) {
                            w(pi1Var, annotation);
                        }
                    }
                }
            } else {
                if (clsAnnotationType == yd2.class) {
                    pi1Var.e |= 18014398509481984L;
                }
                zL = ce2.l();
                name = clsAnnotationType.getName();
                if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonFormat")) {
                    if (zL) {
                        xp.p0(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonIgnore")) {
                    if (zL) {
                        xp.q0(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonProperty")) {
                    if (zL) {
                        z(pi1Var, annotation);
                    }
                } else if (!name.equals("com.google.gson.annotations.SerializedName")) {
                    xp.m0(pi1Var, annotation);
                } else if (name.equals("com.fasterxml.jackson.databind.annotation.JsonDeserialize")) {
                    if (zL) {
                        x(pi1Var, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonFormat")) {
                    if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                        if (name.equals("com.alibaba.fastjson2.adapter.jackson.databind.annotation.JsonDeserialize")) {
                            if (name.equals("com.fasterxml.jackson.annotation.JsonAlias")) {
                                if (zL) {
                                    w(pi1Var, annotation);
                                }
                            } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonAnySetter")) {
                                if (zL) {
                                    pi1Var.e |= 562949953421312L;
                                }
                            } else if (name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                                if (name.equals("com.fasterxml.jackson.annotation.JsonAnySetter")) {
                                    if (!name.equals("com.alibaba.fastjson.annotation.JSONField")) {
                                        v(pi1Var, annotation);
                                    } else if (!name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonAlias")) {
                                        if (zL) {
                                            w(pi1Var, annotation);
                                        }
                                    }
                                } else if (zL) {
                                    pi1Var.e |= 562949953421312L;
                                }
                            } else if (zL) {
                                z(pi1Var, annotation);
                            }
                        } else if (zL) {
                            x(pi1Var, annotation);
                        }
                    } else if (zL) {
                        xp.q0(pi1Var, annotation);
                    }
                } else if (zL) {
                    xp.p0(pi1Var, annotation);
                }
            }
        }
        String strZ0 = name2.startsWith("set") ? xp.z0(name2, null) : xp.Y(name2, null);
        if (strZ0.length() <= 1 || (cCharAt = strZ0.charAt(0)) < 'A' || cCharAt > 'Z' || (cCharAt2 = strZ0.charAt(1)) < 'A' || cCharAt2 > 'Z' || !(strName == null || strName.isEmpty())) {
            str = null;
        } else {
            char[] charArray = strZ0.toCharArray();
            charArray[0] = (char) (charArray[0] + ' ');
            String str3 = new String(charArray);
            charArray[1] = (char) (charArray[1] + ' ');
            str2 = new String(charArray);
            str = str3;
        }
        xp.w(cls, new a83(this, strZ0, pi1Var, cls, str, str2));
        if (str != null && pi1Var.a == null && pi1Var.g == null) {
            pi1Var.g = new String[]{str, str2};
        }
    }

    @Override // defpackage.y63
    public void c(pi1 pi1Var, Class cls, Constructor constructor, int i, Parameter parameter) {
        Class cls2;
        Constructor declaredConstructor;
        Annotation[] annotationArrH = null;
        if (cls != null && (cls2 = (Class) this.a.a.e.get(cls)) != null && cls2 != cls) {
            try {
                declaredConstructor = cls2.getDeclaredConstructor(constructor.getParameterTypes());
            } catch (NoSuchMethodException unused) {
                declaredConstructor = null;
            }
            if (declaredConstructor != null) {
                u(pi1Var, xp.H(declaredConstructor.getParameters()[i]));
            }
        }
        if (Modifier.isStatic(constructor.getDeclaringClass().getModifiers())) {
            try {
                annotationArrH = xp.H(parameter);
            } catch (ArrayIndexOutOfBoundsException unused2) {
            }
        } else {
            Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
            if (parameterAnnotations.length != constructor.getParameterCount()) {
                i--;
            }
            if (i >= 0 && i < parameterAnnotations.length) {
                annotationArrH = parameterAnnotations[i];
            }
        }
        if (annotationArrH == null || annotationArrH.length <= 0) {
            return;
        }
        u(pi1Var, annotationArrH);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0107  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x010d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0113  */
    /* JADX WARN: Code duplicated, block: B:70:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0119  */
    /* JADX WARN: Code duplicated, block: B:72:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x011f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0125  */
    /* JADX WARN: Code duplicated, block: B:96:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0128 A[SYNTHETIC] */
    @Override // defpackage.y63
    public void getBeanInfo(ip ipVar, Class cls) {
        int i;
        Class cls2 = (Class) this.a.a.e.get(cls);
        if (cls2 == null && cls.getName().equals("org.apache.commons.lang3.tuple.Triple")) {
            this.a.a.v(cls, oa.class);
            cls2 = oa.class;
        }
        if (cls2 != null && cls2 != cls) {
            ipVar.t = true;
            r(ipVar, xp.H(cls2));
            xp.D0(cls2, new x73(this, ipVar, cls));
            xp.u(cls2, new c83(this, ipVar, cls));
        }
        Class superclass = cls.getSuperclass();
        Class cls3 = null;
        while (true) {
            i = 0;
            if (superclass == null || superclass == Object.class || superclass == Enum.class) {
                break;
            }
            ip ipVar2 = new ip();
            getBeanInfo(ipVar2, superclass);
            Class[] clsArr = ipVar2.f;
            if (clsArr != null) {
                int length = clsArr.length;
                while (true) {
                    if (i >= length) {
                        cls3 = superclass;
                        break;
                    } else if (clsArr[i] == cls) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
        if (cls3 != null) {
            getBeanInfo(ipVar, cls3);
        }
        Annotation[] annotationArrH = xp.H(cls);
        r(ipVar, annotationArrH);
        int length2 = annotationArrH.length;
        while (i < length2) {
            Annotation annotation = annotationArrH[i];
            boolean zL = ce2.l();
            String name = annotation.annotationType().getName();
            if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonFormat")) {
                if (zL) {
                    xp.o0(ipVar, annotation);
                }
            } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonTypeInfo")) {
                if (zL) {
                    B(ipVar, annotation);
                }
            } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonTypeName")) {
                if (zL) {
                    xp.t0(ipVar, annotation);
                }
            } else if (name.equals("com.fasterxml.jackson.annotation.JsonInclude")) {
                if (zL) {
                    xp.r0(ipVar, annotation);
                }
            } else if (name.equals("com.fasterxml.jackson.databind.annotation.JsonDeserialize")) {
                if (zL) {
                    y(ipVar, annotation);
                }
            } else if (name.equals("com.fasterxml.jackson.annotation.JsonFormat")) {
                if (zL) {
                    xp.o0(ipVar, annotation);
                }
            } else if (name.equals("com.fasterxml.jackson.annotation.JsonSubTypes")) {
                if (zL) {
                    A(ipVar, annotation);
                }
            } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.databind.annotation.JsonDeserialize")) {
                if (zL) {
                    y(ipVar, annotation);
                }
            } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeInfo")) {
                if (zL) {
                    B(ipVar, annotation);
                }
            } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeName")) {
                if (zL) {
                    xp.t0(ipVar, annotation);
                }
            } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonSubTypes")) {
                if (zL) {
                    A(ipVar, annotation);
                }
            } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonInclude")) {
                if (zL) {
                    xp.r0(ipVar, annotation);
                }
            } else if (name.equals("xx2")) {
                ipVar.u = true;
            } else if (name.equals("com.alibaba.fastjson.annotation.JSONType")) {
                s(ipVar, annotation);
            }
            i++;
        }
        xp.D0(cls, new d83(this, ipVar, cls));
        xp.u(cls, new e83(this, ipVar, cls));
        if (ipVar.i == null && (ipVar.m & xf2$d.FieldBased.mask) == 0 && ipVar.u) {
            xp.Q(cls, ipVar);
            ipVar.l = xp.R(cls);
        }
    }

    @Override // defpackage.y63
    public void getFieldInfo(pi1 pi1Var, Class cls, Field field) {
        Class cls2;
        Field declaredField;
        if (cls != null && (cls2 = (Class) this.a.a.e.get(cls)) != null && cls2 != cls) {
            try {
                declaredField = cls2.getDeclaredField(field.getName());
            } catch (Exception unused) {
                declaredField = null;
            }
            if (declaredField != null) {
                getFieldInfo(pi1Var, cls2, declaredField);
            }
        }
        u(pi1Var, xp.H(field));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final void r(ip ipVar, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            gg2 gg2Var = (gg2) xp.D(annotation, gg2.class);
            if (gg2Var != null) {
                s(ipVar, annotation);
                if (gg2Var != annotation) {
                    if (clsAnnotationType != yd2.class && ((yd2) annotation).value() == yd2$a.LAMBDA) {
                        ipVar.m |= 18014398509481984L;
                    }
                }
            } else if (clsAnnotationType != yd2.class) {
            }
        }
    }

    public void s(ip ipVar, Annotation annotation) {
        xp.o(annotation.getClass(), new y73(this, annotation, ipVar));
    }

    public final void t(pi1 pi1Var, de2 de2Var) {
        if (de2Var == null) {
            return;
        }
        String strName = de2Var.name();
        if (!strName.isEmpty()) {
            pi1Var.a = strName;
        }
        String str = de2Var.format();
        if (!str.isEmpty()) {
            String strTrim = str.trim();
            if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
                strTrim = strTrim.replaceAll("T", "'T'");
            }
            pi1Var.b = strTrim;
        }
        String strLabel = de2Var.label();
        if (!strLabel.isEmpty()) {
            pi1Var.c = strLabel.trim();
        }
        String strDefaultValue = de2Var.defaultValue();
        if (!strDefaultValue.isEmpty()) {
            pi1Var.n = strDefaultValue;
        }
        String strLocale = de2Var.locale();
        if (!strLocale.isEmpty()) {
            String[] strArrSplit = strLocale.split("_");
            if (strArrSplit.length == 2) {
                pi1Var.o = new Locale(strArrSplit[0], strArrSplit[1]);
            }
        }
        String[] strArrAlternateNames = de2Var.alternateNames();
        if (strArrAlternateNames.length != 0) {
            if (pi1Var.g == null) {
                pi1Var.g = strArrAlternateNames;
            } else {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.addAll(Arrays.asList(strArrAlternateNames));
                linkedHashSet.addAll(Arrays.asList(pi1Var.g));
                pi1Var.g = (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
            }
        }
        if (!pi1Var.f) {
            pi1Var.f = !de2Var.deserialize();
        }
        for (xf2$d xf2_d : de2Var.deserializeFeatures()) {
            pi1Var.e |= xf2_d.mask;
        }
        int iOrdinal = de2Var.ordinal();
        if (iOrdinal != 0) {
            pi1Var.d = iOrdinal;
        }
        if (de2Var.value()) {
            pi1Var.e |= 281474976710656L;
        }
        if (de2Var.unwrapped()) {
            pi1Var.e |= 562949953421312L;
        }
        if (de2Var.required()) {
            pi1Var.q = true;
        }
        String strTrim2 = de2Var.schema().trim();
        if (!strTrim2.isEmpty()) {
            pi1Var.p = strTrim2;
        }
        Class clsDeserializeUsing = de2Var.deserializeUsing();
        if (w63.class.isAssignableFrom(clsDeserializeUsing)) {
            pi1Var.k = clsDeserializeUsing;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public final void u(pi1 pi1Var, Annotation[] annotationArr) {
        boolean zL;
        String name;
        for (Annotation annotation : annotationArr) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            de2 de2Var = (de2) xp.D(annotation, de2.class);
            if (de2Var != null) {
                t(pi1Var, de2Var);
                if (de2Var != annotation) {
                    if (clsAnnotationType == yd2.class && ((yd2) annotation).value() == yd2$a.LAMBDA) {
                        pi1Var.e |= 18014398509481984L;
                    }
                    zL = ce2.l();
                    name = clsAnnotationType.getName();
                    if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonFormat")) {
                        if (zL) {
                            xp.p0(pi1Var, annotation);
                        }
                    } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonIgnore")) {
                        if (zL) {
                            xp.q0(pi1Var, annotation);
                        }
                    } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonProperty")) {
                        if (zL) {
                            z(pi1Var, annotation);
                        }
                    } else if (!name.equals("com.google.gson.annotations.SerializedName")) {
                        xp.m0(pi1Var, annotation);
                    } else if (name.equals("com.fasterxml.jackson.databind.annotation.JsonDeserialize")) {
                        if (zL) {
                            x(pi1Var, annotation);
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonFormat")) {
                        if (zL) {
                            xp.p0(pi1Var, annotation);
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                        if (zL) {
                            xp.q0(pi1Var, annotation);
                        }
                    } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.databind.annotation.JsonDeserialize")) {
                        if (zL) {
                            x(pi1Var, annotation);
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonAlias")) {
                        if (zL) {
                            w(pi1Var, annotation);
                        }
                    } else if (!name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonAnyGetter") || name.equals("com.fasterxml.jackson.annotation.JsonAnyGetter")) {
                        if (zL) {
                            pi1Var.e |= 562949953421312L;
                        }
                    } else if (name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                        if (zL) {
                            z(pi1Var, annotation);
                        }
                    } else if (name.equals("com.alibaba.fastjson.annotation.JSONField")) {
                        v(pi1Var, annotation);
                    } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonAlias")) {
                        if (zL) {
                            w(pi1Var, annotation);
                        }
                    }
                }
            } else {
                if (clsAnnotationType == yd2.class) {
                    pi1Var.e |= 18014398509481984L;
                }
                zL = ce2.l();
                name = clsAnnotationType.getName();
                if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonFormat")) {
                    if (zL) {
                        xp.p0(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonIgnore")) {
                    if (zL) {
                        xp.q0(pi1Var, annotation);
                    }
                } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonProperty")) {
                    if (zL) {
                        z(pi1Var, annotation);
                    }
                } else if (!name.equals("com.google.gson.annotations.SerializedName")) {
                    xp.m0(pi1Var, annotation);
                } else if (name.equals("com.fasterxml.jackson.databind.annotation.JsonDeserialize")) {
                    if (zL) {
                        x(pi1Var, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonFormat")) {
                    if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                        if (name.equals("com.alibaba.fastjson2.adapter.jackson.databind.annotation.JsonDeserialize")) {
                            if (name.equals("com.fasterxml.jackson.annotation.JsonAlias")) {
                                if (zL) {
                                    w(pi1Var, annotation);
                                }
                            } else if (name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonAnyGetter")) {
                                if (zL) {
                                    pi1Var.e |= 562949953421312L;
                                }
                            } else if (zL) {
                                pi1Var.e |= 562949953421312L;
                            }
                        } else if (zL) {
                            x(pi1Var, annotation);
                        }
                    } else if (zL) {
                        xp.q0(pi1Var, annotation);
                    }
                } else if (zL) {
                    xp.p0(pi1Var, annotation);
                }
            }
        }
    }

    public final void v(pi1 pi1Var, Annotation annotation) {
        xp.o(annotation.getClass(), new f83(annotation, pi1Var));
    }

    public final void w(pi1 pi1Var, Annotation annotation) {
        xp.o(annotation.getClass(), new h83(annotation, pi1Var));
    }

    public final void x(pi1 pi1Var, Annotation annotation) {
        if (ce2.l()) {
            xp.o(annotation.getClass(), new i83(this, annotation, pi1Var));
        }
    }

    public final void y(ip ipVar, Annotation annotation) {
        xp.o(annotation.getClass(), new k83(this, annotation, ipVar));
    }

    public final void z(pi1 pi1Var, Annotation annotation) {
        if (ce2.l()) {
            xp.o(annotation.getClass(), new g83(annotation, pi1Var));
        }
    }
}
