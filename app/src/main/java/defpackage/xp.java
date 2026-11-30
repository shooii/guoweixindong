package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.annotation.Inherited;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class xp {
    public static volatile Class g;
    public static volatile Method h;
    public static volatile Method i;
    public static volatile boolean k;
    public static volatile Constructor l;
    public static volatile Method m;
    public static volatile Method n;
    public static volatile Method o;
    public static volatile boolean p;
    public static final Type[] a = new Type[0];
    public static final ConcurrentMap b = new ConcurrentHashMap();
    public static final ConcurrentMap c = new ConcurrentHashMap();
    public static final ConcurrentMap d = new ConcurrentHashMap();
    public static final ConcurrentMap e = new ConcurrentHashMap();
    public static final ConcurrentMap f = new ConcurrentHashMap();
    public static final long[] j = {-9214723784238596577L, -9030616758866828325L, -8335274122997354104L, -6963030519018899258L, -4863137578837233966L, -3653547262287832698L, -2819277587813726773L, -2291619803571459675L, -1811306045128064037L, -864440709753525476L, 8731803887940231L, 1616814008855344660L, 2164749833121980361L, 3724195282986200606L, 3977020351318456359L, 4882459834864833642L, 7981148566008458638L, 8344106065386396833L};

    public static boolean A(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return z(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return A(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0147 A[LOOP:2: B:94:0x0133->B:100:0x0147, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:102:0x014c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0154  */
    /* JADX WARN: Code duplicated, block: B:109:0x0165 A[LOOP:3: B:103:0x0152->B:109:0x0165, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x0168  */
    /* JADX WARN: Code duplicated, block: B:113:0x016c  */
    /* JADX WARN: Code duplicated, block: B:126:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:81:0x010e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0112  */
    /* JADX WARN: Code duplicated, block: B:85:0x0118  */
    /* JADX WARN: Code duplicated, block: B:88:0x0122  */
    /* JADX WARN: Code duplicated, block: B:90:0x0125 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x0135  */
    /* JADX WARN: Code duplicated, block: B:99:0x0145  */
    public static void A0(Class cls, Class cls2, Consumer consumer) {
        boolean z;
        Annotation[] annotationArrH;
        int length;
        int i2;
        Annotation annotation;
        Method methodT;
        int i3;
        if (d0(cls)) {
            return;
        }
        ConcurrentMap concurrentMap = e;
        Method[] methodArrU = (Method[]) concurrentMap.get(cls);
        if (methodArrU == null) {
            methodArrU = U(cls);
            concurrentMap.putIfAbsent(cls, methodArrU);
        }
        for (Method method : methodArrU) {
            if (!Modifier.isStatic(method.getModifiers()) && method.getDeclaringClass() != Object.class) {
                String name = method.getName();
                name.getClass();
                boolean z2 = true;
                switch (name) {
                    case "toString":
                    case "equals":
                    case "hashCode":
                        break;
                    default:
                        int parameterCount = method.getParameterCount();
                        if (parameterCount == 0) {
                            if (name.length() > 3 && name.startsWith("get")) {
                                Class<?> returnType = method.getReturnType();
                                if (returnType == AtomicInteger.class || returnType == AtomicLong.class || returnType == AtomicBoolean.class || returnType == AtomicIntegerArray.class || returnType == AtomicLongArray.class || returnType == AtomicReference.class || Collection.class.isAssignableFrom(returnType) || Map.class.isAssignableFrom(returnType)) {
                                    consumer.accept(method);
                                } else if (parameterCount != 2) {
                                    if (parameterCount == 1) {
                                        if (name.length() > 3) {
                                            z = false;
                                        } else {
                                            z = false;
                                        }
                                        if (!z) {
                                            while (i3 < r6) {
                                                if (annotation.annotationType() == de2.class) {
                                                    if (!((de2) annotation).unwrapped()) {
                                                        z = true;
                                                    }
                                                }
                                            }
                                        }
                                        if (z) {
                                            annotationArrH = H(method);
                                            length = annotationArrH.length;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 < length) {
                                                    annotation = annotationArrH[i2];
                                                    if (annotation.annotationType() != de2.class) {
                                                        i2++;
                                                    } else if (((de2) annotation).unwrapped()) {
                                                    }
                                                }
                                                z2 = z;
                                            }
                                        } else {
                                            z2 = z;
                                        }
                                        if (z2) {
                                            consumer.accept(method);
                                        }
                                    }
                                } else if (parameterCount == 1) {
                                    if (name.length() > 3) {
                                        z = false;
                                    } else {
                                        z = false;
                                    }
                                    if (!z) {
                                        for (Annotation annotation2 : H(methodT)) {
                                            if (annotation2.annotationType() == de2.class) {
                                                if (!((de2) annotation2).unwrapped()) {
                                                    z = true;
                                                }
                                            }
                                        }
                                    }
                                    if (z) {
                                        z2 = z;
                                    } else {
                                        annotationArrH = H(method);
                                        length = annotationArrH.length;
                                        i2 = 0;
                                        while (true) {
                                            if (i2 < length) {
                                                annotation = annotationArrH[i2];
                                                if (annotation.annotationType() != de2.class) {
                                                    i2++;
                                                } else if (((de2) annotation).unwrapped()) {
                                                }
                                            }
                                            z2 = z;
                                        }
                                    }
                                    if (z2) {
                                        consumer.accept(method);
                                    }
                                }
                            }
                            break;
                        } else {
                            if (parameterCount != 2 && method.getReturnType() == Void.TYPE && method.getParameterTypes()[0] == String.class) {
                                Annotation[] annotationArrH2 = H(method);
                                int length2 = annotationArrH2.length;
                                int i4 = 0;
                                boolean z3 = false;
                                while (true) {
                                    if (i4 < length2) {
                                        Annotation annotation3 = annotationArrH2[i4];
                                        Class<? extends Annotation> clsAnnotationType = annotation3.annotationType();
                                        de2 de2Var = (de2) D(annotation3, de2.class);
                                        if (de2Var == null) {
                                            String name2 = clsAnnotationType.getName();
                                            if ((name2.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonAnySetter") || name2.equals("com.fasterxml.jackson.annotation.JsonAnySetter")) && ce2.l()) {
                                                z3 = true;
                                            }
                                        } else if (de2Var.unwrapped()) {
                                        }
                                        i4++;
                                    } else {
                                        z2 = z3;
                                    }
                                }
                                if (z2) {
                                    consumer.accept(method);
                                }
                            } else if (parameterCount == 1) {
                                if (name.length() > 3 || !name.startsWith("set")) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (!z && cls2 != null && (methodT = T(cls2, method)) != null) {
                                    while (i3 < r6) {
                                        if (annotation2.annotationType() == de2.class) {
                                            if (!((de2) annotation2).unwrapped()) {
                                                z = true;
                                            }
                                        }
                                    }
                                }
                                if (z) {
                                    annotationArrH = H(method);
                                    length = annotationArrH.length;
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < length) {
                                            annotation = annotationArrH[i2];
                                            if (annotation.annotationType() != de2.class) {
                                                i2++;
                                            } else if (((de2) annotation).unwrapped()) {
                                            }
                                        }
                                        z2 = z;
                                    }
                                } else {
                                    z2 = z;
                                }
                                if (z2) {
                                    consumer.accept(method);
                                }
                            }
                            break;
                        }
                        break;
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String B(String str, String str2) {
        char cCharAt;
        char cCharAt2;
        if (str2 == null) {
            str2 = "CamelCase";
        }
        if (str == null || str.isEmpty()) {
            return str;
        }
        byte b2 = -1;
        switch (str2.hashCode()) {
            case -2068429102:
                if (str2.equals("UpperCase")) {
                    b2 = 0;
                }
                break;
            case -1863045342:
                if (str2.equals("UpperCaseWithDots")) {
                    b2 = 1;
                }
                break;
            case -1112704575:
                if (str2.equals("NeverUseThisValueExceptDefaultValue")) {
                    b2 = 2;
                }
                break;
            case -46641534:
                if (str2.equals("LowerCaseWithUnderScores")) {
                    b2 = 3;
                }
                break;
            case 246111473:
                if (str2.equals("NoChange")) {
                    b2 = 4;
                }
                break;
            case 572594479:
                if (str2.equals("UpperCamelCaseWithUnderScores")) {
                    b2 = 5;
                }
                break;
            case 601822360:
                if (str2.equals("UpperCaseWithDashes")) {
                    b2 = 6;
                }
                break;
            case 928600554:
                if (str2.equals("UpperCamelCaseWithDashes")) {
                    b2 = 7;
                }
                break;
            case 975280372:
                if (str2.equals("UpperCamelCaseWithDots")) {
                    b2 = 8;
                }
                break;
            case 1315531521:
                if (str2.equals("LowerCaseWithDots")) {
                    b2 = 9;
                }
                break;
            case 1336502620:
                if (str2.equals("PascalCase")) {
                    b2 = 10;
                }
                break;
            case 1371349591:
                if (str2.equals("UpperCamelCaseWithSpaces")) {
                    b2 = Command.INFO_AUTO_ANSWER;
                }
                break;
            case 1460726553:
                if (str2.equals("KebabCase")) {
                    b2 = 12;
                }
                break;
            case 1488507313:
                if (str2.equals("LowerCase")) {
                    b2 = Command.INFO_IS_TWS;
                }
                break;
            case 1492440247:
                if (str2.equals("LowerCaseWithDashes")) {
                    b2 = 14;
                }
                break;
            case 1655544038:
                if (str2.equals("CamelCase")) {
                    b2 = 15;
                }
                break;
            case 1839922637:
                if (str2.equals("CamelCase1x")) {
                    b2 = Command.INFO_FW_CHECKSUM;
                }
                break;
            case 1976554305:
                if (str2.equals("UpperCaseWithUnderScores")) {
                    b2 = 17;
                }
                break;
            case 2087942256:
                if (str2.equals("SnakeCase")) {
                    b2 = 18;
                }
                break;
        }
        switch (b2) {
            case 0:
                return str.toUpperCase();
            case 1:
                return y(str, 0, true);
            case 2:
            case 4:
            case 15:
                char cCharAt3 = str.charAt(0);
                char cCharAt4 = str.length() > 1 ? str.charAt(1) : (char) 0;
                if (cCharAt3 >= 'A' && cCharAt3 <= 'Z' && str.length() > 1 && (cCharAt4 < 'A' || cCharAt4 > 'Z')) {
                    char[] charArray = str.toCharArray();
                    charArray[0] = (char) (cCharAt3 + ' ');
                    return new String(charArray);
                }
                return str;
            case 3:
                return H0(str, 0, false);
            case 5:
                return I0(str, 0, '_');
            case 6:
                return v(str, 0, true);
            case 7:
                return I0(str, 0, '-');
            case 8:
                return I0(str, 0, '.');
            case 9:
                return y(str, 0, false);
            case 10:
                char cCharAt5 = str.charAt(0);
                if (cCharAt5 >= 'a' && cCharAt5 <= 'z' && str.length() > 1 && (cCharAt2 = str.charAt(1)) >= 'a' && cCharAt2 <= 'z') {
                    char[] charArray2 = str.toCharArray();
                    charArray2[0] = (char) (cCharAt5 - ' ');
                    return new String(charArray2);
                }
                if (cCharAt5 == '_' && str.length() > 1 && (cCharAt = str.charAt(1)) >= 'a' && cCharAt <= 'z') {
                    char[] charArray3 = str.toCharArray();
                    charArray3[1] = (char) (cCharAt - ' ');
                    return new String(charArray3);
                }
                return str;
            case 11:
                return I0(str, 0, ' ');
            case 12:
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char cCharAt6 = str.charAt(i2);
                    if (cCharAt6 < 'A' || cCharAt6 > 'Z') {
                        sb.append(cCharAt6);
                    } else {
                        char c2 = (char) (cCharAt6 + ' ');
                        if (i2 > 0) {
                            sb.append('-');
                        }
                        sb.append(c2);
                    }
                }
                return sb.toString();
            case 13:
                return str.toLowerCase();
            case 14:
                return v(str, 0, false);
            case 16:
                char cCharAt7 = str.charAt(0);
                if (cCharAt7 >= 'A' && cCharAt7 <= 'Z' && str.length() > 1) {
                    char[] charArray4 = str.toCharArray();
                    charArray4[0] = (char) (cCharAt7 + ' ');
                    return new String(charArray4);
                }
                return str;
            case 17:
                return H0(str, 0, true);
            case 18:
                return C0(str, 0);
            default:
                he2.a("TODO : ".concat(str2));
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    public static void B0(Class cls, boolean z, Consumer consumer) {
        if (d0(cls)) {
            return;
        }
        ConcurrentMap concurrentMap = e;
        Method[] methodArrU = (Method[]) concurrentMap.get(cls);
        if (methodArrU == null) {
            methodArrU = U(cls);
            concurrentMap.putIfAbsent(cls, methodArrU);
        }
        for (Method method : methodArrU) {
            int parameterCount = method.getParameterCount();
            if (parameterCount == 0) {
                String name = method.getName();
                if (!z || (name.length() > 3 && name.startsWith("get"))) {
                    Class<?> returnType = method.getReturnType();
                    if (returnType == AtomicInteger.class || returnType == AtomicLong.class || returnType == AtomicBoolean.class || returnType == AtomicIntegerArray.class || returnType == AtomicLongArray.class || Collection.class.isAssignableFrom(returnType)) {
                        consumer.accept(method);
                    } else if (parameterCount == 1 && !Modifier.isStatic(method.getModifiers())) {
                        String name2 = method.getName();
                        int length = name2.length();
                        if (z || (length > 3 && name2.startsWith("set"))) {
                            consumer.accept(method);
                        }
                    }
                }
            } else if (parameterCount == 1) {
                String name3 = method.getName();
                int length2 = name3.length();
                if (z) {
                    consumer.accept(method);
                } else {
                    consumer.accept(method);
                }
            }
        }
    }

    public static void C(Class cls, Consumer consumer) {
        if (c55.w(cls)) {
            C(cls.getSuperclass(), consumer);
            return;
        }
        ConcurrentMap concurrentMap = b;
        Field[] fields = (Field[]) concurrentMap.get(cls);
        if (fields == null) {
            fields = cls.getFields();
            concurrentMap.putIfAbsent(cls, fields);
        }
        boolean zIsAssignableFrom = Enum.class.isAssignableFrom(cls);
        for (Field field : fields) {
            if (!Modifier.isStatic(field.getModifiers()) || zIsAssignableFrom) {
                consumer.accept(field);
            }
        }
    }

    public static String C0(String str, int i2) {
        int i3;
        int length = str.length();
        char[] cArr = (char[]) c55.S.getAndSet(c55.R, null);
        if (cArr == null) {
            cArr = new char[128];
        }
        int i4 = 0;
        for (int i5 = i2; i5 < length; i5++) {
            try {
                char cCharAt = str.charAt(i5);
                if (cCharAt < 'A' || cCharAt > 'Z') {
                    i3 = i4 + 1;
                    cArr[i4] = cCharAt;
                } else {
                    char c2 = (char) (cCharAt + ' ');
                    if (i5 > i2) {
                        cArr[i4] = '_';
                        i4++;
                    }
                    i3 = i4 + 1;
                    cArr[i4] = c2;
                }
                i4 = i3;
            } catch (Throwable th) {
                c55.S.set(c55.R, cArr);
                throw th;
            }
        }
        String str2 = new String(cArr, 0, i4);
        c55.S.set(c55.R, cArr);
        return str2;
    }

    public static Annotation D(Annotation annotation, Class cls) {
        if (annotation == null) {
            lj5.a("annotation must not be null");
            return null;
        }
        if (cls != null) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            return clsAnnotationType == cls ? annotation : F(clsAnnotationType, cls, cls.isAnnotationPresent(Inherited.class), new HashSet());
        }
        lj5.a("annotationType must not be null");
        return null;
    }

    public static void D0(Class cls, Consumer consumer) {
        ConcurrentMap concurrentMap = e;
        Method[] methodArrU = (Method[]) concurrentMap.get(cls);
        if (methodArrU == null) {
            methodArrU = U(cls);
            concurrentMap.putIfAbsent(cls, methodArrU);
        }
        for (Method method : methodArrU) {
            if (Modifier.isStatic(method.getModifiers())) {
                consumer.accept(method);
            }
        }
    }

    public static Annotation E(AnnotatedElement annotatedElement, Class cls) {
        if (cls != null) {
            return F(annotatedElement, cls, cls.isAnnotationPresent(Inherited.class), new HashSet());
        }
        lj5.a("annotationType must not be null");
        return null;
    }

    public static WildcardType E0(Type type) {
        return new xp$c(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, a);
    }

    public static Annotation F(AnnotatedElement annotatedElement, Class cls, boolean z, Set set) {
        Class superclass;
        Annotation annotationF;
        Annotation annotationF2;
        if (annotatedElement == null || cls == null) {
            return null;
        }
        Annotation declaredAnnotation = annotatedElement.getDeclaredAnnotation(cls);
        if (declaredAnnotation != null) {
            return declaredAnnotation;
        }
        Annotation annotationG = G(cls, annotatedElement.getDeclaredAnnotations(), z, set);
        if (annotationG != null) {
            return annotationG;
        }
        if (annotatedElement instanceof Class) {
            Class cls2 = (Class) annotatedElement;
            for (Class<?> cls3 : cls2.getInterfaces()) {
                if (cls3 != Annotation.class && (annotationF2 = F(cls3, cls, z, set)) != null) {
                    return annotationF2;
                }
            }
            if (z && (superclass = cls2.getSuperclass()) != null && superclass != Object.class && (annotationF = F(superclass, cls, true, set)) != null) {
                return annotationF;
            }
        }
        return G(cls, H(annotatedElement), z, set);
    }

    public static WildcardType F0(Type type) {
        return new xp$c(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    public static Annotation G(Class cls, Annotation[] annotationArr, boolean z, Set set) {
        Annotation annotationF;
        for (Annotation annotation : annotationArr) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            String name = clsAnnotationType.getName();
            if (!name.startsWith("java.lang.annotation") && !name.startsWith("kotlin.") && set.add(annotation) && (annotationF = F(clsAnnotationType, cls, z, set)) != null) {
                return annotationF;
            }
        }
        return null;
    }

    public static String G0(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static Annotation[] H(AnnotatedElement annotatedElement) {
        try {
            return annotatedElement.getDeclaredAnnotations();
        } catch (Throwable unused) {
            return new Annotation[0];
        }
    }

    public static String H0(String str, int i2, boolean z) {
        int i3;
        int length = str.length();
        char[] cArr = (char[]) c55.S.getAndSet(c55.R, null);
        if (cArr == null) {
            cArr = new char[128];
        }
        int i4 = 0;
        for (int i5 = i2; i5 < length; i5++) {
            try {
                char cCharAt = str.charAt(i5);
                if (z) {
                    if (cCharAt < 'A' || cCharAt > 'Z') {
                        if (cCharAt >= 'a' && cCharAt <= 'z') {
                            cCharAt = (char) (cCharAt - ' ');
                        }
                    } else if (i5 > i2) {
                        cArr[i4] = '_';
                        i4++;
                    }
                    i3 = i4 + 1;
                    cArr[i4] = cCharAt;
                } else if (cCharAt < 'A' || cCharAt > 'Z') {
                    i3 = i4 + 1;
                    cArr[i4] = cCharAt;
                } else {
                    if (i5 > i2) {
                        cArr[i4] = '_';
                        i4++;
                    }
                    i3 = i4 + 1;
                    cArr[i4] = (char) (cCharAt + ' ');
                }
                i4 = i3;
            } catch (Throwable th) {
                c55.S.set(c55.R, cArr);
                throw th;
            }
        }
        String str2 = new String(cArr, 0, i4);
        c55.S.set(c55.R, cArr);
        return str2;
    }

    public static Constructor[] I(Class cls) {
        ConcurrentMap concurrentMap = f;
        Constructor[] constructorArr = (Constructor[]) concurrentMap.get(cls);
        if (constructorArr != null) {
            return constructorArr;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        concurrentMap.putIfAbsent(cls, declaredConstructors);
        return declaredConstructors;
    }

    public static String I0(String str, int i2, char c2) {
        int i3;
        int i4;
        char cCharAt;
        char cCharAt2;
        int i5;
        char cCharAt3;
        int i6;
        char cCharAt4;
        int i7;
        char cCharAt5;
        int length = str.length();
        char[] cArr = (char[]) c55.S.getAndSet(c55.R, null);
        if (cArr == null) {
            cArr = new char[128];
        }
        int i8 = i2;
        int i9 = 0;
        while (i8 < length) {
            try {
                char cCharAt6 = str.charAt(i8);
                if (i8 == i2) {
                    if (cCharAt6 >= 'a' && cCharAt6 <= 'z' && (i7 = i8 + 1) < length && (cCharAt5 = str.charAt(i7)) >= 'a' && cCharAt5 <= 'z') {
                        i3 = i9 + 1;
                        cArr[i9] = (char) (cCharAt6 - ' ');
                    } else if (cCharAt6 != '_' || (i6 = i8 + 1) >= length || (cCharAt4 = str.charAt(i6)) < 'a' || cCharAt4 > 'z') {
                        i3 = i9 + 1;
                        cArr[i9] = cCharAt6;
                    } else {
                        cArr[i9] = cCharAt6;
                        cArr[i9 + 1] = (char) (cCharAt4 - ' ');
                        i9 += 2;
                        i8 = i6;
                    }
                    i9 = i3;
                } else {
                    if (cCharAt6 >= 'A' && cCharAt6 <= 'Z' && (i5 = i8 + 1) < length && ((cCharAt3 = str.charAt(i5)) < 'A' || cCharAt3 > 'Z')) {
                        if (i8 > i2) {
                            cArr[i9] = c2;
                            i9++;
                        }
                        i3 = i9 + 1;
                        cArr[i9] = cCharAt6;
                    } else if (cCharAt6 < 'A' || cCharAt6 > 'Z' || i8 <= i2 || (i4 = i8 + 1) >= length || (cCharAt = str.charAt(i4)) < 'A' || cCharAt > 'Z' || (cCharAt2 = str.charAt(i8 - 1)) < 'a' || cCharAt2 > 'z') {
                        i3 = i9 + 1;
                        cArr[i9] = cCharAt6;
                    } else {
                        int i10 = i9 + 1;
                        cArr[i9] = c2;
                        i9 += 2;
                        cArr[i10] = cCharAt6;
                    }
                    i9 = i3;
                }
                i8++;
            } catch (Throwable th) {
                c55.S.set(c55.R, cArr);
                throw th;
            }
        }
        String str2 = new String(cArr, 0, i9);
        c55.S.set(c55.R, cArr);
        return str2;
    }

    public static Field J(Class cls, String str) {
        ConcurrentMap concurrentMap = c;
        Map map = (Map) concurrentMap.get(cls);
        if (map == null) {
            HashMap map2 = new HashMap();
            w(cls, new rp(map2));
            concurrentMap.putIfAbsent(cls, map2);
            map = (Map) concurrentMap.get(cls);
        }
        return (Field) map.get(str);
    }

    public static Constructor K(Class cls, boolean z) {
        Class<?> declaringClass;
        if (cls == StackTraceElement.class && md2.c >= 9) {
            return null;
        }
        ConcurrentMap concurrentMap = f;
        Constructor<?>[] declaredConstructors = (Constructor[]) concurrentMap.get(cls);
        if (declaredConstructors == null) {
            declaredConstructors = cls.getDeclaredConstructors();
            concurrentMap.putIfAbsent(cls, declaredConstructors);
        }
        for (Constructor<?> constructor : declaredConstructors) {
            if (constructor.getParameterCount() == 0) {
                return constructor;
            }
        }
        if (z && (declaringClass = cls.getDeclaringClass()) != null) {
            for (Constructor<?> constructor2 : declaredConstructors) {
                if (constructor2.getParameterCount() == 1 && declaringClass.equals(constructor2.getParameterTypes()[0])) {
                    return constructor2;
                }
            }
        }
        return null;
    }

    public static String[] L(Class cls) {
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        int length = enumArr.length;
        String[] strArr = new String[length];
        C(cls, new wp(enumArr, strArr));
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (strArr[i3] == null) {
                i2++;
            }
        }
        if (i2 == length) {
            return null;
        }
        return strArr;
    }

    public static Member M(Class cls, e63 e63Var) {
        boolean z;
        Class<?> declaringClass;
        Field fieldJ;
        if (cls == null) {
            return null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        ConcurrentMap concurrentMap = e;
        Method[] methods = (Method[]) concurrentMap.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            concurrentMap.putIfAbsent(cls, methods);
        }
        for (Method method : methods) {
            if (method.getReturnType() != Void.class && method.getParameterCount() == 0 && (declaringClass = method.getDeclaringClass()) != Enum.class && declaringClass != Object.class) {
                String name = method.getName();
                if (name.equals("values")) {
                    continue;
                } else {
                    if (g0(method) || (name.startsWith("get") && (fieldJ = J(cls, Y(name, null))) != null && g0(fieldJ))) {
                        return method;
                    }
                    AtomicReference atomicReference = new AtomicReference();
                    for (Class<?> cls2 : interfaces) {
                        b0(cls2, new sp(name, atomicReference, method));
                        Class clsA = e63Var != null ? e63Var.a(cls2) : ce2.j().a(cls2);
                        if (clsA != null) {
                            b0(clsA, new tp(name, atomicReference, method));
                        }
                    }
                    Member member = (Member) atomicReference.get();
                    if (member != null) {
                        return member;
                    }
                }
            }
        }
        ConcurrentMap concurrentMap2 = b;
        Field[] fields = (Field[]) concurrentMap2.get(cls);
        if (fields == null) {
            fields = cls.getFields();
            concurrentMap2.putIfAbsent(cls, fields);
        }
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        for (Field field : fields) {
            if (enumArr == null) {
                z = false;
                break;
            }
            String name2 = field.getName();
            int length = enumArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = false;
                    break;
                }
                if (name2.equals(enumArr[i2].name())) {
                    z = true;
                    break;
                }
                i2++;
            }
            if (g0(field) && !z) {
                return field;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    public static Field N(Class cls, Method method) {
        boolean z;
        boolean z2;
        boolean z3;
        Field[] fieldArr;
        String name = method.getName();
        int length = name.length();
        Class<?> returnType = method.getReturnType();
        if (length > 2) {
            char cCharAt = name.charAt(0);
            char cCharAt2 = name.charAt(1);
            char cCharAt3 = name.charAt(2);
            if (cCharAt == 'i' && cCharAt2 == 's') {
                z = returnType == Boolean.class || returnType == Boolean.TYPE;
                z2 = false;
                z3 = z2;
            } else if (cCharAt == 'g' && cCharAt2 == 'e' && cCharAt3 == 't') {
                z2 = length > 3;
                z = false;
                z3 = false;
            } else if (cCharAt == 's' && cCharAt2 == 'e' && cCharAt3 == 't') {
                z3 = length > 3 && method.getParameterCount() == 1;
                z = false;
                z2 = false;
            } else {
                z = false;
                z2 = false;
                z3 = z2;
            }
        } else {
            z = false;
            z2 = false;
            z3 = z2;
        }
        Field[] fieldArr2 = new Field[2];
        if (z || z2 || z3) {
            if (!z && !z2) {
                returnType = method.getParameterTypes()[0];
            }
            int i2 = z ? 2 : 3;
            char[] cArr = new char[length - i2];
            name.getChars(i2, length, cArr, 0);
            fieldArr = fieldArr2;
            w(cls, new vp(method, length, i2, returnType, cArr[0], name, fieldArr));
        } else {
            fieldArr = fieldArr2;
        }
        Field field = fieldArr[0];
        return field != null ? field : fieldArr[1];
    }

    public static Type O(z45 z45Var, Class cls, Member member, Type type) {
        Class<?> declaringClass = member == null ? null : member.getDeclaringClass();
        while (cls != Object.class) {
            Type typeD = z45Var == null ? null : z45Var.d();
            if (declaringClass == cls) {
                return u0(typeD, declaringClass, type);
            }
            Type genericSuperclass = cls.getGenericSuperclass();
            if (genericSuperclass == null) {
                break;
            }
            z45Var = z45.b(u0(typeD, cls, genericSuperclass));
            cls = z45Var.c();
        }
        return null;
    }

    public static Type P(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i2 = 0; i2 < length; i2++) {
                Class<?> cls3 = interfaces[i2];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i2];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return P(cls.getGenericInterfaces()[i2], interfaces[i2], cls2);
                }
            }
        }
        if (cls != null && !cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return P(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    public static void Q(Class cls, ip ipVar) {
        ConcurrentMap concurrentMap = f;
        Constructor<?>[] declaredConstructors = (Constructor[]) concurrentMap.get(cls);
        if (declaredConstructors == null) {
            declaredConstructors = cls.getDeclaredConstructors();
            concurrentMap.putIfAbsent(cls, declaredConstructors);
        }
        String[] strArr = ipVar.l;
        Constructor<?> constructor = null;
        for (Constructor<?> constructor2 : declaredConstructors) {
            int parameterCount = constructor2.getParameterCount();
            if (strArr == null || parameterCount == strArr.length) {
                if (parameterCount > 2) {
                    Class<?>[] parameterTypes = constructor2.getParameterTypes();
                    if (parameterTypes[parameterCount - 2] == Integer.TYPE && "ts0".equals(parameterTypes[parameterCount - 1].getName())) {
                        ipVar.j = constructor2;
                    } else if (constructor != null || constructor.getParameterCount() < parameterCount) {
                        constructor = constructor2;
                    }
                } else if (constructor != null) {
                    constructor = constructor2;
                } else {
                    constructor = constructor2;
                }
            }
        }
        ipVar.i = constructor;
    }

    public static String[] R(Class cls) {
        if (l == null && !k) {
            try {
                l = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getConstructor(Class.class);
            } catch (Throwable unused) {
                k = true;
            }
        }
        if (l == null) {
            return null;
        }
        if (m == null && !k) {
            try {
                m = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getMethod("getConstructors", null);
            } catch (Throwable unused2) {
                k = true;
            }
        }
        if (n == null && !k) {
            try {
                n = xh2.class.getMethod("getParameters", null);
            } catch (Throwable unused3) {
                k = true;
            }
        }
        if (o == null && !k) {
            try {
                o = bi2.class.getMethod("getName", null);
            } catch (Throwable unused4) {
                k = true;
            }
        }
        if (p) {
            return null;
        }
        try {
            Iterator it = ((Iterable) m.invoke(l.newInstance(cls), null)).iterator();
            Object obj = null;
            while (it.hasNext()) {
                Object next = it.next();
                List list = (List) n.invoke(next, null);
                if (obj == null || list.size() != 0) {
                    obj = next;
                }
                it.hasNext();
            }
            if (obj == null) {
                return null;
            }
            List list2 = (List) n.invoke(obj, null);
            String[] strArr = new String[list2.size()];
            for (int i2 = 0; i2 < list2.size(); i2++) {
                strArr[i2] = (String) o.invoke(list2.get(i2), null);
            }
            return strArr;
        } catch (Throwable unused5) {
            p = true;
            return null;
        }
    }

    public static Method S(Class cls, String str) {
        ConcurrentMap concurrentMap = e;
        Method[] methodArrU = (Method[]) concurrentMap.get(cls);
        if (methodArrU == null) {
            methodArrU = U(cls);
            concurrentMap.putIfAbsent(cls, methodArrU);
        }
        for (Method method : methodArrU) {
            if (method.getName().equals(str)) {
                return method;
            }
        }
        return null;
    }

    public static Method T(Class cls, Method method) {
        if (cls != null && cls != Object.class && cls != Serializable.class) {
            ConcurrentMap concurrentMap = e;
            Method[] methodArrU = (Method[]) concurrentMap.get(cls);
            if (methodArrU == null) {
                methodArrU = U(cls);
                concurrentMap.putIfAbsent(cls, methodArrU);
            }
            for (Method method2 : methodArrU) {
                if (method2.getName().equals(method.getName()) && method2.getParameterCount() == method.getParameterCount()) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    for (int i2 = 0; i2 < parameterTypes.length; i2++) {
                        if (parameterTypes[i2].equals(parameterTypes2[i2])) {
                        }
                    }
                    return method2;
                }
            }
        }
        return null;
    }

    public static Method[] U(Class cls) {
        try {
            return cls.getMethods();
        } catch (NoClassDefFoundError unused) {
            return new Method[0];
        }
    }

    public static Type V(z45 z45Var, Class cls, Class cls2, Parameter parameter, Type type) {
        while (cls != Object.class) {
            if (cls2 == cls) {
                return u0(z45Var.d(), cls2, type);
            }
            z45Var = z45.b(u0(z45Var.d(), cls, cls.getGenericSuperclass()));
            cls = z45Var.c();
        }
        return null;
    }

    public static Class W(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            s(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) W(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return W(((WildcardType) type).getUpperBounds()[0]);
        }
        jm0.a("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", type == null ? "null" : type.getClass().getName());
        return null;
    }

    public static String[] X(Class cls) {
        if (md2.c < 14) {
            return new String[0];
        }
        try {
            if (h == null) {
                h = Class.class.getMethod("getRecordComponents", null);
            }
            if (i == null) {
                i = Class.forName("java.lang.reflect.RecordComponent").getMethod("getName", null);
            }
            Object[] objArr = (Object[]) h.invoke(cls, null);
            String[] strArr = new String[objArr.length];
            for (int i2 = 0; i2 < objArr.length; i2++) {
                strArr[i2] = (String) i.invoke(objArr[i2], null);
            }
            return strArr;
        } catch (Exception e2) {
            throw new RuntimeException(String.format("Failed to access Methods needed to support `java.lang.Record`: (%s) %s", e2.getClass().getName(), e2.getMessage()), e2);
        }
    }

    public static String Y(String str, String str2) {
        char c2;
        if (str2 == null) {
            str2 = "CamelCase";
        }
        int length = str.length();
        boolean zStartsWith = str.startsWith("is");
        boolean zStartsWith2 = str.startsWith("get");
        int i2 = 3;
        int i3 = zStartsWith ? 2 : zStartsWith2 ? 3 : 0;
        if (length == i3) {
            return str;
        }
        switch (str2) {
            case "UpperCase":
                return str.substring(i3).toUpperCase();
            case "UpperCaseWithDots":
                return y(str, i3, true);
            case "NeverUseThisValueExceptDefaultValue":
            case "CamelCase":
                int i4 = length - i3;
                char[] cArr = new char[i4];
                str.getChars(i3, length, cArr, 0);
                char c3 = cArr[0];
                boolean z = i4 > 1 && (c2 = cArr[1]) >= 'A' && c2 <= 'Z';
                if (c3 >= 'A' && c3 <= 'Z' && !z) {
                    cArr[0] = (char) (c3 + ' ');
                }
                return new String(cArr);
            case "UpperCaseWithDashes":
                return v(str, i3, true);
            case "PascalCase":
                return l0(str, length, i3);
            case "UpperCamelCaseWithSpaces":
                return I0(str, i3, ' ');
            case "KebabCase":
                StringBuilder sb = new StringBuilder();
                if (zStartsWith) {
                    i2 = 2;
                } else if (!zStartsWith2) {
                    i2 = 0;
                }
                for (int i5 = i2; i5 < str.length(); i5++) {
                    char cCharAt = str.charAt(i5);
                    if (cCharAt < 'A' || cCharAt > 'Z') {
                        sb.append(cCharAt);
                    } else {
                        char c4 = (char) (cCharAt + ' ');
                        if (i5 > i2) {
                            sb.append('-');
                        }
                        sb.append(c4);
                    }
                }
                return sb.toString();
            case "CamelCase1x":
                char[] cArr2 = new char[length - i3];
                str.getChars(i3, length, cArr2, 0);
                char c5 = cArr2[0];
                if (c5 >= 'A' && c5 <= 'Z') {
                    cArr2[0] = (char) (c5 + ' ');
                }
                return new String(cArr2);
            case "UpperCaseWithUnderScores":
                return H0(str, i3, true);
            case "SnakeCase":
                return C0(str, i3);
            default:
                he2.a("TODO : ".concat(str2));
                return null;
        }
    }

    public static String Z(Method method, String str) {
        String strY = Y(method.getName(), str);
        if (strY.length() > 2 && strY.charAt(0) >= 'A' && strY.charAt(0) <= 'Z' && strY.charAt(1) >= 'A' && strY.charAt(1) <= 'Z') {
            char[] charArray = strY.toCharArray();
            charArray[0] = (char) (charArray[0] + ' ');
            Field fieldJ = J(method.getDeclaringClass(), new String(charArray));
            if (fieldJ != null && Modifier.isPublic(fieldJ.getModifiers())) {
                return fieldJ.getName();
            }
        }
        return strY;
    }

    public static /* synthetic */ void a(Enum[] enumArr, String[] strArr, Field field) {
        String name = field.getName();
        for (int i2 = 0; i2 < enumArr.length; i2++) {
            String strName = enumArr[i2].name();
            if (name.equals(strName)) {
                de2 de2Var = (de2) field.getAnnotation(de2.class);
                if (de2Var != null) {
                    String strName2 = de2Var.name();
                    if (strName2.length() == 0 || strName2.equals(strName)) {
                        return;
                    }
                    strArr[i2] = strName2;
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:118:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d0 A[LOOP:2: B:121:0x01c1->B:125:0x01d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01da  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:134:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:142:0x01fb A[PHI: r7 r9 r14
  0x01fb: PHI (r7v5 byte) = (r7v3 byte), (r7v3 byte), (r7v3 byte), (r7v6 byte) binds: [B:153:0x0212, B:155:0x0218, B:156:0x021a, B:141:0x01f9] A[DONT_GENERATE, DONT_INLINE]
  0x01fb: PHI (r9v8 byte) = (r9v6 byte), (r9v6 byte), (r9v6 byte), (r9v10 byte) binds: [B:153:0x0212, B:155:0x0218, B:156:0x021a, B:141:0x01f9] A[DONT_GENERATE, DONT_INLINE]
  0x01fb: PHI (r14v15 boolean) = (r14v5 boolean), (r14v5 boolean), (r14v5 boolean), (r14v16 boolean) binds: [B:153:0x0212, B:155:0x0218, B:156:0x021a, B:141:0x01f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:143:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:145:0x0200  */
    /* JADX WARN: Code duplicated, block: B:149:0x0207  */
    /* JADX WARN: Code duplicated, block: B:152:0x0211  */
    /* JADX WARN: Code duplicated, block: B:154:0x0214  */
    /* JADX WARN: Code duplicated, block: B:161:0x0222  */
    /* JADX WARN: Code duplicated, block: B:165:0x022b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x023e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0240  */
    /* JADX WARN: Code duplicated, block: B:177:0x0248  */
    /* JADX WARN: Code duplicated, block: B:180:0x0254  */
    /* JADX WARN: Code duplicated, block: B:183:0x025d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0260  */
    /* JADX WARN: Code duplicated, block: B:187:0x0269  */
    /* JADX WARN: Code duplicated, block: B:188:0x026c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0275  */
    /* JADX WARN: Code duplicated, block: B:192:0x0278  */
    /* JADX WARN: Code duplicated, block: B:195:0x0281  */
    /* JADX WARN: Code duplicated, block: B:196:0x0284  */
    /* JADX WARN: Code duplicated, block: B:199:0x028b  */
    /* JADX WARN: Code duplicated, block: B:202:0x0291  */
    /* JADX WARN: Code duplicated, block: B:204:0x029d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x02a0 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:213:0x02a3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void a0(Class cls, Class cls2, Consumer consumer) {
        Class<?> returnType;
        Class<?> declaringClass;
        boolean zStartsWith;
        Class<?> cls3;
        boolean z;
        boolean z2;
        Method[] methodArr;
        int i2;
        boolean z3;
        int length;
        boolean z4;
        byte b2;
        byte b3;
        boolean z5;
        char cCharAt;
        byte b4;
        Class<?> returnType2;
        Method methodT;
        char cCharAt2;
        int length2;
        int i3;
        int i4;
        boolean z6;
        if (cls == null) {
            return;
        }
        if (Proxy.isProxyClass(cls)) {
            Class<?>[] interfaces = cls.getInterfaces();
            if (interfaces.length == 1) {
                b0(interfaces[0], consumer);
                return;
            }
        }
        if (d0(cls)) {
            return;
        }
        Class<?> superclass = cls.getSuperclass();
        if (c55.w(cls)) {
            b0(superclass, consumer);
            return;
        }
        boolean zI0 = i0(cls);
        String[] strArrX = zI0 ? X(cls) : null;
        ConcurrentMap concurrentMap = e;
        Method[] methodArrU = (Method[]) concurrentMap.get(cls);
        if (methodArrU == null) {
            methodArrU = U(cls);
            concurrentMap.putIfAbsent(cls, methodArrU);
        }
        boolean z7 = superclass != null && superclass.getName().equals("com.google.protobuf.GeneratedMessageV3");
        int length3 = methodArrU.length;
        int i5 = 0;
        while (i5 < length3) {
            Method method = methodArrU[i5];
            if (method.getParameterCount() == 0 && !Modifier.isStatic(method.getModifiers()) && (returnType = method.getReturnType()) != Void.class && (declaringClass = method.getDeclaringClass()) != Enum.class && declaringClass != Object.class) {
                String name = method.getName();
                name.getClass();
                byte b5 = -1;
                switch (name) {
                    case "toString":
                    case "equals":
                    case "hashCode":
                        z = zI0;
                        z2 = z7;
                        methodArr = methodArrU;
                        i2 = length3;
                        break;
                    case "getSerializedSize":
                    case "isInitialized":
                    case "getInitializationErrorString":
                        if (!z7) {
                            if (z7 || ((!name.endsWith("Type") && !name.endsWith("Bytes")) || !returnType.getName().equals("com.google.protobuf.ByteString"))) {
                                zStartsWith = name.startsWith("isSet");
                                cls3 = Boolean.TYPE;
                                if (!zStartsWith && returnType == cls3) {
                                    z = zI0;
                                    String strY = Y(name, null);
                                    z2 = z7;
                                    String strConcat = "g".concat(strY.substring(1));
                                    String strConcat2 = "un".concat(strY);
                                    i2 = length3;
                                    methodArr = methodArrU;
                                    int i6 = 0;
                                    boolean z8 = false;
                                    boolean z9 = false;
                                    boolean z10 = false;
                                    for (int length4 = methodArrU.length; i6 < length4; length4 = i4) {
                                        Method method2 = methodArr[i6];
                                        int i7 = i6;
                                        boolean zEquals = method2.getName().equals(strY);
                                        String str = strY;
                                        Class<?> cls4 = Void.TYPE;
                                        if (zEquals) {
                                            i4 = length4;
                                            z6 = true;
                                            if (method2.getParameterCount() == 1 && method2.getReturnType() == cls4) {
                                                z8 = true;
                                            }
                                            i6 = i7 + 1;
                                            strY = str;
                                        } else {
                                            i4 = length4;
                                            z6 = true;
                                        }
                                        if (method2.getName().equals(strConcat) && method2.getParameterCount() == 0) {
                                            z10 = z6;
                                        } else if (method2.getName().equals(strConcat2) && method2.getParameterCount() == 0 && method2.getReturnType() == cls4) {
                                            z9 = z6;
                                        }
                                        i6 = i7 + 1;
                                        strY = str;
                                    }
                                    z3 = true;
                                    if (z8 && z9 && z10 && E(method, de2.class) == null) {
                                        break;
                                    }
                                } else {
                                    z = zI0;
                                    z2 = z7;
                                    methodArr = methodArrU;
                                    i2 = length3;
                                    z3 = true;
                                }
                                if (z) {
                                    length2 = strArrX.length;
                                    i3 = 0;
                                    while (true) {
                                        if (i3 < length2) {
                                            if (name.equals(strArrX[i3])) {
                                                consumer.accept(method);
                                            } else {
                                                i3++;
                                            }
                                            break;
                                        } else {
                                            length = name.length();
                                            if (length > 3 || !name.startsWith("get")) {
                                                z4 = false;
                                            } else {
                                                z4 = z3;
                                            }
                                            if (z4) {
                                                b2 = 4;
                                                if (returnType != cls3 || returnType == Boolean.class) {
                                                    b3 = 2;
                                                    if (length > 2 || !name.startsWith("is")) {
                                                        z5 = false;
                                                    } else {
                                                        z5 = true;
                                                    }
                                                    if (!z5 && (cCharAt = name.charAt(2)) >= 'a' && cCharAt <= 'z') {
                                                        b4 = 3;
                                                        if (length == 3) {
                                                            z5 = false;
                                                        }
                                                    }
                                                    if (!z5 && g0(method)) {
                                                        z5 = true;
                                                    }
                                                    if (!z5 && cls2 != null && (methodT = T(cls2, method)) != null && g0(methodT)) {
                                                        z5 = true;
                                                    }
                                                    if (!z5) {
                                                        break;
                                                    } else if (!z2) {
                                                        if (method.getDeclaringClass() != superclass) {
                                                            returnType2 = method.getReturnType();
                                                            switch (name.hashCode()) {
                                                                case -1650707301:
                                                                    if (name.equals("getSerializedSize")) {
                                                                        b5 = 0;
                                                                    }
                                                                    break;
                                                                case 132778702:
                                                                    if (name.equals("getParserForType")) {
                                                                        b5 = 1;
                                                                    }
                                                                    break;
                                                                case 208401389:
                                                                    if (name.equals("getUnknownFields")) {
                                                                        b5 = b3;
                                                                    }
                                                                    break;
                                                                case 313806618:
                                                                    if (name.equals("getMessageBytes")) {
                                                                        b5 = b4;
                                                                    }
                                                                    break;
                                                                case 2019988419:
                                                                    if (name.equals("getDefaultInstanceForType")) {
                                                                        b5 = b2;
                                                                    }
                                                                    break;
                                                            }
                                                            switch (b5) {
                                                                case 0:
                                                                case 1:
                                                                case 2:
                                                                case 3:
                                                                case 4:
                                                                    if (returnType2.getName().startsWith("com.google.protobuf.") || returnType2 == cls) {
                                                                        break;
                                                                    }
                                                                default:
                                                                    consumer.accept(method);
                                                                    break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                    } else {
                                                        consumer.accept(method);
                                                        break;
                                                    }
                                                }
                                                b4 = 3;
                                                if (!z5) {
                                                    z5 = true;
                                                }
                                                if (!z5) {
                                                    z5 = true;
                                                }
                                                if (!z5) {
                                                    break;
                                                } else if (!z2) {
                                                    if (method.getDeclaringClass() != superclass) {
                                                        returnType2 = method.getReturnType();
                                                        switch (name.hashCode()) {
                                                            case -1650707301:
                                                                if (name.equals("getSerializedSize")) {
                                                                    b5 = 0;
                                                                }
                                                                break;
                                                            case 132778702:
                                                                if (name.equals("getParserForType")) {
                                                                    b5 = 1;
                                                                }
                                                                break;
                                                            case 208401389:
                                                                if (name.equals("getUnknownFields")) {
                                                                    b5 = b3;
                                                                }
                                                                break;
                                                            case 313806618:
                                                                if (name.equals("getMessageBytes")) {
                                                                    b5 = b4;
                                                                }
                                                                break;
                                                            case 2019988419:
                                                                if (name.equals("getDefaultInstanceForType")) {
                                                                    b5 = b2;
                                                                }
                                                                break;
                                                        }
                                                        switch (b5) {
                                                            case 0:
                                                            case 1:
                                                            case 2:
                                                            case 3:
                                                            case 4:
                                                                if (returnType2.getName().startsWith("com.google.protobuf.")) {
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                            default:
                                                                consumer.accept(method);
                                                                break;
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                } else {
                                                    consumer.accept(method);
                                                    break;
                                                }
                                            } else {
                                                cCharAt2 = name.charAt(3);
                                                if (cCharAt2 >= 'a' || cCharAt2 > 'z') {
                                                    b2 = 4;
                                                } else {
                                                    b2 = 4;
                                                    if (length == 4) {
                                                        z4 = false;
                                                    }
                                                }
                                            }
                                            z5 = z4;
                                            b3 = 2;
                                            b4 = 3;
                                            if (!z5) {
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                break;
                                            } else if (!z2) {
                                                if (method.getDeclaringClass() != superclass) {
                                                    returnType2 = method.getReturnType();
                                                    switch (name.hashCode()) {
                                                        case -1650707301:
                                                            if (name.equals("getSerializedSize")) {
                                                                b5 = 0;
                                                            }
                                                            break;
                                                        case 132778702:
                                                            if (name.equals("getParserForType")) {
                                                                b5 = 1;
                                                            }
                                                            break;
                                                        case 208401389:
                                                            if (name.equals("getUnknownFields")) {
                                                                b5 = b3;
                                                            }
                                                            break;
                                                        case 313806618:
                                                            if (name.equals("getMessageBytes")) {
                                                                b5 = b4;
                                                            }
                                                            break;
                                                        case 2019988419:
                                                            if (name.equals("getDefaultInstanceForType")) {
                                                                b5 = b2;
                                                            }
                                                            break;
                                                    }
                                                    switch (b5) {
                                                        case 0:
                                                        case 1:
                                                        case 2:
                                                        case 3:
                                                        case 4:
                                                            if (returnType2.getName().startsWith("com.google.protobuf.")) {
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        default:
                                                            consumer.accept(method);
                                                            break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                consumer.accept(method);
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    length = name.length();
                                    if (length > 3) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        b2 = 4;
                                        if (returnType != cls3) {
                                        }
                                        b3 = 2;
                                        if (length > 2) {
                                            z5 = false;
                                        } else {
                                            z5 = false;
                                        }
                                        if (!z5) {
                                            b4 = 3;
                                        } else {
                                            b4 = 3;
                                        }
                                        if (!z5) {
                                            z5 = true;
                                        }
                                        if (!z5) {
                                            z5 = true;
                                        }
                                        if (!z5) {
                                            break;
                                        } else if (!z2) {
                                            consumer.accept(method);
                                            break;
                                        } else if (method.getDeclaringClass() != superclass) {
                                            returnType2 = method.getReturnType();
                                            switch (name.hashCode()) {
                                                case -1650707301:
                                                    if (name.equals("getSerializedSize")) {
                                                        b5 = 0;
                                                    }
                                                    break;
                                                case 132778702:
                                                    if (name.equals("getParserForType")) {
                                                        b5 = 1;
                                                    }
                                                    break;
                                                case 208401389:
                                                    if (name.equals("getUnknownFields")) {
                                                        b5 = b3;
                                                    }
                                                    break;
                                                case 313806618:
                                                    if (name.equals("getMessageBytes")) {
                                                        b5 = b4;
                                                    }
                                                    break;
                                                case 2019988419:
                                                    if (name.equals("getDefaultInstanceForType")) {
                                                        b5 = b2;
                                                    }
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                    if (returnType2.getName().startsWith("com.google.protobuf.")) {
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                default:
                                                    consumer.accept(method);
                                                    break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        cCharAt2 = name.charAt(3);
                                        if (cCharAt2 >= 'a') {
                                            b2 = 4;
                                        } else {
                                            b2 = 4;
                                        }
                                    }
                                    z5 = z4;
                                    b3 = 2;
                                    b4 = 3;
                                    if (!z5) {
                                        z5 = true;
                                    }
                                    if (!z5) {
                                        z5 = true;
                                    }
                                    if (!z5) {
                                        break;
                                    } else if (!z2) {
                                        if (method.getDeclaringClass() != superclass) {
                                            returnType2 = method.getReturnType();
                                            switch (name.hashCode()) {
                                                case -1650707301:
                                                    if (name.equals("getSerializedSize")) {
                                                        b5 = 0;
                                                    }
                                                    break;
                                                case 132778702:
                                                    if (name.equals("getParserForType")) {
                                                        b5 = 1;
                                                    }
                                                    break;
                                                case 208401389:
                                                    if (name.equals("getUnknownFields")) {
                                                        b5 = b3;
                                                    }
                                                    break;
                                                case 313806618:
                                                    if (name.equals("getMessageBytes")) {
                                                        b5 = b4;
                                                    }
                                                    break;
                                                case 2019988419:
                                                    if (name.equals("getDefaultInstanceForType")) {
                                                        b5 = b2;
                                                    }
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                    if (returnType2.getName().startsWith("com.google.protobuf.")) {
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                default:
                                                    consumer.accept(method);
                                                    break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        consumer.accept(method);
                                        break;
                                    }
                                }
                            } else {
                                z = zI0;
                                z2 = z7;
                                methodArr = methodArrU;
                                i2 = length3;
                                break;
                            }
                        } else {
                            z = zI0;
                            z2 = z7;
                            methodArr = methodArrU;
                            i2 = length3;
                            break;
                        }
                        break;
                    default:
                        if (z7) {
                            break;
                        }
                        zStartsWith = name.startsWith("isSet");
                        cls3 = Boolean.TYPE;
                        if (!zStartsWith) {
                            z = zI0;
                            z2 = z7;
                            methodArr = methodArrU;
                            i2 = length3;
                            z3 = true;
                            if (z) {
                                length2 = strArrX.length;
                                i3 = 0;
                                while (true) {
                                    if (i3 < length2) {
                                        if (name.equals(strArrX[i3])) {
                                            consumer.accept(method);
                                        } else {
                                            i3++;
                                        }
                                        break;
                                    } else {
                                        length = name.length();
                                        if (length > 3) {
                                            z4 = false;
                                        } else {
                                            z4 = false;
                                        }
                                        if (z4) {
                                            b2 = 4;
                                            if (returnType != cls3) {
                                            }
                                            b3 = 2;
                                            if (length > 2) {
                                                z5 = false;
                                            } else {
                                                z5 = false;
                                            }
                                            if (!z5) {
                                                b4 = 3;
                                            } else {
                                                b4 = 3;
                                            }
                                            if (!z5) {
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                break;
                                            } else if (!z2) {
                                                if (method.getDeclaringClass() != superclass) {
                                                    returnType2 = method.getReturnType();
                                                    switch (name.hashCode()) {
                                                        case -1650707301:
                                                            if (name.equals("getSerializedSize")) {
                                                                b5 = 0;
                                                            }
                                                            break;
                                                        case 132778702:
                                                            if (name.equals("getParserForType")) {
                                                                b5 = 1;
                                                            }
                                                            break;
                                                        case 208401389:
                                                            if (name.equals("getUnknownFields")) {
                                                                b5 = b3;
                                                            }
                                                            break;
                                                        case 313806618:
                                                            if (name.equals("getMessageBytes")) {
                                                                b5 = b4;
                                                            }
                                                            break;
                                                        case 2019988419:
                                                            if (name.equals("getDefaultInstanceForType")) {
                                                                b5 = b2;
                                                            }
                                                            break;
                                                    }
                                                    switch (b5) {
                                                        case 0:
                                                        case 1:
                                                        case 2:
                                                        case 3:
                                                        case 4:
                                                            if (returnType2.getName().startsWith("com.google.protobuf.")) {
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        default:
                                                            consumer.accept(method);
                                                            break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                consumer.accept(method);
                                                break;
                                            }
                                            break;
                                        } else {
                                            cCharAt2 = name.charAt(3);
                                            if (cCharAt2 >= 'a') {
                                                b2 = 4;
                                            } else {
                                                b2 = 4;
                                            }
                                        }
                                        z5 = z4;
                                        b3 = 2;
                                        b4 = 3;
                                        if (!z5) {
                                            z5 = true;
                                        }
                                        if (!z5) {
                                            z5 = true;
                                        }
                                        if (!z5) {
                                            break;
                                        } else if (!z2) {
                                            if (method.getDeclaringClass() != superclass) {
                                                returnType2 = method.getReturnType();
                                                switch (name.hashCode()) {
                                                    case -1650707301:
                                                        if (name.equals("getSerializedSize")) {
                                                            b5 = 0;
                                                        }
                                                        break;
                                                    case 132778702:
                                                        if (name.equals("getParserForType")) {
                                                            b5 = 1;
                                                        }
                                                        break;
                                                    case 208401389:
                                                        if (name.equals("getUnknownFields")) {
                                                            b5 = b3;
                                                        }
                                                        break;
                                                    case 313806618:
                                                        if (name.equals("getMessageBytes")) {
                                                            b5 = b4;
                                                        }
                                                        break;
                                                    case 2019988419:
                                                        if (name.equals("getDefaultInstanceForType")) {
                                                            b5 = b2;
                                                        }
                                                        break;
                                                }
                                                switch (b5) {
                                                    case 0:
                                                    case 1:
                                                    case 2:
                                                    case 3:
                                                    case 4:
                                                        if (returnType2.getName().startsWith("com.google.protobuf.")) {
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    default:
                                                        consumer.accept(method);
                                                        break;
                                                }
                                            } else {
                                                break;
                                            }
                                        } else {
                                            consumer.accept(method);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                length = name.length();
                                if (length > 3) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    b2 = 4;
                                    if (returnType != cls3) {
                                    }
                                    b3 = 2;
                                    if (length > 2) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (!z5) {
                                        b4 = 3;
                                    } else {
                                        b4 = 3;
                                    }
                                    if (!z5) {
                                        z5 = true;
                                    }
                                    if (!z5) {
                                        z5 = true;
                                    }
                                    if (!z5) {
                                        break;
                                    } else if (!z2) {
                                        if (method.getDeclaringClass() != superclass) {
                                            returnType2 = method.getReturnType();
                                            switch (name.hashCode()) {
                                                case -1650707301:
                                                    if (name.equals("getSerializedSize")) {
                                                        b5 = 0;
                                                    }
                                                    break;
                                                case 132778702:
                                                    if (name.equals("getParserForType")) {
                                                        b5 = 1;
                                                    }
                                                    break;
                                                case 208401389:
                                                    if (name.equals("getUnknownFields")) {
                                                        b5 = b3;
                                                    }
                                                    break;
                                                case 313806618:
                                                    if (name.equals("getMessageBytes")) {
                                                        b5 = b4;
                                                    }
                                                    break;
                                                case 2019988419:
                                                    if (name.equals("getDefaultInstanceForType")) {
                                                        b5 = b2;
                                                    }
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                    if (returnType2.getName().startsWith("com.google.protobuf.")) {
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                default:
                                                    consumer.accept(method);
                                                    break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        consumer.accept(method);
                                        break;
                                    }
                                    break;
                                } else {
                                    cCharAt2 = name.charAt(3);
                                    if (cCharAt2 >= 'a') {
                                        b2 = 4;
                                    } else {
                                        b2 = 4;
                                    }
                                }
                                z5 = z4;
                                b3 = 2;
                                b4 = 3;
                                if (!z5) {
                                    z5 = true;
                                }
                                if (!z5) {
                                    z5 = true;
                                }
                                if (!z5) {
                                    break;
                                } else if (!z2) {
                                    if (method.getDeclaringClass() != superclass) {
                                        returnType2 = method.getReturnType();
                                        switch (name.hashCode()) {
                                            case -1650707301:
                                                if (name.equals("getSerializedSize")) {
                                                    b5 = 0;
                                                }
                                                break;
                                            case 132778702:
                                                if (name.equals("getParserForType")) {
                                                    b5 = 1;
                                                }
                                                break;
                                            case 208401389:
                                                if (name.equals("getUnknownFields")) {
                                                    b5 = b3;
                                                }
                                                break;
                                            case 313806618:
                                                if (name.equals("getMessageBytes")) {
                                                    b5 = b4;
                                                }
                                                break;
                                            case 2019988419:
                                                if (name.equals("getDefaultInstanceForType")) {
                                                    b5 = b2;
                                                }
                                                break;
                                        }
                                        switch (b5) {
                                            case 0:
                                            case 1:
                                            case 2:
                                            case 3:
                                            case 4:
                                                if (returnType2.getName().startsWith("com.google.protobuf.")) {
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            default:
                                                consumer.accept(method);
                                                break;
                                        }
                                    } else {
                                        break;
                                    }
                                } else {
                                    consumer.accept(method);
                                    break;
                                }
                            }
                        } else {
                            z = zI0;
                            z2 = z7;
                            methodArr = methodArrU;
                            i2 = length3;
                            z3 = true;
                            if (z) {
                                length2 = strArrX.length;
                                i3 = 0;
                                while (true) {
                                    if (i3 < length2) {
                                        if (name.equals(strArrX[i3])) {
                                            consumer.accept(method);
                                        } else {
                                            i3++;
                                        }
                                        break;
                                    } else {
                                        length = name.length();
                                        if (length > 3) {
                                            z4 = false;
                                        } else {
                                            z4 = false;
                                        }
                                        if (z4) {
                                            b2 = 4;
                                            if (returnType != cls3) {
                                            }
                                            b3 = 2;
                                            if (length > 2) {
                                                z5 = false;
                                            } else {
                                                z5 = false;
                                            }
                                            if (!z5) {
                                                b4 = 3;
                                            } else {
                                                b4 = 3;
                                            }
                                            if (!z5) {
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                break;
                                            } else if (!z2) {
                                                if (method.getDeclaringClass() != superclass) {
                                                    returnType2 = method.getReturnType();
                                                    switch (name.hashCode()) {
                                                        case -1650707301:
                                                            if (name.equals("getSerializedSize")) {
                                                                b5 = 0;
                                                            }
                                                            break;
                                                        case 132778702:
                                                            if (name.equals("getParserForType")) {
                                                                b5 = 1;
                                                            }
                                                            break;
                                                        case 208401389:
                                                            if (name.equals("getUnknownFields")) {
                                                                b5 = b3;
                                                            }
                                                            break;
                                                        case 313806618:
                                                            if (name.equals("getMessageBytes")) {
                                                                b5 = b4;
                                                            }
                                                            break;
                                                        case 2019988419:
                                                            if (name.equals("getDefaultInstanceForType")) {
                                                                b5 = b2;
                                                            }
                                                            break;
                                                    }
                                                    switch (b5) {
                                                        case 0:
                                                        case 1:
                                                        case 2:
                                                        case 3:
                                                        case 4:
                                                            if (returnType2.getName().startsWith("com.google.protobuf.")) {
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        default:
                                                            consumer.accept(method);
                                                            break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                consumer.accept(method);
                                                break;
                                            }
                                            break;
                                        } else {
                                            cCharAt2 = name.charAt(3);
                                            if (cCharAt2 >= 'a') {
                                                b2 = 4;
                                            } else {
                                                b2 = 4;
                                            }
                                        }
                                        z5 = z4;
                                        b3 = 2;
                                        b4 = 3;
                                        if (!z5) {
                                            z5 = true;
                                        }
                                        if (!z5) {
                                            z5 = true;
                                        }
                                        if (!z5) {
                                            break;
                                        } else if (!z2) {
                                            if (method.getDeclaringClass() != superclass) {
                                                returnType2 = method.getReturnType();
                                                switch (name.hashCode()) {
                                                    case -1650707301:
                                                        if (name.equals("getSerializedSize")) {
                                                            b5 = 0;
                                                        }
                                                        break;
                                                    case 132778702:
                                                        if (name.equals("getParserForType")) {
                                                            b5 = 1;
                                                        }
                                                        break;
                                                    case 208401389:
                                                        if (name.equals("getUnknownFields")) {
                                                            b5 = b3;
                                                        }
                                                        break;
                                                    case 313806618:
                                                        if (name.equals("getMessageBytes")) {
                                                            b5 = b4;
                                                        }
                                                        break;
                                                    case 2019988419:
                                                        if (name.equals("getDefaultInstanceForType")) {
                                                            b5 = b2;
                                                        }
                                                        break;
                                                }
                                                switch (b5) {
                                                    case 0:
                                                    case 1:
                                                    case 2:
                                                    case 3:
                                                    case 4:
                                                        if (returnType2.getName().startsWith("com.google.protobuf.")) {
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    default:
                                                        consumer.accept(method);
                                                        break;
                                                }
                                            } else {
                                                break;
                                            }
                                        } else {
                                            consumer.accept(method);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                length = name.length();
                                if (length > 3) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    b2 = 4;
                                    if (returnType != cls3) {
                                    }
                                    b3 = 2;
                                    if (length > 2) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (!z5) {
                                        b4 = 3;
                                    } else {
                                        b4 = 3;
                                    }
                                    if (!z5) {
                                        z5 = true;
                                    }
                                    if (!z5) {
                                        z5 = true;
                                    }
                                    if (!z5) {
                                        break;
                                    } else if (!z2) {
                                        if (method.getDeclaringClass() != superclass) {
                                            returnType2 = method.getReturnType();
                                            switch (name.hashCode()) {
                                                case -1650707301:
                                                    if (name.equals("getSerializedSize")) {
                                                        b5 = 0;
                                                    }
                                                    break;
                                                case 132778702:
                                                    if (name.equals("getParserForType")) {
                                                        b5 = 1;
                                                    }
                                                    break;
                                                case 208401389:
                                                    if (name.equals("getUnknownFields")) {
                                                        b5 = b3;
                                                    }
                                                    break;
                                                case 313806618:
                                                    if (name.equals("getMessageBytes")) {
                                                        b5 = b4;
                                                    }
                                                    break;
                                                case 2019988419:
                                                    if (name.equals("getDefaultInstanceForType")) {
                                                        b5 = b2;
                                                    }
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                    if (returnType2.getName().startsWith("com.google.protobuf.")) {
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                default:
                                                    consumer.accept(method);
                                                    break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        consumer.accept(method);
                                        break;
                                    }
                                    break;
                                } else {
                                    cCharAt2 = name.charAt(3);
                                    if (cCharAt2 >= 'a') {
                                        b2 = 4;
                                    } else {
                                        b2 = 4;
                                    }
                                }
                                z5 = z4;
                                b3 = 2;
                                b4 = 3;
                                if (!z5) {
                                    z5 = true;
                                }
                                if (!z5) {
                                    z5 = true;
                                }
                                if (!z5) {
                                    break;
                                } else if (!z2) {
                                    if (method.getDeclaringClass() != superclass) {
                                        returnType2 = method.getReturnType();
                                        switch (name.hashCode()) {
                                            case -1650707301:
                                                if (name.equals("getSerializedSize")) {
                                                    b5 = 0;
                                                }
                                                break;
                                            case 132778702:
                                                if (name.equals("getParserForType")) {
                                                    b5 = 1;
                                                }
                                                break;
                                            case 208401389:
                                                if (name.equals("getUnknownFields")) {
                                                    b5 = b3;
                                                }
                                                break;
                                            case 313806618:
                                                if (name.equals("getMessageBytes")) {
                                                    b5 = b4;
                                                }
                                                break;
                                            case 2019988419:
                                                if (name.equals("getDefaultInstanceForType")) {
                                                    b5 = b2;
                                                }
                                                break;
                                        }
                                        switch (b5) {
                                            case 0:
                                            case 1:
                                            case 2:
                                            case 3:
                                            case 4:
                                                if (returnType2.getName().startsWith("com.google.protobuf.")) {
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            default:
                                                consumer.accept(method);
                                                break;
                                        }
                                    } else {
                                        break;
                                    }
                                } else {
                                    consumer.accept(method);
                                    break;
                                }
                            }
                        }
                        break;
                }
            } else {
                z = zI0;
                z2 = z7;
                methodArr = methodArrU;
                i2 = length3;
            }
            i5++;
            zI0 = z;
            z7 = z2;
            length3 = i2;
            methodArrU = methodArr;
        }
    }

    public static /* synthetic */ void b(Annotation annotation, ip ipVar, int i2, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            int iHashCode = name.hashCode();
            if (iHashCode == 3373707) {
                if (name.equals("name")) {
                    ipVar.g[i2] = (String) objInvoke;
                    return;
                }
                return;
            }
            if (iHashCode == 111972721 && name.equals("value")) {
                ipVar.f[i2] = (Class) objInvoke;
            }
        } catch (Throwable unused) {
        }
    }

    public static void b0(Class cls, Consumer consumer) {
        a0(cls, null, consumer);
    }

    public static /* synthetic */ void c(ip ipVar, Annotation annotation, Method method) {
        n0(ipVar, annotation, method);
    }

    public static int c0(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public static /* synthetic */ void d(Annotation annotation, ip ipVar, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.equals("value")) {
                String strName = ((Enum) objInvoke).name();
                int iHashCode = strName.hashCode();
                if (iHashCode == 10566287) {
                    if (strName.equals("NON_DEFAULT")) {
                        ipVar.n |= ig2$b.NotWriteDefaultValue.mask;
                    }
                } else if (iHashCode == 1933739535 && strName.equals("ALWAYS")) {
                    ipVar.n |= ig2$b.WriteNulls.mask;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean d0(Class cls) {
        return cls == null || Arrays.binarySearch(j, wq1.a(cls.getName())) >= 0;
    }

    public static /* synthetic */ void e(Annotation annotation, ip ipVar, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.equals("value")) {
                String str = (String) objInvoke;
                if (str.isEmpty()) {
                    return;
                }
                ipVar.b = str;
            }
        } catch (Throwable unused) {
        }
    }

    public static int e0(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (obj.equals(objArr[i2])) {
                return i2;
            }
        }
        gv.a();
        return 0;
    }

    public static /* synthetic */ void f(Class cls, List list, Field field) {
        int modifiers = field.getModifiers();
        if (Modifier.isStatic(modifiers) || Modifier.isTransient(modifiers) || field.getDeclaringClass().isAssignableFrom(cls) || field.getName().equals("this$0")) {
            return;
        }
        list.add(field);
    }

    public static boolean f0(Class cls) {
        if (cls == HashMap.class || cls == LinkedHashMap.class || cls == TreeMap.class || "".equals(cls.getSimpleName())) {
            return false;
        }
        Class superclass = cls.getSuperclass();
        if ((superclass != HashMap.class && superclass != LinkedHashMap.class && superclass != TreeMap.class) || K(cls, false) != null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        w(cls, new qp(superclass, arrayList));
        return !arrayList.isEmpty();
    }

    public static /* synthetic */ void g(String str, AtomicReference atomicReference, Method method, Method method2) {
        if (method2.getName().equals(str) && g0(method2)) {
            atomicReference.set(method);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0055 A[SYNTHETIC] */
    public static boolean g0(AnnotatedElement annotatedElement) {
        for (Annotation annotation : annotatedElement.getAnnotations()) {
            String name = annotation.annotationType().getName();
            if (!name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonValue") && !name.equals("com.alibaba.fastjson2.adapter.jackson.annotation.JsonProperty") && !name.equals("com.fasterxml.jackson.annotation.JsonValue") && !name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                if (!name.equals("com.alibaba.fastjson.annotation.JSONField")) {
                    if (name.equals("com.fasterxml.jackson.annotation.JsonRawValue")) {
                        if (ce2.l()) {
                            return true;
                        }
                    } else if (!name.equals("de2")) {
                    }
                }
                return true;
            }
            if (ce2.l()) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void h(Annotation annotation, ip ipVar, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.equals("pattern")) {
                String str = (String) objInvoke;
                if (str.length() != 0) {
                    ipVar.z = str;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean h0(Class cls, Class cls2) {
        Class<?> enclosingClass;
        if (cls2 == null || cls2.isPrimitive() || cls2 == String.class || cls2 == List.class || (enclosingClass = cls2.getEnclosingClass()) == null) {
            return false;
        }
        if (cls != null && !cls.equals(enclosingClass)) {
            return false;
        }
        ConcurrentMap concurrentMap = f;
        Constructor<?>[] declaredConstructors = (Constructor[]) concurrentMap.get(cls2);
        if (declaredConstructors == null) {
            declaredConstructors = cls2.getDeclaredConstructors();
            concurrentMap.putIfAbsent(cls2, declaredConstructors);
        }
        if (declaredConstructors.length == 0) {
            return false;
        }
        Constructor<?> constructor = declaredConstructors[0];
        if (constructor.getParameterCount() == 0) {
            return false;
        }
        return enclosingClass.equals(constructor.getParameterTypes()[0]);
    }

    public static /* synthetic */ void i(Annotation annotation, pi1 pi1Var, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            if (name.equals("value")) {
                pi1Var.f = ((Boolean) objInvoke).booleanValue();
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean i0(Class cls) {
        Class superclass = cls.getSuperclass();
        if (superclass == null) {
            return false;
        }
        if (g != null) {
            return superclass == g;
        }
        if (!"com.android.tools.r8.RecordTag".equals(superclass.getName())) {
            return false;
        }
        g = superclass;
        return true;
    }

    public static /* synthetic */ void j(Map map, Field field) {
        map.put(field.getName(), field);
    }

    public static boolean j0(Class cls) {
        for (Annotation annotation : H(cls)) {
            gg2 gg2Var = (gg2) D(annotation, gg2.class);
            if (gg2Var != null) {
                return gg2Var.writeEnumAsJavaBean();
            }
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            if ("com.alibaba.fastjson.annotation.JSONType".equals(clsAnnotationType.getName())) {
                ip ipVar = new ip();
                o(clsAnnotationType, new up(ipVar, annotation));
                if (ipVar.o) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ void k(Annotation annotation, pi1 pi1Var, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            int iHashCode = name.hashCode();
            if (iHashCode == -1408024454) {
                if (name.equals("alternate")) {
                    String[] strArr = (String[]) objInvoke;
                    if (strArr.length != 0) {
                        pi1Var.g = strArr;
                        return;
                    }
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
        } catch (Throwable unused) {
        }
    }

    public static ParameterizedType k0(Type type, Type type2, Type... typeArr) {
        return new xp$b(type, type2, typeArr);
    }

    public static /* synthetic */ void l(String str, AtomicReference atomicReference, Method method, Method method2) {
        if (method2.getName().equals(str) && g0(method2)) {
            atomicReference.set(method);
        }
    }

    public static String l0(String str, int i2, int i3) {
        char c2;
        char c3;
        int i4 = i2 - i3;
        char[] cArr = new char[i4];
        str.getChars(i3, i2, cArr, 0);
        char c4 = cArr[0];
        if (c4 >= 'a' && c4 <= 'z' && i4 > 1) {
            cArr[0] = (char) (c4 - ' ');
        } else if (c4 == '_' && i4 > 2 && (c2 = cArr[1]) >= 'a' && c2 <= 'z' && (c3 = cArr[2]) >= 'a' && c3 <= 'z') {
            cArr[1] = (char) (c2 - ' ');
        }
        return new String(cArr);
    }

    public static /* synthetic */ void m(Method method, int i2, int i3, Class cls, char c2, String str, Field[] fieldArr, Field field) {
        String name;
        int length;
        if (field.getDeclaringClass() == method.getDeclaringClass() && (length = (name = field.getName()).length()) == i2 - i3) {
            if (field.getType() == cls || cls.isAssignableFrom(field.getType())) {
                if (c2 >= 'A' && c2 <= 'Z' && c2 + ' ' == name.charAt(0) && name.regionMatches(1, str, i3 + 1, length - 1)) {
                    fieldArr[0] = field;
                } else if (name.regionMatches(0, str, i3, length)) {
                    fieldArr[1] = field;
                }
            }
        }
    }

    public static void m0(pi1 pi1Var, Annotation annotation) {
        o(annotation.getClass(), new pp(annotation, pi1Var));
    }

    public static /* synthetic */ void n(Annotation annotation, pi1 pi1Var, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, null);
            int iHashCode = name.hashCode();
            if (iHashCode != -791090288) {
                if (iHashCode == 109399969 && name.equals("shape") && ((Enum) objInvoke).name().equals("STRING")) {
                    pi1Var.e |= ig2$b.WriteNonStringValueAsString.mask;
                    return;
                }
                return;
            }
            if (name.equals("pattern")) {
                String str = (String) objInvoke;
                if (str.length() != 0) {
                    pi1Var.b = str;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void n0(ip ipVar, Annotation annotation, Method method) {
        try {
            Object objInvoke = method.invoke(annotation, null);
            String name = method.getName();
            switch (name.hashCode()) {
                case -1315832283:
                    if (name.equals("serializeEnumAsJavaBean") && ((Boolean) objInvoke).booleanValue()) {
                        ipVar.o = true;
                        return;
                    }
                    return;
                case -1210506547:
                    if (!name.equals("alphabetic") || ((Boolean) objInvoke).booleanValue()) {
                        return;
                    }
                    ipVar.B = false;
                    return;
                case -1052827512:
                    if (name.equals("naming")) {
                        ipVar.p = ((Enum) objInvoke).name();
                        return;
                    }
                    return;
                case -1008770331:
                    if (name.equals("orders")) {
                        String[] strArr = (String[]) objInvoke;
                        if (strArr.length != 0) {
                            ipVar.r = strArr;
                            return;
                        }
                        return;
                    }
                    return;
                case -940893828:
                    if (!name.equals("serialzeFeatures")) {
                        return;
                    }
                    break;
                case -853109563:
                    if (name.equals("typeKey")) {
                        String str = (String) objInvoke;
                        if (str.isEmpty()) {
                            return;
                        }
                        ipVar.a = str;
                        return;
                    }
                    return;
                case -676507419:
                    if (name.equals("typeName")) {
                        String str2 = (String) objInvoke;
                        if (str2.isEmpty()) {
                            return;
                        }
                        ipVar.b = str2;
                        return;
                    }
                    return;
                case 90259659:
                    if (name.equals("includes")) {
                        String[] strArr2 = (String[]) objInvoke;
                        if (strArr2.length != 0) {
                            ipVar.s = strArr2;
                            return;
                        }
                        return;
                    }
                    return;
                case 1752415457:
                    if (name.equals("ignores")) {
                        String[] strArr3 = (String[]) objInvoke;
                        if (strArr3.length != 0) {
                            if (ipVar.q == null) {
                                ipVar.q = strArr3;
                                return;
                            }
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            linkedHashSet.addAll(Arrays.asList(ipVar.q));
                            linkedHashSet.addAll(Arrays.asList(strArr3));
                            ipVar.q = (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
                            return;
                        }
                        return;
                    }
                    return;
                case 1869860669:
                    if (!name.equals("serializeFeatures")) {
                        return;
                    }
                    break;
                case 1970571962:
                    if (name.equals("seeAlso")) {
                        Class[] clsArr = (Class[]) objInvoke;
                        if (clsArr.length != 0) {
                            ipVar.f = clsArr;
                            return;
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
            for (Enum r0 : (Enum[]) objInvoke) {
                String strName = r0.name();
                switch (strName.hashCode()) {
                    case -1937516631:
                        if (strName.equals("WriteNullNumberAsZero")) {
                            ipVar.n |= ig2$b.WriteNullNumberAsZero.mask;
                        }
                        break;
                    case -1779797023:
                        if (strName.equals("IgnoreErrorGetter")) {
                            ipVar.n |= ig2$b.IgnoreErrorGetter.mask;
                        }
                        break;
                    case -335314544:
                        if (strName.equals("WriteEnumUsingToString")) {
                            ipVar.n |= ig2$b.WriteEnumUsingToString.mask;
                        }
                        break;
                    case -211922948:
                        if (strName.equals("BrowserCompatible")) {
                            ipVar.n |= ig2$b.BrowserCompatible.mask;
                        }
                        break;
                    case -102443356:
                        if (strName.equals("WriteNullStringAsEmpty")) {
                            ipVar.n |= ig2$b.WriteNullStringAsEmpty.mask;
                        }
                        break;
                    case -62964779:
                        if (strName.equals("NotWriteRootClassName")) {
                            ipVar.n |= ig2$b.NotWriteRootClassName.mask;
                        }
                        break;
                    case 1009181687:
                        if (strName.equals("WriteNullListAsEmpty")) {
                            ipVar.n |= ig2$b.WriteNullListAsEmpty.mask;
                        }
                        break;
                    case 1519175029:
                        if (strName.equals("WriteNonStringValueAsString")) {
                            ipVar.n |= ig2$b.WriteNonStringValueAsString.mask;
                        }
                        break;
                    case 1808123471:
                        if (strName.equals("WriteNullBooleanAsFalse")) {
                            ipVar.n |= ig2$b.WriteNullBooleanAsFalse.mask;
                        }
                        break;
                    case 1879776036:
                        if (strName.equals("WriteClassName")) {
                            ipVar.n |= ig2$b.WriteClassName.mask;
                        }
                        break;
                    case 2049970061:
                        if (strName.equals("WriteMapNullValue")) {
                            ipVar.n |= ig2$b.WriteNulls.mask;
                        }
                        break;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void o(Class cls, Consumer consumer) {
        ConcurrentMap concurrentMap = e;
        Method[] methodArrU = (Method[]) concurrentMap.get(cls);
        if (methodArrU == null) {
            methodArrU = U(cls);
            concurrentMap.putIfAbsent(cls, methodArrU);
        }
        for (Method method : methodArrU) {
            if (method.getParameterCount() == 0 && method.getDeclaringClass() != Object.class) {
                String name = method.getName();
                name.getClass();
                switch (name) {
                    case "toString":
                    case "hashCode":
                    case "annotationType":
                        break;
                    default:
                        consumer.accept(method);
                        break;
                }
            }
        }
    }

    public static void o0(ip ipVar, Annotation annotation) {
        o(annotation.getClass(), new mp(annotation, ipVar));
    }

    public static GenericArrayType p(Type type) {
        return new xp$a(type);
    }

    public static void p0(pi1 pi1Var, Annotation annotation) {
        o(annotation.getClass(), new jp(annotation, pi1Var));
    }

    public static Method q(Class cls, String str) {
        ConcurrentMap concurrentMap = e;
        Method[] methodArrU = (Method[]) concurrentMap.get(cls);
        if (methodArrU == null) {
            methodArrU = U(cls);
            concurrentMap.putIfAbsent(cls, methodArrU);
        }
        for (Method method : methodArrU) {
            if (!Modifier.isStatic(method.getModifiers()) && method.getParameterCount() == 0 && method.getName().equals(str)) {
                return method;
            }
        }
        return null;
    }

    public static void q0(pi1 pi1Var, Annotation annotation) {
        pi1Var.f = true;
        o(annotation.getClass(), new op(annotation, pi1Var));
    }

    public static Type r(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new xp$a(r(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new xp$b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new xp$a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new xp$c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static void r0(ip ipVar, Annotation annotation) {
        o(annotation.getClass(), new kp(annotation, ipVar));
    }

    public static void s(boolean z) {
        if (z) {
            return;
        }
        ce4.a();
    }

    public static void s0(ip ipVar, int i2, Annotation annotation) {
        o(annotation.getClass(), new np(annotation, ipVar, i2));
    }

    public static void t(Type type) {
        s(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    public static void t0(ip ipVar, Annotation annotation) {
        o(annotation.getClass(), new lp(annotation, ipVar));
    }

    public static void u(Class cls, Consumer consumer) {
        ConcurrentMap concurrentMap = f;
        Constructor<?>[] declaredConstructors = (Constructor[]) concurrentMap.get(cls);
        if (declaredConstructors == null) {
            declaredConstructors = cls.getDeclaredConstructors();
            concurrentMap.putIfAbsent(cls, declaredConstructors);
        }
        for (Constructor<?> constructor : declaredConstructors) {
            consumer.accept(constructor);
        }
    }

    public static Type u0(Type type, Class cls, Type type2) {
        return v0(type, cls, type2, new HashMap());
    }

    public static String v(String str, int i2, boolean z) {
        int i3;
        int length = str.length();
        char[] cArr = (char[]) c55.S.getAndSet(c55.R, null);
        if (cArr == null) {
            cArr = new char[128];
        }
        int i4 = 0;
        for (int i5 = i2; i5 < length; i5++) {
            try {
                char cCharAt = str.charAt(i5);
                if (z) {
                    if (cCharAt < 'A' || cCharAt > 'Z') {
                        if (cCharAt >= 'a' && cCharAt <= 'z') {
                            cCharAt = (char) (cCharAt - ' ');
                        }
                    } else if (i5 > i2) {
                        cArr[i4] = '-';
                        i4++;
                    }
                    i3 = i4 + 1;
                    cArr[i4] = cCharAt;
                } else if (cCharAt < 'A' || cCharAt > 'Z') {
                    i3 = i4 + 1;
                    cArr[i4] = cCharAt;
                } else {
                    if (i5 > i2) {
                        cArr[i4] = '-';
                        i4++;
                    }
                    i3 = i4 + 1;
                    cArr[i4] = (char) (cCharAt + ' ');
                }
                i4 = i3;
            } catch (Throwable th) {
                c55.S.set(c55.R, cArr);
                throw th;
            }
        }
        String str2 = new String(cArr, 0, i4);
        c55.S.set(c55.R, cArr);
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c4 A[EDGE_INSN: B:49:0x00c4->B:55:0x00da BREAK  A[LOOP:0: B:3:0x0001->B:61:?]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:64:0x009a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public static Type v0(Type type, Class cls, Type type2, Map map) {
        int i2;
        Type[] lowerBounds;
        Type[] upperBounds;
        Type typeV0;
        Type typeV1;
        Type typeV2;
        boolean z;
        Type[] actualTypeArguments;
        int length;
        Type typeK0;
        Type typeV3;
        Type genericComponentType;
        Type typeV4;
        TypeVariable typeVariable;
        TypeVariable typeVariable2 = null;
        do {
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            WildcardType wildcardType = (WildcardType) type2;
                            lowerBounds = wildcardType.getLowerBounds();
                            upperBounds = wildcardType.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1) {
                                    break;
                                }
                                type2 = E0(typeV0);
                                break;
                            }
                            typeV1 = v0(type, cls, lowerBounds[0], map);
                            if (typeV1 != lowerBounds[0]) {
                                break;
                            }
                            type2 = F0(typeV1);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        typeV2 = v0(type, cls, ownerType, map);
                        z = !z(typeV2, ownerType);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        for (i2 = 0; i2 < length; i2++) {
                            typeV3 = v0(type, cls, actualTypeArguments[i2], map);
                            if (z(typeV3, actualTypeArguments[i2])) {
                                if (!z) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z = true;
                                }
                                actualTypeArguments[i2] = typeV3;
                            }
                        }
                        if (z) {
                            break;
                        }
                        typeK0 = k0(typeV2, type2.getRawType(), actualTypeArguments);
                        type2 = typeK0;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeV4 = v0(type, cls, genericComponentType, map);
                    if (z(genericComponentType, typeV4)) {
                        typeK0 = p(typeV4);
                        type2 = typeK0;
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            WildcardType wildcardType2 = (WildcardType) type2;
                            lowerBounds = wildcardType2.getLowerBounds();
                            upperBounds = wildcardType2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1 && (typeV0 = v0(type, cls, upperBounds[0], map)) != upperBounds[0]) {
                                    type2 = E0(typeV0);
                                    break;
                                }
                                break;
                                break;
                            }
                            typeV1 = v0(type, cls, lowerBounds[0], map);
                            if (typeV1 != lowerBounds[0]) {
                                break;
                            }
                            type2 = F0(typeV1);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        typeV2 = v0(type, cls, ownerType2, map);
                        z = !z(typeV2, ownerType2);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        while (i2 < length) {
                            typeV3 = v0(type, cls, actualTypeArguments[i2], map);
                            if (z(typeV3, actualTypeArguments[i2])) {
                                if (!z) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z = true;
                                }
                                actualTypeArguments[i2] = typeV3;
                            }
                        }
                        if (z) {
                            break;
                        }
                        typeK0 = k0(typeV2, type2.getRawType(), actualTypeArguments);
                        type2 = typeK0;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeV4 = v0(type, cls, genericComponentType, map);
                    if (z(genericComponentType, typeV4)) {
                        break;
                    }
                    typeK0 = p(typeV4);
                    type2 = typeK0;
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type typeV5 = v0(type, cls, componentType, map);
                if (!z(componentType, typeV5)) {
                    typeK0 = p(typeV5);
                    type2 = typeK0;
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type3 = (Type) map.get(typeVariable);
            Class cls3 = Void.TYPE;
            if (type3 != null) {
                return type3 == cls3 ? type2 : type3;
            }
            map.put(typeVariable, cls3);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            type2 = w0(type, cls, typeVariable);
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }

    public static void w(Class cls, Consumer consumer) {
        boolean zEquals;
        if (cls == null || consumer == null || d0(cls)) {
            return;
        }
        if (c55.w(cls)) {
            w(cls.getSuperclass(), consumer);
            return;
        }
        Class superclass = cls.getSuperclass();
        if (superclass == null || superclass == Object.class) {
            zEquals = false;
        } else {
            zEquals = superclass.getName().equals("com.google.protobuf.GeneratedMessageV3");
            if (!zEquals) {
                w(superclass, consumer);
            }
        }
        ConcurrentMap concurrentMap = d;
        Field[] declaredFields = (Field[]) concurrentMap.get(cls);
        if (declaredFields == null) {
            try {
                declaredFields = cls.getDeclaredFields();
                concurrentMap.put(cls, declaredFields);
            } catch (Throwable unused) {
                declaredFields = new Field[0];
            }
            for (Field field : declaredFields) {
                if (Modifier.isStatic(field.getModifiers())) {
                    ArrayList arrayList = new ArrayList(declaredFields.length);
                    for (Field field2 : declaredFields) {
                        if (!Modifier.isStatic(field2.getModifiers())) {
                            arrayList.add(field2);
                        }
                    }
                    declaredFields = (Field[]) arrayList.toArray(new Field[arrayList.size()]);
                    break;
                }
            }
            b.putIfAbsent(cls, declaredFields);
        }
        for (Field field3 : declaredFields) {
            if ((field3.getModifiers() & 8) == 0) {
                if (zEquals) {
                    String name = field3.getName();
                    Class<?> type = field3.getType();
                    if ("cardsmap_".equals(name) && type.getName().equals("com.google.protobuf.MapField")) {
                        return;
                    }
                }
                Class<?> declaringClass = field3.getDeclaringClass();
                if (declaringClass != AbstractMap.class && declaringClass != HashMap.class && declaringClass != LinkedHashMap.class && declaringClass != TreeMap.class && declaringClass != ConcurrentHashMap.class) {
                    consumer.accept(field3);
                }
            }
        }
    }

    public static Type w0(Type type, Class cls, TypeVariable typeVariable) {
        Class clsX = x(typeVariable);
        if (clsX != null) {
            Type typeP = P(type, cls, clsX);
            if (typeP instanceof ParameterizedType) {
                return ((ParameterizedType) typeP).getActualTypeArguments()[e0(clsX.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    public static Class x(TypeVariable typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    public static void x0(Object obj, Object obj2) {
        Class<?> cls = obj.getClass();
        Field[] declaredFields = (Field[]) d.get(cls);
        if (declaredFields == null) {
            declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (Modifier.isStatic(field.getModifiers())) {
                    ArrayList arrayList = new ArrayList(declaredFields.length);
                    for (Field field2 : declaredFields) {
                        if (!Modifier.isStatic(field2.getModifiers())) {
                            arrayList.add(field2);
                        }
                    }
                    declaredFields = (Field[]) arrayList.toArray(new Field[arrayList.size()]);
                    break;
                }
            }
            b.putIfAbsent(cls, declaredFields);
        }
        Field field3 = null;
        for (Field field4 : declaredFields) {
            if ("this$0".equals(field4.getName())) {
                field3 = field4;
            }
        }
        if (field3 != null) {
            field3.setAccessible(true);
            try {
                field3.set(obj, obj2);
            } catch (IllegalAccessException unused) {
                me2.a("setNoneStaticMemberClassParent error, class ", cls);
            }
        }
    }

    public static String y(String str, int i2, boolean z) {
        int i3;
        int length = str.length();
        char[] cArr = (char[]) c55.S.getAndSet(c55.R, null);
        if (cArr == null) {
            cArr = new char[128];
        }
        int i4 = 0;
        for (int i5 = i2; i5 < length; i5++) {
            try {
                char cCharAt = str.charAt(i5);
                if (z) {
                    if (cCharAt < 'A' || cCharAt > 'Z') {
                        if (cCharAt >= 'a' && cCharAt <= 'z') {
                            cCharAt = (char) (cCharAt - ' ');
                        }
                    } else if (i5 > i2) {
                        cArr[i4] = '.';
                        i4++;
                    }
                    i3 = i4 + 1;
                    cArr[i4] = cCharAt;
                } else if (cCharAt < 'A' || cCharAt > 'Z') {
                    i3 = i4 + 1;
                    cArr[i4] = cCharAt;
                } else {
                    if (i5 > i2) {
                        cArr[i4] = '.';
                        i4++;
                    }
                    i3 = i4 + 1;
                    cArr[i4] = (char) (cCharAt + ' ');
                }
                i4 = i3;
            } catch (Throwable th) {
                c55.S.set(c55.R, cArr);
                throw th;
            }
        }
        String str2 = new String(cArr, 0, i4);
        c55.S.set(c55.R, cArr);
        return str2;
    }

    public static String y0(String str, int i2) {
        char c2;
        int length = str.length();
        int i3 = length - i2;
        char[] cArr = new char[i3];
        str.getChars(i2, length, cArr, 0);
        char c3 = cArr[0];
        boolean z = i3 > 1 && (c2 = cArr[1]) >= 'A' && c2 <= 'Z';
        if (c3 >= 'A' && c3 <= 'Z' && !z) {
            cArr[0] = (char) (c3 + ' ');
        }
        return new String(cArr);
    }

    public static boolean z(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static String z0(String str, String str2) {
        char c2;
        if (str2 == null) {
            str2 = "CamelCase";
        }
        int length = str.length();
        if (length <= 3) {
            return str;
        }
        int i2 = str.startsWith("set") ? 3 : 0;
        switch (str2) {
            case "UpperCase":
                int i3 = length - i2;
                char[] cArr = new char[i3];
                str.getChars(i2, length, cArr, 0);
                char c3 = cArr[0];
                for (int i4 = 0; i4 < i3; i4++) {
                    char c4 = cArr[i4];
                    if (c4 >= 'a' && c3 <= 'z') {
                        cArr[i4] = (char) (c4 - ' ');
                    }
                }
                return new String(cArr);
            case "NeverUseThisValueExceptDefaultValue":
            case "CamelCase":
                int i5 = length - i2;
                char[] cArr2 = new char[i5];
                str.getChars(i2, length, cArr2, 0);
                char c5 = cArr2[0];
                boolean z = i5 > 1 && (c2 = cArr2[1]) >= 'A' && c2 <= 'Z';
                if (c5 >= 'A' && c5 <= 'Z' && !z) {
                    cArr2[0] = (char) (c5 + ' ');
                }
                return new String(cArr2);
            case "PascalCase":
                return l0(str, length, i2);
            case "UpperCaseWithUnderScores":
                return H0(str, i2, true);
            case "SnakeCase":
                return C0(str, i2);
            default:
                he2.a("TODO : ".concat(str2));
                return null;
        }
    }
}
