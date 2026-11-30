package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class sz1 extends pb5 {
    public final Rect c;
    public final Rect d;
    public int e;
    public int f;

    public sz1() {
        this.c = new Rect();
        this.d = new Rect();
        this.e = 0;
    }

    public final void a(int i) {
        this.f = i;
    }

    public sz1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.d = new Rect();
        this.e = 0;
    }
}
