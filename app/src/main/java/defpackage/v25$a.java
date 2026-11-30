package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class v25$a implements v25$b {
    public final /* synthetic */ int a;

    public v25$a(int i) {
        this.a = i;
    }

    @Override // defpackage.v25$b
    public void a(Canvas canvas, Paint paint, RectF rectF) {
        int i = this.a;
        canvas.drawRoundRect(rectF, i, i, paint);
    }
}
