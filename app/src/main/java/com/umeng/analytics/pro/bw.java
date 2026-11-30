package com.umeng.analytics.pro;

import defpackage.nl5;
import defpackage.sk5;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bw implements de<bw, bw$e>, Serializable, Cloneable {
    private static final int A = 2;
    private static final int B = 3;
    public static final Map<bw$e, dq> k;
    private static final long l = 420342210744516016L;
    private static final ei m = new ei("UMEnvelope");
    private static final dy n = new dy("version", (byte) 11, 1);
    private static final dy o = new dy("address", (byte) 11, 2);
    private static final dy p = new dy(com.umeng.ccg.a.A, (byte) 11, 3);
    private static final dy q = new dy("serial_num", (byte) 8, 4);
    private static final dy r = new dy("ts_secs", (byte) 8, 5);
    private static final dy s = new dy("length", (byte) 8, 6);
    private static final dy t = new dy("entity", (byte) 11, 7);
    private static final dy u = new dy("guid", (byte) 11, 8);
    private static final dy v = new dy("checksum", (byte) 11, 9);
    private static final dy w = new dy("codex", (byte) 8, 10);
    private static final Map<Class<? extends el>, em> x;
    private static final int y = 0;
    private static final int z = 1;
    private byte C;
    private bw$e[] D;
    public String a;
    public String b;
    public String c;
    public int d;
    public int e;
    public int f;
    public ByteBuffer g;
    public String h;
    public String i;
    public int j;

    static {
        HashMap map = new HashMap();
        x = map;
        map.put(en.class, new bw$b(null));
        map.put(eo.class, new bw$d(null));
        EnumMap enumMap = new EnumMap(bw$e.class);
        enumMap.put(bw$e.VERSION, new dq("version", (byte) 1, new dr((byte) 11)));
        enumMap.put(bw$e.ADDRESS, new dq("address", (byte) 1, new dr((byte) 11)));
        enumMap.put(bw$e.SIGNATURE, new dq(com.umeng.ccg.a.A, (byte) 1, new dr((byte) 11)));
        enumMap.put(bw$e.SERIAL_NUM, new dq("serial_num", (byte) 1, new dr((byte) 8)));
        enumMap.put(bw$e.TS_SECS, new dq("ts_secs", (byte) 1, new dr((byte) 8)));
        enumMap.put(bw$e.LENGTH, new dq("length", (byte) 1, new dr((byte) 8)));
        enumMap.put(bw$e.ENTITY, new dq("entity", (byte) 1, new dr((byte) 11, true)));
        enumMap.put(bw$e.GUID, new dq("guid", (byte) 1, new dr((byte) 11)));
        enumMap.put(bw$e.CHECKSUM, new dq("checksum", (byte) 1, new dr((byte) 11)));
        enumMap.put(bw$e.CODEX, new dq("codex", (byte) 2, new dr((byte) 8)));
        Map<bw$e, dq> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        k = mapUnmodifiableMap;
        dq.a(bw.class, mapUnmodifiableMap);
    }

    public bw(bw bwVar) {
        this.C = (byte) 0;
        this.D = new bw$e[]{bw$e.CODEX};
        this.C = bwVar.C;
        if (bwVar.d()) {
            this.a = bwVar.a;
        }
        if (bwVar.g()) {
            this.b = bwVar.b;
        }
        if (bwVar.j()) {
            this.c = bwVar.c;
        }
        this.d = bwVar.d;
        this.e = bwVar.e;
        this.f = bwVar.f;
        if (bwVar.w()) {
            this.g = df.d(bwVar.g);
        }
        if (bwVar.z()) {
            this.h = bwVar.h;
        }
        if (bwVar.C()) {
            this.i = bwVar.i;
        }
        this.j = bwVar.j;
    }

    public static /* synthetic */ ei H() {
        return m;
    }

    public static /* synthetic */ dy I() {
        return n;
    }

    public static /* synthetic */ dy J() {
        return o;
    }

    public static /* synthetic */ dy K() {
        return p;
    }

    public static /* synthetic */ dy L() {
        return q;
    }

    public static /* synthetic */ dy M() {
        return r;
    }

    public static /* synthetic */ dy N() {
        return s;
    }

    public static /* synthetic */ dy O() {
        return t;
    }

    public static /* synthetic */ dy P() {
        return u;
    }

    public static /* synthetic */ dy Q() {
        return v;
    }

    public static /* synthetic */ dy R() {
        return w;
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.C = (byte) 0;
            read(new dx(new ep(objectInputStream)));
        } catch (dk e) {
            sk5.a(e.getMessage());
        }
    }

    public String A() {
        return this.i;
    }

    public void B() {
        this.i = null;
    }

    public boolean C() {
        return this.i != null;
    }

    public int D() {
        return this.j;
    }

    public void E() {
        this.C = db.b(this.C, 3);
    }

    public boolean F() {
        return db.a(this.C, 3);
    }

    public void G() throws dk {
        if (this.a == null) {
            nl5.a("Required field 'version' was not present! Struct: ", this);
            return;
        }
        if (this.b == null) {
            nl5.a("Required field 'address' was not present! Struct: ", this);
            return;
        }
        if (this.c == null) {
            nl5.a("Required field 'signature' was not present! Struct: ", this);
            return;
        }
        if (this.g == null) {
            nl5.a("Required field 'entity' was not present! Struct: ", this);
        } else if (this.h == null) {
            nl5.a("Required field 'guid' was not present! Struct: ", this);
        } else {
            if (this.i != null) {
                return;
            }
            nl5.a("Required field 'checksum' was not present! Struct: ", this);
        }
    }

    public bw b(int i) {
        this.e = i;
        e(true);
        return this;
    }

    public bw c(int i) {
        this.f = i;
        f(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.de
    public void clear() {
        this.a = null;
        this.b = null;
        this.c = null;
        d(false);
        this.d = 0;
        e(false);
        this.e = 0;
        f(false);
        this.f = 0;
        this.g = null;
        this.h = null;
        this.i = null;
        j(false);
        this.j = 0;
    }

    public void d(boolean z2) {
        this.C = db.a(this.C, 0, z2);
    }

    @Override // com.umeng.analytics.pro.de
    public /* synthetic */ de deepCopy() {
        return a();
    }

    public void e(boolean z2) {
        this.C = db.a(this.C, 1, z2);
    }

    public void f(boolean z2) {
        this.C = db.a(this.C, 2, z2);
    }

    @Override // com.umeng.analytics.pro.de
    public /* synthetic */ dl fieldForId(int i) {
        return e(i);
    }

    public boolean g() {
        return this.b != null;
    }

    public void h(boolean z2) {
        if (z2) {
            return;
        }
        this.h = null;
    }

    public void i(boolean z2) {
        if (z2) {
            return;
        }
        this.i = null;
    }

    public void j(boolean z2) {
        this.C = db.a(this.C, 3, z2);
    }

    public int k() {
        return this.d;
    }

    public void l() {
        this.C = db.b(this.C, 0);
    }

    public boolean m() {
        return db.a(this.C, 0);
    }

    public int n() {
        return this.e;
    }

    public void o() {
        this.C = db.b(this.C, 1);
    }

    public boolean p() {
        return db.a(this.C, 1);
    }

    public int q() {
        return this.f;
    }

    public void r() {
        this.C = db.b(this.C, 2);
    }

    @Override // com.umeng.analytics.pro.de
    public void read(ed edVar) throws dk {
        x.get(edVar.D()).b().b(edVar, this);
    }

    public boolean s() {
        return db.a(this.C, 2);
    }

    public byte[] t() {
        a(df.c(this.g));
        ByteBuffer byteBuffer = this.g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.g;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            df.a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.h;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.i;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.j);
        }
        sb.append(")");
        return sb.toString();
    }

    public ByteBuffer u() {
        return this.g;
    }

    public void v() {
        this.g = null;
    }

    public boolean w() {
        return this.g != null;
    }

    @Override // com.umeng.analytics.pro.de
    public void write(ed edVar) throws dk {
        x.get(edVar.D()).b().a(edVar, this);
    }

    public String x() {
        return this.h;
    }

    public void y() {
        this.h = null;
    }

    public boolean z() {
        return this.h != null;
    }

    public String h() {
        return this.c;
    }

    public void i() {
        this.c = null;
    }

    public bw b(String str) {
        this.b = str;
        return this;
    }

    public bw c(String str) {
        this.c = str;
        return this;
    }

    public void b(boolean z2) {
        if (z2) {
            return;
        }
        this.b = null;
    }

    public void c(boolean z2) {
        if (z2) {
            return;
        }
        this.c = null;
    }

    public void g(boolean z2) {
        if (z2) {
            return;
        }
        this.g = null;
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

    public String e() {
        return this.b;
    }

    public void f() {
        this.b = null;
    }

    public boolean j() {
        return this.c != null;
    }

    public bw d(String str) {
        this.h = str;
        return this;
    }

    public bw e(String str) {
        this.i = str;
        return this;
    }

    public bw d(int i) {
        this.j = i;
        j(true);
        return this;
    }

    public bw$e e(int i) {
        return bw$e.a(i);
    }

    public bw a(String str) {
        this.a = str;
        return this;
    }

    public void a(boolean z2) {
        if (z2) {
            return;
        }
        this.a = null;
    }

    public bw a(int i) {
        this.d = i;
        d(true);
        return this;
    }

    public bw a(byte[] bArr) {
        a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    public bw a(ByteBuffer byteBuffer) {
        this.g = byteBuffer;
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new dx(new ep(objectOutputStream)));
        } catch (dk e) {
            sk5.a(e.getMessage());
        }
    }

    public bw a() {
        return new bw(this);
    }

    public bw(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        d(true);
        this.e = i2;
        e(true);
        this.f = i3;
        f(true);
        this.g = byteBuffer;
        this.h = str4;
        this.i = str5;
    }

    public bw() {
        this.C = (byte) 0;
        this.D = new bw$e[]{bw$e.CODEX};
    }
}
