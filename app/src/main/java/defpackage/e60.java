package defpackage;

import androidx.lifecycle.l;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e60 {
    public final h60 a;
    public final f33 b;

    public e60(h60 h60Var) {
        this.a = h60Var;
        f33 f33Var = new f33();
        this.b = f33Var;
        f33Var.l(d60.a(d60$c.CLOSED));
    }

    public l a() {
        return this.b;
    }

    public final d60 b() {
        return this.a.c() ? d60.a(d60$c.OPENING) : d60.a(d60$c.PENDING_OPEN);
    }

    public void c(b50$a b50_a, d60$b d60_b) {
        d60 d60VarB;
        if (d60_b == null || d60_b.d() != 8) {
            switch (e60$a.a[b50_a.ordinal()]) {
                case 1:
                    d60VarB = b();
                    break;
                case 2:
                    d60VarB = d60.b(d60$c.OPENING, d60_b);
                    break;
                case 3:
                case 4:
                    d60VarB = d60.b(d60$c.OPEN, d60_b);
                    break;
                case 5:
                case 6:
                    d60VarB = d60.b(d60$c.CLOSING, d60_b);
                    break;
                case 7:
                case 8:
                    d60VarB = d60.b(d60$c.CLOSED, d60_b);
                    break;
                default:
                    qh4.a("Unknown internal camera state: ", b50_a);
                    return;
            }
        } else {
            d60VarB = d60.b(d60$c.CLOSED, d60_b);
        }
        wn2.a("CameraStateMachine", "New public camera state " + d60VarB + " from " + b50_a + " and " + d60_b);
        if (Objects.equals((d60) this.b.e(), d60VarB)) {
            return;
        }
        wn2.a("CameraStateMachine", "Publishing new public camera state " + d60VarB);
        this.b.l(d60VarB);
    }
}
