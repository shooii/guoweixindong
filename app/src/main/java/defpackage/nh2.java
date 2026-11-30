package defpackage;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class nh2 implements h63, j85 {
    public nh2 a = null;
    public boolean b = true;
    public final JsonWriter c;
    public final Map d;
    public final Map e;
    public final g63 f;
    public final boolean g;

    public nh2(Writer writer, Map map, Map map2, g63 g63Var, boolean z) {
        this.c = new JsonWriter(writer);
        this.d = map;
        this.e = map2;
        this.f = g63Var;
        this.g = z;
    }

    public h63 a(oi1 oi1Var, Object obj) {
        return i(oi1Var.b(), obj);
    }

    @Override // defpackage.j85
    public /* bridge */ /* synthetic */ j85 b(String str) {
        return g(str);
    }

    @Override // defpackage.j85
    public /* bridge */ /* synthetic */ j85 c(boolean z) {
        return j(z);
    }

    public h63 d(oi1 oi1Var, long j) {
        return h(oi1Var.b(), j);
    }

    public nh2 e(long j) throws IOException {
        q();
        this.c.value(j);
        return this;
    }

    public nh2 f(Object obj, boolean z) throws IOException {
        if (z && l(obj)) {
            throw new k81(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.c.value((Number) obj);
            return this;
        }
        int i = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    f(it.next(), false);
                }
                this.c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.c.beginObject();
                for (Map$Entry map$Entry : ((Map) obj).entrySet()) {
                    Object key = map$Entry.getKey();
                    try {
                        i((String) key, map$Entry.getValue());
                    } catch (ClassCastException e) {
                        throw new k81(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.c.endObject();
                return this;
            }
            g63 g63Var = (g63) this.d.get(obj.getClass());
            if (g63Var != null) {
                return n(g63Var, obj, z);
            }
            i85 i85Var = (i85) this.e.get(obj.getClass());
            if (i85Var != null) {
                i85Var.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return n(this.f, obj, z);
            }
            g(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return k((byte[]) obj);
        }
        this.c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i < length) {
                this.c.value(iArr[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                e(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.c.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.c.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                f(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                f(obj2, false);
            }
        }
        this.c.endArray();
        return this;
    }

    public nh2 g(String str) throws IOException {
        q();
        this.c.value(str);
        return this;
    }

    public nh2 h(String str, long j) throws IOException {
        q();
        this.c.name(str);
        return e(j);
    }

    public nh2 i(String str, Object obj) {
        return this.g ? p(str, obj) : o(str, obj);
    }

    public nh2 j(boolean z) throws IOException {
        q();
        this.c.value(z);
        return this;
    }

    public nh2 k(byte[] bArr) throws IOException {
        q();
        JsonWriter jsonWriter = this.c;
        if (bArr == null) {
            jsonWriter.nullValue();
            return this;
        }
        jsonWriter.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    public final boolean l(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    public void m() throws IOException {
        q();
        this.c.flush();
    }

    public nh2 n(g63 g63Var, Object obj, boolean z) throws IOException {
        if (!z) {
            this.c.beginObject();
        }
        g63Var.a(obj, this);
        if (!z) {
            this.c.endObject();
        }
        return this;
    }

    public final nh2 o(String str, Object obj) throws IOException {
        q();
        this.c.name(str);
        if (obj != null) {
            return f(obj, false);
        }
        this.c.nullValue();
        return this;
    }

    public final nh2 p(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        q();
        this.c.name(str);
        return f(obj, false);
    }

    public final void q() throws IOException {
        if (!this.b) {
            uk5.a("Parent context used since this context was created. Cannot use this context anymore.");
            return;
        }
        nh2 nh2Var = this.a;
        if (nh2Var != null) {
            nh2Var.q();
            this.a.b = false;
            this.a = null;
            this.c.endObject();
        }
    }
}
