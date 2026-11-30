package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dv implements u64 {
    public final byte[] a;

    public dv(byte[] bArr) {
        this.a = (byte[]) cw3.d(bArr);
    }

    public byte[] a() {
        return this.a;
    }

    @Override // defpackage.u64
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }

    @Override // defpackage.u64
    public int m() {
        return this.a.length;
    }

    @Override // defpackage.u64
    public Class o() {
        return byte[].class;
    }

    @Override // defpackage.u64
    public void n() {
    }
}
