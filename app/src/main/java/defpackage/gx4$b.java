package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class gx4$b extends ix4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ TextPaint b;
    public final /* synthetic */ ix4 c;
    public final /* synthetic */ gx4 d;

    public gx4$b(gx4 gx4Var, Context context, TextPaint textPaint, ix4 ix4Var) {
        this.d = gx4Var;
        this.a = context;
        this.b = textPaint;
        this.c = ix4Var;
    }

    @Override // defpackage.ix4
    public void a(int i) {
        this.c.a(i);
    }

    @Override // defpackage.ix4
    public void b(Typeface typeface, boolean z) {
        this.d.o(this.a, this.b, typeface);
        this.c.b(typeface, z);
    }
}
