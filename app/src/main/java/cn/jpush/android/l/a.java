package cn.jpush.android.l;

import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.ab.c$a;
import cn.jpush.android.ac.e;
import cn.jpush.android.ad.b;
import cn.jpush.android.ad.i;
import cn.jpush.android.ad.p;
import cn.jpush.android.api.CallBackParams;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushInterface$ErrorCode;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.d.d;
import cn.jpush.android.data.JPushLocalNotification;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushAction;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.local.JPushResponse;
import cn.jpush.android.local.ProxyActivityAction;
import cn.jpush.android.service.JPushMessageReceiver;
import cn.jpush.android.service.SchedulerReceiver;
import cn.jpush.android.ui.c;
import cn.jpush.android.ups.UPSPushHelper;
import cn.jpush.android.x.f;
import com.alibaba.fastjson.parser.JSONToken;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import defpackage.wt3;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends JPushAction {
    private static boolean e = false;
    private static int f = 1000;
    private static int g = 1001;
    private static int h = 1014;
    private Boolean a;
    private Boolean b;
    private Context c;
    private cn.jpush.android.s.a d = new cn.jpush.android.s.a();

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r4 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (r9 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d0, code lost:
    
        if (r2 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d3, code lost:
    
        r1.add(java.lang.Integer.valueOf(cn.jpush.android.l.a.f));
        r6 = cn.jpush.android.l.a.h;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(Context context, Bundle bundle, String str) {
        int i;
        boolean z = bundle.getBoolean("enable", true);
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        if ("enable_smart_push".equals(str)) {
            cn.jpush.android.cache.a.l(context, z);
            boolean zO = cn.jpush.android.cache.a.o(context);
            boolean zN = cn.jpush.android.cache.a.n(context);
            boolean zP = cn.jpush.android.cache.a.p(context);
            Logger.d("JPushActionImpl", "ACTION_ENABLE_SMART_PUSH");
            if (z || zO || zP) {
                arrayList.add(Integer.valueOf(g));
            } else {
                arrayList2.add(Integer.valueOf(g));
            }
            if (!z) {
                if (!zN) {
                }
            }
            arrayList.add(Integer.valueOf(f));
            i = h;
            arrayList.add(Integer.valueOf(i));
        } else if ("enable_geo_push".equals(str)) {
            cn.jpush.android.cache.a.h(context, z);
            Logger.d("JPushActionImpl", "ACTION_ENABLE_GEO_PUSH");
            boolean zP2 = cn.jpush.android.cache.a.p(context);
            boolean zR = cn.jpush.android.cache.a.r(context);
            if (!z) {
                if (!zR) {
                }
            }
            arrayList.add(Integer.valueOf(f));
            i = h;
            arrayList.add(Integer.valueOf(i));
        } else if ("enable_link_push".equals(str)) {
            cn.jpush.android.cache.a.i(context, z);
            Logger.d("JPushActionImpl", "ACTION_ENABLE_LINK_PUSH");
            boolean zP3 = cn.jpush.android.cache.a.p(context);
            boolean zR2 = cn.jpush.android.cache.a.r(context);
            if (z || zR2 || zP3) {
                i = g;
                arrayList.add(Integer.valueOf(i));
            } else {
                int i2 = g;
                arrayList2.add(Integer.valueOf(i2));
            }
        } else if ("enable_data_insights".equals(str)) {
            cn.jpush.android.cache.a.j(context, z);
            boolean zO2 = cn.jpush.android.cache.a.o(context);
            boolean zN2 = cn.jpush.android.cache.a.n(context);
            boolean zR3 = cn.jpush.android.cache.a.r(context);
            Logger.d("JPushActionImpl", "ACTION_ENABLE_DATA_INSIGHTS ");
            if (z || zR3 || zO2) {
                arrayList.add(Integer.valueOf(g));
            } else {
                arrayList2.add(Integer.valueOf(g));
            }
            if (!z) {
                if (!zR3) {
                }
            }
            arrayList.add(Integer.valueOf(f));
            i = h;
            arrayList.add(Integer.valueOf(i));
        }
        Logger.d("JPushActionImpl", "enable=" + arrayList);
        Logger.d("JPushActionImpl", "disable=" + arrayList2);
        if (arrayList.size() == 0 && arrayList2.size() == 0) {
            return;
        }
        bundle.putIntegerArrayList("enable_c_c", arrayList);
        bundle.putIntegerArrayList("disable_c_c", arrayList2);
        JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 111, null, bundle, new Object[0]);
    }

    private boolean b(Context context) {
        Boolean bool = this.a;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            Logger.ww("JPushActionImpl", "context is null");
            return false;
        }
        Logger.ki("JPushActionImpl", "action:init - jpush, SdkVersion:" + cn.jpush.android.m.a.b + ", build id:114, build type:" + cn.jpush.android.m.a.c + ", hash:" + cn.jpush.android.m.a.d);
        this.c = context.getApplicationContext();
        Boolean boolValueOf = Boolean.valueOf(b.h(context));
        this.a = boolValueOf;
        return boolValueOf.booleanValue();
    }

    private static void c(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.w("JPushActionImpl", "[setPushTime] bundle is bull");
            return;
        }
        cn.jpush.android.cache.a.f(context, true);
        String string = bundle.getString(DeepLinkPresetEvent.UMEventParamTime);
        if (!Pattern.compile("([0-6]{0,7})_((([0-9]|1[0-9]|2[0-3])\\^([0-9]|1[0-9]|2[0-3]))|(([0-9]|1[0-9]|2[0-3])\\^([0-9]|1[0-9]|2[0-3])-)+(([0-9]|1[0-9]|2[0-3])\\^([0-9]|1[0-9]|2[0-3])))").matcher(string).matches()) {
            Logger.ee("JPushActionImpl", "Invalid time format - " + string);
            return;
        }
        String strG = cn.jpush.android.cache.a.g(context);
        if (!string.equals(strG)) {
            Logger.dd("JPushActionImpl", "action:setPushTime pushTime:".concat(string));
            cn.jpush.android.cache.a.b(context, string);
        } else {
            Logger.dd("JPushActionImpl", "Already SetPushTime, give up - " + strG);
        }
    }

    private void d(Context context) {
        try {
            Class.forName("cn.jpush.android.dy.JPushThirdDyManager").getDeclaredMethod("update", Context.class).invoke(null, context);
        } catch (Throwable unused) {
        }
    }

    @Override // cn.jpush.android.local.JPushAction
    public Object beforLogin(Context context, String str, int i, String str2) {
        String str3;
        b(context);
        if (context == null) {
            str3 = "context was null";
        } else {
            if (!TextUtils.isEmpty(str2)) {
                if ("platformtype".equals(str2)) {
                    if (i >= 16) {
                        return Byte.valueOf(e.a().d(context));
                    }
                } else if ("platformregid".equals(str2)) {
                    return e.a().b(context);
                }
                return null;
            }
            str3 = " filed name was empty";
        }
        Logger.e("JPushActionImpl", str3);
        return null;
    }

    @Override // cn.jpush.android.local.JPushAction
    public Object getDataByCmd(Context context, int i) {
        int iB;
        if (30003 == i) {
            iB = 2;
        } else if (30004 == i) {
            iB = a$a.a();
        } else if (30005 == i) {
            iB = a$a.b();
        } else {
            if (30006 != i) {
                return null;
            }
            iB = JPushConstants.SDK_VERSION_CODE;
        }
        return Integer.valueOf(iB);
    }

    @Override // cn.jpush.android.local.JPushAction
    public ProxyActivityAction getPopWinActivity(Context context) {
        return new cn.jpush.android.ui.b();
    }

    @Override // cn.jpush.android.local.JPushAction
    public ProxyActivityAction getPushActivity(Context context) {
        return new c();
    }

    @Override // cn.jpush.android.local.JPushAction
    public String getSdkVersion(String str) {
        return cn.jpush.android.m.a.b;
    }

    @Override // cn.jpush.android.local.JPushAction
    public Object handleAction(Context context, String str, Object obj) {
        d dVarB;
        String str2;
        int i;
        Logger.d("JPushActionImpl", "handleAction:" + str);
        try {
            if (!b(context)) {
                Logger.ke("JPushActionImpl", "check config failed, will drop current action:" + str);
                return null;
            }
            Context context2 = context == null ? this.c : context;
            if (TextUtils.isEmpty(str)) {
                Logger.w("JPushActionImpl", "action is empty");
                return null;
            }
            cn.jpush.android.aa.a.a().a(context2, str);
            Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
            if ("add_callback".equals(str)) {
                cn.jpush.android.helper.a.a(context2, (String) obj);
                return null;
            }
            if (str.equals("init")) {
                c(context2);
                return null;
            }
            if (str.equals("resume")) {
                cn.jpush.android.ab.a.a(context2);
                return null;
            }
            if (str.equals("stop")) {
                cn.jpush.android.ab.a.b(context2);
                return null;
            }
            if (str.equals("get_push_status")) {
                cn.jpush.android.ab.a.c(context2);
                return null;
            }
            if (str.equals("check_stop")) {
                cn.jpush.android.ab.a.d(context2);
                return null;
            }
            Context context3 = context2;
            if (str.equals("send_exception_stats")) {
                JCoreManager.onEvent(context3, JPushConstants.SDK_TYPE, 106, null, bundle, new Object[0]);
                return null;
            }
            if (str.equals("clear_all_notify")) {
                cn.jpush.android.x.b.a(context3);
                return null;
            }
            if (str.equals("disable_push")) {
                cn.jpush.android.cache.a.f(context3, false);
                return null;
            }
            if (str.equals("geo_interval")) {
                if (bundle == null) {
                    return null;
                }
                long j = bundle.getLong("interval", -1L);
                if (j == -1) {
                    return null;
                }
                cn.jpush.android.b.d.a().a(j);
                return null;
            }
            if (str.equals("max_num")) {
                a(context3, bundle);
                return null;
            }
            if (str.equals("set_mobile")) {
                cn.jpush.android.helper.e.a().a(context3, bundle);
                return null;
            }
            if (str.equals("pushtime")) {
                c(context3, bundle);
                return null;
            }
            if (str.equals("silenceTime")) {
                b(context3, bundle);
                return null;
            }
            if (str.equals("geo_fence_max_num")) {
                if (bundle == null || (i = bundle.getInt("num", -1)) <= 0) {
                    return null;
                }
                cn.jpush.android.b.d.a().a(i);
                return null;
            }
            if (str.equals("enable_lbs")) {
                if (bundle == null) {
                    return null;
                }
                boolean z = bundle.getBoolean("enable", true);
                cn.jpush.android.cache.a.h(context3, z);
                if (z) {
                    Logger.dd("JPushActionImpl", "lbs is enabled");
                    cn.jpush.android.b.d.a().b();
                    return null;
                }
                Logger.dd("JPushActionImpl", "lbs is disabled,stop geo");
                cn.jpush.android.b.d.a().c();
                return null;
            }
            if (str.equals("enable_notification_callback")) {
                if (bundle == null) {
                    return null;
                }
                cn.jpush.android.cache.a.k(context3, bundle.getBoolean("enable", false));
                return null;
            }
            if (!str.equals("enable_smart_push") && !str.equals("enable_link_push") && !str.equals("enable_data_insights") && !str.equals("enable_geo_push")) {
                if (str.equals("third_enable")) {
                    if (bundle == null) {
                        return null;
                    }
                    boolean z2 = bundle.getBoolean("enable", true);
                    boolean zA = cn.jpush.android.m.a.a();
                    if (context3.getPackageName().equals(b.d(context3))) {
                        str2 = "third enable:" + z2;
                    } else {
                        str2 = "third enable:" + z2 + ",last :" + zA;
                    }
                    Logger.dd("JPushActionImpl", str2);
                    try {
                        JPushConstants.THIRD_ENABLE = z2;
                    } catch (Throwable unused) {
                    }
                    if (z2) {
                        e.a().b(context3, str, bundle);
                        return null;
                    }
                    e.a().a(context3, str, bundle);
                    return null;
                }
                if (str.equals("delete_geo_fence")) {
                    if (bundle == null) {
                        return null;
                    }
                    String string = bundle.getString("id");
                    if (TextUtils.isEmpty(string)) {
                        return null;
                    }
                    cn.jpush.android.b.d.a().a(string);
                    return null;
                }
                if (str.equals("set_badge")) {
                    if (bundle == null) {
                        return null;
                    }
                    int i2 = bundle.getInt("num");
                    Sp.set(context3, Key.BadgeCurNum().set(Integer.valueOf(i2)));
                    cn.jpush.android.x.b.a(context3, (Notification) null, i2, i2);
                    return null;
                }
                if (str.equals(JThirdPlatFormInterface.KEY_MSG)) {
                    if (!(obj instanceof JPushResponse)) {
                        return null;
                    }
                    a(context3, (JPushResponse) obj);
                    return null;
                }
                if (str.equals("msg_time_out")) {
                    if (bundle == null) {
                        return null;
                    }
                    a(context3, bundle.getInt("cmd", -1), bundle.getLong("rid", -1L));
                    return null;
                }
                if (str.equals("tagalis")) {
                    cn.jpush.android.ab.b.a(context3, bundle);
                    return null;
                }
                if (str.equals("add_local_notify")) {
                    if (bundle == null) {
                        return null;
                    }
                    cn.jpush.android.v.a.a(context3).a(context3, (JPushLocalNotification) bundle.getSerializable("local_notify"));
                    return null;
                }
                if (str.equals("rm_local_notify")) {
                    if (bundle == null) {
                        return null;
                    }
                    cn.jpush.android.v.a.a(context3).a(context3, bundle.getLong("local_notify_ID"));
                    return null;
                }
                if (str.equals("clear_local_notify")) {
                    cn.jpush.android.v.a.a(context3).b(context3);
                    return null;
                }
                if (str.equals("show_local_notify")) {
                    if (cn.jpush.android.cache.a.d(context3)) {
                        Logger.dd("JPushActionImpl", "push has stoped");
                        return null;
                    }
                    if (bundle == null) {
                        return null;
                    }
                    String string2 = bundle.getString("local_notify_msg");
                    if (TextUtils.isEmpty(string2)) {
                        Logger.d("JPushActionImpl", "local message is empty");
                        return null;
                    }
                    d dVarA = d.a(string2, context3.getPackageName(), JCoreHelper.getAppKey(context3), 0L);
                    if (dVarA == null) {
                        return null;
                    }
                    dVarA.a(context3);
                    cn.jpush.android.x.b.a(context3, dVarA);
                    return null;
                }
                if (str.equals("set_custom_notify")) {
                    if (bundle == null) {
                        return null;
                    }
                    int i3 = bundle.getInt("buidler_id", -1);
                    String string3 = bundle.getString("buidler_string");
                    Logger.d("JPushActionImpl", "builderId:" + i3 + ",buildString:" + string3);
                    if (i3 < 0 || TextUtils.isEmpty(string3)) {
                        return null;
                    }
                    cn.jpush.android.cache.a.a(context3, i3 + "", string3);
                    return null;
                }
                if ("third_push_upload_regid".equals(str)) {
                    if (bundle == null) {
                        return null;
                    }
                    e.a().c(context3, bundle);
                    return null;
                }
                if (JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_ON_MESSAGING.equals(str)) {
                    String string4 = bundle.getString("appId");
                    String string5 = bundle.getString("senderId");
                    String string6 = bundle.getString("JMessageExtra");
                    byte b = bundle.getByte(JThirdPlatFormInterface.KEY_PLATFORM);
                    Logger.d("JPushActionImpl", "appId:" + string4 + ",senderId:" + string5 + ",JMessageExtra:" + string6 + ", romType: " + ((int) b));
                    if (TextUtils.isEmpty(string6)) {
                        return null;
                    }
                    if (TextUtils.isEmpty(string4)) {
                        string4 = context3.getPackageName();
                    }
                    String str3 = string4;
                    if (TextUtils.isEmpty(string5)) {
                        string5 = JCoreHelper.getAppKey(context3);
                    }
                    cn.jpush.android.d.b.a(context3, 2, string6, str3, string5, 0L, b);
                    return null;
                }
                if ("change_foreground".equals(str)) {
                    if (bundle == null) {
                        return null;
                    }
                    boolean z3 = bundle.getBoolean("foreground");
                    if (JPushConstants.isForeGround == -1 && z3) {
                        Logger.d("JPushActionImpl", "first in foreground");
                        cn.jpush.android.b.d.a().b();
                    }
                    JPushConstants.isForeGround = !z3 ? 1 : 0;
                    Logger.d("JPushActionImpl", "change foregroud:" + JPushConstants.isForeGround);
                    if (!z3) {
                        return null;
                    }
                    cn.jpush.android.x.b.a(context3, 1, false);
                    return null;
                }
                if (str.equals("get_connection")) {
                    boolean zIsTcpConnected = JPushConstants.isTcpConnected();
                    cn.jpush.android.x.b.a(context3, wt3.ERROR_CODE_IO_BAD_HTTP_STATUS, !zIsTcpConnected ? 1 : 0, zIsTcpConnected ? "connected" : "not connect");
                    return null;
                }
                if (str.equals("get_rid")) {
                    cn.jpush.android.x.b.a(context3, wt3.ERROR_CODE_IO_FILE_NOT_FOUND, 0, JCoreHelper.getRegistrationID(context3));
                    return null;
                }
                if (str.equals("synce_platform")) {
                    e.a().a(context3, bundle);
                    return null;
                }
                if ("jcore_on_event".equals(str)) {
                    if (bundle == null) {
                        return null;
                    }
                    try {
                        int i4 = bundle.getInt("type");
                        int i5 = bundle.getInt(JThirdPlatFormInterface.KEY_CODE);
                        String string7 = bundle.getString(JThirdPlatFormInterface.KEY_MSG);
                        Logger.d("JPushActionImpl", "eventType:" + i4 + ",code:" + i5 + ",msg:" + string7);
                        if (i4 != -1 && i4 != 0 && i4 != 1 && i4 != 2000 && i4 != 2001 && i4 != 2002) {
                            if (i4 == 19) {
                                cn.jpush.android.v.a.a(context3).d(context3);
                                return null;
                            }
                            if (i4 == 35) {
                                cn.jpush.android.x.b.a(context3, 2009, 0, "");
                                return null;
                            }
                            if (i4 != 2011) {
                                return null;
                            }
                            Logger.d("debug_110", "CMD_TCP_STATE code=" + i5);
                            boolean z4 = i5 == 0;
                            cn.jpush.android.cache.a.c(context3, z4);
                            cn.jpush.android.ab.a.a(context3, z4);
                            return null;
                        }
                        if (i4 == 2000 || i4 == 2001 || i4 == 0 || i4 == 2002) {
                            if (i4 == 2000) {
                                Sp.set(context3, Key.UPSRegister().set(Boolean.FALSE));
                                UPSPushHelper.upsCallBack(context3, 0, "ups.unregister", i5, string7);
                                return null;
                            }
                            Sp.set(context3, Key.UPSRegister().set(Boolean.TRUE));
                            if ((i5 != 1 && i4 == 2001) || i4 == 2002) {
                                UPSPushHelper.upsCallBack(context3, 0, "ups.register", i5, string7);
                                return null;
                            }
                            if (i4 == 0) {
                                UPSPushHelper.upsCallBack(context3, 0, "ups.register", i5, string7);
                            }
                        }
                        cn.jpush.android.x.b.a(context3, i4, i5, string7);
                        if (i4 != 1) {
                            if (i4 != -1) {
                                return null;
                            }
                            JPushConstants.setTcpConnected(false);
                            cn.jpush.android.ab.a.b(context3, false);
                            cn.jpush.android.b.d.a().e();
                            return null;
                        }
                        JPushConstants.setTcpConnected(true);
                        cn.jpush.android.ab.a.b(context3, true);
                        a(context3);
                        e.a().c(context3);
                        cn.jpush.android.b.d.a().d();
                        cn.jpush.android.aa.a.a().b();
                        cn.jpush.android.ab.c.a().a(context3);
                        return null;
                    } catch (Throwable th) {
                        Logger.w("JPushActionImpl", "onEvent failed:" + th.getMessage());
                        return null;
                    }
                }
                if ("handle_msg".equals(str)) {
                    return null;
                }
                if ("third_init".equals(str)) {
                    e.a().a(context3, bundle, str);
                    return null;
                }
                if ("third_resume".equals(str)) {
                    e.a().a(context3, str);
                    return null;
                }
                if ("third_stop".equals(str)) {
                    e.a().c(context3, str);
                    return null;
                }
                if ("third_all_notify".equals(str)) {
                    e.a().b(context3, str);
                    return null;
                }
                if ("clear_by_id".equals(str)) {
                    if (bundle == null) {
                        return null;
                    }
                    e.a().a(context3, bundle.getInt("id"), str);
                    return null;
                }
                if ("third_action".equals(str)) {
                    if (bundle == null) {
                        return null;
                    }
                    e.a().a(context3, bundle.getString("third_key_action"), bundle, str);
                    return null;
                }
                if ("set_tthird_ttoken".equals(str)) {
                    if (bundle == null) {
                        return null;
                    }
                    e.a().b(context3, bundle.getString("third_ttoken"), str);
                    return null;
                }
                if ("dy_register".equals(str)) {
                    e.a().a(context3, bundle.getString("dev_key"), str);
                    return null;
                }
                if ("third_unbind".equals(str)) {
                    e.a().b(context3, bundle);
                    return null;
                }
                if ("sync_fragment_life".equals(str)) {
                    if (bundle == null) {
                        return null;
                    }
                    String string8 = bundle.getString("activity_name");
                    boolean z5 = bundle.getBoolean("state");
                    try {
                        Activity activityA = cn.jpush.android.s.a.a(context3);
                        String canonicalName = activityA != null ? activityA.getClass().getCanonicalName() : "";
                        if (!z5) {
                            cn.jpush.android.o.a.a().a(context3, canonicalName);
                            return null;
                        }
                        cn.jpush.android.o.a.a().a(context3, true, canonicalName + "&" + string8);
                        return null;
                    } catch (Throwable unused2) {
                        return null;
                    }
                }
                if (SchedulerReceiver.DELAY_NOTIFY.equals(str)) {
                    cn.jpush.android.x.e.a().a(context3, null);
                    return null;
                }
                if ("ups.turnOn".equals(str)) {
                    if (bundle != null) {
                        int i6 = bundle.getInt(UPSPushHelper.KEY_RID);
                        if (cn.jpush.android.cache.a.b(context3, 1)) {
                            UPSPushHelper.upsCallBack(context3, i6, "ups.turnOn", 1, JCoreHelper.getRegistrationID(context3));
                            return null;
                        }
                        UPSPushHelper.upsCallBack(context3, i6, "ups.turnOn", 0, JCoreHelper.getRegistrationID(context3));
                    }
                    cn.jpush.android.cache.a.b(context3, true);
                    JCoreManager.onEvent(context3, JPushConstants.SDK_TYPE, 1, null, null, new Object[0]);
                    return null;
                }
                if ("ups.unregister".equals(str)) {
                    return null;
                }
                if ("ups.turnOff".equals(str)) {
                    if (bundle != null) {
                        int i7 = bundle.getInt(UPSPushHelper.KEY_RID);
                        if (cn.jpush.android.cache.a.b(context3, 1)) {
                            UPSPushHelper.upsCallBack(context3, i7, "ups.turnOff", 1, JCoreHelper.getRegistrationID(context3));
                            return null;
                        }
                        UPSPushHelper.upsCallBack(context3, i7, "ups.turnOff", 0, JCoreHelper.getRegistrationID(context3));
                    }
                    cn.jpush.android.cache.a.b(context3, false);
                    JCoreManager.onEvent(context3, JPushConstants.SDK_TYPE, 0, null, null, new Object[0]);
                    return null;
                }
                if ("handle_cache_message".equals(str)) {
                    cn.jpush.android.q.a.a().a(context3);
                    return null;
                }
                if ("sync_target".equals(str)) {
                    if (bundle == null) {
                        return null;
                    }
                    cn.jpush.android.q.a.a().b(context3, bundle.getString("targert"));
                    return null;
                }
                if ("sync_view_show_success".equals(str)) {
                    if (bundle == null) {
                        return null;
                    }
                    cn.jpush.android.q.a.a().a(context3, bundle.getBoolean("result"));
                    return null;
                }
                if (!"handle_notify_inapp_message".equals(str) || bundle == null) {
                    return null;
                }
                String string9 = bundle.getString("content");
                if (TextUtils.isEmpty(string9) || (dVarB = d.b(string9)) == null) {
                    return null;
                }
                cn.jpush.android.q.a.a().a(context3, dVarB);
                return null;
            }
            if (bundle == null) {
                return null;
            }
            a(context3, bundle, str);
            return null;
        } catch (Throwable th2) {
            Logger.e("JPushActionImpl", "handleAction failed:" + th2.getMessage());
            return null;
        }
    }

    @Override // cn.jpush.android.local.JPushAction
    public void handleNotificationIntent(Context context, Intent intent) {
        Logger.d("JPushActionImpl", "handleNotificationIntent: intent:" + intent);
        if (cn.jpush.android.x.b.a(context, intent)) {
            if (i.a().a(context, intent)) {
                Logger.d("JPushActionImpl", "handleCustomButtonClick: ok");
                return;
            }
            d dVarB = cn.jpush.android.x.b.b(context, intent);
            Logger.i("JPushActionImpl", "handleNotificationIntent:" + dVarB);
            if (dVarB == null) {
                i.a().c(context, intent);
                Logger.i("JPushActionImpl", "handleNotificationIntent handleOpenClick");
            } else if (JPushInterface.ACTION_NOTIFICATION_OPENED.equals(intent.getAction())) {
                i.a().b(context, dVarB, intent);
            } else if ("cn.jpush.android.intent.NOTIFICATION_DISMISS".equals(intent.getAction())) {
                i.a().a(context, dVarB, intent);
            } else {
                cn.jpush.android.x.b.a(context, intent.getAction(), dVarB, intent);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // cn.jpush.android.local.JPushAction
    public void onActivityLifeCallback(Activity activity, String str) {
        try {
            switch (str.hashCode()) {
                case -1897185151:
                    if (str.equals("started")) {
                        cn.jpush.android.ad.a.a(activity);
                        this.d.b(activity);
                    }
                    break;
                case -1884319283:
                    if (str.equals("stopped")) {
                        cn.jpush.android.ad.a.d(activity);
                        this.d.e(activity);
                    }
                    break;
                case -995321554:
                    if (str.equals("paused")) {
                        cn.jpush.android.ad.a.c(activity);
                        this.d.d(activity);
                    }
                    break;
                case 1097547223:
                    if (str.equals("resumed")) {
                        cn.jpush.android.ad.a.b(activity);
                        this.d.c(activity);
                    }
                    break;
                case 1986762265:
                    if (str.equals("destroyed")) {
                        cn.jpush.android.ad.a.e(activity);
                        this.d.f(activity);
                    }
                    break;
                default:
                    break;
            }
        } catch (Throwable th) {
            Logger.w("JPushActionImpl", "onActivityLifeCallback failed. " + th.getMessage());
        }
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onInAppMessageClick(Context context, NotificationMessage notificationMessage) {
        cn.jpush.android.helper.b.a(context, notificationMessage, JPushInterface.ACTION_IN_APP_MSG_CLICK);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onInAppMessageShow(Context context, NotificationMessage notificationMessage) {
        cn.jpush.android.helper.b.a(context, notificationMessage, JPushInterface.ACTION_IN_APP_MSG_SHOW);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onJPushMessageReceive(Context context, String str, String str2, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            cn.jpush.android.helper.b.a().a(context, JPushConstants.getPushMessageReceiver(context), b.a(bundle));
        } catch (Throwable unused) {
        }
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onMessage(Context context, CustomMessage customMessage) {
        cn.jpush.android.helper.b.a(context, customMessage);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onMultiAction(Context context, Intent intent) {
        cn.jpush.android.helper.b.b(context, intent);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onNotifyMessageArrived(Context context, NotificationMessage notificationMessage) {
        cn.jpush.android.helper.b.a(context, notificationMessage, JPushInterface.ACTION_NOTIFICATION_RECEIVED);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onNotifyMessageOpened(Context context, NotificationMessage notificationMessage) {
        cn.jpush.android.helper.b.a(context, notificationMessage, JPushInterface.ACTION_NOTIFICATION_OPENED);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onTagAliasResponse(Context context, long j, int i, Intent intent) {
        cn.jpush.android.ab.d.a().a(context.getApplicationContext(), j, i, intent);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void setAliasAndTags(Context context, String str, Set<String> set, CallBackParams callBackParams) {
        cn.jpush.android.ab.b.a(context, str, set, callBackParams);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onJPushMessageReceive(Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
        cn.jpush.android.helper.b.a().a(context, jPushMessageReceiver, intent);
    }

    private static void b(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.w("JPushActionImpl", "[setSilenceTime] bundle is bull");
            return;
        }
        String string = bundle.getString(DeepLinkPresetEvent.UMEventParamTime);
        Logger.dd("JPushActionImpl", "action:setSilenceTime pushTime:" + string);
        cn.jpush.android.cache.a.c(context, string);
    }

    private void c(Context context) {
        Logger.d("JPushActionImpl", "serviceInit...");
        try {
            if (this.b != null) {
                return;
            }
            this.b = Boolean.TRUE;
            p.b(context);
            cn.jpush.android.x.b.a(context, 0, true);
            i.a().a(context);
            d(context);
            Logger.d("JPushActionImpl", "google:false");
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context) {
        if (e) {
            return;
        }
        e = true;
        if (JPushConstants.SUPPORT_DY && JConstants.SDK_VERSION_INT >= 220) {
            JCoreHelper.updateDy(context, 2);
        }
        int iA = a$a.a();
        int iB = a$a.b();
        Logger.d("JPushActionImpl", "custom:" + iA + ",dynamic:" + iB);
        cn.jpush.android.x.e.a().a(context, null);
        JCoreHelper.reportSdkType(context, "push", iA, iB, cn.jpush.android.m.a.a);
        if (JPushConstants.canGetLbsInBackGround(context)) {
            cn.jpush.android.b.d.a().b();
        }
        cn.jpush.android.p.b.a().a(context);
    }

    private static void a(Context context, int i, long j) {
        Logger.dd("JPushActionImpl", "handleTimeOut cmd=" + i + ", rid=" + j);
        if (i != 10 && i != 40) {
            if (i == 37) {
                cn.jpush.android.b.d.a().a(j, JPushInterface$ErrorCode.TIMEOUT, null);
                return;
            } else if (i != 38) {
                switch (i) {
                    case JSONToken.HEX /* 26 */:
                        cn.jpush.android.helper.e.a().a(context, j, JPushInterface$ErrorCode.TIMEOUT);
                        break;
                    case 27:
                        cn.jpush.android.ac.c.a().b(context, j);
                        break;
                }
                return;
            }
        }
        c$a c_aA = cn.jpush.android.ab.c.a().a(j);
        if (c_aA == null) {
            cn.jpush.android.ab.b.a(context, 0, JPushInterface$ErrorCode.TIMEOUT, j);
            return;
        }
        cn.jpush.android.ab.b.a(context, c_aA.a, JPushInterface$ErrorCode.TIMEOUT, j, c_aA.b);
    }

    private static void a(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.w("JPushActionImpl", "[setMaxNotificationNum] bundle is bull");
            return;
        }
        int i = bundle.getInt("num");
        Logger.dd("JPushActionImpl", "action:setMaxNotificationNum :" + i);
        int iB = f.b();
        Logger.v("JPushActionImpl", "number in queue: " + iB);
        if (i < iB) {
            int i2 = iB - i;
            Logger.v("JPushActionImpl", "decreaseNotification:" + i2);
            cn.jpush.android.x.b.c(context, i2);
        }
        cn.jpush.android.cache.a.c(context, i);
    }

    private static JSONObject a(ByteBuffer byteBuffer) {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteBuffer.array());
            byteBufferWrap.getLong();
            byte[] bArr = new byte[byteBufferWrap.getShort()];
            byteBufferWrap.get(bArr);
            String str = new String(bArr, "UTF-8");
            Logger.d("JPushActionImpl", "parseBundle2Json content: ".concat(str));
            return new JSONObject(str);
        } catch (Exception e2) {
            Logger.w("JPushActionImpl", "parseBundle2Json exception:" + e2.getMessage());
            return null;
        }
    }

    private static void a(Context context, JPushResponse jPushResponse) {
        Logger.dd("JPushActionImpl", "action:handleMsg:" + jPushResponse);
        if (jPushResponse == null) {
            return;
        }
        int cmd = jPushResponse.getCmd();
        int i = 3;
        if (cmd == 3) {
            cn.jpush.android.z.c cVar = new cn.jpush.android.z.c(jPushResponse);
            if (cn.jpush.android.cache.a.d(context)) {
                Logger.d("JPushActionImpl", "JPush was stoped");
                if (cVar.a() != 20) {
                    return;
                }
            }
            cn.jpush.android.d.b.a(context, cVar);
            return;
        }
        int i2 = 2;
        if (cmd != 10 && cmd != 40) {
            switch (cmd) {
                case JSONToken.DOT /* 25 */:
                    JSONObject jSONObjectA = a(jPushResponse.getBody());
                    if (jSONObjectA != null) {
                        switch (jSONObjectA.optInt("cmd")) {
                            case 56:
                                cn.jpush.android.b.d.a().a(jSONObjectA);
                                break;
                            case 57:
                                break;
                            case 58:
                            default:
                                Logger.d("JPushActionImpl", "Unknown command for ctrl");
                                break;
                            case 59:
                                a(context, jSONObjectA);
                                break;
                            case 60:
                                cn.jpush.android.x.b.a(context, 2, true);
                                break;
                        }
                        return;
                    }
                    return;
                case JSONToken.HEX /* 26 */:
                    cn.jpush.android.z.a aVar = new cn.jpush.android.z.a(jPushResponse);
                    cn.jpush.android.helper.e.a().a(context, aVar.getRquestId(), aVar.a());
                    return;
                case 27:
                    cn.jpush.android.z.a aVar2 = new cn.jpush.android.z.a(jPushResponse);
                    if (aVar2.a() == 0) {
                        cn.jpush.android.ac.c.a().a(context, jPushResponse.getRquestId());
                        return;
                    } else {
                        cn.jpush.android.ac.c.a().a(context, jPushResponse.getRquestId(), aVar2.a());
                        return;
                    }
                case 28:
                case 29:
                    break;
                default:
                    switch (cmd) {
                        case 36:
                            cn.jpush.android.b.d.a().a(new cn.jpush.android.n.b(jPushResponse));
                            break;
                        case 37:
                            cn.jpush.android.b.d.a().a(jPushResponse.getRquestId(), 0, new cn.jpush.android.n.d(jPushResponse));
                            break;
                        case 38:
                            break;
                        default:
                            Logger.w("JPushActionImpl", "Unknown command for parsing inbound. Union AD cmd: " + jPushResponse.getCmd());
                            break;
                    }
                    return;
            }
        }
        cn.jpush.android.z.e eVar = new cn.jpush.android.z.e(jPushResponse);
        int cmd2 = jPushResponse.getCmd();
        if (cmd2 == 28) {
            i2 = 1;
        } else if (cmd2 == 38) {
            i2 = i;
        } else if (cmd2 == 40) {
            i = 4;
            i2 = i;
        }
        cn.jpush.android.ab.b.a(context, eVar.a(), i2, jPushResponse.getRquestId(), eVar.a, eVar.b);
    }

    private static void a(Context context, JSONObject jSONObject) {
        Context context2;
        try {
            String strOptString = jSONObject.getJSONObject("content").optString("ids");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            Logger.d("JPushActionImpl", "dealCancelNotification ids=" + strOptString);
            String[] strArrSplit = strOptString.split(",");
            LinkedList linkedList = new LinkedList();
            int length = strArrSplit.length;
            int i = 0;
            while (i < length) {
                String str = strArrSplit[i];
                if (TextUtils.isEmpty(str)) {
                    context2 = context;
                } else {
                    if (cn.jpush.android.x.d.a(context, str)) {
                        int iA = cn.jpush.android.x.b.a(str, 0);
                        Logger.d("JPushActionImpl", "message id:" + str + " is in local history ,try cancel notificationID : " + iA);
                        if (cn.jpush.android.x.b.a(context, iA)) {
                            cn.jpush.android.x.b.d(context, iA);
                            cn.jpush.android.helper.d.a(strArrSplit.length == 2 ? strArrSplit[1] : str, 1068L, context);
                        }
                    } else {
                        if (!cn.jpush.android.x.d.a(context, str, null, 1)) {
                            byte bE = e.a().e(context, str);
                            Logger.d("JPushActionImpl", "message id:" + str + " may be ospush channel,try cancel by sdkType: " + ((int) bE));
                            if (bE != -1) {
                                context2 = context;
                                cn.jpush.android.helper.d.a(str, "", bE, 1069L, context2);
                            }
                        } else {
                            context2 = context;
                            Logger.d("JPushActionImpl", "dealCancelNotification , do nothing ");
                        }
                        linkedList.add(str);
                    }
                    context2 = context;
                    linkedList.add(str);
                }
                i++;
                context = context2;
            }
            Context context3 = context;
            cn.jpush.android.q.a.a().a(context3, strOptString);
            cn.jpush.android.x.d.a(context3, linkedList, -1);
        } catch (Throwable th) {
            Logger.w("JPushActionImpl", "dealCancelNotification e:" + th);
        }
    }
}
