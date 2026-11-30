package com.tencent.bugly.proguard;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class i {
    private StringBuilder a;
    private int b;

    public i(StringBuilder sb, int i) {
        this.a = sb;
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> i a(T t, String str) {
        if (t == 0) {
            this.a.append("null\n");
            return this;
        }
        if (t instanceof Byte) {
            a(((Byte) t).byteValue(), str);
            return this;
        }
        if (t instanceof Boolean) {
            a(((Boolean) t).booleanValue(), str);
            return this;
        }
        if (t instanceof Short) {
            a(((Short) t).shortValue(), str);
            return this;
        }
        if (t instanceof Integer) {
            a(((Integer) t).intValue(), str);
            return this;
        }
        if (t instanceof Long) {
            a(((Long) t).longValue(), str);
            return this;
        }
        if (t instanceof Float) {
            a(((Float) t).floatValue(), str);
            return this;
        }
        if (t instanceof Double) {
            a(((Double) t).doubleValue(), str);
            return this;
        }
        if (t instanceof String) {
            a((String) t, str);
            return this;
        }
        if (t instanceof Map) {
            a((Map) t, str);
            return this;
        }
        if (t instanceof List) {
            a((Collection) t, str);
            return this;
        }
        if (t instanceof m) {
            a((m) t, str);
            return this;
        }
        if (t instanceof byte[]) {
            a((byte[]) t, str);
            return this;
        }
        if (t instanceof boolean[]) {
            a((boolean[]) t, str);
            return this;
        }
        if (t instanceof short[]) {
            a((short[]) t, str);
            return this;
        }
        if (t instanceof int[]) {
            a((int[]) t, str);
            return this;
        }
        if (t instanceof long[]) {
            a((long[]) t, str);
            return this;
        }
        if (t instanceof float[]) {
            a((float[]) t, str);
            return this;
        }
        if (t instanceof double[]) {
            a((double[]) t, str);
            return this;
        }
        if (!t.getClass().isArray()) {
            throw new j("write object error: unsupport type.");
        }
        a((Object[]) t, str);
        return this;
    }

    public final i a(boolean z, String str) {
        a(str);
        StringBuilder sb = this.a;
        sb.append(z ? 'T' : 'F');
        sb.append('\n');
        return this;
    }

    public final i a(byte b, String str) {
        a(str);
        StringBuilder sb = this.a;
        sb.append((int) b);
        sb.append('\n');
        return this;
    }

    private i a(char c, String str) {
        a(str);
        StringBuilder sb = this.a;
        sb.append(c);
        sb.append('\n');
        return this;
    }

    public final i a(short s, String str) {
        a(str);
        StringBuilder sb = this.a;
        sb.append((int) s);
        sb.append('\n');
        return this;
    }

    public final i a(int i, String str) {
        a(str);
        StringBuilder sb = this.a;
        sb.append(i);
        sb.append('\n');
        return this;
    }

    public final i a(long j, String str) {
        a(str);
        StringBuilder sb = this.a;
        sb.append(j);
        sb.append('\n');
        return this;
    }

    private i a(float f, String str) {
        a(str);
        StringBuilder sb = this.a;
        sb.append(f);
        sb.append('\n');
        return this;
    }

    private i a(double d, String str) {
        a(str);
        StringBuilder sb = this.a;
        sb.append(d);
        sb.append('\n');
        return this;
    }

    public final i a(String str, String str2) {
        a(str2);
        StringBuilder sb = this.a;
        if (str == null) {
            sb.append("null\n");
            return this;
        }
        sb.append(str);
        sb.append('\n');
        return this;
    }

    public final i a(byte[] bArr, String str) {
        a(str);
        if (bArr == null) {
            this.a.append("null\n");
            return this;
        }
        int length = bArr.length;
        StringBuilder sb = this.a;
        if (length == 0) {
            sb.append(bArr.length);
            sb.append(", []\n");
            return this;
        }
        sb.append(bArr.length);
        sb.append(", [\n");
        i iVar = new i(this.a, this.b + 1);
        for (byte b : bArr) {
            iVar.a(b, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    private i a(short[] sArr, String str) {
        a(str);
        if (sArr == null) {
            this.a.append("null\n");
            return this;
        }
        int length = sArr.length;
        StringBuilder sb = this.a;
        if (length == 0) {
            sb.append(sArr.length);
            sb.append(", []\n");
            return this;
        }
        sb.append(sArr.length);
        sb.append(", [\n");
        i iVar = new i(this.a, this.b + 1);
        for (short s : sArr) {
            iVar.a(s, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    private i a(int[] iArr, String str) {
        a(str);
        if (iArr == null) {
            this.a.append("null\n");
            return this;
        }
        int length = iArr.length;
        StringBuilder sb = this.a;
        if (length == 0) {
            sb.append(iArr.length);
            sb.append(", []\n");
            return this;
        }
        sb.append(iArr.length);
        sb.append(", [\n");
        i iVar = new i(this.a, this.b + 1);
        for (int i : iArr) {
            iVar.a(i, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    private i a(long[] jArr, String str) {
        a(str);
        if (jArr == null) {
            this.a.append("null\n");
            return this;
        }
        int length = jArr.length;
        StringBuilder sb = this.a;
        if (length == 0) {
            sb.append(jArr.length);
            sb.append(", []\n");
            return this;
        }
        sb.append(jArr.length);
        sb.append(", [\n");
        i iVar = new i(this.a, this.b + 1);
        for (long j : jArr) {
            iVar.a(j, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    private i a(float[] fArr, String str) {
        a(str);
        if (fArr == null) {
            this.a.append("null\n");
            return this;
        }
        int length = fArr.length;
        StringBuilder sb = this.a;
        if (length == 0) {
            sb.append(fArr.length);
            sb.append(", []\n");
            return this;
        }
        sb.append(fArr.length);
        sb.append(", [\n");
        i iVar = new i(this.a, this.b + 1);
        for (float f : fArr) {
            iVar.a(f, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    private i a(double[] dArr, String str) {
        a(str);
        if (dArr == null) {
            this.a.append("null\n");
            return this;
        }
        int length = dArr.length;
        StringBuilder sb = this.a;
        if (length == 0) {
            sb.append(dArr.length);
            sb.append(", []\n");
            return this;
        }
        sb.append(dArr.length);
        sb.append(", [\n");
        i iVar = new i(this.a, this.b + 1);
        for (double d : dArr) {
            iVar.a(d, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    public final <K, V> i a(Map<K, V> map, String str) {
        a(str);
        if (map == null) {
            this.a.append("null\n");
            return this;
        }
        boolean zIsEmpty = map.isEmpty();
        StringBuilder sb = this.a;
        if (zIsEmpty) {
            sb.append(map.size());
            sb.append(", {}\n");
            return this;
        }
        sb.append(map.size());
        sb.append(", {\n");
        i iVar = new i(this.a, this.b + 1);
        i iVar2 = new i(this.a, this.b + 2);
        for (Map$Entry<K, V> map$Entry : map.entrySet()) {
            iVar.a('(', (String) null);
            iVar2.a(map$Entry.getKey(), (String) null);
            iVar2.a(map$Entry.getValue(), (String) null);
            iVar.a(')', (String) null);
        }
        a('}', (String) null);
        return this;
    }

    private <T> i a(T[] tArr, String str) {
        a(str);
        if (tArr == null) {
            this.a.append("null\n");
            return this;
        }
        int length = tArr.length;
        StringBuilder sb = this.a;
        if (length == 0) {
            sb.append(tArr.length);
            sb.append(", []\n");
            return this;
        }
        sb.append(tArr.length);
        sb.append(", [\n");
        i iVar = new i(this.a, this.b + 1);
        for (T t : tArr) {
            iVar.a(t, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> i a(Collection<T> collection, String str) {
        if (collection == null) {
            a(str);
            this.a.append("null\t");
            return this;
        }
        return a(collection.toArray(), str);
    }

    private void a(String str) {
        for (int i = 0; i < this.b; i++) {
            this.a.append('\t');
        }
        if (str != null) {
            StringBuilder sb = this.a;
            sb.append(str);
            sb.append(": ");
        }
    }

    public final i a(m mVar, String str) {
        a('{', str);
        StringBuilder sb = this.a;
        if (mVar == null) {
            sb.append('\t');
            sb.append("null");
        } else {
            mVar.a(sb, this.b + 1);
        }
        a('}', (String) null);
        return this;
    }
}
