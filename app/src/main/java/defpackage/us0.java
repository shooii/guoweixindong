package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class us0 implements ik0 {
    public static final us0 c = new us0(Collections.EMPTY_MAP);
    public int a;
    public final Map b;

    public us0(Map map) {
        this.b = Collections.unmodifiableMap(map);
    }

    public static void d(HashMap map, Map map2) {
        for (Map$Entry map$Entry : map2.entrySet()) {
            map.put((String) map$Entry.getKey(), h(map$Entry.getValue()));
        }
    }

    public static Map e(Map map, jk0 jk0Var) {
        HashMap map2 = new HashMap(map);
        j(map2, jk0Var.c());
        d(map2, jk0Var.b());
        return map2;
    }

    public static byte[] h(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(StandardCharsets.UTF_8);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        ce4.a();
        return null;
    }

    public static boolean i(Map map, Map map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map$Entry map$Entry : map.entrySet()) {
            if (!Arrays.equals((byte[]) map$Entry.getValue(), (byte[]) map2.get(map$Entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public static void j(HashMap map, List list) {
        for (int i = 0; i < list.size(); i++) {
            map.remove(list.get(i));
        }
    }

    @Override // defpackage.ik0
    public final String c(String str, String str2) {
        byte[] bArr = (byte[]) this.b.get(str);
        return bArr != null ? new String(bArr, StandardCharsets.UTF_8) : str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || us0.class != obj.getClass()) {
            return false;
        }
        return i(this.b, ((us0) obj).b);
    }

    public us0 f(jk0 jk0Var) {
        Map mapE = e(this.b, jk0Var);
        return i(this.b, mapE) ? this : new us0(mapE);
    }

    public Set g() {
        return this.b.entrySet();
    }

    @Override // defpackage.ik0
    public final long get(String str, long j) {
        byte[] bArr = (byte[]) this.b.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j;
    }

    public int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int iHashCode = 0;
        for (Map$Entry map$Entry : this.b.entrySet()) {
            iHashCode += Arrays.hashCode((byte[]) map$Entry.getValue()) ^ ((String) map$Entry.getKey()).hashCode();
        }
        this.a = iHashCode;
        return iHashCode;
    }
}
