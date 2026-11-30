package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.widget.OverScroller;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gt3$f implements Runnable {
    public final OverScroller a;
    public int b;
    public int c;
    public final /* synthetic */ gt3 d;

    public gt3$f(gt3 gt3Var, Context context) {
        this.d = gt3Var;
        this.a = new OverScroller(context);
    }

    public void a() {
        this.a.forceFinished(true);
    }

    public void b(int i, int i2, int i3, int i4) {
        int i5;
        int iRound;
        int i6;
        int iRound2;
        RectF rectFB = this.d.B();
        if (rectFB == null) {
            return;
        }
        int iRound3 = Math.round(-rectFB.left);
        float f = i;
        if (f < rectFB.width()) {
            iRound = Math.round(rectFB.width() - f);
            i5 = 0;
        } else {
            i5 = iRound3;
            iRound = i5;
        }
        int iRound4 = Math.round(-rectFB.top);
        float f2 = i2;
        if (f2 < rectFB.height()) {
            iRound2 = Math.round(rectFB.height() - f2);
            i6 = 0;
        } else {
            i6 = iRound4;
            iRound2 = i6;
        }
        this.b = iRound3;
        this.c = iRound4;
        if (iRound3 == iRound && iRound4 == iRound2) {
            return;
        }
        this.a.fling(iRound3, iRound4, i3, i4, i5, iRound, i6, iRound2, 0, 0);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.a.isFinished() && this.a.computeScrollOffset()) {
            int currX = this.a.getCurrX();
            int currY = this.a.getCurrY();
            gt3.k(this.d).postTranslate(this.b - currX, this.c - currY);
            gt3.q(this.d);
            this.b = currX;
            this.c = currY;
            lg0.a(gt3.r(this.d), this);
        }
    }
}
