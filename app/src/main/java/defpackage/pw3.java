package defpackage;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import net.bitdynamic.bitdynamicapp.MyApplication;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class pw3 {
    public static void A(String str) {
        MyApplication.d.edit().putString("splashAdvertising", str).apply();
    }

    public static void B(String str) {
        MyApplication.d.edit().putString("access_token", str).apply();
    }

    public static void C(String str) {
        MyApplication.d.edit().putString("account_name", str).apply();
    }

    public static void D(String str) {
        MyApplication.d.edit().putString("account_no", str).apply();
    }

    public static void E(boolean z) {
        MyApplication.d.edit().putBoolean("pref_agree_privacy", z).apply();
    }

    public static void F(String str) {
        MyApplication.d.edit().putString("pref_custom_effect_gains", str).apply();
    }

    public static void G(String str) {
        MyApplication.d.edit().putString("device", str).apply();
    }

    public static void H(String str) {
        MyApplication.d.edit().putString("im_user_id", str).apply();
    }

    public static final void I(long j) {
        MyApplication.d.edit().putLong("initDailyDate", j).apply();
    }

    public static void J(String str) {
        MyApplication.d.edit().putString("pref_language", str).apply();
    }

    public static void K(long j) {
        MyApplication.d.edit().putLong("pref_last_verify_version", j).apply();
    }

    public static void L(boolean z) {
        MyApplication.d.edit().putBoolean("matcha-icefall_init_ok", z).apply();
    }

    public static void M(String str) {
        MyApplication.d.edit().putString("pref_new_version", str).apply();
    }

    public static void N(String str) {
        MyApplication.d.edit().putString("packageUsage", str).apply();
    }

    public static final void O(int i) {
        MyApplication.d.edit().putInt("photoTranslationNum", i).apply();
    }

    public static void P(boolean z) {
        MyApplication.d.edit().putBoolean("reportJPush", z).apply();
    }

    public static final void Q(boolean z) {
        MyApplication.d.edit().putBoolean("saveAccessToken", z).apply();
    }

    public static void R(boolean z) {
        MyApplication.d.edit().putBoolean("pref_show_privacy_dialog", z).apply();
    }

    public static final void S(boolean z) {
        MyApplication.d.edit().putBoolean("startDeviceGuide", z).apply();
    }

    public static void T(boolean z) {
        MyApplication.d.edit().putBoolean("supertonic_init_ok", z).apply();
    }

    public static void U(String str) {
        MyApplication.d.edit().putString("user_avatar", str).apply();
    }

    public static void V(String str) {
        MyApplication.d.edit().putString("user_id", str).apply();
    }

    public static final void a(String str) {
        Set<String> setT = t();
        if (setT == null) {
            setT = new HashSet<>();
        }
        setT.add(str);
        MyApplication.d.edit().putStringSet("sppDevices", setT).apply();
    }

    public static final String b() {
        return MyApplication.d.getString("currServerNode", "");
    }

    public static String c() {
        return MyApplication.d.getString("access_token", null);
    }

    public static String d() {
        return MyApplication.d.getString("account_name", "");
    }

    public static String e() {
        return MyApplication.d.getString("account_no", null);
    }

    public static boolean f() {
        return MyApplication.d.getBoolean("pref_agree_privacy", false);
    }

    public static String g() {
        return MyApplication.d.getString("pref_custom_effect_gains", null);
    }

    public static JSONObject h() {
        String string = MyApplication.d.getString("device", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static final long i() {
        return MyApplication.d.getLong("initDailyDate", 0L);
    }

    public static String j() {
        Locale.getDefault().getLanguage();
        Locale.getDefault().toLanguageTag();
        return MyApplication.d.getString("pref_language", null);
    }

    public static long k() {
        return MyApplication.d.getLong("pref_last_verify_version", -1L);
    }

    public static boolean l() {
        return MyApplication.d.getBoolean("matcha-icefall_init_ok", false);
    }

    public static String m() {
        return MyApplication.d.getString("pref_new_version", null);
    }

    public static JSONObject n() {
        String string = MyApplication.d.getString("packageUsage", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static final int o() {
        return MyApplication.d.getInt("photoTranslationNum", 0);
    }

    public static boolean p() {
        return MyApplication.d.getBoolean("reportJPush", false);
    }

    public static final boolean q() {
        return MyApplication.d.getBoolean("saveAccessToken", true);
    }

    public static boolean r() {
        return MyApplication.d.getBoolean("pref_show_privacy_dialog", true);
    }

    public static final String s() {
        return MyApplication.d.getString("splashAdvertising", null);
    }

    public static final Set t() {
        return MyApplication.d.getStringSet("sppDevices", null);
    }

    public static final boolean u() {
        return MyApplication.d.getBoolean("startDeviceGuide", true);
    }

    public static boolean v() {
        return MyApplication.d.getBoolean("supertonic_init_ok", false);
    }

    public static String w() {
        return MyApplication.d.getString("user_avatar", null);
    }

    public static String x() {
        return MyApplication.d.getString("user_id", null);
    }

    public static final void y(String str) {
        Set<String> setT = t();
        if (setT != null) {
            setT.remove(str);
        }
        MyApplication.d.edit().putStringSet("sppDevices", setT).apply();
    }

    public static final void z(String str) {
        MyApplication.d.edit().putString("currServerNode", str).apply();
    }
}
