package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class bo3 implements LeadingMarginSpan {
    public final xr2 a;
    public final String b;
    public final Paint c = ei3.a();
    public int d;

    public bo3(xr2 xr2Var, String str) {
        this.a = xr2Var;
        this.b = str;
    }

    public static void a(TextView textView, CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            bo3[] bo3VarArr = (bo3[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), bo3.class);
            if (bo3VarArr != null) {
                TextPaint paint = textView.getPaint();
                for (bo3 bo3Var : bo3VarArr) {
                    bo3Var.d = (int) (paint.measureText(bo3Var.b) + 0.5f);
                }
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        if (z && uj2.b(i6, charSequence, this)) {
            this.c.set(paint);
            this.a.g(this.c);
            int iMeasureText = (int) (this.c.measureText(this.b) + 0.5f);
            int iJ = this.a.j();
            if (iMeasureText > iJ) {
                this.d = iMeasureText;
                iJ = iMeasureText;
            } else {
                this.d = 0;
            }
            canvas.drawText(this.b, i2 > 0 ? (i + (iJ * i2)) - iMeasureText : i + (i2 * iJ) + (iJ - iMeasureText), i4, this.c);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return Math.max(this.d, this.a.j());
    }
}
