package defpackage;

import com.iflytek.sparkchain.utils.DataUtil;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hd3 implements e63 {
    public static final ClassLoader n = td2.class.getClassLoader();
    public static final boolean o;
    public static final String[] p;
    public static final String[] q;
    public static xf2$a r;
    public static Consumer s;
    public static boolean t;
    public static hd3$b u;
    public final x83 h;
    public long[] k;
    public final ConcurrentMap a = new ConcurrentHashMap();
    public final ConcurrentMap b = new ConcurrentHashMap();
    public final ConcurrentMap c = new ConcurrentHashMap();
    public final ConcurrentMap d = new ConcurrentHashMap();
    public final ConcurrentMap e = new ConcurrentHashMap();
    public final hd3$a f = new hd3$a(DataUtil.SIZE_1K);
    public final ConcurrentMap g = new ConcurrentHashMap();
    public final List i = new ArrayList();
    public xf2$a l = r;
    public Consumer m = s;
    public long[] j = {-9164606388214699518L, -8754006975464705441L, -8720046426850100497L, -8649961213709896794L, -8614556368991373401L, -8382625455832334425L, -8165637398350707645L, -8109300701639721088L, -7966123100503199569L, -7921218830998286408L, -7775351613326101303L, -7768608037458185275L, -7766605818834748097L, -6835437086156813536L, -6316154655839304624L, -6179589609550493385L, -6149130139291498841L, -6149093380703242441L, -6088208984980396913L, -6025144546313590215L, -5939269048541779808L, -5885964883385605994L, -5767141746063564198L, -5764804792063216819L, -5472097725414717105L, -5194641081268104286L, -5076846148177416215L, -4837536971810737970L, -4836620931940850535L, -4733542790109620528L, -4703320437989596122L, -4608341446948126581L, -4537258998789938600L, -4438775680185074100L, -4314457471973557243L, -4150995715611818742L, -4082057040235125754L, -3975378478825053783L, -3967588558552655563L, -3935185854875733362L, -3319207949486691020L, -3077205613010077203L, -3053747177772160511L, -2995060141064716555L, -2825378362173150292L, -2533039401923731906L, -2439930098895578154L, -2378990704010641148L, -2364987994247679115L, -2262244760619952081L, -2192804397019347313L, -2095516571388852610L, -1872417015366588117L, -1650485814983027158L, -1589194880214235129L, -965955008570215305L, -905177026366752536L, -831789045734283466L, -803541446955902575L, -731978084025273882L, -666475508176557463L, -582813228520337988L, -254670111376247151L, -219577392946377768L, -190281065685395680L, -26639035867733124L, -9822483067882491L, 4750336058574309L, 33238344207745342L, 156405680656087946L, 218512992947536312L, 313864100207897507L, 386461436234701831L, 744602970950881621L, 823641066473609950L, 1073634739308289776L, 1153291637701043748L, 1203232727967308606L, 1214780596910349029L, 1268707909007641340L, 1459860845934817624L, 1502845958873959152L, 1534439610567445754L, 1698504441317515818L, 1818089308493370394L, 2078113382421334967L, 2164696723069287854L, 2622551729063269307L, 2653453629929770569L, 2660670623866180977L, 2731823439467737506L, 2836431254737891113L, 2930861374593775110L, 3058452313624178956L, 3085473968517218653L, 3089451460101527857L, 3114862868117605599L, 3129395579983849527L, 3256258368248066264L, 3452379460455804429L, 3547627781654598988L, 3637939656440441093L, 3688179072722109200L, 3718352661124136681L, 3730752432285826863L, 3740226159580918099L, 3794316665763266033L, 3977090344859527316L, 4000049462512838776L, 4046190361520671643L, 4147696707147271408L, 4193204392725694463L, 4215053018660518963L, 4241163808635564644L, 4254584350247334433L, 4814658433570175913L, 4841947709850912914L, 4904007817188630457L, 5100336081510080343L, 5120543992130540564L, 5274044858141538265L, 5347909877633654828L, 5450448828334921485L, 5474268165959054640L, 5545425291794704408L, 5596129856135573697L, 5688200883751798389L, 5751393439502795295L, 5916409771425455946L, 5944107969236155580L, 6007332606592876737L, 6090377589998869205L, 6280357960959217660L, 6456855723474196908L, 6511035576063254270L, 6534946468240507089L, 6584624952928234050L, 6734240326434096246L, 6742705432718011780L, 6800727078373023163L, 6854854816081053523L, 7045245923763966215L, 7123326897294507060L, 7164889056054194741L, 7179336928365889465L, 7240293012336844478L, 7347653049056829645L, 7375862386996623731L, 7442624256860549330L, 7617522210483516279L, 7658177784286215602L, 8055461369741094911L, 8064026652676081192L, 8389032537095247355L, 8488266005336625107L, 8537233257283452655L, 8735538376409180149L, 8838294710098435315L, 8861402923078831179L, 9140390920032557669L, 9140416208800006522L, 9144212112462101475L};

    static {
        Class clsY;
        Class clsY2;
        String property = System.getProperty("fastjson2.parser.deny");
        if (property == null) {
            property = ce2.k("fastjson2.parser.deny");
        }
        if (property == null || property.length() <= 0) {
            p = new String[0];
        } else {
            p = property.split(",");
        }
        String property2 = System.getProperty("fastjson2.autoTypeAccept");
        if (property2 == null) {
            property2 = ce2.k("fastjson2.autoTypeAccept");
        }
        if (property2 == null || property2.length() <= 0) {
            q = new String[0];
        } else {
            q = property2.split(",");
        }
        String property3 = System.getProperty("fastjson2.autoTypeBeforeHandler");
        if (property3 == null || property3.isEmpty()) {
            property3 = ce2.k("fastjson2.autoTypeBeforeHandler");
        }
        if (property3 != null) {
            property3 = property3.trim();
        }
        if (property3 != null && !property3.isEmpty() && (clsY2 = c55.y(property3)) != null) {
            try {
                r = (xf2$a) clsY2.newInstance();
            } catch (Exception unused) {
                t = true;
            }
        }
        String property4 = System.getProperty("fastjson2.autoTypeHandler");
        if (property4 == null || property4.isEmpty()) {
            property4 = ce2.k("fastjson2.autoTypeHandler");
        }
        if (property4 != null) {
            property4 = property4.trim();
        }
        if (property4 != null && !property4.isEmpty() && (clsY = c55.y(property4)) != null) {
            try {
                s = (Consumer) clsY.newInstance();
            } catch (Exception unused2) {
                t = true;
            }
        }
        String property5 = System.getProperty("fastjson.parser.safeMode");
        if (property5 == null || property5.isEmpty()) {
            property5 = ce2.k("fastjson.parser.safeMode");
        }
        if (property5 == null || property5.isEmpty()) {
            property5 = System.getProperty("fastjson2.parser.safeMode");
        }
        if (property5 == null || property5.isEmpty()) {
            property5 = ce2.k("fastjson2.parser.safeMode");
        }
        if (property5 != null) {
            property5 = property5.trim();
        }
        o = "true".equals(property5);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e9  */
    public hd3() {
        long[] jArr;
        x83 x83Var;
        String[] strArr = q;
        if (strArr != null) {
            jArr = new long[strArr.length + 1];
            int i = 0;
            while (true) {
                String[] strArr2 = q;
                if (i >= strArr2.length) {
                    break;
                }
                jArr[i] = wq1.a(strArr2[i]);
                i++;
            }
        } else {
            jArr = new long[1];
        }
        jArr[jArr.length - 1] = -6293031534589903644L;
        Arrays.sort(jArr);
        this.k = jArr;
        this.d.put(Long.valueOf(a63.d), a63.c);
        this.d.put(-4834614249632438472L, vc3.c);
        this.d.put(Long.valueOf(wq1.a(c55.o(HashMap.class))), hc3.r);
        String str = ce2.b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1110092857) {
            if (iHashCode == 96891) {
                str.equals("asm");
            } else if (iHashCode == 1085265597 && str.equals("reflect")) {
                x83Var = x83.d;
            }
            x83Var = null;
            try {
                if (!md2.p && !md2.q) {
                    x83Var = d93.g;
                }
            } catch (Throwable unused) {
            }
            if (x83Var == null) {
                x83Var = x83.d;
            }
        } else if (str.equals("lambda")) {
            x83Var = x83.d;
        } else {
            x83Var = null;
            if (!md2.p) {
                x83Var = d93.g;
            }
            if (x83Var == null) {
                x83Var = x83.d;
            }
        }
        this.h = x83Var;
        this.i.add(new l83(this));
        u();
    }

    public void A(xf2$a xf2_a) {
        this.l = xf2_a;
    }

    @Override // defpackage.e63
    public Class a(Class cls) {
        return (Class) this.e.get(cls);
    }

    public void b(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        long jA = wq1.a(str);
        if (Arrays.binarySearch(this.k, jA) < 0) {
            long[] jArr = this.k;
            int length = jArr.length;
            long[] jArr2 = new long[length + 1];
            jArr2[length] = jA;
            System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
            Arrays.sort(jArr2);
            this.k = jArr2;
        }
    }

    public void c(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        long jA = wq1.a(str);
        if (Arrays.binarySearch(this.j, jA) < 0) {
            long[] jArr = this.j;
            int length = jArr.length;
            long[] jArr2 = new long[length + 1];
            jArr2[length] = jA;
            System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
            Arrays.sort(jArr2);
            this.j = jArr2;
        }
    }

    public final void d(String str, Class cls) {
        Consumer consumer = this.m;
        if (consumer != null) {
            consumer.accept(cls);
        }
        synchronized (this.f) {
            this.f.putIfAbsent(str, new Date());
        }
    }

    public Class e(String str, Class cls, long j) {
        long j2;
        Class<?> clsY;
        Class clsApply;
        if (str == null || str.isEmpty()) {
            return null;
        }
        xf2$a xf2_a = this.l;
        if (xf2_a != null && (clsApply = xf2_a.apply(str, cls, j)) != null) {
            d(str, clsApply);
            return clsApply;
        }
        if (o) {
            return null;
        }
        int length = str.length();
        if (length >= 192) {
            he2.a("autoType is not support. ".concat(str));
            return null;
        }
        if (str.charAt(0) == '[') {
            e(str.substring(1), null, j);
        }
        if (cls != null && cls.getName().equals(str)) {
            d(str, cls);
            return cls;
        }
        long j3 = 0;
        boolean z = (xf2$d.SupportAutoType.mask & j) != 0;
        long j4 = -3750763034362895579L;
        if (z) {
            long j5 = -3750763034362895579L;
            int i = 0;
            j2 = 1099511628211L;
            while (i < length) {
                char cCharAt = str.charAt(i);
                if (cCharAt == '$') {
                    cCharAt = '.';
                }
                long j6 = j3;
                long j7 = (j5 ^ ((long) cCharAt)) * 1099511628211L;
                if (Arrays.binarySearch(this.k, j7) >= 0 && (clsY = c55.y(str)) != null) {
                    if (cls == null || cls.isAssignableFrom(clsY)) {
                        d(str, clsY);
                        return clsY;
                    }
                    uf2.a("type not match. ", str, " -> ", cls.getName());
                    return null;
                }
                if (Arrays.binarySearch(this.j, j7) >= 0 && c55.m(str) == null) {
                    he2.a("autoType is not support. ".concat(str));
                    return null;
                }
                i++;
                j5 = j7;
                j3 = j6;
            }
        } else {
            j2 = 1099511628211L;
        }
        long j8 = j3;
        if (!z) {
            int i2 = 0;
            while (i2 < length) {
                char cCharAt2 = str.charAt(i2);
                if (cCharAt2 == '$') {
                    cCharAt2 = '.';
                }
                long j9 = (j4 ^ ((long) cCharAt2)) * j2;
                if (Arrays.binarySearch(this.j, j9) >= 0) {
                    he2.a("autoType is not support. ".concat(str));
                    return null;
                }
                if (Arrays.binarySearch(this.k, j9) >= 0) {
                    Class<?> clsY2 = c55.y(str);
                    if (clsY2 == null || cls == null || cls.isAssignableFrom(clsY2)) {
                        d(str, clsY2);
                        return clsY2;
                    }
                    uf2.a("type not match. ", str, " -> ", cls.getName());
                    return null;
                }
                i2++;
                j4 = j9;
            }
        }
        if (!z) {
            return null;
        }
        Class<?> clsM = c55.m(str);
        if (clsM != null) {
            if (cls == null || cls == Object.class || clsM == HashMap.class || cls.isAssignableFrom(clsM)) {
                d(str, clsM);
                return clsM;
            }
            uf2.a("type not match. ", str, " -> ", cls.getName());
            return null;
        }
        Class<?> clsY3 = c55.y(str);
        if (clsY3 != null) {
            if (ClassLoader.class.isAssignableFrom(clsY3) || md2.c(clsY3)) {
                he2.a("autoType is not support. ".concat(str));
                return null;
            }
            if (cls != null) {
                if (cls.isAssignableFrom(clsY3)) {
                    d(str, clsY3);
                    return clsY3;
                }
                if ((j & xf2$d.IgnoreAutoTypeNotMatch.mask) != j8) {
                    return cls;
                }
                uf2.a("type not match. ", str, " -> ", cls.getName());
                return null;
            }
        }
        d(str, clsY3);
        return clsY3;
    }

    public void f() {
        this.e.clear();
    }

    public xf2$a g() {
        return this.l;
    }

    public void h(ip ipVar, Class cls) {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((ed3) it.next()).getBeanInfo(ipVar, cls);
        }
    }

    public x83 i() {
        x83 x83VarG = ce2.g();
        return x83VarG != null ? x83VarG : this.h;
    }

    public void j(pi1 pi1Var, Class cls, Constructor constructor, int i, Parameter parameter) {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            y63 annotationProcessor = ((ed3) it.next()).getAnnotationProcessor();
            pi1 pi1Var2 = pi1Var;
            Class cls2 = cls;
            Constructor constructor2 = constructor;
            int i2 = i;
            Parameter parameter2 = parameter;
            if (annotationProcessor != null) {
                annotationProcessor.c(pi1Var2, cls2, constructor2, i2, parameter2);
            }
            pi1Var = pi1Var2;
            cls = cls2;
            constructor = constructor2;
            i = i2;
            parameter = parameter2;
        }
    }

    public void k(pi1 pi1Var, Class cls, Field field) {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((ed3) it.next()).getFieldInfo(pi1Var, cls, field);
        }
    }

    public void l(pi1 pi1Var, Class cls, Method method) {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            y63 annotationProcessor = ((ed3) it.next()).getAnnotationProcessor();
            if (annotationProcessor != null) {
                annotationProcessor.b(pi1Var, cls, method);
            }
        }
        if (pi1Var.a == null && pi1Var.g == null) {
            String name = method.getName();
            if (name.startsWith("set")) {
                String strSubstring = name.substring(3);
                if (xp.J(cls, strSubstring) != null) {
                    pi1Var.g = new String[]{strSubstring};
                }
            }
        }
    }

    public void m(pi1 pi1Var, Class cls, Method method, int i, Parameter parameter) {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            y63 annotationProcessor = ((ed3) it.next()).getAnnotationProcessor();
            pi1 pi1Var2 = pi1Var;
            Class cls2 = cls;
            Method method2 = method;
            int i2 = i;
            Parameter parameter2 = parameter;
            if (annotationProcessor != null) {
                annotationProcessor.a(pi1Var2, cls2, method2, i2, parameter2);
            }
            pi1Var = pi1Var2;
            cls = cls2;
            method = method2;
            i = i2;
            parameter = parameter2;
        }
    }

    public w63 n(long j) {
        hd3$b hd3_b = u;
        w63 w63Var = null;
        if (hd3_b != null) {
            if (hd3_b.a == j) {
                return hd3_b.b;
            }
            int i = hd3_b.c;
            hd3_b.c = i + 1;
            if (i > 16) {
                u = null;
            }
        }
        Long l = new Long(j);
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null && contextClassLoader != n) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.c.get(Integer.valueOf(System.identityHashCode(contextClassLoader)));
            if (concurrentHashMap != null) {
                w63Var = (w63) concurrentHashMap.get(l);
            }
        }
        if (w63Var == null) {
            w63Var = (w63) this.d.get(l);
        }
        if (w63Var != null && u == null) {
            u = new hd3$b(j, w63Var);
        }
        return w63Var;
    }

    public w63 o(String str, Class cls, long j) {
        Class clsE = e(str, cls, j);
        if (clsE == null) {
            return null;
        }
        w63 w63VarQ = q(clsE, (j & xf2$d.FieldBased.mask) != 0);
        if (clsE != cls) {
            y(wq1.a(str), w63VarQ);
        }
        return w63VarQ;
    }

    public w63 p(Type type) {
        return q(type, false);
    }

    public w63 q(Type type, boolean z) {
        if (type == null) {
            type = Object.class;
        }
        w63 w63Var = z ? (w63) this.b.get(type) : (w63) this.a.get(type);
        return w63Var != null ? w63Var : r(type, z);
    }

    public final w63 r(Type type, boolean z) {
        boolean z2;
        w63 w63VarQ;
        w63 w63VarQ2;
        Iterator it = this.i.iterator();
        w63 w63VarG = null;
        while (it.hasNext()) {
            w63VarG = ((ed3) it.next()).getObjectReader(this, type);
            if (w63VarG != null) {
                w63 w63Var = z ? (w63) this.b.putIfAbsent(type, w63VarG) : (w63) this.a.putIfAbsent(type, w63VarG);
                return w63Var != null ? w63Var : w63VarG;
            }
        }
        if (type instanceof TypeVariable) {
            Type[] bounds = ((TypeVariable) type).getBounds();
            if (bounds.length > 0) {
                Type type2 = bounds[0];
                if ((type2 instanceof Class) && (w63VarQ2 = q(type2, z)) != null) {
                    w63 w63VarS = s(z, type, w63VarQ2);
                    return w63VarS != null ? w63VarS : w63VarQ2;
                }
            }
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (rawType instanceof Class) {
                Class cls = (Class) rawType;
                Class superclass = cls;
                while (true) {
                    if (superclass == Object.class) {
                        z2 = false;
                        break;
                    }
                    if (superclass.getTypeParameters().length > 0) {
                        z2 = true;
                        break;
                    }
                    superclass = superclass.getSuperclass();
                }
                if ((actualTypeArguments.length == 0 || !z2) && (w63VarQ = q(cls, z)) != null) {
                    w63 w63VarS2 = s(z, type, w63VarQ);
                    return w63VarS2 != null ? w63VarS2 : w63VarQ;
                }
            }
        }
        Class clsN = c55.n(type);
        clsN.getName();
        if (w63VarG == null) {
            for (Annotation annotation : clsN.getAnnotations()) {
                annotation.annotationType().getName();
            }
        }
        if (w63VarG == null) {
            w63VarG = i().G(clsN, type, z, this);
        }
        w63 w63VarS3 = s(z, type, w63VarG);
        return w63VarS3 != null ? w63VarS3 : w63VarG;
    }

    public final w63 s(boolean z, Type type, w63 w63Var) {
        return z ? (w63) this.b.putIfAbsent(type, w63Var) : (w63) this.a.putIfAbsent(type, w63Var);
    }

    public Function t(Type type, Type type2) {
        Map map = (Map) this.g.get(type);
        if (map == null) {
            return null;
        }
        return (Function) map.get(type2);
    }

    public void u() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((ed3) it.next()).init(this);
        }
    }

    public void v(Class cls, Class cls2) {
        ConcurrentMap concurrentMap = this.e;
        if (cls2 == null) {
            concurrentMap.remove(cls);
        } else {
            concurrentMap.put(cls, cls2);
        }
        this.a.remove(cls);
        this.b.remove(cls);
    }

    public w63 w(Type type, w63 w63Var) {
        ConcurrentMap concurrentMap = this.a;
        return w63Var == null ? (w63) concurrentMap.remove(type) : (w63) concurrentMap.put(type, w63Var);
    }

    public boolean x(ed3 ed3Var) {
        for (int size = this.i.size() - 1; size >= 0; size--) {
            if (this.i.get(size) == ed3Var) {
                return false;
            }
        }
        ed3Var.init(this);
        this.i.add(0, ed3Var);
        return true;
    }

    public void y(long j, w63 w63Var) {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null && contextClassLoader != td2.class.getClassLoader()) {
            int iIdentityHashCode = System.identityHashCode(contextClassLoader);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.c.get(Integer.valueOf(iIdentityHashCode));
            if (concurrentHashMap == null) {
                this.c.putIfAbsent(Integer.valueOf(iIdentityHashCode), new ConcurrentHashMap());
                concurrentHashMap = (ConcurrentHashMap) this.c.get(Integer.valueOf(iIdentityHashCode));
            }
            concurrentHashMap.putIfAbsent(Long.valueOf(j), w63Var);
        }
        this.d.putIfAbsent(Long.valueOf(j), w63Var);
    }

    public Function z(Type type, Type type2, Function function) {
        Map map = (Map) this.g.get(type);
        if (map == null) {
            this.g.putIfAbsent(type, new ConcurrentHashMap());
            map = (Map) this.g.get(type);
        }
        return (Function) map.put(type2, function);
    }
}
