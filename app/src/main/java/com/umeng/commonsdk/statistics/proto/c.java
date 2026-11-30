package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.dl;
import com.umeng.analytics.pro.dq;
import com.umeng.analytics.pro.dr;
import com.umeng.analytics.pro.ds;
import com.umeng.analytics.pro.dt;
import com.umeng.analytics.pro.dv;
import com.umeng.analytics.pro.dx;
import com.umeng.analytics.pro.dy;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.ee;
import com.umeng.analytics.pro.ei;
import com.umeng.analytics.pro.ek;
import com.umeng.analytics.pro.el;
import com.umeng.analytics.pro.em;
import com.umeng.analytics.pro.en;
import com.umeng.analytics.pro.eo;
import com.umeng.analytics.pro.ep;
import defpackage.sk5;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c implements de<c, c$e>, Serializable, Cloneable {
    public static final Map<c$e, dq> d;
    private static final long e = -5764118265293965743L;
    private static final ei f = new ei("IdTracking");
    private static final dy g = new dy("snapshots", ek.k, 1);
    private static final dy h = new dy("journals", ek.m, 2);
    private static final dy i = new dy("checksum", (byte) 11, 3);
    private static final Map<Class<? extends el>, em> j;
    public Map<String, b> a;
    public List<a> b;
    public String c;
    private c$e[] k;

    static {
        HashMap map = new HashMap();
        j = map;
        map.put(en.class, new c$b(null));
        map.put(eo.class, new c$d(null));
        EnumMap enumMap = new EnumMap(c$e.class);
        enumMap.put(c$e.SNAPSHOTS, new dq("snapshots", (byte) 1, new dt(ek.k, new dr((byte) 11), new dv((byte) 12, b.class))));
        enumMap.put(c$e.JOURNALS, new dq("journals", (byte) 2, new ds(ek.m, new dv((byte) 12, a.class))));
        enumMap.put(c$e.CHECKSUM, new dq("checksum", (byte) 2, new dr((byte) 11)));
        Map<c$e, dq> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = mapUnmodifiableMap;
        dq.a(c.class, mapUnmodifiableMap);
    }

    public c(c cVar) {
        this.k = new c$e[]{c$e.JOURNALS, c$e.CHECKSUM};
        if (cVar.e()) {
            HashMap map = new HashMap();
            for (Map$Entry<String, b> map$Entry : cVar.a.entrySet()) {
                map.put(map$Entry.getKey(), new b(map$Entry.getValue()));
            }
            this.a = map;
        }
        if (cVar.j()) {
            ArrayList arrayList = new ArrayList();
            Iterator<a> it = cVar.b.iterator();
            while (it.hasNext()) {
                arrayList.add(new a(it.next()));
            }
            this.b = arrayList;
        }
        if (cVar.m()) {
            this.c = cVar.c;
        }
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new dx(new ep(objectOutputStream)));
        } catch (dk e2) {
            sk5.a(e2.getMessage());
        }
    }

    public static /* synthetic */ ei o() {
        return f;
    }

    public static /* synthetic */ dy p() {
        return g;
    }

    public static /* synthetic */ dy q() {
        return h;
    }

    public static /* synthetic */ dy r() {
        return i;
    }

    public int b() {
        Map<String, b> map = this.a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public void c(boolean z) {
        if (z) {
            return;
        }
        this.c = null;
    }

    @Override // com.umeng.analytics.pro.de
    public void clear() {
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public void d() {
        this.a = null;
    }

    @Override // com.umeng.analytics.pro.de
    public /* synthetic */ de deepCopy() {
        return a();
    }

    public boolean e() {
        return this.a != null;
    }

    public int f() {
        List<a> list = this.b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.umeng.analytics.pro.de
    public /* synthetic */ dl fieldForId(int i2) {
        return a(i2);
    }

    public Iterator<a> g() {
        List<a> list = this.b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    public List<a> h() {
        return this.b;
    }

    public void i() {
        this.b = null;
    }

    public boolean j() {
        return this.b != null;
    }

    public String k() {
        return this.c;
    }

    public void l() {
        this.c = null;
    }

    public boolean m() {
        return this.c != null;
    }

    public void n() throws dk {
        if (this.a != null) {
            return;
        }
        throw new ee("Required field 'snapshots' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.de
    public void read(ed edVar) throws dk {
        j.get(edVar.D()).b().b(edVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdTracking(snapshots:");
        Map<String, b> map = this.a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        if (j()) {
            sb.append(", ");
            sb.append("journals:");
            List<a> list = this.b;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("checksum:");
            String str = this.c;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.de
    public void write(ed edVar) throws dk {
        j.get(edVar.D()).b().a(edVar, this);
    }

    public Map<String, b> c() {
        return this.a;
    }

    public void b(boolean z) {
        if (z) {
            return;
        }
        this.b = null;
    }

    public void a(String str, b bVar) {
        Map map = this.a;
        if (map == null) {
            map = new HashMap();
            this.a = map;
        }
        map.put(str, bVar);
    }

    public c a(Map<String, b> map) {
        this.a = map;
        return this;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.a = null;
    }

    public void a(a aVar) {
        List arrayList = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b = arrayList;
        }
        arrayList.add(aVar);
    }

    public c a(List<a> list) {
        this.b = list;
        return this;
    }

    public c a(String str) {
        this.c = str;
        return this;
    }

    public c$e a(int i2) {
        return c$e.a(i2);
    }

    public c a() {
        return new c(this);
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            read(new dx(new ep(objectInputStream)));
        } catch (dk e2) {
            sk5.a(e2.getMessage());
        }
    }

    public c(Map<String, b> map) {
        this();
        this.a = map;
    }

    public c() {
        this.k = new c$e[]{c$e.JOURNALS, c$e.CHECKSUM};
    }
}
