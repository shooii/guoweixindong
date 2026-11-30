package defpackage;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.TreeSet;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ub3 implements w63 {
    public final Class b;
    public final Class c;

    public ub3(Class cls, Class cls2) {
        this.b = cls;
        this.c = cls2;
    }

    public static /* synthetic */ Collection a(Collection collection) {
        return Collections.singleton(collection.iterator().next());
    }

    public static /* synthetic */ Collection b(Collection collection) {
        return Collections.singletonList(collection.iterator().next());
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        if (this.b.isInstance(collection)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof String)) {
                }
            }
            return collection;
        }
        Collection collection2 = (Collection) createInstance(0L);
        for (Object obj : collection) {
            if (obj == null || (obj instanceof String)) {
                collection2.add(obj);
            } else {
                collection2.add(td2.s(obj));
            }
        }
        return collection2;
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return this.b;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        vd2 vd2Var;
        Collection arrayList;
        ArrayList arrayList2;
        Class objectClass = this.c;
        Function functionC = null;
        if (xf2Var.Z0()) {
            return null;
        }
        w63 w63VarT = xf2Var.T(this.b, 0L, j);
        if (w63VarT != null) {
            objectClass = w63VarT.getObjectClass();
        }
        int i = 0;
        if (objectClass == qb3.r) {
            int iQ2 = xf2Var.Q2();
            String[] strArr = new String[iQ2];
            while (i < iQ2) {
                strArr[i] = xf2Var.E2();
                i++;
            }
            return Arrays.asList(strArr);
        }
        int iQ3 = xf2Var.Q2();
        if (objectClass == ArrayList.class) {
            if (iQ3 > 0) {
                arrayList = arrayList2;
                arrayList2 = new ArrayList(iQ3);
            } else {
                arrayList = arrayList2;
                arrayList2 = new ArrayList();
            }
        } else if (objectClass == vd2.class) {
            if (iQ3 > 0) {
                arrayList = vd2Var;
                vd2Var = new vd2(iQ3);
            } else {
                arrayList = vd2Var;
                vd2Var = new vd2();
            }
        } else if (objectClass == qb3.s) {
            ArrayList arrayList3 = new ArrayList();
            functionC = new ya3();
            arrayList = arrayList3;
        } else if (objectClass == qb3.t) {
            ArrayList arrayList4 = new ArrayList();
            functionC = new za3();
            arrayList = arrayList4;
        } else if (objectClass == qb3.u) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            functionC = new ab3();
            arrayList = linkedHashSet;
        } else if (objectClass == qb3.v) {
            TreeSet treeSet = new TreeSet();
            functionC = new bb3();
            arrayList = treeSet;
        } else if (objectClass == qb3.w) {
            TreeSet treeSet2 = new TreeSet();
            functionC = new cb3();
            arrayList = treeSet2;
        } else if (objectClass == qb3.p) {
            ArrayList arrayList5 = new ArrayList();
            functionC = new sb3();
            arrayList = arrayList5;
        } else if (objectClass == qb3.q) {
            ArrayList arrayList6 = new ArrayList();
            functionC = new tb3();
            arrayList = arrayList6;
        } else if (objectClass == null || objectClass == this.b) {
            arrayList = (Collection) createInstance(xf2Var.b0().h() | j);
        } else {
            String typeName = objectClass.getTypeName();
            typeName.getClass();
            if (typeName.equals("com.google.common.collect.p")) {
                ArrayList arrayList7 = new ArrayList();
                functionC = bz1.c();
                arrayList = arrayList7;
            } else if (typeName.equals("com.google.common.collect.v")) {
                ArrayList arrayList8 = new ArrayList();
                functionC = bz1.e();
                arrayList = arrayList8;
            } else if (typeName.equals("dm2$b")) {
                arrayList = new ArrayList();
            } else if (typeName.equals("com.google.common.collect.Lists.TransformingSequentialList")) {
                arrayList = new LinkedList();
            } else {
                try {
                    arrayList = (Collection) objectClass.newInstance();
                } catch (IllegalAccessException | InstantiationException e) {
                    od2.a(xf2Var.s0("create instance error " + objectClass), e);
                    return null;
                }
            }
        }
        while (i < iQ3) {
            arrayList.add(xf2Var.E2());
            i++;
        }
        return functionC != null ? (Collection) functionC.apply(arrayList) : arrayList;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, 0L);
        }
        if (xf2Var.Q1()) {
            return null;
        }
        Collection hashSet = xf2Var.d1() ? new HashSet() : (Collection) createInstance(j | xf2Var.b0().h());
        char cU = xf2Var.U();
        if (cU == '[') {
            xf2Var.N0();
            while (!xf2Var.O0()) {
                hashSet.add(xf2Var.E2());
            }
        } else {
            if (cU != '\"' && cU != '\'' && cU != '{') {
                he2.a(xf2Var.r0());
                return null;
            }
            String strE2 = xf2Var.E2();
            if (!strE2.isEmpty()) {
                hashSet.add(strE2);
            }
        }
        xf2Var.Q0();
        return hashSet;
    }

    @Override // defpackage.w63
    public Object createInstance(long j) {
        Class cls = this.c;
        if (cls == ArrayList.class) {
            return new ArrayList();
        }
        if (cls == LinkedList.class) {
            return new LinkedList();
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException unused) {
            le2.a("create list error, type ", this.c);
            return null;
        }
    }
}
