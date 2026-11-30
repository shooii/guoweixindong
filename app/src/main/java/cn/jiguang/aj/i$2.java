package cn.jiguang.aj;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i$2 extends cn.jiguang.au.b {
    final /* synthetic */ Context a;

    public i$2(Context context) {
        this.a = context;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        JSONObject jSONObjectB = i.b(this.a);
        if (i.c().get()) {
            if (jSONObjectB != null) {
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aP().a(Long.valueOf(System.currentTimeMillis()))});
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aQ().a(Boolean.valueOf(jSONObjectB.optBoolean("crash_switch", false)))});
                i.d().set(jSONObjectB.optBoolean("crash_switch", false));
                cn.jiguang.al.d.a().a(this.a, jSONObjectB.optBoolean("net_switch", true));
                boolean zOptBoolean = jSONObjectB.optBoolean("use_tcp_ssl", false);
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.l().a(Boolean.valueOf(jSONObjectB.optBoolean("use_connect_tcp_ssl", zOptBoolean)))});
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.m().a(Boolean.valueOf(jSONObjectB.optBoolean("use_report_tcp_ssl", zOptBoolean)))});
                cn.jiguang.ab.c.a(this.a, jSONObjectB.optBoolean("report_key_encrypt", false));
                cn.jiguang.ab.c.b(this.a, jSONObjectB.optBoolean("connect_tcp_key_encrypt", false));
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.n().a(Boolean.valueOf(jSONObjectB.optBoolean("use_report_tcp_time_switch", true)))});
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.o().a(Boolean.valueOf(jSONObjectB.optBoolean("count_switch", true)))});
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.p().a(Boolean.valueOf(jSONObjectB.optBoolean("android_tcpreport_switch", true)))});
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.q().a(Boolean.valueOf(jSONObjectB.optBoolean("tcp_exception_switch", false)))});
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.r().a(Boolean.valueOf(jSONObjectB.optBoolean("net_length_switch", false)))});
                boolean zOptBoolean2 = jSONObjectB.optBoolean("exception_switch", false);
                cn.jiguang.as.a.a().a(zOptBoolean2);
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.Y().a(Boolean.valueOf(zOptBoolean2))});
                long jOptLong = jSONObjectB.optLong("net_count_threshold");
                if (jOptLong < 0) {
                    jOptLong = cn.jiguang.al.c.b;
                }
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.s().a(Long.valueOf(jOptLong))});
                long jOptLong2 = jSONObjectB.optLong("net_conn_count_threshold");
                if (jOptLong2 < 0) {
                    jOptLong2 = cn.jiguang.al.c.d;
                }
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.u().a(Long.valueOf(jOptLong2))});
                long jOptLong3 = jSONObjectB.optLong("net_length_threshold");
                long j = jOptLong3 > 0 ? jOptLong3 * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED : cn.jiguang.al.c.a;
                long jOptLong4 = jSONObjectB.optLong("net_conn_length_threshold");
                long j2 = jOptLong4 > 0 ? jOptLong4 * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED : cn.jiguang.al.c.c;
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.t().a(Long.valueOf(j))});
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.v().a(Long.valueOf(j2))});
            }
            i.d(this.a);
            cn.jiguang.al.a.a(this.a, new Bundle());
        }
    }
}
