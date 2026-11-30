package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qb3 implements w63 {
    public static final Class n;
    public static final Class o;
    public static final Class p;
    public static final Class q;
    public static final Class r;
    public static final Class s;
    public static final Class t;
    public static final Class u;
    public static final Class v;
    public static final Class w;
    public static qb3 x;
    public final Type b;
    public final Class c;
    public final Class d;
    public final long e;
    public final Type f;
    public final Class g;
    public final String h;
    public final long i;
    public final Function j;
    public Object k;
    public w63 l;
    public volatile boolean m;

    static {
        Set set = Collections.EMPTY_SET;
        n = set.getClass();
        List list = Collections.EMPTY_LIST;
        o = list.getClass();
        p = Collections.singleton(0).getClass();
        q = Collections.singletonList(0).getClass();
        r = Arrays.asList(0).getClass();
        s = Collections.unmodifiableCollection(list).getClass();
        t = Collections.unmodifiableList(list).getClass();
        u = Collections.unmodifiableSet(set).getClass();
        v = Collections.unmodifiableSortedSet(Collections.emptySortedSet()).getClass();
        w = Collections.unmodifiableNavigableSet(Collections.emptyNavigableSet()).getClass();
        x = new qb3(ArrayList.class, ArrayList.class, ArrayList.class, Object.class, null);
    }

    public qb3(Type type, Class cls, Class cls2, Type type2, Function function) {
        this.b = type;
        this.c = cls;
        this.d = cls2;
        this.e = wq1.a(c55.o(cls2));
        this.f = type2;
        Class clsJ = c55.j(type2);
        this.g = clsJ;
        this.j = function;
        String strO = clsJ != null ? c55.o(clsJ) : null;
        this.h = strO;
        this.i = strO != null ? wq1.a(strO) : 0L;
    }

    public static /* synthetic */ Object a(Object obj) {
        return EnumSet.copyOf((Collection) obj);
    }

    public static /* synthetic */ Object b(Object obj) {
        return Collections.singleton(((List) obj).get(0));
    }

    public static /* synthetic */ Object c(Object obj) {
        return Arrays.asList(((List) obj).toArray());
    }

    public static /* synthetic */ Object d(Object obj) {
        return Collections.singletonList(((List) obj).get(0));
    }

    public static /* synthetic */ Object e(Object obj) {
        return Collections.unmodifiableNavigableSet((NavigableSet) obj);
    }

    public static /* synthetic */ Object f(Object obj) {
        return EnumSet.copyOf((Collection) obj);
    }

    public static /* synthetic */ List g(List list) {
        return Collections.singletonList(list.get(0));
    }

    public static /* synthetic */ Collection h(Collection collection) {
        return Collections.singletonList(collection.iterator().next());
    }

    public static /* synthetic */ Object i(Object obj) {
        return Collections.unmodifiableSet((Set) obj);
    }

    public static /* synthetic */ Collection j(Collection collection) {
        return Collections.singleton(collection.iterator().next());
    }

    public static /* synthetic */ Object k(Object obj) {
        return Collections.unmodifiableList((List) obj);
    }

    public static /* synthetic */ Object l(Object obj) {
        return Collections.unmodifiableCollection((Collection) obj);
    }

    public static /* synthetic */ Object m(Object obj) {
        return Collections.unmodifiableSortedSet((SortedSet) obj);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0176  */
    /* JADX WARN: Code duplicated, block: B:117:0x019b  */
    /* JADX WARN: Code duplicated, block: B:123:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:124:0x01be  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:136:0x01df  */
    /* JADX WARN: Code duplicated, block: B:140:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x01fb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0209  */
    /* JADX WARN: Code duplicated, block: B:154:0x0213  */
    /* JADX WARN: Code duplicated, block: B:156:0x021d  */
    /* JADX WARN: Code duplicated, block: B:159:0x022c A[Catch: IllegalAccessException | NoSuchFieldException -> 0x0230, TryCatch #0 {IllegalAccessException | NoSuchFieldException -> 0x0230, blocks: (B:157:0x0220, B:159:0x022c, B:162:0x0233), top: B:167:0x0220 }] */
    /* JADX WARN: Code duplicated, block: B:169:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    public static w63 n(Type type, Class cls, long j) {
        Type type2;
        Type rawType;
        Class cls2;
        Class cls3;
        Function function;
        Class cls4;
        String typeName;
        Field field;
        Function jb3Var;
        Function functionC;
        Function ib3Var;
        if (cls == type && "".equals(cls.getSimpleName())) {
            type = cls.getGenericSuperclass();
            cls = cls.getSuperclass();
        }
        Type type3 = type;
        byte b = 0;
        Type type4 = Object.class;
        if (!(type3 instanceof ParameterizedType)) {
            if (cls != null) {
                Type genericSuperclass = cls.getGenericSuperclass();
                if (genericSuperclass instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
                    rawType = parameterizedType.getRawType();
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    if (actualTypeArguments.length == 1) {
                        type4 = actualTypeArguments[0];
                    }
                }
                if (cls == null) {
                    cls = c55.j(rawType);
                }
                cls2 = cls;
                cls3 = ArrayList.class;
                if (cls2 != Iterable.class || cls2 == Collection.class || cls2 == List.class || cls2 == AbstractCollection.class || cls2 == AbstractList.class) {
                    function = null;
                    cls4 = cls3;
                } else {
                    cls4 = LinkedList.class;
                    if (cls2 == Queue.class || cls2 == Deque.class || cls2 == AbstractSequentialList.class) {
                        function = null;
                    } else {
                        if (cls2 == Set.class || cls2 == AbstractSet.class) {
                            cls4 = HashSet.class;
                        } else {
                            if (cls2 == EnumSet.class) {
                                ib3Var = new ta3();
                            } else {
                                if (cls2 == NavigableSet.class || cls2 == SortedSet.class) {
                                    function = null;
                                } else {
                                    if (cls2 == p) {
                                        functionC = new lb3();
                                    } else if (cls2 == q) {
                                        functionC = new mb3();
                                    } else if (cls2 == r) {
                                        functionC = new nb3();
                                    } else if (cls2 == s) {
                                        functionC = new ob3();
                                    } else if (cls2 == t) {
                                        functionC = new pb3();
                                    } else if (cls2 == u) {
                                        functionC = new ua3();
                                        cls3 = LinkedHashSet.class;
                                    } else {
                                        if (cls2 == v) {
                                            jb3Var = new va3();
                                        } else if (cls2 == w) {
                                            jb3Var = new wa3();
                                        } else {
                                            String typeName2 = cls2.getTypeName();
                                            typeName2.getClass();
                                            if (typeName2.equals("java.util.Collections$SynchronizedSortedSet")) {
                                                jb3Var = new jb3();
                                            } else if (typeName2.equals("com.google.common.collect.p")) {
                                                functionC = bz1.c();
                                            } else if (typeName2.equals("java.util.Collections$SynchronizedSet")) {
                                                ib3Var = new ib3();
                                            } else if (typeName2.equals("com.google.common.collect.i0")) {
                                                functionC = bz1.c();
                                            } else if (typeName2.equals("java.util.Collections$SynchronizedCollection")) {
                                                functionC = new eb3();
                                            } else if (typeName2.equals("wi4")) {
                                                functionC = bz1.e();
                                            } else if (typeName2.equals("java.util.Collections$SynchronizedRandomAccessList")) {
                                                functionC = new xa3();
                                            } else if (typeName2.equals("java.util.Collections$SynchronizedNavigableSet")) {
                                                jb3Var = new kb3();
                                            } else {
                                                if (!typeName2.equals("com.google.common.collect.SingletonImmutableList")) {
                                                    if (!typeName2.equals("com.google.common.collect.v")) {
                                                        if (typeName2.equals("dm2$b")) {
                                                            function = null;
                                                            cls4 = cls3;
                                                        } else if (!typeName2.equals("com.google.common.collect.Lists.TransformingSequentialList")) {
                                                            if (!typeName2.equals("com.google.common.collect.b$h")) {
                                                                if (!typeName2.equals("com.google.common.collect.l0")) {
                                                                    function = null;
                                                                    cls4 = cls2;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    functionC = bz1.e();
                                                }
                                                functionC = bz1.c();
                                            }
                                        }
                                        function = jb3Var;
                                    }
                                    function = functionC;
                                    cls4 = cls3;
                                }
                                cls4 = TreeSet.class;
                            }
                            cls4 = HashSet.class;
                            function = ib3Var;
                        }
                        function = null;
                    }
                }
                typeName = type3.getTypeName();
                typeName.getClass();
                switch (typeName.hashCode()) {
                    case -1815537371:
                        if (!typeName.equals("kotlin.collections.EmptyList")) {
                            b = -1;
                        }
                        break;
                    case -413656092:
                        if (!typeName.equals("java.util.Collections$EmptySet")) {
                            b = -1;
                        } else {
                            b = 1;
                        }
                        break;
                    case 61358428:
                        if (!typeName.equals("java.util.Collections$EmptyList")) {
                            b = -1;
                        } else {
                            b = 2;
                        }
                        break;
                    case 357082875:
                        if (!typeName.equals("kotlin.collections.EmptySet")) {
                            b = -1;
                        } else {
                            b = 3;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                    case 3:
                        Class cls5 = (Class) type3;
                        try {
                            field = cls5.getField("INSTANCE");
                            if (!field.isAccessible()) {
                                field.setAccessible(true);
                            }
                            return new qb3(cls5, field.get(null));
                        } catch (IllegalAccessException | NoSuchFieldException e) {
                            throw new IllegalStateException("Failed to get singleton of " + type3, e);
                        }
                    case 1:
                        return new qb3((Class) type3, Collections.EMPTY_SET);
                    case 2:
                        return new qb3((Class) type3, Collections.EMPTY_LIST);
                    default:
                        if (type2 == String.class || function != null) {
                            return (type2 == Long.class || function != null) ? new qb3(type3, cls2, cls4, type2, function) : new rb3(cls2, cls4);
                        }
                        return new ub3(cls2, cls4);
                }
            }
            type2 = type4;
            rawType = type3;
            if (cls == null) {
                cls = c55.j(rawType);
            }
            cls2 = cls;
            cls3 = ArrayList.class;
            if (cls2 != Iterable.class) {
                function = null;
                cls4 = cls3;
            } else {
                function = null;
                cls4 = cls3;
            }
            typeName = type3.getTypeName();
            typeName.getClass();
            switch (typeName.hashCode()) {
                case -1815537371:
                    if (!typeName.equals("kotlin.collections.EmptyList")) {
                        b = -1;
                    }
                    break;
                case -413656092:
                    if (!typeName.equals("java.util.Collections$EmptySet")) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                    break;
                case 61358428:
                    if (!typeName.equals("java.util.Collections$EmptyList")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    break;
                case 357082875:
                    if (!typeName.equals("kotlin.collections.EmptySet")) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                case 3:
                    Class cls6 = (Class) type3;
                    field = cls6.getField("INSTANCE");
                    if (!field.isAccessible()) {
                        field.setAccessible(true);
                    }
                    return new qb3(cls6, field.get(null));
                case 1:
                    return new qb3((Class) type3, Collections.EMPTY_SET);
                case 2:
                    return new qb3((Class) type3, Collections.EMPTY_LIST);
                default:
                    if (type2 == String.class) {
                    }
                    if (type2 == Long.class) {
                    }
            }
        }
        ParameterizedType parameterizedType2 = (ParameterizedType) type3;
        rawType = parameterizedType2.getRawType();
        Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
        if (actualTypeArguments2.length == 1) {
            type4 = actualTypeArguments2[0];
        }
        type2 = type4;
        if (cls == null) {
            cls = c55.j(rawType);
        }
        cls2 = cls;
        cls3 = ArrayList.class;
        if (cls2 != Iterable.class) {
            function = null;
            cls4 = cls3;
        } else {
            function = null;
            cls4 = cls3;
        }
        typeName = type3.getTypeName();
        typeName.getClass();
        switch (typeName.hashCode()) {
            case -1815537371:
                if (!typeName.equals("kotlin.collections.EmptyList")) {
                    b = -1;
                }
                break;
            case -413656092:
                if (!typeName.equals("java.util.Collections$EmptySet")) {
                    b = 1;
                } else {
                    b = -1;
                }
                break;
            case 61358428:
                if (!typeName.equals("java.util.Collections$EmptyList")) {
                    b = 2;
                } else {
                    b = -1;
                }
                break;
            case 357082875:
                if (!typeName.equals("kotlin.collections.EmptySet")) {
                    b = 3;
                } else {
                    b = -1;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 3:
                Class cls7 = (Class) type3;
                field = cls7.getField("INSTANCE");
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                return new qb3(cls7, field.get(null));
            case 1:
                return new qb3((Class) type3, Collections.EMPTY_SET);
            case 2:
                return new qb3((Class) type3, Collections.EMPTY_LIST);
            default:
                if (type2 == String.class) {
                }
                if (type2 == Long.class) {
                }
        }
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        if (collection.size() == 0 && this.c == List.class) {
            List list = Collections.EMPTY_LIST;
            Function function = this.j;
            return function != null ? function.apply(list) : list;
        }
        hd3 hd3VarI = ce2.i();
        Collection arrayList = this.d == ArrayList.class ? new ArrayList(collection.size()) : (Collection) createInstance(0L);
        for (Object objCreateInstance : collection) {
            if (objCreateInstance == null) {
                arrayList.add(null);
            } else {
                Class<?> cls = objCreateInstance.getClass();
                if ((cls == ie2.class || cls == c55.a) && this.g != cls) {
                    w63 w63VarP = this.l;
                    if (w63VarP == null) {
                        w63VarP = hd3VarI.p(this.f);
                        this.l = w63VarP;
                    }
                    objCreateInstance = w63VarP.createInstance((ie2) objCreateInstance, 0L);
                } else {
                    Type type = this.f;
                    if (cls != type) {
                        Function functionT = hd3VarI.t(cls, type);
                        if (functionT != null) {
                            objCreateInstance = functionT.apply(objCreateInstance);
                        } else if (objCreateInstance instanceof Map) {
                            Map map = (Map) objCreateInstance;
                            w63 w63VarP2 = this.l;
                            if (w63VarP2 == null) {
                                w63VarP2 = hd3VarI.p(this.f);
                                this.l = w63VarP2;
                            }
                            objCreateInstance = w63VarP2.createInstance(map, 0L);
                        } else if (objCreateInstance instanceof Collection) {
                            w63 w63VarP3 = this.l;
                            if (w63VarP3 == null) {
                                w63VarP3 = hd3VarI.p(this.f);
                                this.l = w63VarP3;
                            }
                            objCreateInstance = w63VarP3.createInstance((Collection) objCreateInstance);
                        } else if (!this.g.isInstance(objCreateInstance)) {
                            if (!Enum.class.isAssignableFrom(this.g)) {
                                StringBuilder sb = new StringBuilder("can not convert from ");
                                sb.append(cls);
                                mf2.a(sb, " to ", this.f);
                                return null;
                            }
                            w63 w63VarP4 = this.l;
                            if (w63VarP4 == null) {
                                w63VarP4 = hd3VarI.p(this.f);
                                this.l = w63VarP4;
                            }
                            if (w63VarP4 instanceof x93) {
                                objCreateInstance = ((x93) w63VarP4).a((String) objCreateInstance);
                            } else {
                                if (!(w63VarP4 instanceof w93)) {
                                    StringBuilder sb2 = new StringBuilder("can not convert from ");
                                    sb2.append(cls);
                                    mf2.a(sb2, " to ", this.f);
                                    return null;
                                }
                                objCreateInstance = ((w93) w63VarP4).a((String) objCreateInstance);
                            }
                        }
                    }
                }
                arrayList.add(objCreateInstance);
            }
        }
        Function function2 = this.j;
        return function2 != null ? function2.apply(arrayList) : arrayList;
    }

    @Override // defpackage.w63
    public Function getBuildFunction() {
        return this.j;
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:120:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:123:0x0208  */
    /* JADX WARN: Code duplicated, block: B:127:0x021f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0224 A[RETURN] */
    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        Function hb3Var;
        Collection collection;
        vd2 vd2Var;
        Function function;
        w63 w63VarJ0;
        Type type2;
        w63 w63Var;
        Type type3;
        w63 w63VarT;
        Type type4;
        w63 w63Var2;
        Object jSONBObject;
        Object jSONBObject2;
        String strD2;
        Collection collection2;
        Type[] actualTypeArguments;
        Collection treeSet;
        ArrayList arrayList;
        Object jSONBObject3;
        Function fb3Var;
        Function cb3Var;
        if (xf2Var.Z0()) {
            return null;
        }
        w63 w63VarT2 = xf2Var.T(this.c, 0L, j);
        Function function2 = this.j;
        Class objectClass = this.d;
        if (w63VarT2 == null) {
            hb3Var = function2;
        } else {
            objectClass = w63VarT2.getObjectClass();
            if (objectClass == s) {
                fb3Var = new ya3();
            } else if (objectClass == t) {
                fb3Var = new za3();
            } else if (objectClass == u) {
                hb3Var = new ab3();
                objectClass = LinkedHashSet.class;
            } else {
                if (objectClass == v) {
                    cb3Var = new bb3();
                } else if (objectClass == w) {
                    cb3Var = new cb3();
                } else if (objectClass == p) {
                    fb3Var = new db3();
                } else if (objectClass == q) {
                    fb3Var = new fb3();
                } else {
                    String typeName = objectClass.getTypeName();
                    typeName.getClass();
                    if (typeName.equals("t71") || typeName.equals("x71")) {
                        return w63VarT2.readObject(xf2Var, type, obj, j);
                    }
                    hb3Var = function2;
                }
                hb3Var = cb3Var;
                objectClass = TreeSet.class;
            }
            hb3Var = fb3Var;
            objectClass = ArrayList.class;
        }
        int iQ2 = xf2Var.Q2();
        if (iQ2 > 0 && this.l == null) {
            this.l = xf2Var.b0().j(this.f);
        }
        int i = 0;
        if (objectClass == r) {
            Object[] objArr = new Object[iQ2];
            Collection collectionAsList = Arrays.asList(objArr);
            while (i < iQ2) {
                if (xf2Var.E0()) {
                    String strD3 = xf2Var.D2();
                    if ("..".equals(strD3)) {
                        jSONBObject3 = collectionAsList;
                    } else {
                        xf2Var.b(collectionAsList, i, oe2.j(strD3));
                        jSONBObject3 = null;
                    }
                } else {
                    jSONBObject3 = this.l.readJSONBObject(xf2Var, this.f, Integer.valueOf(i), j);
                }
                objArr[i] = jSONBObject3;
                i++;
            }
            return collectionAsList;
        }
        if (objectClass == ArrayList.class) {
            if (iQ2 > 0) {
                treeSet = arrayList;
                arrayList = new ArrayList(iQ2);
            } else {
                treeSet = arrayList;
                arrayList = new ArrayList();
            }
        } else if (objectClass == vd2.class) {
            if (iQ2 > 0) {
                treeSet = vd2Var;
                vd2Var = new vd2(iQ2);
            } else {
                treeSet = vd2Var;
                vd2Var = new vd2();
            }
        } else if (objectClass == HashSet.class) {
            treeSet = new HashSet();
        } else if (objectClass == LinkedHashSet.class) {
            treeSet = new LinkedHashSet();
        } else if (objectClass == TreeSet.class) {
            treeSet = new TreeSet();
        } else if (objectClass == n) {
            treeSet = Collections.EMPTY_SET;
        } else if (objectClass == o) {
            treeSet = Collections.EMPTY_LIST;
        } else if (objectClass == q) {
            Collection arrayList2 = new ArrayList();
            hb3Var = new gb3();
            treeSet = arrayList2;
        } else if (objectClass == t) {
            Collection arrayList3 = new ArrayList();
            hb3Var = new za3();
            treeSet = arrayList3;
        } else {
            if (objectClass == null || !EnumSet.class.isAssignableFrom(objectClass)) {
                if (objectClass == null || objectClass == this.b) {
                    treeSet = (Collection) createInstance(xf2Var.b0().h() | j);
                } else {
                    try {
                        collection = (Collection) objectClass.newInstance();
                    } catch (IllegalAccessException | InstantiationException e) {
                        od2.a(xf2Var.s0("create instance error " + objectClass), e);
                        return null;
                    }
                }
                function = hb3Var;
                w63VarJ0 = this.l;
                type2 = this.f;
                if (type instanceof ParameterizedType) {
                    actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                    if (actualTypeArguments.length == 1 && (type2 = actualTypeArguments[0]) != this.f) {
                        w63VarJ0 = xf2Var.j0(type2);
                    }
                }
                w63Var = w63VarJ0;
                type3 = type2;
                while (i < iQ2) {
                    if (xf2Var.E0()) {
                        strD2 = xf2Var.D2();
                        if ("..".equals(strD2)) {
                            collection2 = collection;
                        } else {
                            xf2Var.b(collection, i, oe2.j(strD2));
                            if (collection instanceof List) {
                                collection2 = null;
                            } else {
                                type4 = type3;
                                w63Var2 = w63Var;
                            }
                            i++;
                            w63Var = w63Var2;
                            type3 = type4;
                        }
                        jSONBObject = collection2;
                        type4 = type3;
                    } else {
                        w63VarT = xf2Var.T(this.g, this.i, j);
                        if (w63VarT != null) {
                            type4 = type3;
                            jSONBObject = w63VarT.readJSONBObject(xf2Var, type4, Integer.valueOf(i), j);
                        } else {
                            type4 = type3;
                            w63Var2 = w63Var;
                            jSONBObject2 = w63Var2.readJSONBObject(xf2Var, type4, Integer.valueOf(i), j);
                        }
                        collection.add(jSONBObject2);
                        i++;
                        w63Var = w63Var2;
                        type3 = type4;
                    }
                    w63Var2 = w63Var;
                    jSONBObject2 = jSONBObject;
                    collection.add(jSONBObject2);
                    i++;
                    w63Var = w63Var2;
                    type3 = type4;
                }
                if (function != null) {
                    return function.apply(collection);
                }
                return collection;
            }
            Collection hashSet = new HashSet();
            hb3Var = new hb3();
            treeSet = hashSet;
        }
        collection = treeSet;
        function = hb3Var;
        w63VarJ0 = this.l;
        type2 = this.f;
        if (type instanceof ParameterizedType) {
            actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                w63VarJ0 = xf2Var.j0(type2);
            }
        }
        w63Var = w63VarJ0;
        type3 = type2;
        while (i < iQ2) {
            if (xf2Var.E0()) {
                strD2 = xf2Var.D2();
                if ("..".equals(strD2)) {
                    collection2 = collection;
                } else {
                    xf2Var.b(collection, i, oe2.j(strD2));
                    if (collection instanceof List) {
                        collection2 = null;
                    } else {
                        type4 = type3;
                        w63Var2 = w63Var;
                    }
                    i++;
                    w63Var = w63Var2;
                    type3 = type4;
                }
                jSONBObject = collection2;
                type4 = type3;
            } else {
                w63VarT = xf2Var.T(this.g, this.i, j);
                if (w63VarT != null) {
                    type4 = type3;
                    jSONBObject = w63VarT.readJSONBObject(xf2Var, type4, Integer.valueOf(i), j);
                } else {
                    type4 = type3;
                    w63Var2 = w63Var;
                    jSONBObject2 = w63Var2.readJSONBObject(xf2Var, type4, Integer.valueOf(i), j);
                }
                collection.add(jSONBObject2);
                i++;
                w63Var = w63Var2;
                type3 = type4;
            }
            w63Var2 = w63Var;
            jSONBObject2 = jSONBObject;
            collection.add(jSONBObject2);
            i++;
            w63Var = w63Var2;
            type3 = type4;
        }
        if (function != null) {
            return function.apply(collection);
        }
        return collection;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Object object;
        xf2$c xf2_cB0 = xf2Var.b0();
        if (this.l == null) {
            this.l = xf2_cB0.j(this.f);
        }
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, 0L);
        }
        if (xf2Var.Q1()) {
            return null;
        }
        Collection hashSet = xf2Var.d1() ? new HashSet() : (Collection) createInstance(j | xf2_cB0.h());
        char cU = xf2Var.U();
        if (cU == '\"') {
            String strE2 = xf2Var.E2();
            if (this.g == String.class) {
                xf2Var.Q0();
                hashSet.add(strE2);
                return hashSet;
            }
            if (strE2.isEmpty()) {
                xf2Var.Q0();
                return null;
            }
            Function functionT = xf2_cB0.o().t(String.class, this.f);
            if (functionT == null) {
                he2.a(xf2Var.r0());
                return null;
            }
            Object objApply = functionT.apply(strE2);
            xf2Var.Q0();
            hashSet.add(objApply);
            return hashSet;
        }
        int i = 0;
        if (cU != '[') {
            Class cls = this.g;
            if ((cls == Object.class || this.l == null) && !(cls == Object.class && xf2Var.D0())) {
                he2.a(xf2Var.r0());
                return null;
            }
            hashSet.add(this.l.readObject(xf2Var, this.f, 0, 0L));
            Function function = this.j;
            return function != null ? (Collection) function.apply(hashSet) : hashSet;
        }
        xf2Var.N0();
        w63 w63VarJ0 = this.l;
        Type type2 = this.f;
        if (type != this.b && (type instanceof ParameterizedType)) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 1 && (type2 = actualTypeArguments[0]) != this.f) {
                w63VarJ0 = xf2Var.j0(type2);
            }
        }
        w63 w63Var = w63VarJ0;
        Type type3 = type2;
        while (!xf2Var.O0()) {
            if (type3 == String.class) {
                object = xf2Var.E2();
            } else {
                if (w63Var == null) {
                    he2.a(xf2Var.s0("TODO : " + type3));
                    return null;
                }
                if (xf2Var.E0()) {
                    String strD2 = xf2Var.D2();
                    if ("..".equals(strD2)) {
                        object = this;
                    } else {
                        xf2Var.b(hashSet, i, oe2.j(strD2));
                    }
                    i++;
                } else {
                    object = w63Var.readObject(xf2Var, type3, Integer.valueOf(i), 0L);
                }
            }
            hashSet.add(object);
            xf2Var.Q0();
            i++;
        }
        xf2Var.Q0();
        Function function2 = this.j;
        return function2 != null ? function2.apply(hashSet) : hashSet;
    }

    public qb3(Class cls, Object obj) {
        this(cls, cls, cls, Object.class, null);
        this.k = obj;
    }

    @Override // defpackage.w63
    public Object createInstance(long j) {
        ae2 ae2Var;
        Class cls = this.d;
        if (cls == ArrayList.class) {
            return md2.c == 8 ? new ArrayList(10) : new ArrayList();
        }
        if (cls == LinkedList.class) {
            return new LinkedList();
        }
        if (cls == HashSet.class) {
            return new HashSet();
        }
        if (cls == LinkedHashSet.class) {
            return new LinkedHashSet();
        }
        if (cls == TreeSet.class) {
            return new TreeSet();
        }
        Object obj = this.k;
        if (obj != null) {
            return obj;
        }
        if (cls != null) {
            if (this.m) {
                ae2Var = null;
            } else {
                try {
                    return this.d.newInstance();
                } catch (IllegalAccessException | InstantiationException unused) {
                    this.m = true;
                    ae2Var = new ae2("create list error, type " + this.d);
                }
            }
            if (this.m && List.class.isAssignableFrom(this.d.getSuperclass())) {
                try {
                    return this.d.getSuperclass().newInstance();
                } catch (IllegalAccessException | InstantiationException unused2) {
                    this.m = true;
                    ae2Var = new ae2("create list error, type " + this.d);
                }
            }
            if (ae2Var != null) {
                throw ae2Var;
            }
        }
        return new ArrayList();
    }
}
