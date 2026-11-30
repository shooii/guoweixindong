package defpackage;

import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ab2$a implements Runnable {
    public int a = 0;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ab2$b d;
    public final /* synthetic */ ab2 e;

    public ab2$a(ab2 ab2Var, TextView textView, String str, ab2$b ab2_b) {
        this.e = ab2Var;
        this.b = textView;
        this.c = str;
        this.d = ab2_b;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.setText(this.c.substring(0, this.a));
        if (this.a < this.c.length()) {
            this.a++;
            this.d.x.postDelayed(this, 10L);
        }
    }
}
