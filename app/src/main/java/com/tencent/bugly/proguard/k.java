package com.tencent.bugly.proguard;

import com.umeng.analytics.pro.ek;
import defpackage.qq5;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class k {
    protected String a = "GBK";
    private ByteBuffer b;

    public k(byte[] bArr, byte b) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.b = byteBufferWrap;
        byteBufferWrap.position(4);
    }

    private boolean[] d(int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return null;
            }
            qq5.a("require field not exist.");
            return null;
        }
        k$a k_a = new k$a();
        a(k_a);
        if (k_a.a != 9) {
            qq5.a("type mismatch.");
            return null;
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            qq5.a("size invalid: ".concat(String.valueOf(iA)));
            return null;
        }
        boolean[] zArr = new boolean[iA];
        for (int i2 = 0; i2 < iA; i2++) {
            zArr[i2] = a(0, true);
        }
        return zArr;
    }

    private short[] e(int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return null;
            }
            qq5.a("require field not exist.");
            return null;
        }
        k$a k_a = new k$a();
        a(k_a);
        if (k_a.a != 9) {
            qq5.a("type mismatch.");
            return null;
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            qq5.a("size invalid: ".concat(String.valueOf(iA)));
            return null;
        }
        short[] sArr = new short[iA];
        for (int i2 = 0; i2 < iA; i2++) {
            sArr[i2] = a(sArr[0], 0, true);
        }
        return sArr;
    }

    private int[] f(int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return null;
            }
            qq5.a("require field not exist.");
            return null;
        }
        k$a k_a = new k$a();
        a(k_a);
        if (k_a.a != 9) {
            qq5.a("type mismatch.");
            return null;
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            qq5.a("size invalid: ".concat(String.valueOf(iA)));
            return null;
        }
        int[] iArr = new int[iA];
        for (int i2 = 0; i2 < iA; i2++) {
            iArr[i2] = a(iArr[0], 0, true);
        }
        return iArr;
    }

    private long[] g(int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return null;
            }
            qq5.a("require field not exist.");
            return null;
        }
        k$a k_a = new k$a();
        a(k_a);
        if (k_a.a != 9) {
            qq5.a("type mismatch.");
            return null;
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            qq5.a("size invalid: ".concat(String.valueOf(iA)));
            return null;
        }
        long[] jArr = new long[iA];
        for (int i2 = 0; i2 < iA; i2++) {
            jArr[i2] = a(jArr[0], 0, true);
        }
        return jArr;
    }

    private float[] h(int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return null;
            }
            qq5.a("require field not exist.");
            return null;
        }
        k$a k_a = new k$a();
        a(k_a);
        if (k_a.a != 9) {
            qq5.a("type mismatch.");
            return null;
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            qq5.a("size invalid: ".concat(String.valueOf(iA)));
            return null;
        }
        float[] fArr = new float[iA];
        for (int i2 = 0; i2 < iA; i2++) {
            fArr[i2] = a(fArr[0], 0, true);
        }
        return fArr;
    }

    private double[] i(int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return null;
            }
            qq5.a("require field not exist.");
            return null;
        }
        k$a k_a = new k$a();
        a(k_a);
        if (k_a.a != 9) {
            qq5.a("type mismatch.");
            return null;
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            qq5.a("size invalid: ".concat(String.valueOf(iA)));
            return null;
        }
        double[] dArr = new double[iA];
        for (int i2 = 0; i2 < iA; i2++) {
            dArr[i2] = a(dArr[0], 0, true);
        }
        return dArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Object a(T t, int i, boolean z) {
        if (t instanceof Byte) {
            return Byte.valueOf(a((byte) 0, i, z));
        }
        if (t instanceof Boolean) {
            return Boolean.valueOf(a(i, z));
        }
        if (t instanceof Short) {
            return Short.valueOf(a((short) 0, i, z));
        }
        if (t instanceof Integer) {
            return Integer.valueOf(a(0, i, z));
        }
        if (t instanceof Long) {
            return Long.valueOf(a(0L, i, z));
        }
        if (t instanceof Float) {
            return Float.valueOf(a(0.0f, i, z));
        }
        if (t instanceof Double) {
            return Double.valueOf(a(0.0d, i, z));
        }
        if (t instanceof String) {
            return String.valueOf(b(i, z));
        }
        if (t instanceof Map) {
            return a((Map) t, i, z);
        }
        if (t instanceof List) {
            return a((List) t, i, z);
        }
        if (t instanceof m) {
            return a((m) t, i, z);
        }
        if (!t.getClass().isArray()) {
            qq5.a("read object error: unsupport type.");
            return null;
        }
        if ((t instanceof byte[]) || (t instanceof Byte[])) {
            return c(i, z);
        }
        if (t instanceof boolean[]) {
            return d(i, z);
        }
        if (t instanceof short[]) {
            return e(i, z);
        }
        if (t instanceof int[]) {
            return f(i, z);
        }
        if (t instanceof long[]) {
            return g(i, z);
        }
        if (t instanceof float[]) {
            return h(i, z);
        }
        return t instanceof double[] ? i(i, z) : a((Object[]) t, i, z);
    }

    public final String b(int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return null;
            }
            qq5.a("require field not exist.");
            return null;
        }
        k$a k_a = new k$a();
        a(k_a);
        byte b = k_a.a;
        if (b == 6) {
            int i2 = this.b.get();
            if (i2 < 0) {
                i2 += com.umeng.analytics.pro.bc.e;
            }
            byte[] bArr = new byte[i2];
            this.b.get(bArr);
            try {
                return new String(bArr, this.a);
            } catch (UnsupportedEncodingException unused) {
                return new String(bArr);
            }
        }
        if (b != 7) {
            qq5.a("type mismatch.");
            return null;
        }
        int i3 = this.b.getInt();
        if (i3 > 104857600 || i3 < 0) {
            qq5.a("String too long: ".concat(String.valueOf(i3)));
            return null;
        }
        byte[] bArr2 = new byte[i3];
        this.b.get(bArr2);
        try {
            return new String(bArr2, this.a);
        } catch (UnsupportedEncodingException unused2) {
            return new String(bArr2);
        }
    }

    public final byte[] c(int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return null;
            }
            qq5.a("require field not exist.");
            return null;
        }
        k$a k_a = new k$a();
        a(k_a);
        byte b = k_a.a;
        if (b == 9) {
            int iA = a(0, 0, true);
            if (iA < 0) {
                qq5.a("size invalid: ".concat(String.valueOf(iA)));
                return null;
            }
            byte[] bArr = new byte[iA];
            for (int i2 = 0; i2 < iA; i2++) {
                bArr[i2] = a(bArr[0], 0, true);
            }
            return bArr;
        }
        if (b != 13) {
            qq5.a("type mismatch.");
            return null;
        }
        k$a k_a2 = new k$a();
        a(k_a2);
        if (k_a2.a != 0) {
            throw new h("type mismatch, tag: " + i + ", type: " + ((int) k_a.a) + ", " + ((int) k_a2.a));
        }
        int iA2 = a(0, 0, true);
        if (iA2 >= 0) {
            byte[] bArr2 = new byte[iA2];
            this.b.get(bArr2);
            return bArr2;
        }
        throw new h("invalid size, tag: " + i + ", type: " + ((int) k_a.a) + ", " + ((int) k_a2.a) + ", size: " + iA2);
    }

    public k(byte[] bArr) {
        this.b = ByteBuffer.wrap(bArr);
    }

    public k() {
    }

    private void b() {
        k$a k_a = new k$a();
        a(k_a);
        a(k_a.a);
    }

    private boolean b(int i) {
        int i2;
        try {
            k$a k_a = new k$a();
            while (true) {
                int iA = a(k_a, this.b.duplicate());
                i2 = k_a.b;
                if (i <= i2 || k_a.a == 11) {
                    break;
                    break;
                }
                a(iA);
                a(k_a.a);
            }
            return i == i2;
        } catch (h | BufferUnderflowException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T[] b(T t, int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return null;
            }
            qq5.a("require field not exist.");
            return null;
        }
        k$a k_a = new k$a();
        a(k_a);
        if (k_a.a == 9) {
            int iA = a(0, 0, true);
            if (iA >= 0) {
                T[] tArr = (T[]) ((Object[]) Array.newInstance(t.getClass(), iA));
                for (int i2 = 0; i2 < iA; i2++) {
                    tArr[i2] = a((Object) t, 0, true);
                }
                return tArr;
            }
            qq5.a("size invalid: ".concat(String.valueOf(iA)));
            return null;
        }
        qq5.a("type mismatch.");
        return null;
    }

    private static int a(k$a k_a, ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        k_a.a = (byte) (b & ek.m);
        int i = (b & 240) >> 4;
        k_a.b = i;
        if (i != 15) {
            return 1;
        }
        k_a.b = byteBuffer.get();
        return 2;
    }

    private void a(k$a k_a) {
        a(k_a, this.b);
    }

    private void a(int i) {
        ByteBuffer byteBuffer = this.b;
        byteBuffer.position(byteBuffer.position() + i);
    }

    private void a() {
        k$a k_a = new k$a();
        do {
            a(k_a);
            a(k_a.a);
        } while (k_a.a != 11);
    }

    private void a(byte b) {
        int i = 0;
        switch (b) {
            case 0:
                a(1);
                return;
            case 1:
                a(2);
                return;
            case 2:
                a(4);
                return;
            case 3:
                a(8);
                return;
            case 4:
                a(4);
                return;
            case 5:
                a(8);
                return;
            case 6:
                int i2 = this.b.get();
                if (i2 < 0) {
                    i2 += com.umeng.analytics.pro.bc.e;
                }
                a(i2);
                return;
            case 7:
                a(this.b.getInt());
                return;
            case 8:
                int iA = a(0, 0, true);
                while (i < iA * 2) {
                    b();
                    i++;
                }
                return;
            case 9:
                int iA2 = a(0, 0, true);
                while (i < iA2) {
                    b();
                    i++;
                }
                return;
            case 10:
                a();
                return;
            case 11:
            case 12:
                return;
            case 13:
                k$a k_a = new k$a();
                a(k_a);
                if (k_a.a == 0) {
                    a(a(0, 0, true));
                    return;
                }
                throw new h("skipField with invalid type, type value: " + ((int) b) + ", " + ((int) k_a.a));
            default:
                qq5.a("invalid type.");
                return;
        }
    }

    public final boolean a(int i, boolean z) {
        return a((byte) 0, i, z) != 0;
    }

    public final byte a(byte b, int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return b;
            }
            qq5.a("require field not exist.");
            return (byte) 0;
        }
        k$a k_a = new k$a();
        a(k_a);
        byte b2 = k_a.a;
        if (b2 == 0) {
            return this.b.get();
        }
        if (b2 == 12) {
            return (byte) 0;
        }
        qq5.a("type mismatch.");
        return (byte) 0;
    }

    public final short a(short s, int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return s;
            }
            qq5.a("require field not exist.");
            return (short) 0;
        }
        k$a k_a = new k$a();
        a(k_a);
        byte b = k_a.a;
        if (b == 0) {
            return this.b.get();
        }
        if (b == 1) {
            return this.b.getShort();
        }
        if (b == 12) {
            return (short) 0;
        }
        qq5.a("type mismatch.");
        return (short) 0;
    }

    public final int a(int i, int i2, boolean z) {
        if (!b(i2)) {
            if (!z) {
                return i;
            }
            qq5.a("require field not exist.");
            return 0;
        }
        k$a k_a = new k$a();
        a(k_a);
        byte b = k_a.a;
        if (b == 0) {
            return this.b.get();
        }
        if (b == 1) {
            return this.b.getShort();
        }
        if (b == 2) {
            return this.b.getInt();
        }
        if (b == 12) {
            return 0;
        }
        qq5.a("type mismatch.");
        return 0;
    }

    public final long a(long j, int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return j;
            }
            qq5.a("require field not exist.");
            return 0L;
        }
        k$a k_a = new k$a();
        a(k_a);
        byte b = k_a.a;
        if (b == 0) {
            return this.b.get();
        }
        if (b == 1) {
            return this.b.getShort();
        }
        if (b == 2) {
            return this.b.getInt();
        }
        if (b == 3) {
            return this.b.getLong();
        }
        if (b == 12) {
            return 0L;
        }
        qq5.a("type mismatch.");
        return 0L;
    }

    private float a(float f, int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return f;
            }
            qq5.a("require field not exist.");
            return 0.0f;
        }
        k$a k_a = new k$a();
        a(k_a);
        byte b = k_a.a;
        if (b == 4) {
            return this.b.getFloat();
        }
        if (b == 12) {
            return 0.0f;
        }
        qq5.a("type mismatch.");
        return 0.0f;
    }

    private double a(double d, int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return d;
            }
            qq5.a("require field not exist.");
            return 0.0d;
        }
        k$a k_a = new k$a();
        a(k_a);
        byte b = k_a.a;
        if (b == 4) {
            return this.b.getFloat();
        }
        if (b == 5) {
            return this.b.getDouble();
        }
        if (b == 12) {
            return 0.0d;
        }
        qq5.a("type mismatch.");
        return 0.0d;
    }

    public final <K, V> HashMap<K, V> a(Map<K, V> map, int i, boolean z) {
        return (HashMap) a(new HashMap(), map, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> Map<K, V> a(Map<K, V> map, Map<K, V> map2, int i, boolean z) {
        if (map2 != null && !map2.isEmpty()) {
            Map$Entry<K, V> next = map2.entrySet().iterator().next();
            K key = next.getKey();
            V value = next.getValue();
            if (b(i)) {
                k$a k_a = new k$a();
                a(k_a);
                if (k_a.a == 8) {
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        qq5.a("size invalid: ".concat(String.valueOf(iA)));
                        return null;
                    }
                    for (int i2 = 0; i2 < iA; i2++) {
                        map.put(a(key, 0, true), a(value, 1, true));
                    }
                } else {
                    qq5.a("type mismatch.");
                    return null;
                }
            } else if (z) {
                qq5.a("require field not exist.");
                return null;
            }
            return map;
        }
        return new HashMap();
    }

    private <T> T[] a(T[] tArr, int i, boolean z) {
        if (tArr != null && tArr.length != 0) {
            return (T[]) b(tArr[0], i, z);
        }
        qq5.a("unable to get type of key and value.");
        return null;
    }

    private <T> List<T> a(List<T> list, int i, boolean z) {
        if (list != null && !list.isEmpty()) {
            Object[] objArrB = b(list.get(0), i, z);
            if (objArrB == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : objArrB) {
                arrayList.add(obj);
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public final m a(m mVar, int i, boolean z) {
        if (!b(i)) {
            if (!z) {
                return null;
            }
            qq5.a("require field not exist.");
            return null;
        }
        try {
            m mVar2 = (m) mVar.getClass().newInstance();
            k$a k_a = new k$a();
            a(k_a);
            if (k_a.a == 10) {
                mVar2.a(this);
                a();
                return mVar2;
            }
            qq5.a("type mismatch.");
            return null;
        } catch (Exception e) {
            qq5.a(e.getMessage());
            return null;
        }
    }

    public final void a(byte[] bArr) {
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        this.b = ByteBuffer.wrap(bArr);
    }

    public final int a(String str) {
        this.a = str;
        return 0;
    }
}
