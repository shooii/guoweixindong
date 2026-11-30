package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint$Style;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class du implements LeadingMarginSpan {
    public static final boolean f = false;
    public xr2 a;
    public final Paint b = ei3.a();
    public final RectF c = ei3.c();
    public final Rect d = ei3.b();
    public final int e;

    public du(xr2 xr2Var, int i) {
        this.a = xr2Var;
        this.e = i;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int iMin;
        int iMax;
        if (z && uj2.b(i6, charSequence, this)) {
            this.b.set(paint);
            this.a.g(this.b);
            int iSave = canvas.save();
            try {
                int iJ = this.a.j();
                int iL = this.a.l((int) ((this.b.descent() - this.b.ascent()) + 0.5f));
                int i8 = (iJ - iL) / 2;
                if (f) {
                    int width = i2 < 0 ? i - (layout.getWidth() - (iJ * this.e)) : (iJ * this.e) - i;
                    int i9 = i + (i8 * i2);
                    int i10 = (i2 * iL) + i9;
                    int i11 = i2 * width;
                    iMin = Math.min(i9, i10) + i11;
                    iMax = Math.max(i9, i10) + i11;
                } else {
                    if (i2 <= 0) {
                        i -= iJ;
                    }
                    iMin = i + i8;
                    iMax = iMin + iL;
                }
                int iDescent = (i4 + ((int) (((this.b.descent() + this.b.ascent()) / 2.0f) + 0.5f))) - (iL / 2);
                int i12 = iL + iDescent;
                int i13 = this.e;
                if (i13 == 0 || i13 == 1) {
                    this.c.set(iMin, iDescent, iMax, i12);
                    this.b.setStyle(this.e == 0 ? Paint$Style.FILL : Paint$Style.STROKE);
                    canvas.drawOval(this.c, this.b);
                } else {
                    this.d.set(iMin, iDescent, iMax, i12);
                    this.b.setStyle(Paint$Style.FILL);
                    canvas.drawRect(this.d, this.b);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return this.a.j();
    }
}
