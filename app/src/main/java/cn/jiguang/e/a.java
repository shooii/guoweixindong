package cn.jiguang.e;

import cn.jiguang.av.v;
import cn.jiguang.internal.JConstants;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a<T> {
    public static String a = "cn.jpush.preferences.v2";
    String b;
    String c;
    T d;
    boolean e;
    boolean f;

    public a(String str, String str2, T t) {
        this.b = str;
        this.c = str2;
        if (t != null) {
            this.d = t;
        } else {
            xm5.a("default value can not be null");
            throw null;
        }
    }

    public static a<Long> A() {
        return new a<>("cn.jpush.android.user.profile", "net_conn_count", 0L);
    }

    public static a<Long> B() {
        return new a<>("cn.jpush.android.user.profile", "net_conn_res", 0L);
    }

    public static a<Long> C() {
        return new a<>("cn.jpush.android.user.profile", "net_day_time", 0L);
    }

    public static a<Long> D() {
        return new a("cn.jpush.android.user.profile", "tcp_boot_timestamp", 0L).aX();
    }

    public static a<Long> E() {
        return new a("cn.jpush.android.user.profile", "tcp_report_boot_timestamp", 0L).aX();
    }

    public static a<Long> F() {
        return new a("cn.jpush.android.user.profile", "tcp_time_report_time", 0L).aX();
    }

    public static a<Integer> G() {
        return new a("cn.jpush.android.user.cold_start_main", "cs_cnt", 0).aX();
    }

    public static a<Integer> H() {
        return new a("cn.jpush.android.user.cold_start", "sub_cs_cnt", 0).aX();
    }

    public static a<Integer> I() {
        return new a("cn.jpush.android.user.cold_start", "sub_cs_decr_cnt", 0).aX();
    }

    public static a<Long> J() {
        return new a("cn.jpush.android.user.cold_start", "main_start_id", 0L).aX();
    }

    public static a<Boolean> K() {
        return new a<>("cn.jiguang.sdk.user.profile", "tcp_login", Boolean.FALSE);
    }

    public static a<Boolean> L() {
        return new a<>("cn.jiguang.sdk.user.profile", "report_state", Boolean.FALSE);
    }

    public static a<Long> M() {
        return new a("cn.jiguang.sdk.user.profile", "key_uid_e", 0L).aX().aY();
    }

    public static a<String> N() {
        return new a("cn.jiguang.sdk.user.profile", "key_rid_e", "").aX().aY();
    }

    public static a<Long> O() {
        return new a("cn.jiguang.sdk.user.profile", "key_rid_time", 0L).aX();
    }

    public static a<String> P() {
        return new a("cn.jiguang.sdk.user.profile", "key_ww", "").aX().aY();
    }

    public static a<String> Q() {
        return new a("cn.jiguang.sdk.user.profile", "key_pwd", "").aX();
    }

    public static a<Integer> R() {
        return new a("cn.jiguang.sdk.user.profile", "idc", -1).aX();
    }

    public static a<Long> S() {
        return new a<>("cn.jiguang.sdk.user.profile", "login_local_time", -1L);
    }

    public static a<Long> T() {
        return new a<>("cn.jiguang.sdk.user.profile", "login_server_time", -1L);
    }

    public static a<Long> U() {
        return new a<>("cn.jiguang.sdk.user.profile", "sync_auth", -1L);
    }

    public static a<String> V() {
        return new a("cn.jiguang.sdk.user.profile", "key_c", "").aX();
    }

    public static a<String> W() {
        return new a<>("cn.jiguang.sdk.reg_finger.profile", "reg_n_rule", "");
    }

    public static a<Integer> X() {
        return new a<>("cn.jiguang.sdk.reg_finger.profile", "reg_new", 0);
    }

    public static a<Boolean> Y() {
        return new a<>("cn.jpush.android.user.profile", "exception_switch", Boolean.FALSE);
    }

    public static a<String> Z() {
        return new a<>("cn.jiguang.sdk.user.set.profile", "option_channel", "");
    }

    public static a<String> a(boolean z) {
        return new a("cn.jiguang.sdk.address", z ? "default_https_report" : "default_http_report", "").aX().aY();
    }

    public static a<Integer> aA() {
        return new a<>("cn.jpush.preferences.v2.rid", "seq_id", -1);
    }

    public static a<String> aB() {
        return new a("cn.jiguang.sdk.address", "ips_in_last_good_sis", "").aY();
    }

    public static a<String> aC() {
        return new a("cn.jiguang.sdk.address", "ssl_ips_in_last_good_sis", "").aY();
    }

    public static a<Boolean> aD() {
        return new a<>("cn.jiguang.sdk.address", "udp_data_report", Boolean.FALSE);
    }

    public static a<Long> aE() {
        return new a<>("cn.jiguang.sdk.address", "sis_last_update", 0L);
    }

    public static a<Long> aF() {
        return new a<>("cn.jiguang.sdk.address", "last_sis_report_time", 0L);
    }

    public static a<String> aG() {
        return new a("cn.jiguang.sdk.address", "default_sis_ips", "").aY();
    }

    public static a<String> aH() {
        return new a("cn.jiguang.sdk.address", "default_conn", "").aY();
    }

    public static a<String> aI() {
        return new a("cn.jiguang.sdk.address", "default_conn_srv", "").aY();
    }

    public static a<String> aJ() {
        return new a("cn.jiguang.sdk.address", "tcp_report", "").aX().aY();
    }

    public static a<String> aK() {
        return new a<>("PrefsFile", "key", "");
    }

    public static a<Integer> aL() {
        return new a("internal_debug", "log_enable", 0).aX();
    }

    public static a<Integer> aM() {
        return new a("internal_debug", "cmd_print_log", 0).aX();
    }

    public static a<Long> aN() {
        return new a("internal_debug", "expire", 0L).aX();
    }

    public static a<Integer> aO() {
        return new a("internal_debug", "delay_upload", 0).aX();
    }

    public static a<Long> aP() {
        return new a<>("internal_debug", "sentry_time", 0L);
    }

    public static a<Boolean> aQ() {
        return new a<>("internal_debug", "sentry_sample_switch", Boolean.FALSE);
    }

    public static a<Boolean> aR() {
        return new a<>("internal_debug", "net_m_switch", Boolean.TRUE);
    }

    public static a<String> aS() {
        return new a<>("cn.jiguang.sdk.device", "di_ml", "");
    }

    public static a<String> aT() {
        return new a<>("cn.jiguang.sdk.device", "di_mft", "");
    }

    public static a<String> aU() {
        return new a<>("cn.jiguang.sdk.device", "di_rm", "");
    }

    public static a<String> aV() {
        return new a("cn.jiguang.sdk.device", "de_info", "").aY();
    }

    public static a<String> aW() {
        return new a("cn.jiguang.sdk.device", "loc_info", "").aY();
    }

    private a<T> aX() {
        this.e = true;
        return this;
    }

    private a<T> aY() {
        this.f = true;
        return this;
    }

    public static a<String> aa() {
        return new a<>("cn.jiguang.sdk.user.set.profile", "analytics_account_id", "");
    }

    public static a<Boolean> ab() {
        return new a<>("cn.jiguang.sdk.user.set.profile", "is_ups_register", Boolean.TRUE);
    }

    public static a<Long> ac() {
        return new a<>("Push_Page_Config", "css", 0L);
    }

    public static a<Long> ad() {
        return new a<>("Push_Page_Config", "cse", 0L);
    }

    public static a<Long> ae() {
        return new a<>("Push_Page_Config", "last_pause", -1L);
    }

    public static a<String> af() {
        return new a<>("Push_Page_Config", "session_id", "");
    }

    public static a<String> ag() {
        return new a("cn.jiguang.sdk.report", "report_urls", "").aY();
    }

    public static a<String> ah() {
        return new a("cn.jiguang.sdk.report", "report_sis_urls", "").aY();
    }

    public static a<Long> ai() {
        return new a<>("cn.jiguang.sdk.report", "last_update_report_urls", 0L);
    }

    public static a<Long> aj() {
        return new a<>("cn.jiguang.sdk.report", "report_urls_ttl_millis", Long.valueOf(JConstants.HOUR));
    }

    public static a<Integer> ak() {
        return new a(a, "sp_sdk_version", 0).aX();
    }

    public static a<String> al() {
        return new a(a, "sdk_version", "").aX();
    }

    public static a<Long> am() {
        return new a<>(a, "first_init", 0L);
    }

    public static a<Long> an() {
        return new a<>(a, "exception_report_mill", 0L);
    }

    public static a<Long> ao() {
        return new a<>(a, "lbs_delay", 0L);
    }

    public static a<Boolean> ap() {
        return new a<>(a, "jcore_lbs_enable", Boolean.TRUE);
    }

    public static a<Boolean> aq() {
        return new a<>("cn.jpush.android.user.profile", "is_tcp_close", Boolean.FALSE);
    }

    public static a<Integer> ar() {
        return new a("cn.jpush.android.user.profile", "jpush_register_code", -1).aX();
    }

    public static a<String> as() {
        return new a<>(a, "device_config_appkey_n", "");
    }

    public static a<String> at() {
        return new a<>(a, "device_config_appkey", "");
    }

    public static a<String> au() {
        return new a<>(a, "i_new", "");
    }

    public static a<String> av() {
        return new a<>(a, "push_udid", "");
    }

    public static a<String> aw() {
        return new a<>(a, "last_connection_type", "");
    }

    public static a<String> ax() {
        return new a(a, "sis_report_history", "").aY();
    }

    public static a<Boolean> ay() {
        return new a("internal_debug", "cmd_export_log", Boolean.FALSE).aX();
    }

    public static a<Long> az() {
        return new a<>("cn.jpush.preferences.v2.rid", "next_rid", -1L);
    }

    public static a<String> b(String str) {
        return new a("cn.jiguang.sdk.address", "dns_" + str, "").aY();
    }

    public static a<Long> c(String str) {
        return new a<>("cn.jiguang.sdk.address", "dns_last_update_" + str, 0L);
    }

    public static a<String> d(String str) {
        return new a("cn.jiguang.sdk.address", "srv_" + str, "").aY();
    }

    public static a<Long> e(String str) {
        return new a<>("cn.jiguang.sdk.address", "srv_last_update_" + str, 0L);
    }

    public static a<String> f(String str) {
        return new a("IpInfos", str, "").aY();
    }

    public static a<String> g(String str) {
        return new a("IpInfos", v.d(str), "").aY();
    }

    public static a<Integer> h(String str) {
        return new a<>("netinfo", str, 0);
    }

    public static a<Boolean> i() {
        return new a<>("cn.jpush.android.user.profile", "enable_appterminate", Boolean.TRUE);
    }

    public static a<Boolean> j() {
        return new a<>("cn.jpush.android.user.profile", "re_k_e", Boolean.FALSE);
    }

    public static a<Boolean> k() {
        return new a<>("cn.jpush.android.user.profile", "connect_tcp_key_encrypt", Boolean.FALSE);
    }

    public static a<Boolean> l() {
        return new a<>("cn.jpush.android.user.profile", "use_connect_tcp_ssl", Boolean.FALSE);
    }

    public static a<Boolean> m() {
        return new a<>("cn.jpush.android.user.profile", "use_report_tcp_ssl", Boolean.FALSE);
    }

    public static a<Boolean> n() {
        return new a<>("cn.jpush.android.user.profile", "use_report_tcp_time_switch", Boolean.TRUE);
    }

    public static a<Boolean> o() {
        return new a<>("cn.jpush.android.user.profile", "count_switch", Boolean.TRUE);
    }

    public static a<Boolean> p() {
        return new a<>("cn.jpush.android.user.profile", "android_tcpreport_switch", Boolean.TRUE);
    }

    public static a<Boolean> q() {
        return new a<>("cn.jpush.android.user.profile", "tcp_exception_report_switch", Boolean.FALSE);
    }

    public static a<Boolean> r() {
        return new a<>("cn.jpush.android.user.profile", "net_length_switch", Boolean.FALSE);
    }

    public static a<Long> s() {
        return new a<>("cn.jpush.android.user.profile", "net_count_threshold", Long.valueOf(cn.jiguang.al.c.b));
    }

    public static a<Long> t() {
        return new a<>("cn.jpush.android.user.profile", "net_length_threshold", Long.valueOf(cn.jiguang.al.c.a));
    }

    public static a<Long> u() {
        return new a<>("cn.jpush.android.user.profile", "net_conn_count_threshold", Long.valueOf(cn.jiguang.al.c.d));
    }

    public static a<Long> v() {
        return new a<>("cn.jpush.android.user.profile", "net_conn_length_threshold", Long.valueOf(cn.jiguang.al.c.c));
    }

    public static a<Long> w() {
        return new a<>("cn.jpush.android.user.profile", "net_req", 0L);
    }

    public static a<Long> x() {
        return new a<>("cn.jpush.android.user.profile", "net_count", 0L);
    }

    public static a<Long> y() {
        return new a<>("cn.jpush.android.user.profile", "net_res", 0L);
    }

    public static a<Long> z() {
        return new a<>("cn.jpush.android.user.profile", "net_conn_req", 0L);
    }

    public a<T> i(String str) {
        this.b = str;
        return this;
    }

    public a<T> j(String str) {
        this.c = str;
        return this;
    }

    public static a<Boolean> h() {
        return new a<>("cn.jpush.android.user.profile", "enable_dynamicload", Boolean.TRUE);
    }

    public static a<Boolean> f() {
        return new a<>("cn.jpush.android.user.profile", "enable_auto_wakeup", Boolean.TRUE);
    }

    public static a<Boolean> g() {
        return new a<>("cn.jpush.android.user.profile", "enable_ci", Boolean.FALSE);
    }

    public static /* synthetic */ a a(a aVar) {
        return aVar.aX();
    }

    public a<T> a(T t) {
        this.d = t;
        return this;
    }

    public static a<String> a(String str) {
        return new a<>("cn.jpush.android.user.profile", "sdk_version_" + str, "");
    }

    public static a<String> a() {
        return new a("cn.jpush.android.user.profile", "devcie_id_generated", "").aX();
    }

    public static /* synthetic */ a b(a aVar) {
        return aVar.aY();
    }

    public static a<String> c() {
        return new a("cn.jpush.android.user.profile", "cid_desc_data", "").aX();
    }

    public static a<Long> d() {
        return new a<>("cn.jpush.android.user.profile", "ex_report_time", 0L);
    }

    public static a<Long> e() {
        return new a<>("cn.jpush.android.user.profile", "net_data_report_time", 0L);
    }

    public static a<String> b() {
        return new a("cn.jpush.android.user.profile", "devcie_id_generated_n", "").aX();
    }

    public static a<String> c(boolean z) {
        return new a("cn.jiguang.sdk.address", "last_good_conn".concat(z ? "_V4" : "_V6"), "").aY();
    }

    public static a<String> d(boolean z) {
        return new a("cn.jiguang.sdk.address", z ? "default_https_report" : "default_http_report", "").aX().aY();
    }

    public static a<String> b(boolean z) {
        return new a("cn.jiguang.sdk.address", "last_good_sis_address".concat(z ? "_V4" : "_V6"), "").aY();
    }
}
