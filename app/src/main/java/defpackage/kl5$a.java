package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Build$VERSION;
import android.text.TextUtils;
import com.iflytek.sparkchain.utils.Encrypter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class kl5$a extends km5 {
    public int b;
    public Context c;
    public jl5 d;

    public kl5$a(Context context, int i) {
        this.c = context;
        this.b = i;
    }

    @Override // defpackage.km5
    public final void a() {
        String str;
        String str2;
        int i = this.b;
        if (i == 1) {
            try {
                synchronized (kl5.class) {
                    try {
                        String string = Long.toString(System.currentTimeMillis());
                        hl5 hl5VarA = pl5.a(kl5.a());
                        pl5.e(this.c, hl5VarA, yj5.f, kl5.a, 2097152, "6");
                        if (hl5VarA.e == null) {
                            hl5VarA.e = new nk5(new pk5(new qk5(new pk5())));
                        }
                        il5.c(string, this.d.b(), hl5VarA);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            } catch (Throwable th2) {
                th = th2;
                str = "ofm";
                str2 = "aple";
            }
        } else {
            if (i != 2) {
                return;
            }
            try {
                hl5 hl5VarA2 = pl5.a(kl5.a());
                pl5.e(this.c, hl5VarA2, yj5.f, kl5.a, 2097152, "6");
                hl5VarA2.h = 14400000;
                if (hl5VarA2.g == null) {
                    nk5 nk5Var = new nk5(new pk5(new qk5()));
                    Context context = this.c;
                    bm5 bm5Var = new bm5();
                    String str3 = new String(hj5.c());
                    String strJ = tq5.j(this.c);
                    String strN = wq5.N();
                    String strG = wq5.G();
                    String strD = wq5.D(this.c);
                    String strM = wq5.m();
                    String str4 = Build.MANUFACTURER;
                    String str5 = Build.DEVICE;
                    String strR = wq5.R();
                    String strG2 = tq5.g(this.c);
                    String str6 = Build.MODEL;
                    String strH = tq5.h(this.c);
                    String strE = tq5.e(this.c);
                    String strB = wq5.B(this.c);
                    String strN2 = wq5.n(this.c);
                    String strValueOf = String.valueOf(Build$VERSION.SDK_INT);
                    gj5.a(this.c);
                    hl5VarA2.g = new xl5(new sl5(context, bm5Var, nk5Var, str3, strJ, strN, strG, strD, strM, str4, str5, strR, strG2, str6, strH, strE, strB, strN2, strValueOf, gj5.b()));
                }
                if (TextUtils.isEmpty(hl5VarA2.i)) {
                    hl5VarA2.i = "fKey";
                }
                Context context2 = this.c;
                hl5VarA2.f = new fm5(context2, hl5VarA2.h, hl5VarA2.i, new dm5(context2, kl5.b, kl5.e() * Encrypter.BUFFER_SIZE, kl5.d * Encrypter.BUFFER_SIZE, "offLocKey", kl5.f * Encrypter.BUFFER_SIZE));
                il5.a(hl5VarA2);
                return;
            } catch (Throwable th3) {
                th = th3;
                str = "ofm";
                str2 = "uold";
            }
        }
        ak5.l(th, str, str2);
    }

    public kl5$a(Context context, jl5 jl5Var) {
        this(context, 1);
        this.d = jl5Var;
    }
}
