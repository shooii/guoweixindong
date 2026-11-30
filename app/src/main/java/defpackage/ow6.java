package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ow6 extends xq6 {
    public static final WeakReference c = new WeakReference(null);
    public WeakReference b;

    public ow6(byte[] bArr) {
        super(bArr);
        this.b = c;
    }

    public abstract byte[] A();

    @Override // defpackage.xq6
    public final byte[] z() {
        byte[] bArrA;
        synchronized (this) {
            try {
                bArrA = (byte[]) this.b.get();
                if (bArrA == null) {
                    bArrA = A();
                    this.b = new WeakReference(bArrA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrA;
    }
}
