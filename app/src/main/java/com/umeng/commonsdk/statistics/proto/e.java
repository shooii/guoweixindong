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
public class e implements de<e, e$e>, Serializable, Cloneable {
    public static final Map<e$e, dq> d;
    private static final long e = 7501688097813630241L;
    private static final ei f = new ei("ImprintValue");
    private static final dy g = new dy("value", (byte) 11, 1);
    private static final dy h = new dy("ts", (byte) 10, 2);
    private static final dy i = new dy("guid", (byte) 11, 3);
    private static final Map<Class<? extends el>, em> j;
    private static final int k = 0;
    public String a;
    public long b;
    public String c;
    private byte l;
    private e$e[] m;

    static {
        HashMap map = new HashMap();
        j = map;
        map.put(en.class, new e$b(null));
        map.put(eo.class, new e$d(null));
        EnumMap enumMap = new EnumMap(e$e.class);
        enumMap.put(e$e.VALUE, new dq("value", (byte) 2, new dr((byte) 11)));
        enumMap.put(e$e.TS, new dq("ts", (byte) 2, new dr((byte) 10)));
        enumMap.put(e$e.GUID, new dq("guid", (byte) 2, new dr((byte) 11)));
        Map<e$e, dq> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = mapUnmodifiableMap;
        dq.a(e.class, mapUnmodifiableMap);
    }

    public e(e eVar) {
        this.l = (byte) 0;
        this.m = new e$e[]{e$e.VALUE, e$e.TS, e$e.GUID};
        this.l = eVar.l;
        if (eVar.d()) {
            this.a = eVar.a;
        }
        this.b = eVar.b;
        if (eVar.j()) {
            this.c = eVar.c;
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
        this.l = db.a(this.l, 0, z);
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
        this.b = 0L;
        this.c = null;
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
        this.l = db.b(this.l, 0);
    }

    @Override // com.umeng.analytics.pro.de
    public /* synthetic */ dl fieldForId(int i2) {
        return a(i2);
    }

    public boolean g() {
        return db.a(this.l, 0);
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

    @Override // com.umeng.analytics.pro.de
    public void read(ed edVar) throws dk {
        j.get(edVar.D()).b().b(edVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (d()) {
            sb.append("value:");
            String str = this.a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            sb.append(", ");
        }
        sb.append("ts:");
        sb.append(this.b);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.de
    public void write(ed edVar) throws dk {
        j.get(edVar.D()).b().a(edVar, this);
    }

    public void c() {
        this.a = null;
    }

    public String b() {
        return this.a;
    }

    public e b(String str) {
        this.c = str;
        return this;
    }

    public void k() throws dk {
    }

    public e a(String str) {
        this.a = str;
        return this;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.a = null;
    }

    public e a(long j2) {
        this.b = j2;
        b(true);
        return this;
    }

    public e$e a(int i2) {
        return e$e.a(i2);
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new dx(new ep(objectOutputStream)));
        } catch (dk e2) {
            sk5.a(e2.getMessage());
        }
    }

    public e a() {
        return new e(this);
    }

    public e(long j2, String str) {
        this();
        this.b = j2;
        b(true);
        this.c = str;
    }

    public e() {
        this.l = (byte) 0;
        this.m = new e$e[]{e$e.VALUE, e$e.TS, e$e.GUID};
    }
}
