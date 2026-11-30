package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jl5 {
    public Context a;
    public er5 b;
    public String c;

    public jl5(Context context, er5 er5Var, String str) {
        this.a = context.getApplicationContext();
        this.b = er5Var;
        this.c = str;
    }

    public static String a(Context context, er5 er5Var, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("\"sdkversion\":\"");
            sb.append(er5Var.f());
            sb.append("\",\"product\":\"");
            sb.append(er5Var.a());
            sb.append("\",\"nt\":\"");
            sb.append(wq5.w(context));
            sb.append("\",\"details\":");
            sb.append(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    public final byte[] b() {
        return fr5.n(a(this.a, this.b, this.c));
    }
}
