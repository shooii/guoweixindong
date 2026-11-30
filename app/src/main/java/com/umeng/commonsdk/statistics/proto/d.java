package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.db;
import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.dl;
import com.umeng.analytics.pro.dq;
import com.umeng.analytics.pro.dr;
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
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d implements de<d, d$e>, Serializable, Cloneable {
    public static final Map<d$e, dq> d;
    private static final long e = 2846460275012375038L;
    private static final ei f = new ei("Imprint");
    private static final dy g = new dy("property", ek.k, 1);
    private static final dy h = new dy("version", (byte) 8, 2);
    private static final dy i = new dy("checksum", (byte) 11, 3);
    private static final Map<Class<? extends el>, em> j;
    private static final int k = 0;
    public Map<String, e> a;
    public int b;
    public String c;
    private byte l;

    static {
        HashMap map = new HashMap();
        j = map;
        map.put(en.class, new d$b(null));
        map.put(eo.class, new d$d(null));
        EnumMap enumMap = new EnumMap(d$e.class);
        enumMap.put(d$e.PROPERTY, new dq("property", (byte) 1, new dt(ek.k, new dr((byte) 11), new dv((byte) 12, e.class))));
        enumMap.put(d$e.VERSION, new dq("version", (byte) 1, new dr((byte) 8)));
        enumMap.put(d$e.CHECKSUM, new dq("checksum", (byte) 1, new dr((byte) 11)));
        Map<d$e, dq> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = mapUnmodifiableMap;
        dq.a(d.class, mapUnmodifiableMap);
    }

    public d(d dVar) {
        this.l = (byte) 0;
        this.l = dVar.l;
        if (dVar.e()) {
            HashMap map = new HashMap();
            for (Map$Entry<String, e> map$Entry : dVar.a.entrySet()) {
                map.put(map$Entry.getKey(), new e(map$Entry.getValue()));
            }
            this.a = map;
        }
        this.b = dVar.b;
        if (dVar.k()) {
            this.c = dVar.c;
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.l = (byte) 0;
            read(new dx(new ep(objectInputStream)));
        } catch (dk e2) {
            sk5.a(e2.getMessage());
        }
    }

    public static /* synthetic */ ei m() {
        return f;
    }

    public static /* synthetic */ dy n() {
        return g;
    }

    public static /* synthetic */ dy o() {
        return h;
    }

    public static /* synthetic */ dy p() {
        return i;
    }

    public int b() {
        Map<String, e> map = this.a;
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
        b(false);
        this.b = 0;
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
        return this.b;
    }

    @Override // com.umeng.analytics.pro.de
    public /* synthetic */ dl fieldForId(int i2) {
        return b(i2);
    }

    public void g() {
        this.l = db.b(this.l, 0);
    }

    public boolean h() {
        return db.a(this.l, 0);
    }

    public String i() {
        return this.c;
    }

    public void j() {
        this.c = null;
    }

    public boolean k() {
        return this.c != null;
    }

    public void l() throws dk {
        if (this.a == null) {
            throw new ee("Required field 'property' was not present! Struct: " + toString());
        }
        if (this.c != null) {
            return;
        }
        throw new ee("Required field 'checksum' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.de
    public void read(ed edVar) throws dk {
        j.get(edVar.D()).b().b(edVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Imprint(property:");
        Map<String, e> map = this.a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        sb.append(", ");
        sb.append("version:");
        sb.append(this.b);
        sb.append(", ");
        sb.append("checksum:");
        String str = this.c;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.de
    public void write(ed edVar) throws dk {
        j.get(edVar.D()).b().a(edVar, this);
    }

    public Map<String, e> c() {
        return this.a;
    }

    public void b(boolean z) {
        this.l = db.a(this.l, 0, z);
    }

    public d$e b(int i2) {
        return d$e.a(i2);
    }

    public void a(String str, e eVar) {
        Map map = this.a;
        if (map == null) {
            map = new HashMap();
            this.a = map;
        }
        map.put(str, eVar);
    }

    public d a(Map<String, e> map) {
        this.a = map;
        return this;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.a = null;
    }

    public d a(int i2) {
        this.b = i2;
        b(true);
        return this;
    }

    public d a(String str) {
        this.c = str;
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new dx(new ep(objectOutputStream)));
        } catch (dk e2) {
            sk5.a(e2.getMessage());
        }
    }

    public d a() {
        return new d(this);
    }

    public d(Map<String, e> map, int i2, String str) {
        this();
        this.a = map;
        this.b = i2;
        b(true);
        this.c = str;
    }

    public d() {
        this.l = (byte) 0;
    }
}
