package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vv3 extends tv3 {
    public final Object c;

    public vv3(int i) {
        super(i);
        this.c = new Object();
    }

    @Override // defpackage.tv3, defpackage.rv3
    public boolean a(Object obj) {
        boolean zA;
        obj.getClass();
        synchronized (this.c) {
            zA = super.a(obj);
        }
        return zA;
    }

    @Override // defpackage.tv3, defpackage.rv3
    public Object acquire() {
        Object objAcquire;
        synchronized (this.c) {
            objAcquire = super.acquire();
        }
        return objAcquire;
    }
}
