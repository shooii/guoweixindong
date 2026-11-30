package cn.jiguang.ab;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import cn.jiguang.av.t;
import cn.jiguang.av.v;
import cn.jiguang.av.x;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.local.ActionHelper$CallBack;
import com.amap.api.services.core.AMapException;
import com.bluetrum.devicemanager.cmd.Command;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import defpackage.wt3;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static String a;
    private static AtomicBoolean b;
    private static AtomicBoolean c;

    public static int a(Context context, cn.jiguang.ag.a aVar) {
        String str;
        byte b2;
        Object obj;
        long jF = cn.jiguang.d.a.f(context);
        String strK = v.k(cn.jiguang.d.a.j(context));
        String str2 = strK == null ? "" : strK;
        String strE = cn.jiguang.d.a.e(context);
        cn.jiguang.ad.b bVarA = cn.jiguang.ad.b.a();
        byte b3 = bVarA.b(context);
        String strF = bVarA.f();
        cn.jiguang.w.f.h("ConnectingHelper", "Login with - juid:" + jF + ", appKey:" + strE + ", sdkVersion:" + strF + ", pluginPlatformType:" + ((int) b3));
        short sC = bVarA.c();
        int iB = cn.jiguang.av.n.b(context);
        String strA = cn.jiguang.av.g.a(context);
        String str3 = str2;
        Object objA = cn.jiguang.i.a.a(context, "get_loc_info", null);
        JSONObject jSONObject = new JSONObject();
        if (objA instanceof Bundle) {
            try {
                Bundle bundle = (Bundle) objA;
                str = "ConnectingHelper";
                b2 = b3;
                try {
                    jSONObject.put("lat", bundle.getDouble("lat", 200.0d));
                    jSONObject.put("lng", bundle.getDouble("lot", 200.0d));
                    jSONObject.put(DeepLinkPresetEvent.UMEventParamTime, bundle.getLong(DeepLinkPresetEvent.UMEventParamTime));
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                str = "ConnectingHelper";
                b2 = b3;
            }
        } else {
            str = "ConnectingHelper";
            b2 = b3;
        }
        String string = jSONObject.length() > 0 ? jSONObject.toString() : "";
        String strB = v.b(String.format(Locale.ENGLISH, k(context), new Object[0]));
        String upperCase = strB == null ? "" : strB.toUpperCase();
        String strD = cn.jiguang.d.a.d(context);
        int i = cn.jiguang.z.b.a;
        String str4 = str;
        cn.jiguang.w.f.c(str4, "login \n juid:" + jF + "\n flag:" + ((int) sC) + "\n netType:" + iB + "\n deviceId:" + strA + "\n locInfo:" + string + "\n countryCode:" + upperCase + "\n accountId:" + strD + "\n sdkver:" + strF + "\n userType :" + i);
        StringBuilder sb = new StringBuilder("login with cC:");
        sb.append(upperCase);
        cn.jiguang.w.f.e(str4, sb.toString());
        boolean z = cn.jiguang.ad.g.e;
        StringBuilder sb2 = new StringBuilder("login with initPushSdk:");
        sb2.append(z ? 1 : 0);
        cn.jiguang.w.f.e(str4, sb2.toString());
        String strA2 = a(bVarA.a(context));
        StringBuilder sb3 = new StringBuilder("login gSdkTypeInfo:");
        sb3.append(strA2);
        cn.jiguang.w.f.c(str4, sb3.toString());
        byte b4 = b2;
        byte[] bArrA = cn.jiguang.af.b.a(c(context), jF, str3, strE, strF, (long) sC, b4, iB, strA, string, upperCase, strD, i, z ? 1 : 0, strA2);
        StringBuilder sb4 = new StringBuilder("pluginPlatformType:0b");
        sb4.append(Integer.toBinaryString(b4 & Command.INFO_MAX_PACKET_SIZE));
        cn.jiguang.w.f.f(str4, sb4.toString());
        byte[] bArrA2 = cn.jiguang.af.b.a(context, bArrA, cn.jiguang.af.b.b(context));
        if (bArrA2 == null || bArrA2.length < 1) {
            c$a.a(context, AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR, "Login failed - encrytor reg info failed");
            return -1;
        }
        long jA = cn.jiguang.al.e.a(context, 3);
        if (aVar.a(bArrA2) != 0) {
            c$a.a(context, AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR, "Login send failed");
            cn.jiguang.al.e.a(context, 3, jA, AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR, "Login send failed");
            return -2;
        }
        cn.jiguang.al.c.a().b(aVar.h + ":" + aVar.i, "login", bArrA2.length);
        try {
            ByteBuffer byteBufferA = aVar.a(20000);
            if (byteBufferA == null) {
                cn.jiguang.w.f.k(str4, "Login failed - recv buffer null");
                c$a.a(context, 1105, "Login failed - recv buffer null");
                cn.jiguang.al.e.a(context, 3, jA, 1105, "Login failed - recv buffer null");
                return -6;
            }
            Pair<cn.jiguang.af.c, ByteBuffer> pairA = cn.jiguang.af.a.a(context, byteBufferA.array(), "");
            if (pairA == null || (obj = pairA.first) == null || pairA.second == null || ((cn.jiguang.af.c) obj).c != 1) {
                cn.jiguang.w.f.k(str4, "Login failed - can't parse a Login Response");
                c$a.a(context, AMapException.CODE_AMAP_ENGINE_RETURN_TIMEOUT, "Login failed - can't parse a Login Response");
                cn.jiguang.al.e.a(context, 3, jA, AMapException.CODE_AMAP_ENGINE_RETURN_TIMEOUT, "Login failed - can't parse a Login Response");
                cn.jiguang.al.c.a().c(aVar.h + ":" + aVar.i, "unknown_login", byteBufferA.array().length);
                return -4;
            }
            cn.jiguang.al.c.a().c(aVar.h + ":" + aVar.i, "login", byteBufferA.array().length);
            cn.jiguang.af.d dVar = new cn.jiguang.af.d((cn.jiguang.af.c) pairA.first, (ByteBuffer) pairA.second);
            cn.jiguang.w.f.c(str4, dVar.toString());
            int i2 = dVar.a;
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.R().a(Integer.valueOf(dVar.d))});
            if (i2 == 0) {
                JConstants.tcpSessionId = dVar.b;
                long j = ((long) dVar.c) * 1000;
                cn.jiguang.z.b.a(context, j);
                cn.jiguang.z.b.a(context, dVar.d);
                cn.jiguang.w.f.g(str4, "Login succeed - sid:" + JConstants.tcpSessionId + ", serverTime;" + j);
                StringBuilder sb5 = new StringBuilder("Login  success regID:");
                sb5.append(cn.jiguang.d.a.b(context));
                cn.jiguang.w.f.e(str4, sb5.toString());
                a(context, jF);
                cn.jiguang.al.e.a(context, 3, jA);
            } else {
                cn.jiguang.w.f.j(str4, "Login failed with server error - code:" + cn.jiguang.ai.d.a(i2));
                if (10000 == i2) {
                    c$a.a(context, 1104, "Login err code bytebuffer parse");
                }
                cn.jiguang.al.e.a(context, 3, jA, i2, "Login failed with server error");
            }
            return i2;
        } catch (cn.jiguang.ad.e e) {
            cn.jiguang.w.f.k(str4, "Login failed - recv msg failed wit error:" + e);
            c$a.a(context, AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT, "Login recv failed");
            cn.jiguang.al.e.a(context, 3, jA, AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT, "Login recv failed");
            return -3;
        }
    }

    public static int b(Context context, cn.jiguang.ag.a aVar) {
        Object obj;
        String strH = h(context);
        String str = cn.jiguang.ai.a.a(context).a;
        String strI = i(context);
        String strJ = j(context);
        long jB = cn.jiguang.ad.b.a().b();
        String strD = cn.jiguang.d.a.d(context);
        cn.jiguang.w.f.c("ConnectingHelper", "Register with: \n key:" + strH + "\n apkVersion:" + str + "\n clientInfo:" + strI + "\n extKey:" + strJ + "\n reg business:" + jB + "\n accountId:" + strD);
        byte[] bArrA = cn.jiguang.af.b.a(context, cn.jiguang.af.b.a(c(context), strH, str, strI, strJ, jB, strD), cn.jiguang.af.b.b(context));
        cn.jiguang.al.c cVarA = cn.jiguang.al.c.a();
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.h);
        sb.append(":");
        sb.append(aVar.i);
        cVarA.b(sb.toString(), ActionHelper$CallBack.TYPE_REGISTER, (long) bArrA.length);
        long jA = cn.jiguang.al.e.a(context, 2);
        if (aVar.a(bArrA) != 0) {
            cn.jiguang.w.f.k("ConnectingHelper", "Register failed - send reg info failed");
            c$a.a(context, 1001, "Register failed - send reg info failed");
            cn.jiguang.al.e.a(context, 2, jA, 1001, "Register failed - send reg info failed");
            return -2;
        }
        try {
            ByteBuffer byteBufferA = aVar.a(20000);
            if (byteBufferA == null) {
                cn.jiguang.w.f.k("ConnectingHelper", "Register failed - recv buffer null");
                c$a.a(context, AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT, "Register failed - recv buffer null");
                cn.jiguang.al.e.a(context, 2, jA, AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT, "Register failed - recv buffer null");
                return -6;
            }
            cn.jiguang.al.e.a(context, 2, jA);
            Pair<cn.jiguang.af.c, ByteBuffer> pairA = cn.jiguang.af.a.a(context, byteBufferA.array(), "");
            if (pairA == null || (obj = pairA.first) == null || pairA.second == null || ((cn.jiguang.af.c) obj).c != 0) {
                cn.jiguang.w.f.j("ConnectingHelper", "Register failed - can't parse a Register Response");
                c$a.a(context, 1003, "Register failed - can't parse a Register Response");
                cn.jiguang.al.c.a().c(aVar.h + ":" + aVar.i, "unknown_register", byteBufferA.array().length);
                return -4;
            }
            cn.jiguang.al.c.a().c(aVar.h + ":" + aVar.i, ActionHelper$CallBack.TYPE_REGISTER, byteBufferA.array().length);
            cn.jiguang.af.e eVar = new cn.jiguang.af.e((cn.jiguang.af.c) pairA.first, (ByteBuffer) pairA.second);
            StringBuilder sb2 = new StringBuilder("register response:");
            sb2.append(eVar);
            cn.jiguang.w.f.c("ConnectingHelper", sb2.toString());
            int i = eVar.a;
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.ar().a(Integer.valueOf(i))});
            if (i != 0) {
                if (10000 == i) {
                    c$a.a(context, 1004, "respCode == 10000, err code bytebuffer parse");
                }
                return i;
            }
            long j = eVar.b;
            String str2 = eVar.c;
            String str3 = eVar.d;
            String str4 = eVar.e;
            cn.jiguang.w.f.h("ConnectingHelper", "Register succeed - juid:" + j + ", registrationId:" + str3 + ", deviceId:" + str4);
            if (v.a(str3) || 0 == j) {
                cn.jiguang.w.f.n("ConnectingHelper", "Unexpected: registrationId/juid should not be empty. ");
                return -5;
            }
            cn.jiguang.z.b.a(context, str4);
            cn.jiguang.z.b.a(context, j, str2, str3);
            cn.jiguang.v.k.a(context, str4, j, str2, str3);
            new cn.jiguang.ai.c().e(a).b(context);
            return i;
        } catch (cn.jiguang.ad.e e) {
            cn.jiguang.w.f.k("ConnectingHelper", "Register failed - recv msg failed with error:" + e);
            c$a.a(context, 1002, "Register failed - recv msg failed with error:" + e);
            cn.jiguang.al.e.a(context, 2, jA, 1002, "Register failed - recv msg failed with error:" + e);
            return -3;
        }
    }

    public static synchronized long c(Context context) {
        long j;
        try {
            long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.az())).longValue();
            if (jLongValue == -1) {
                jLongValue = Math.abs(new SecureRandom().nextInt(10000));
            }
            j = (jLongValue + (jLongValue % 2 == 0 ? 1L : 2L)) % 10000;
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.az().a(Long.valueOf(j))});
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }

    public static boolean d(Context context) {
        Boolean bool = (Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.j());
        cn.jiguang.w.f.c("ConnectingHelper", "getReportKeyEncrypt report_key_encrypt: " + bool);
        return bool.booleanValue();
    }

    public static boolean e(Context context) {
        Boolean bool = (Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.k());
        cn.jiguang.w.f.c("ConnectingHelper", "getConnectTcpKeyEncrypt connect_tcp_key_encrypt: " + bool);
        return bool.booleanValue();
    }

    public static synchronized boolean f(Context context) {
        try {
            if (b == null) {
                if (context == null) {
                    context = cn.jiguang.av.c.a(null);
                }
                boolean zBooleanValue = ((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.l())).booleanValue();
                if (zBooleanValue) {
                    zBooleanValue = !TextUtils.isEmpty(cn.jiguang.v.j.a());
                }
                b = new AtomicBoolean(zBooleanValue);
                cn.jiguang.w.f.c("ConnectingHelper", "use connect tcp ssl state: " + b.get());
            }
        } catch (Throwable unused) {
            b = new AtomicBoolean(false);
            cn.jiguang.w.f.i("ConnectingHelper", "use connect tcp ssl default state: false");
        }
        return b.get();
    }

    public static synchronized boolean g(Context context) {
        try {
            if (c == null) {
                if (context == null) {
                    context = cn.jiguang.av.c.a(null);
                }
                boolean zBooleanValue = ((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.m())).booleanValue();
                if (zBooleanValue) {
                    zBooleanValue = !TextUtils.isEmpty(cn.jiguang.v.j.a());
                }
                c = new AtomicBoolean(zBooleanValue);
                cn.jiguang.w.f.c("ConnectingHelper", "use report tcp ssl state: " + c.get());
            }
        } catch (Throwable unused) {
            c = new AtomicBoolean(false);
            cn.jiguang.w.f.i("ConnectingHelper", "use report tcp ssl default state: false");
        }
        return c.get();
    }

    private static String h(Context context) {
        String strA = cn.jiguang.ai.e.a(context);
        a = strA;
        return b(strA, " ") + "$$" + b(cn.jiguang.ai.a.a(context).o, " ") + "$$" + context.getPackageName() + "$$" + cn.jiguang.d.a.e(context);
    }

    private static String i(Context context) {
        String strE = cn.jiguang.ad.b.a().e();
        cn.jiguang.w.f.c("ConnectingHelper", "regVersion:" + strE);
        cn.jiguang.ai.a aVarA = cn.jiguang.ai.a.a(context);
        return b(aVarA.b, " ") + "$$" + b(aVarA.c, " ") + "$$" + b(aVarA.d, " ") + "$$" + b(aVarA.e, " ") + "$$" + b(cn.jiguang.d.a.h(context), " ") + "$$" + strE + "$$" + aVarA.g + "$$" + aVarA.h + "$$" + aVarA.l + "$$" + aVarA.q + "&" + aVarA.r + "$$" + cn.jiguang.v.k.a(context);
    }

    private static String j(Context context) {
        String strOptString;
        try {
            String str = cn.jiguang.ai.a.a(context).j;
            if ("unknown".equalsIgnoreCase(str)) {
                str = " ";
            }
            String strA = cn.jiguang.av.g.a(context);
            int i = cn.jiguang.av.g.a;
            String str2 = cn.jiguang.ai.a.a(context).p;
            String str3 = cn.jiguang.ai.a.a(context).i;
            String strA2 = cn.jiguang.av.a.a().a(context, "", false);
            String strV = cn.jiguang.f.b.v();
            String strW = cn.jiguang.f.b.w();
            try {
                JSONObject jSONObjectC = cn.jiguang.f.b.C();
                strOptString = jSONObjectC != null ? jSONObjectC.optString("new_cid_all") : "";
            } catch (Throwable unused) {
            }
            return i + "$$" + b(strA, " ") + "$$" + b(str2, " ") + "$$" + b(str3, " ") + "$$" + b(strA2, " ") + "$$" + b(str, " ") + "$$" + b("", " ") + "$$" + b(strV, " ") + "$$" + b("", " ") + "$$" + b("", " ") + "$$" + b(strW, " ") + "$$" + b(strOptString, " ");
        } catch (Exception unused2) {
            return "";
        }
    }

    private static String k(Context context) {
        String str = JConstants.testCountry;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.V());
        return !TextUtils.isEmpty(str2) ? str2 : cn.jiguang.av.a.h(context);
    }

    private static String b(String str, String str2) {
        return !v.a(str) ? str : str2;
    }

    public static void b(Context context) {
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.c(true).a((String) null), cn.jiguang.e.a.c(false).a((String) null)});
    }

    public static void b(Context context, boolean z) {
        cn.jiguang.w.f.c("ConnectingHelper", "setConnectTcpKeyEncrypt state: " + z);
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.k().a(Boolean.valueOf(z))});
    }

    public static void b(boolean z) {
        cn.jiguang.w.f.c("ConnectingHelper", "changeLocalReportTcpSslState, state: " + z);
        AtomicBoolean atomicBoolean = c;
        if (atomicBoolean == null) {
            c = new AtomicBoolean(z);
        } else {
            atomicBoolean.set(z);
        }
    }

    private static String a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < jSONArray.length(); i++) {
            if (i > 0) {
                sb.append("|");
            }
            sb.append(jSONArray.optInt(i));
        }
        return sb.toString();
    }

    public static void a(Context context) {
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aB().a((String) null), cn.jiguang.e.a.aC().a((String) null), cn.jiguang.e.a.d(false).a((String) null), cn.jiguang.e.a.d(true).a((String) null), cn.jiguang.e.a.aG().a((String) null), cn.jiguang.e.a.aD().a((Boolean) null), cn.jiguang.e.a.aE().a((Long) null), cn.jiguang.e.a.b(true).a((String) null), cn.jiguang.e.a.b(false).a((String) null), cn.jiguang.e.a.c(true).a((String) null), cn.jiguang.e.a.c(false).a((String) null)});
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.M().a((Long) null), cn.jiguang.e.a.N().a((String) null), cn.jiguang.e.a.P().a((String) null)});
    }

    public static void a(Context context, int i) {
        a(context, i, true);
    }

    public static void a(Context context, int i, boolean z) {
        if (z) {
            String strA = cn.jiguang.ai.d.a(i);
            cn.jiguang.w.f.n("ConnectingHelper", "Register Failed with server error - code:" + i);
            if (!TextUtils.isEmpty(strA)) {
                cn.jiguang.w.f.k("ConnectingHelper", "Local error description: " + strA);
            }
            cn.jiguang.ad.b.a().a(context, 0, i, strA);
        }
        String strE = cn.jiguang.d.a.e(context);
        if (i != 11) {
            if (i == 1012) {
                a(context);
                return;
            }
            if (i == 10001) {
                cn.jiguang.av.a.a(context, " 未在manifest中配置AppKey", -1);
                return;
            }
            switch (i) {
                case AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT /* 1005 */:
                    cn.jiguang.av.a.a(context, "包名: " + context.getPackageName() + " 与 AppKey:" + strE + "不匹配", -1);
                    break;
                case AMapException.CODE_AMAP_INVALID_USER_IP /* 1006 */:
                    cn.jiguang.av.a.a(context, "包名: " + context.getPackageName() + " 不存在", -1);
                    break;
                case AMapException.CODE_AMAP_INVALID_USER_DOMAIN /* 1007 */:
                    cn.jiguang.w.f.f("ConnectingHelper", "IMEI is duplicated reported by server. Give up now. ");
                    break;
                case AMapException.CODE_AMAP_INVALID_USER_SCODE /* 1008 */:
                    cn.jiguang.av.a.a(context, " AppKey:" + strE + " 是无效的AppKey,请确认与JIGUANG web端的AppKey一致", -1);
                    break;
                case AMapException.CODE_AMAP_USERKEY_PLAT_NOMATCH /* 1009 */:
                    cn.jiguang.av.a.a(context, " AppKey:" + strE + " 非android AppKey", -1);
                    break;
                default:
                    cn.jiguang.w.f.h("ConnectingHelper", "Unhandled server response error code - " + i);
                    break;
            }
        }
    }

    private static void a(Context context, long j) {
        if (j > 0) {
            String strA = t.a("" + j, cn.jiguang.a.a.j);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            new String(Base64.encode(strA.getBytes(), 2));
        }
    }

    public static void a(Context context, boolean z) {
        cn.jiguang.w.f.c("ConnectingHelper", "setReportKeyEncrypt state: " + z);
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.j().a(Boolean.valueOf(z))});
    }

    public static void a(boolean z) {
        cn.jiguang.w.f.c("ConnectingHelper", "changeLocalConnectTcpSslState, state: " + z);
        AtomicBoolean atomicBoolean = b;
        if (atomicBoolean == null) {
            b = new AtomicBoolean(z);
        } else {
            atomicBoolean.set(z);
        }
    }

    private static synchronized byte[] a(String str, int i, byte[] bArr, boolean z, int i2) {
        cn.jiguang.ai.b bVar;
        if (TextUtils.isEmpty(str) || str.length() != 2 || bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("flag or body length error");
        }
        bVar = new cn.jiguang.ai.b(300);
        bVar.b(0);
        bVar.a(str.getBytes());
        bVar.a(i);
        bVar.b(i2);
        bVar.a(bArr);
        bVar.b(bVar.a(), 0);
        bVar.a((int) ((byte) ((z ? 1 : 0) | 16)), 4);
        return bVar.b();
    }

    public static byte[] a(String str, String str2) throws Throwable {
        boolean z;
        byte[] bArrJ = v.j(str2);
        try {
            byte[] bArrA = x.a(bArrJ);
            if (bArrA.length < bArrJ.length) {
                bArrJ = bArrA;
                z = true;
            } else {
                z = false;
            }
        } catch (IOException unused) {
        }
        int length = bArrJ.length;
        int iA = t.a();
        String strA = t.a(iA);
        return a(str, iA, t.a(bArrJ, strA, strA.substring(0, 16), true), z, length);
    }

    public static byte[] a(DatagramSocket datagramSocket, DatagramPacket datagramPacket) throws IOException {
        datagramSocket.setSoTimeout(wt3.ERROR_CODE_DRM_UNSPECIFIED);
        datagramSocket.send(datagramPacket);
        DatagramPacket datagramPacket2 = new DatagramPacket(new byte[DataUtil.SIZE_1K], DataUtil.SIZE_1K);
        cn.jiguang.w.f.d("ConnectingHelper", "udp Receiving...");
        datagramSocket.receive(datagramPacket2);
        int length = datagramPacket2.getLength();
        byte[] bArr = new byte[length];
        System.arraycopy(datagramPacket2.getData(), 0, bArr, 0, length);
        return bArr;
    }

    public static byte[] a(byte[] bArr) throws cn.jiguang.ad.e {
        if (bArr == null || bArr.length == 0) {
            throw new cn.jiguang.ad.e(4, "response is empty!");
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.getShort();
            byteBufferWrap.getShort();
            int i = byteBufferWrap.getInt();
            int i2 = i >>> 24;
            long j = i & 16777215;
            byteBufferWrap.getShort();
            int iRemaining = byteBufferWrap.remaining();
            byte[] bArrA = new byte[iRemaining];
            byteBufferWrap.get(bArrA, 0, iRemaining);
            if (j != 0) {
                String strA = t.a(j);
                try {
                    bArrA = t.a(bArrA, strA, strA.substring(0, 16), false);
                    if (bArrA == null) {
                        throw new cn.jiguang.ad.e(5, "decrypt response error");
                    }
                } catch (Exception unused) {
                    throw new cn.jiguang.ad.e(5, "decrypt response error");
                }
            }
            if ((i2 & 1) == 1) {
                try {
                    return x.b(bArrA);
                } catch (IOException unused2) {
                }
            }
            return bArrA;
        } catch (Throwable th) {
            throw new cn.jiguang.ad.e(4, "parse head error:" + th.getMessage());
        }
    }
}
