package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ip0$a extends IllegalStateException {
    public final int currentCapacity;
    public final int requiredCapacity;

    public ip0$a(int i, int i2) {
        super("Buffer too small (" + i + " < " + i2 + ")");
        this.currentCapacity = i;
        this.requiredCapacity = i2;
    }
}
