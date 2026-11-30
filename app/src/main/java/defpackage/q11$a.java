package defpackage;

import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class q11$a implements Runnable {
    public int a = 0;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ String c;
    public final /* synthetic */ q11$b d;
    public final /* synthetic */ q11 e;

    public q11$a(q11 q11Var, TextView textView, String str, q11$b q11_b) {
        this.e = q11Var;
        this.b = textView;
        this.c = str;
        this.d = q11_b;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.setText(this.c.substring(0, this.a));
        if (this.a < this.c.length()) {
            this.a++;
            this.d.A.postDelayed(this, 10L);
        }
    }
}
