package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.db;
import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.dl;
import com.umeng.analytics.pro.dq;
import com.umeng.analytics.pro.dr;
import com.umeng.analytics.pro.dx;
import com.umeng.analytics.pro.dy;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.ee;
import com.umeng.analytics.pro.ei;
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

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b implements de<b, b$e>, Serializable, Cloneable {
    public static final Map<b$e, dq> d;
    private static final long e = -6496538196005191531L;
    private static final ei f = new ei("IdSnapshot");
    private static final dy g = new dy("identity", (byte) 11, 1);
    private static final dy h = new dy("ts", (byte) 10, 2);
    private static final dy i = new dy("version", (byte) 8, 3);
    private static final Map<Class<? extends el>, em> j;
    private static final int k = 0;
    private static final int l = 1;
    public String a;
    public long b;
    public int c;
    private byte m;

    static {
        HashMap map = new HashMap();
        j = map;
        map.put(en.class, new b$b(null));
        map.put(eo.class, new b$d(null));
        EnumMap enumMap = new EnumMap(b$e.class);
        enumMap.put(b$e.IDENTITY, new dq("identity", (byte) 1, new dr((byte) 11)));
        enumMap.put(b$e.TS, new dq("ts", (byte) 1, new dr((byte) 10)));
        enumMap.put(b$e.VERSION, new dq("version", (byte) 1, new dr((byte) 8)));
        Map<b$e, dq> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = mapUnmodifiableMap;
        dq.a(b.class, mapUnmodifiableMap);
    }

    public b(b bVar) {
        this.m = (byte) 0;
        this.m = bVar.m;
        if (bVar.d()) {
            this.a = bVar.a;
        }
        this.b = bVar.b;
        this.c = bVar.c;
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.m = (byte) 0;
            read(new dx(new ep(objectInputStream)));
        } catch (dk e2) {
            sk5.a(e2.getMessage());
        }
    }

    public static /* synthetic */ ei l() {
        return f;
    }

    public static /* synthetic */ dy m() {
        return g;
    }

    public static /* synthetic */ dy n() {
        return h;
    }

    public static /* synthetic */ dy o() {
        return i;
    }

    public void b(boolean z) {
        this.m = db.a(this.m, 0, z);
    }

    public void c(boolean z) {
        this.m = db.a(this.m, 1, z);
    }

    @Override // com.umeng.analytics.pro.de
    public void clear() {
        this.a = null;
        b(false);
        this.b = 0L;
        c(false);
        this.c = 0;
    }

    public boolean d() {
        return this.a != null;
    }

    @Override // com.umeng.analytics.pro.de
    public /* synthetic */ de deepCopy() {
        return a();
    }

    public long e() {
        return this.b;
    }

    public void f() {
        this.m = db.b(this.m, 0);
    }

    @Override // com.umeng.analytics.pro.de
    public /* synthetic */ dl fieldForId(int i2) {
        return b(i2);
    }

    public boolean g() {
        return db.a(this.m, 0);
    }

    public int h() {
        return this.c;
    }

    public void i() {
        this.m = db.b(this.m, 1);
    }

    public boolean j() {
        return db.a(this.m, 1);
    }

    public void k() throws dk {
        if (this.a != null) {
            return;
        }
        throw new ee("Required field 'identity' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.de
    public void read(ed edVar) throws dk {
        j.get(edVar.D()).b().b(edVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(identity:");
        String str = this.a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.b);
        sb.append(", ");
        sb.append("version:");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.de
    public void write(ed edVar) throws dk {
        j.get(edVar.D()).b().a(edVar, this);
    }

    public String b() {
        return this.a;
    }

    public void c() {
        this.a = null;
    }

    public b$e b(int i2) {
        return b$e.a(i2);
    }

    public b a(String str) {
        this.a = str;
        return this;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.a = null;
    }

    public b a(long j2) {
        this.b = j2;
        b(true);
        return this;
    }

    public b(String str, long j2, int i2) {
        this();
        this.a = str;
        this.b = j2;
        b(true);
        this.c = i2;
        c(true);
    }

    public b a(int i2) {
        this.c = i2;
        c(true);
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new dx(new ep(objectOutputStream)));
        } catch (dk e2) {
            sk5.a(e2.getMessage());
        }
    }

    public b a() {
        return new b(this);
    }

    public b() {
        this.m = (byte) 0;
    }
}
