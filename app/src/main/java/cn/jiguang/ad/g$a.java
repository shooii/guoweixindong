package cn.jiguang.ad;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ab.c$a;
import cn.jpush.android.local.JPushConstants;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g$a extends cn.jiguang.au.b {
    final /* synthetic */ g a;
    private Context b;
    private String c;
    private Bundle d;

    public g$a(g gVar, Context context, String str, Bundle bundle) {
        this.a = gVar;
        this.b = context;
        this.c = str;
        this.d = bundle;
        this.h = "TcpManager";
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x0029, please report this as an issue */
    private void b() {
        String str;
        Bundle bundle;
        String string;
        if (cn.jiguang.d.a.a(JPushConstants.SDK_TYPE)) {
            Integer numM = cn.jiguang.d.a.m(this.b);
            if (numM == null || numM.intValue() < 590) {
                g.e = true;
                str = "isJPushCallUp: JPush version < 590, set isPushInit true";
            }
            bundle = this.d;
            if (bundle != null) {
                string = bundle.getString("jg_init_sdk_type", "");
                cn.jiguang.w.f.c("JCoreTCPManager", "isJPushCallUp: sdkType:" + string);
                if (JPushConstants.SDK_TYPE.equals(string)) {
                    g.e = true;
                }
            }
        }
        str = "isJPushCallUp: No JDispatchActionSdkType branch";
        cn.jiguang.w.f.c("JCoreTCPManager", str);
        bundle = this.d;
        if (bundle != null) {
            string = bundle.getString("jg_init_sdk_type", "");
            cn.jiguang.w.f.c("JCoreTCPManager", "isJPushCallUp: sdkType:" + string);
            if (JPushConstants.SDK_TYPE.equals(string)) {
                g.e = true;
            }
        }
    }

    @Override // cn.jiguang.au.b
    public void a() {
        long j;
        long j2;
        int i;
        try {
            if (this.c.equals("tcp_a1")) {
                cn.jiguang.i.a.a(this.b, "tcp_a1", null);
            }
            if (this.c.equals("tcp_a1") || this.c.equals("tcp_a28")) {
                boolean z = g.e;
                b();
                if (!g.b(this.a)) {
                    if (z == g.e || !g.c(this.a)) {
                        return;
                    }
                    g.e(this.a);
                    return;
                }
                cn.jiguang.al.e.a(this.b, this.d);
            } else {
                if (this.c.equals("tcp_a3")) {
                    j = 0;
                } else {
                    j = 0;
                    if (!this.c.equals("tcp_a4") && !this.c.equals("tcp_a20")) {
                        if (this.c.equals("tcp_a5")) {
                            Bundle bundle = this.d;
                            if (bundle != null) {
                                byte[] byteArray = bundle.getByteArray("body");
                                int i2 = this.d.getInt("cmd", -1);
                                int i3 = this.d.getInt("ver", -1);
                                long j3 = this.d.getLong("rid", -1L);
                                String string = this.d.getString("sdk_type");
                                long j4 = this.d.getLong("timeout");
                                cn.jiguang.w.f.c("JCoreTCPManager", "send quest,cmd:" + i2 + ",ver:" + i3 + ",rid:" + j3 + ",body size:" + byteArray.length);
                                if (i2 >= 0 && i3 >= 0 && j3 >= 0 && !TextUtils.isEmpty(string)) {
                                    i.a().a(this.b, j3, i2, i3, byteArray, string, j4);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        int i4 = 0;
                        if (this.c.equals("tcp_a19")) {
                            Bundle bundle2 = this.d;
                            if (bundle2 != null) {
                                g.a(this.a, bundle2.getBoolean("connect_state", false));
                                i4 = this.d.getInt("connect_instance_id", 0);
                                i = this.d.getInt("connect_code", 0);
                            } else {
                                i = 0;
                            }
                            g.a(this.a, i4, i);
                            return;
                        }
                        if (this.c.equals("tcp_a11")) {
                            cn.jiguang.w.f.d("JCoreTCPManager", "resgiter success:" + cn.jiguang.d.a.b(this.b));
                            cn.jiguang.av.a.f(this.b);
                            b bVarA = b.a();
                            Context context = this.b;
                            bVarA.a(context, 0, 0, cn.jiguang.d.a.b(context));
                            cn.jiguang.i.a.a(this.b, "on_register", null);
                            return;
                        }
                        if (this.c.equals("tcp_a10")) {
                            g.f(this.a);
                            return;
                        }
                        if (this.c.equals("tcp_a9")) {
                            g.a(this.a, this.b);
                            return;
                        }
                        if (this.c.equals("tcp_a8")) {
                            g.b(this.a, this.b);
                            return;
                        }
                        if (this.c.equals("tcp_a23")) {
                            g.g(this.a);
                            return;
                        }
                        if (this.c.equals("tcp_a2")) {
                            f.a().a(this.b, false);
                            this.a.a(this.d);
                            return;
                        }
                        if (this.c.equals("tcp_a13")) {
                            cn.jiguang.w.f.d("JCoreTCPManager", "resgiter failed");
                            Bundle bundle3 = this.d;
                            if (bundle3 != null) {
                                int i5 = bundle3.getInt("resCode", 0);
                                g.a(this.a, i5);
                                cn.jiguang.ab.c.a(this.b, i5);
                                return;
                            }
                            return;
                        }
                        if (this.c.equals("tcp_a12")) {
                            cn.jiguang.w.f.d("JCoreTCPManager", "login failed");
                            Bundle bundle4 = this.d;
                            if (bundle4 != null) {
                                g.b(this.a, bundle4.getInt("resCode", 0));
                                return;
                            }
                            return;
                        }
                        if (!this.c.equals("tcp_a14")) {
                            if (this.c.equals("tcp_a15")) {
                                this.a.b(this.d);
                                return;
                            }
                            if (this.c.equals("tcp_a16")) {
                                g.a(this.a, this.d);
                                return;
                            }
                            if (!this.c.equals("tcp_a17")) {
                                if (this.c.equals("tcp_a26")) {
                                    cn.jiguang.w.f.c("JCoreTCPManager", "check heartbeat status");
                                } else {
                                    if (this.c.equals("tcp_a18")) {
                                        g.i(this.a);
                                        return;
                                    }
                                    if (this.c.equals("tcp_a6")) {
                                        Bundle bundle5 = this.d;
                                        if (bundle5 != null) {
                                            long j5 = bundle5.getLong("rid", -1L);
                                            if (j5 > 0) {
                                                i.a().b(this.b, j5);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (this.c.equals("tcp_a7")) {
                                        Bundle bundle6 = this.d;
                                        if (bundle6 != null) {
                                            long j6 = bundle6.getLong("rid", -1L);
                                            if (j6 > 0) {
                                                i.a().a(this.b, j6);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (this.c.equals("tcp_a21")) {
                                        g.j(this.a);
                                        return;
                                    }
                                    if (this.c.equals("tcp_a22")) {
                                        this.a.b();
                                        return;
                                    }
                                    if (this.c.equals("tcp_a23")) {
                                        g.c(this.a, this.b);
                                        return;
                                    } else {
                                        if (!this.c.equals("tcp_a24") && !this.c.equals("tcp_a25")) {
                                            return;
                                        }
                                        b();
                                        g.g(this.a);
                                        g.a(this.a, 0);
                                        g.c(this.a, 0);
                                    }
                                }
                            }
                            g.h(this.a);
                            return;
                        }
                    }
                }
                if (!g.b(this.a)) {
                    byte[] byteArray2 = this.d.getByteArray("body");
                    int i6 = this.d.getInt("cmd", -1);
                    int i7 = this.d.getInt("ver", -1);
                    long j7 = this.d.getLong("rid", -1L);
                    String string2 = this.d.getString("sdk_type");
                    cn.jiguang.w.f.c("JCoreTCPManager", "send data,cmd:" + i6 + ",ver:" + i7 + ",rid:" + j7 + ",body size:" + byteArray2.length);
                    if (i6 >= 0 && i7 >= 0 && j7 >= j) {
                        if (this.c.equals("tcp_a3")) {
                            i.a().a(this.b, j7, i6, i7, byteArray2, string2);
                            return;
                        }
                        if (this.c.equals("tcp_a20")) {
                            long j8 = j;
                            long j9 = this.d.getLong("uid", j8);
                            if (j9 == j8) {
                                cn.jiguang.w.f.i("JCoreTCPManager", "share response uid is 0");
                                return;
                            }
                            j2 = j9;
                        } else {
                            j2 = j;
                        }
                        int iA = g.a().c().e().a(cn.jiguang.af.b.a(this.b, i6, i7, j7, byteArray2, j2));
                        if (iA != 0) {
                            c$a.a(this.b, 1500, "code:" + iA);
                            return;
                        }
                        return;
                    }
                    return;
                }
                cn.jiguang.w.f.c("JCoreTCPManager", "send data failed:tcp breaked,will restart");
            }
            g.d(this.a);
        } catch (Throwable th) {
            cn.jiguang.w.f.j("JCoreTCPManager", "tcp action failed:" + th.getMessage());
        }
    }
}
