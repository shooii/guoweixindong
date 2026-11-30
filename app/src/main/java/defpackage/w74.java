package defpackage;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class w74 {
    public final String a;
    public final byte[] b;
    public final int c;
    public z74[] d;
    public final an e;
    public Map f;
    public final long g;

    public w74(String str, byte[] bArr, z74[] z74VarArr, an anVar, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, z74VarArr, anVar, j);
    }

    public void a(z74[] z74VarArr) {
        z74[] z74VarArr2 = this.d;
        if (z74VarArr2 == null) {
            this.d = z74VarArr;
            return;
        }
        if (z74VarArr == null || z74VarArr.length <= 0) {
            return;
        }
        z74[] z74VarArr3 = new z74[z74VarArr2.length + z74VarArr.length];
        System.arraycopy(z74VarArr2, 0, z74VarArr3, 0, z74VarArr2.length);
        System.arraycopy(z74VarArr, 0, z74VarArr3, z74VarArr2.length, z74VarArr.length);
        this.d = z74VarArr3;
    }

    public an b() {
        return this.e;
    }

    public byte[] c() {
        return this.b;
    }

    public Map d() {
        return this.f;
    }

    public z74[] e() {
        return this.d;
    }

    public String f() {
        return this.a;
    }

    public void g(Map map) {
        if (map != null) {
            Map map2 = this.f;
            if (map2 == null) {
                this.f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void h(y74 y74Var, Object obj) {
        Map enumMap = this.f;
        if (enumMap == null) {
            enumMap = new EnumMap(y74.class);
            this.f = enumMap;
        }
        enumMap.put(y74Var, obj);
    }

    public String toString() {
        return this.a;
    }

    public w74(String str, byte[] bArr, z74[] z74VarArr, an anVar) {
        this(str, bArr, z74VarArr, anVar, System.currentTimeMillis());
    }

    public w74(String str, byte[] bArr, int i, z74[] z74VarArr, an anVar, long j) {
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = z74VarArr;
        this.e = anVar;
        this.f = null;
        this.g = j;
    }
}
