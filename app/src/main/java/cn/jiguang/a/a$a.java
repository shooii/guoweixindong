package cn.jiguang.a;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ad.c;
import cn.jiguang.al.e;
import cn.jiguang.au.b;
import cn.jiguang.internal.JConstants;
import cn.jiguang.v.d;
import cn.jiguang.v.f$c;
import cn.jiguang.v.h;
import cn.jiguang.w.f;
import defpackage.s20;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a extends b {
    Context a;
    boolean b;
    String c;
    Bundle d;

    public a$a(Context context, boolean z, String str, Bundle bundle) {
        this.a = context;
        this.b = z;
        this.c = str;
        this.d = bundle;
        this.h = "JCoreGlobal";
    }

    private Bundle b(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("is_auth", cn.jiguang.av.b.a());
        bundle.putBoolean("had_auth", cn.jiguang.av.b.b());
        bundle.putBoolean("had_init", JConstants.isCallInit.get());
        bundle.putBoolean("foreground", cn.jiguang.z.b.b.get());
        f.c("JCoreGobal", "addAuthToBundle hadAuth=" + cn.jiguang.av.b.b() + " auth=" + cn.jiguang.av.b.a() + "  isCallInit=" + JConstants.isCallInit.get() + " isForeGround=" + cn.jiguang.z.b.b.get());
        return bundle;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        Bundle bundle;
        cn.jiguang.ad.b bVarA;
        Context context;
        int i;
        String strA;
        String str = "tcp_a1";
        try {
            a(this.d);
            if (!cn.jiguang.av.b.a() && !a.k.contains(this.c)) {
                f.l("JCoreGobal", "user don't auth, so return init");
                return;
            }
            if (!this.b) {
                if (a.a(this.a, this.d)) {
                    this.d = b(this.d);
                    this.d = f$c.a(this.a).a(this.d);
                    f.c("JCoreGobal", "do action: " + this.c + ", " + cn.jiguang.v.f.a(this.d) + ", bundle=" + this.d);
                    d.a().a(this.a, this.c, this.d);
                    return;
                }
                return;
            }
            f.c("JCoreGobal", "inService do action: " + this.c + ", " + cn.jiguang.v.f.a(this.d) + ", bundle=" + this.d);
            e.c(this.a);
            if (this.c.equals("tcp_a1") || this.c.equals("tcp_a28")) {
                cn.jiguang.f.b.c(cn.jiguang.av.b.a());
                cn.jiguang.f.b.a(this.a);
            }
            if (this.c.equals("a5")) {
                cn.jiguang.ad.b.a().a(this.a, 2001, 1, "");
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.ab().a(Boolean.TRUE)});
                String string = this.d.getString("appkey");
                if (TextUtils.isEmpty(string)) {
                    bVarA = cn.jiguang.ad.b.a();
                    context = this.a;
                    i = 10003;
                    strA = cn.jiguang.ai.d.a(10003);
                } else {
                    String strB = cn.jiguang.v.a.b(this.a);
                    if (TextUtils.isEmpty(strB) || strB.equals(string)) {
                        cn.jiguang.av.a.f(this.a);
                        JConstants.APP_KEY = string;
                        cn.jiguang.f.b.c(cn.jiguang.av.b.a());
                        cn.jiguang.f.b.a(this.a);
                        if (c.a(this.a)) {
                            str = "tcp_a24";
                        } else {
                            String strB2 = cn.jiguang.d.a.b(this.a);
                            if (!TextUtils.isEmpty(strB2)) {
                                cn.jiguang.ad.b.a().a(this.a, 2001, 0, strB2);
                            }
                        }
                        this.c = str;
                    } else {
                        bVarA = cn.jiguang.ad.b.a();
                        context = this.a;
                        i = s20.CAMERA_CHARACTERISTICS_CREATION_ERROR;
                        strA = cn.jiguang.ai.d.a(s20.CAMERA_CHARACTERISTICS_CREATION_ERROR);
                    }
                }
                bVarA.a(context, 0, i, strA);
                return;
            }
            if (this.c.equals("tcp_a23")) {
                cn.jiguang.ad.b.a().a(this.a, 2000, 0, "success");
            } else if (this.c.equals("a6")) {
                h.a(this.a);
            } else if (TextUtils.equals(this.c, "a8")) {
                Bundle bundle2 = this.d;
                if (bundle2 != null) {
                    cn.jiguang.av.b.d(this.a, bundle2.getBoolean("enable_auto_wakeup"));
                }
            } else if (TextUtils.equals(this.c, "a11")) {
                Bundle bundle3 = this.d;
                if (bundle3 != null) {
                    cn.jiguang.av.b.f(this.a, bundle3.getBoolean("enable_ci_priority"));
                }
            } else if (TextUtils.equals(this.c, "a9")) {
                Bundle bundle4 = this.d;
                if (bundle4 != null) {
                    cn.jiguang.av.b.e(this.a, bundle4.getBoolean("enable_dy"));
                }
            } else if (this.c.equals("a7")) {
                cn.jiguang.f.b.a(this.d);
            } else if (this.c.equals("a10")) {
                cn.jiguang.i.a.a(this.a, "GET_ANDROID_ID", this.d);
            } else if (this.c.equals("tcp_set_country")) {
                a.b(this.a, this.d);
            } else if (TextUtils.equals(this.c, "a13") && (bundle = this.d) != null) {
                cn.jiguang.w.a.a(this.a, bundle);
            }
            int iA = a.a(this.a);
            if (iA == 0) {
                d.a().b(this.a, this.c, this.d);
            } else if (iA > 0) {
                cn.jiguang.ad.b.a().a(this.a, 2002, iA, cn.jiguang.ai.d.a(iA));
            }
        } catch (Throwable th) {
            f.l("JCoreGobal", "do action error: action: " + this.c + " bundle=" + this.d);
            StringBuilder sb = new StringBuilder("do action error:");
            sb.append(th.getMessage());
            f.l("JCoreGobal", sb.toString());
        }
    }

    private void a(Bundle bundle) {
        if (bundle != null) {
            if (bundle.containsKey("is_auth")) {
                boolean z = bundle.getBoolean("is_auth", true);
                boolean z2 = bundle.getBoolean("had_auth", true);
                f.c("JCoreGobal", "setAuthFormBundle：auth=" + z + " hadAuth=" + z2);
                cn.jiguang.av.b.a(z, z2);
                cn.jiguang.f.b.c(z);
            }
            if (bundle.containsKey("had_init")) {
                boolean z3 = bundle.getBoolean("had_init");
                f.c("JCoreGobal", "setAuthFormBundle hadInit =" + z3);
                JConstants.isCallInit.set(z3);
            }
            if (bundle.containsKey("foreground")) {
                boolean z4 = bundle.getBoolean("foreground");
                f.c("JCoreGobal", "isForeGround  =" + z4);
                cn.jiguang.z.b.b.set(z4);
            }
        }
    }
}
