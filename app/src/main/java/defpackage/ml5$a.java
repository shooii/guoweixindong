package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.sparkchain.utils.Encrypter;
import java.io.ByteArrayOutputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ml5$a extends km5 {
    public static int f = 1;
    public static int g = 2;
    public static int h = 3;
    public Context b;
    public ll5 c;
    public int d;
    public List e;

    public ml5$a(Context context, int i) {
        this.b = context;
        this.d = i;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0028 */
    @Override // defpackage.km5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        Throwable th;
        String str;
        String str2;
        ll5 ll5Var;
        int i = this.d;
        if (i == 1) {
            if (this.b != null && this.c != null) {
                synchronized (ml5.class) {
                    try {
                        Context context = this.b;
                        if (context != null && (ll5Var = this.c) != null) {
                            ml5.c(context, ll5Var.b());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            try {
                synchronized (ml5.class) {
                    if (this.e != null && this.b != null) {
                        byte[] byteArray = new byte[0];
                        ByteArrayOutputStream byteArrayOutputStream = null;
                        try {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                try {
                                    for (ll5 ll5Var2 : this.e) {
                                        if (ll5Var2 != null) {
                                            byteArrayOutputStream2.write(ll5Var2.b());
                                        }
                                    }
                                    byteArray = byteArrayOutputStream2.toByteArray();
                                    byteArrayOutputStream2.close();
                                } catch (Throwable th3) {
                                    th = th3;
                                    byteArrayOutputStream = byteArrayOutputStream2;
                                    try {
                                        ak5.l(th, "stm", "aStB");
                                        if (byteArrayOutputStream != null) {
                                            byteArrayOutputStream.close();
                                        }
                                        ml5.c(this.b, byteArray);
                                        return;
                                    } catch (Throwable th4) {
                                        if (byteArrayOutputStream == null) {
                                            throw th4;
                                        }
                                        try {
                                            byteArrayOutputStream.close();
                                            throw th4;
                                        } catch (Throwable th5) {
                                            th5.printStackTrace();
                                            throw th4;
                                        }
                                    }
                                }
                            } catch (Throwable th6) {
                                th6.printStackTrace();
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                        ml5.c(this.b, byteArray);
                        return;
                    }
                    return;
                }
            } catch (Throwable th8) {
                th = th8;
                str = "stm";
                str2 = "apb";
            }
        } else {
            if (i != 3) {
                return;
            }
            try {
                if (this.b == null) {
                    return;
                }
                hl5 hl5VarA = pl5.a(ml5.a());
                pl5.e(this.b, hl5VarA, yj5.e, 1000, 307200, "2");
                if (hl5VarA.g == null) {
                    hl5VarA.g = new ql5(new yl5(this.b, new rl5(new zl5(new bm5()))));
                }
                hl5VarA.h = 3600000;
                if (TextUtils.isEmpty(hl5VarA.i)) {
                    hl5VarA.i = "cKey";
                }
                if (hl5VarA.f == null) {
                    Context context2 = this.b;
                    hl5VarA.f = new fm5(context2, hl5VarA.h, hl5VarA.i, new cm5(hl5VarA.a, new dm5(context2, ml5.a, ml5.g() * Encrypter.BUFFER_SIZE, ml5.b * Encrypter.BUFFER_SIZE, "staticUpdate", ml5.i() * Encrypter.BUFFER_SIZE)));
                }
                il5.a(hl5VarA);
                return;
            } catch (Throwable th9) {
                th = th9;
                str = "stm";
                str2 = "usd";
            }
        }
        ak5.l(th, str, str2);
    }

    public ml5$a(Context context, int i, ll5 ll5Var) {
        this(context, i);
        this.c = ll5Var;
    }

    public ml5$a(Context context, int i, List list) {
        this(context, i);
        this.e = list;
    }
}
