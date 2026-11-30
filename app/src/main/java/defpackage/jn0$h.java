package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum jn0$h extends jn0 {
    public jn0$h(String str, int i) {
        super(str, i, null);
    }

    @Override // defpackage.jn0
    public boolean isMasked(int i, int i2) {
        return (((i + i2) + ((i * i2) % 3)) & 1) == 0;
    }
}
