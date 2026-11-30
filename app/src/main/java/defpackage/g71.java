package defpackage;

import android.graphics.Paint;
import android.graphics.Paint$FontMetricsInt;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class g71 extends ReplacementSpan {
    public final f71 b;
    public final Paint$FontMetricsInt a = new Paint$FontMetricsInt();
    public short c = -1;
    public short d = -1;
    public float e = 1.0f;

    public g71(f71 f71Var) {
        hw3.h(f71Var, "metadata cannot be null");
        this.b = f71Var;
    }

    public final f71 a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint$FontMetricsInt paint$FontMetricsInt) {
        paint.getFontMetricsInt(this.a);
        Paint$FontMetricsInt paint$FontMetricsInt2 = this.a;
        this.e = (Math.abs(paint$FontMetricsInt2.descent - paint$FontMetricsInt2.ascent) * 1.0f) / this.b.e();
        this.d = (short) (this.b.e() * this.e);
        short sI = (short) (this.b.i() * this.e);
        this.c = sI;
        if (paint$FontMetricsInt != null) {
            Paint$FontMetricsInt paint$FontMetricsInt3 = this.a;
            paint$FontMetricsInt.ascent = paint$FontMetricsInt3.ascent;
            paint$FontMetricsInt.descent = paint$FontMetricsInt3.descent;
            paint$FontMetricsInt.top = paint$FontMetricsInt3.top;
            paint$FontMetricsInt.bottom = paint$FontMetricsInt3.bottom;
        }
        return sI;
    }
}
