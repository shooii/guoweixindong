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
public class a implements de<a, a$e>, Serializable, Cloneable {
    public static final Map<a$e, dq> e;
    private static final long f = 9132678615281394583L;
    private static final ei g = new ei("IdJournal");
    private static final dy h = new dy("domain", (byte) 11, 1);
    private static final dy i = new dy("old_id", (byte) 11, 2);
    private static final dy j = new dy("new_id", (byte) 11, 3);
    private static final dy k = new dy("ts", (byte) 10, 4);
    private static final Map<Class<? extends el>, em> l;
    private static final int m = 0;
    public String a;
    public String b;
    public String c;
    public long d;
    private byte n;
    private a$e[] o;

    static {
        HashMap map = new HashMap();
        l = map;
        map.put(en.class, new a$b(null));
        map.put(eo.class, new a$d(null));
        EnumMap enumMap = new EnumMap(a$e.class);
        enumMap.put(a$e.DOMAIN, new dq("domain", (byte) 1, new dr((byte) 11)));
        enumMap.put(a$e.OLD_ID, new dq("old_id", (byte) 2, new dr((byte) 11)));
        enumMap.put(a$e.NEW_ID, new dq("new_id", (byte) 1, new dr((byte) 11)));
        enumMap.put(a$e.TS, new dq("ts", (byte) 1, new dr((byte) 10)));
        Map<a$e, dq> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        e = mapUnmodifiableMap;
        dq.a(a.class, mapUnmodifiableMap);
    }

    public a(a aVar) {
        this.n = (byte) 0;
        this.o = new a$e[]{a$e.OLD_ID};
        this.n = aVar.n;
        if (aVar.d()) {
            this.a = aVar.a;
        }
        if (aVar.g()) {
            this.b = aVar.b;
        }
        if (aVar.j()) {
            this.c = aVar.c;
        }
        this.d = aVar.d;
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.n = (byte) 0;
            read(new dx(new ep(objectInputStream)));
        } catch (dk e2) {
            sk5.a(e2.getMessage());
        }
    }

    public static /* synthetic */ ei o() {
        return g;
    }

    public static /* synthetic */ dy p() {
        return h;
    }

    public static /* synthetic */ dy q() {
        return i;
    }

    public static /* synthetic */ dy r() {
        return j;
    }

    public static /* synthetic */ dy s() {
        return k;
    }

    public void b(boolean z) {
        if (z) {
            return;
        }
        this.b = null;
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
        d(false);
        this.d = 0L;
    }

    public void d(boolean z) {
        this.n = db.a(this.n, 0, z);
    }

    @Override // com.umeng.analytics.pro.de
    public /* synthetic */ de deepCopy() {
        return a();
    }

    public String e() {
        return this.b;
    }

    public void f() {
        this.b = null;
    }

    @Override // com.umeng.analytics.pro.de
    public /* synthetic */ dl fieldForId(int i2) {
        return a(i2);
    }

    public boolean g() {
        return this.b != null;
    }

    public String h() {
        return this.c;
    }

    public void i() {
        this.c = null;
    }

    public boolean j() {
        return this.c != null;
    }

    public long k() {
        return this.d;
    }

    public void l() {
        this.n = db.b(this.n, 0);
    }

    public boolean m() {
        return db.a(this.n, 0);
    }

    public void n() throws dk {
        if (this.a == null) {
            throw new ee("Required field 'domain' was not present! Struct: " + toString());
        }
        if (this.c != null) {
            return;
        }
        throw new ee("Required field 'new_id' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.de
    public void read(ed edVar) throws dk {
        l.get(edVar.D()).b().b(edVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdJournal(domain:");
        String str = this.a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (g()) {
            sb.append(", ");
            sb.append("old_id:");
            String str2 = this.b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("new_id:");
        String str3 = this.c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.d);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.de
    public void write(ed edVar) throws dk {
        l.get(edVar.D()).b().a(edVar, this);
    }

    public a b(String str) {
        this.b = str;
        return this;
    }

    public a c(String str) {
        this.c = str;
        return this;
    }

    public String b() {
        return this.a;
    }

    public void c() {
        this.a = null;
    }

    public boolean d() {
        return this.a != null;
    }

    public a a(String str) {
        this.a = str;
        return this;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.a = null;
    }

    public a a(long j2) {
        this.d = j2;
        d(true);
        return this;
    }

    public a$e a(int i2) {
        return a$e.a(i2);
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new dx(new ep(objectOutputStream)));
        } catch (dk e2) {
            sk5.a(e2.getMessage());
        }
    }

    public a a() {
        return new a(this);
    }

    public a(String str, String str2, long j2) {
        this();
        this.a = str;
        this.c = str2;
        this.d = j2;
        d(true);
    }

    public a() {
        this.n = (byte) 0;
        this.o = new a$e[]{a$e.OLD_ID};
    }
}
