package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ih4$a implements Function1 {
    public final /* synthetic */ ih4$b a;
    public final /* synthetic */ ih4 b;

    public ih4$a(ih4 ih4Var, ih4$b ih4_b) {
        this.b = ih4Var;
        this.a = ih4_b;
    }

    public Integer invoke(float[] fArr) {
        int length = fArr.length;
        float[] fArr2 = new float[length];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        synchronized (this.a) {
            this.a.a.add(fArr2);
            this.a.c += length;
        }
        return 1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke((float[]) obj);
    }
}
