package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class tv3 implements rv3 {
    public final Object[] a;
    public int b;

    public tv3(int i) {
        if (i > 0) {
            this.a = new Object[i];
        } else {
            xm5.a("The max pool size must be > 0");
            throw null;
        }
    }

    @Override // defpackage.rv3
    public boolean a(Object obj) {
        obj.getClass();
        if (b(obj)) {
            uk5.a("Already in the pool!");
            return false;
        }
        int i = this.b;
        Object[] objArr = this.a;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = obj;
        this.b = i + 1;
        return true;
    }

    @Override // defpackage.rv3
    public Object acquire() {
        int i = this.b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object obj = this.a[i2];
        obj.getClass();
        this.a[i2] = null;
        this.b--;
        return obj;
    }

    public final boolean b(Object obj) {
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.a[i2] == obj) {
                return true;
            }
        }
        return false;
    }
}
