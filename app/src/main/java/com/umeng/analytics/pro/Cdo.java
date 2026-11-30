package com.umeng.analytics.pro;

import com.umeng.analytics.pro.Cdo;
import com.umeng.analytics.pro.dl;
import defpackage.pn5;
import defpackage.qn5;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: renamed from: com.umeng.analytics.pro.do, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class Cdo<T extends Cdo<?, ?>, F extends dl> implements de<T, F> {
    private static final Map<Class<? extends el>, em> c;
    protected Object a;
    protected F b;

    static {
        HashMap map = new HashMap();
        c = map;
        map.put(en.class, new do$b(null));
        map.put(eo.class, new do$d(null));
    }

    public Cdo(Cdo<T, F> cdo) {
        if (!cdo.getClass().equals(getClass())) {
            pn5.a();
            throw null;
        }
        this.b = cdo.b;
        this.a = a(cdo.a);
    }

    private static Object a(Object obj) {
        if (obj instanceof de) {
            return ((de) obj).deepCopy();
        }
        if (obj instanceof ByteBuffer) {
            return df.d((ByteBuffer) obj);
        }
        if (obj instanceof List) {
            return a((List) obj);
        }
        if (obj instanceof Set) {
            return a((Set) obj);
        }
        return obj instanceof Map ? a((Map<Object, Object>) obj) : obj;
    }

    public abstract F a(short s);

    public abstract Object a(ed edVar, dy dyVar) throws dk;

    public abstract Object a(ed edVar, short s) throws dk;

    public abstract void a(ed edVar) throws dk;

    public abstract void b(F f, Object obj) throws ClassCastException;

    public abstract void b(ed edVar) throws dk;

    public boolean b(int i) {
        return b(a((short) i));
    }

    public abstract dy c(F f);

    public boolean c() {
        return this.b != null;
    }

    @Override // com.umeng.analytics.pro.de
    public final void clear() {
        this.b = null;
        this.a = null;
    }

    public abstract ei d();

    @Override // com.umeng.analytics.pro.de
    public void read(ed edVar) throws dk {
        c.get(edVar.D()).b().b(edVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(" ");
        if (a() != null) {
            Object objB = b();
            sb.append(c(a()).a);
            sb.append(":");
            if (objB instanceof ByteBuffer) {
                df.a((ByteBuffer) objB, sb);
            } else {
                sb.append(objB.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.de
    public void write(ed edVar) throws dk {
        c.get(edVar.D()).b().a(edVar, this);
    }

    public Object b() {
        return this.a;
    }

    public boolean b(F f) {
        return this.b == f;
    }

    public Cdo(F f, Object obj) {
        a(f, obj);
    }

    public Cdo() {
        this.b = null;
        this.a = null;
    }

    private static Map a(Map<Object, Object> map) {
        HashMap map2 = new HashMap();
        for (Map$Entry<Object, Object> map$Entry : map.entrySet()) {
            map2.put(a(map$Entry.getKey()), a(map$Entry.getValue()));
        }
        return map2;
    }

    private static Set a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(a(it.next()));
        }
        return hashSet;
    }

    private static List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public F a() {
        return this.b;
    }

    public Object a(F f) {
        if (f == this.b) {
            return b();
        }
        StringBuilder sb = new StringBuilder("Cannot get the value of field ");
        sb.append(f);
        qn5.a(sb, " because union's set field is ", this.b);
        return null;
    }

    public Object a(int i) {
        return a(a((short) i));
    }

    public void a(F f, Object obj) {
        b(f, obj);
        this.b = f;
        this.a = obj;
    }

    public void a(int i, Object obj) {
        a(a((short) i), obj);
    }
}
