package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hp3$a implements hp3$c {
    @Override // defpackage.hp3$c
    public boolean a(int i, float[] fArr) {
        return (d(fArr) || b(fArr) || c(fArr)) ? false : true;
    }

    public final boolean b(float[] fArr) {
        return fArr[2] <= 0.05f;
    }

    public final boolean c(float[] fArr) {
        float f = fArr[0];
        return f >= 10.0f && f <= 37.0f && fArr[1] <= 0.82f;
    }

    public final boolean d(float[] fArr) {
        return fArr[2] >= 0.95f;
    }
}
