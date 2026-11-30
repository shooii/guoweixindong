package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ai4 implements fs4 {
    public final String a;
    public final Object[] b;

    public ai4(String str, Object[] objArr) {
        this.a = str;
        this.b = objArr;
    }

    public static void c(es4 es4Var, int i, Object obj) {
        if (obj == null) {
            es4Var.M(i);
            return;
        }
        if (obj instanceof byte[]) {
            es4Var.J(i, (byte[]) obj);
            return;
        }
        if (obj instanceof Float) {
            es4Var.d(i, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            es4Var.d(i, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Long) {
            es4Var.H(i, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Integer) {
            es4Var.H(i, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            es4Var.H(i, ((Short) obj).shortValue());
            return;
        }
        if (obj instanceof Byte) {
            es4Var.H(i, ((Byte) obj).byteValue());
            return;
        }
        if (obj instanceof String) {
            es4Var.D(i, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            es4Var.H(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            return;
        }
        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: null, byte[], float, double, long, int, short, byte, string");
    }

    public static void d(es4 es4Var, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            c(es4Var, i, obj);
        }
    }

    @Override // defpackage.fs4
    public String a() {
        return this.a;
    }

    @Override // defpackage.fs4
    public void b(es4 es4Var) {
        d(es4Var, this.b);
    }

    public ai4(String str) {
        this(str, null);
    }
}
