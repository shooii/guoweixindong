package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mu implements hd {
    @Override // defpackage.hd
    public int a() {
        return 1;
    }

    @Override // defpackage.hd
    public /* bridge */ /* synthetic */ int b(Object obj) {
        return c((byte[]) obj);
    }

    public int c(byte[] bArr) {
        return bArr.length;
    }

    public byte[] d(int i) {
        return new byte[i];
    }

    @Override // defpackage.hd
    public String getTag() {
        return "ByteArrayPool";
    }

    @Override // defpackage.hd
    public /* bridge */ /* synthetic */ Object newArray(int i) {
        return d(i);
    }
}
