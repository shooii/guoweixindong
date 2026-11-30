package cn.jiguang.c;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.NetworkInfo$State;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import cn.jiguang.aj.h;
import cn.jiguang.analytics.page.PushSA;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.au.d;
import cn.jiguang.av.i;
import cn.jiguang.av.n;
import cn.jiguang.av.o;
import cn.jiguang.av.v;
import cn.jiguang.av.w;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.internal.JCoreHelperAction;
import cn.jiguang.v.e;
import cn.jiguang.v.f$a;
import cn.jiguang.v.k;
import cn.jiguang.v.m;
import cn.jiguang.w.f;
import cn.jiguang.y.g;
import cn.jiguang.y.g$a;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.location.AMapLocation;
import com.amap.api.services.district.DistrictSearchQuery;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b extends JCoreHelperAction {
    public static List<Integer> a;
    private static final String[] b;
    private boolean c = false;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add(134);
        a.add(18);
        a.add(13);
        a.add(52);
        a.add(98);
        a.add(7);
        a.add(111);
        a.add(99);
        a.add(104);
        a.add(119);
        a.add(120);
        a.add(121);
        a.add(123);
        a.add(100);
        a.add(76);
        a.add(42);
        a.add(89);
        a.add(90);
        a.add(92);
        a.add(95);
        a.add(102);
        a.add(108);
        a.add(109);
        a.add(111);
        a.add(116);
        a.add(122);
        a.add(73);
        a.add(128);
        a.add(64);
        a.add(25);
        a.add(66);
        a.add(75);
        a.add(76);
        a.add(77);
        a.add(78);
        a.add(83);
        a.add(105);
        a.add(130);
        a.add(131);
        a.add(133);
        b = new String[]{"JDevice", "JWakeCmd", "JWake", "JCommon", "JArp", "JLocation"};
    }

    /* JADX WARN: Code duplicated, block: B:87:0x01a8  */
    private void a(Context context, Intent intent) {
        Method declaredMethod;
        Object objInvoke;
        boolean zBooleanValue;
        Bundle extras;
        f.c("JCoreHelper", "[handleReceiverIntent]:" + intent.getAction());
        cn.jiguang.i.a.a(context, "get_receiver", intent);
        String action = intent.getAction();
        if (action == null) {
            f.i("JCoreHelper", "onReceive empty action");
            return;
        }
        if (action.equals("android.intent.action.USER_PRESENT")) {
            return;
        }
        if (action.equalsIgnoreCase("android.net.conn.CONNECTIVITY_CHANGE")) {
            NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            if (networkInfo == null) {
                f.i("JCoreHelper", "Not found networkInfo");
                return;
            }
            f.c("JCoreHelper", "Connection state changed to - " + networkInfo.toString());
            if (2 == networkInfo.getType() || 3 == networkInfo.getType()) {
                f.c("JCoreHelper", "MMS or SUPL network state change, to do nothing!");
                return;
            }
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                extras2 = new Bundle();
            }
            if (booleanExtra) {
                f.c("JCoreHelper", "No any network is connected");
                extras2.putBoolean("connected", false);
            } else {
                try {
                    if (NetworkInfo$State.CONNECTED == networkInfo.getState()) {
                        f.c("JCoreHelper", "Network is connected.");
                        extras2.putBoolean("connected", true);
                    } else if (NetworkInfo$State.DISCONNECTED == networkInfo.getState()) {
                        f.c("JCoreHelper", "Network is disconnected.");
                        extras2.putBoolean("connected", false);
                    } else {
                        f.c("JCoreHelper", "other network state - " + networkInfo.getState() + ". Do nothing.");
                    }
                } catch (Throwable unused) {
                    extras2.putBoolean("connected", n.a());
                }
            }
            cn.jiguang.a.a.a(context, "tcp_a15", extras2);
            return;
        }
        if (action.equals("android.os.action.DEVICE_IDLE_MODE_CHANGED") || action.equals("android.os.action.POWER_SAVE_MODE_CHANGED")) {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager != null) {
                try {
                    Class<?> cls = Class.forName("android.os.PowerManager");
                    if (action.equals("android.os.action.DEVICE_IDLE_MODE_CHANGED")) {
                        Method declaredMethod2 = cls.getDeclaredMethod("isDeviceIdleMode", null);
                        if (declaredMethod2 != null) {
                            objInvoke = declaredMethod2.invoke(powerManager, null);
                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (!action.equals("android.os.action.POWER_SAVE_MODE_CHANGED") || (declaredMethod = cls.getDeclaredMethod("isPowerSaveMode", null)) == null) {
                        zBooleanValue = true;
                    } else {
                        objInvoke = declaredMethod.invoke(powerManager, null);
                        zBooleanValue = ((Boolean) objInvoke).booleanValue();
                    }
                    if (zBooleanValue) {
                        return;
                    }
                    f.c("JCoreHelper", "doze or powersave mode exit.");
                    cn.jiguang.a.a.a(context, true, 0L);
                    return;
                } catch (Throwable th) {
                    f.l("JCoreHelper", "handle DEVICE_IDLE_MODE_CHANGED or POWER_SAVE_MODE_CHANGED fail:" + th);
                    return;
                }
            }
            return;
        }
        if (!action.equals("noti_open_proxy")) {
            if (cn.jiguang.al.c.e.equals(action)) {
                Bundle extras3 = intent.getExtras();
                if (extras3 != null) {
                    cn.jiguang.al.c.a().b(extras3.getString(JThirdPlatFormInterface.KEY_DATA));
                    return;
                }
                return;
            }
            if (!k.a.equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            k.a(context, extras.getString(JThirdPlatFormInterface.KEY_DATA));
            return;
        }
        if (intent.getBooleanExtra("debug_notification", false)) {
            String stringExtra = intent.getStringExtra("toastText");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            Toast toastMakeText = Toast.makeText(context, stringExtra, 0);
            try {
                View view = toastMakeText.getView();
                if (view instanceof LinearLayout) {
                    View childAt = ((LinearLayout) view).getChildAt(0);
                    if (childAt instanceof TextView) {
                        TextView textView = (TextView) childAt;
                        if (!v.a(stringExtra)) {
                            textView.setText(stringExtra);
                        }
                        textView.setTextSize(13.0f);
                    }
                }
            } catch (Exception unused2) {
            }
            toastMakeText.show();
        }
    }

    private void b(Context context, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("set_country", str);
            bundle.putString("sdk_type", JConstants.SDK_TYPE);
            f.c("JCoreHelper", "setCountry action:" + str + " countrybundle=" + bundle);
            cn.jiguang.a.a.a(context, "tcp_set_country", bundle);
        } catch (Throwable unused) {
        }
    }

    private void c(Context context, String str, Bundle bundle) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bundle", v.a(bundle));
            jSONObject.put("action", str);
            cn.jiguang.ad.b.a().a(context, 2010, 0, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    private static void d(Context context, String str, Bundle bundle) {
        if (bundle != null) {
            try {
                boolean z = bundle.getBoolean("sdk_banned");
                f.c("JCoreHelper", "[handleSdkBannedStatusChanged] sdk banned: " + z);
                if (!z) {
                    d(context, str);
                } else {
                    c(context, str);
                    cn.jiguang.ah.b.a().b(8000);
                }
            } catch (Throwable th) {
                f.i("JCoreHelper", "network change handler error, " + th.getMessage());
            }
        }
    }

    private static void e(Context context, String str, Bundle bundle) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (bundle != null) {
            try {
                f.c("JCoreHelper", "[handleConnectionChanged] connected: " + bundle.getBoolean("connected"));
            } catch (Throwable th) {
                f.i("JCoreHelper", "network change handler error, " + th.getMessage());
                return;
            }
        }
        w.a();
        Intent intent = new Intent();
        intent.setAction("android.net.conn.CONNECTIVITY_CHANGE");
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
            intent.putExtra("networkInfo", activeNetworkInfo);
            f.c("JCoreHelper", "networkInfo, available: " + activeNetworkInfo.isAvailable() + ", type: " + activeNetworkInfo.getType());
        }
        ActionManager.getInstance().handleMessage(context, str, intent);
        boolean z = JConstants.isCallInit.get();
        f.c("JCoreHelper", "networkInfo isCallInit: " + z);
        if (z) {
            cn.jiguang.i.a.a(context, "action_net_changed", bundle);
            cn.jiguang.a.a.a(context, "tcp_a15", bundle);
        }
    }

    @Override // cn.jiguang.internal.JCoreHelperAction
    public Bundle directHandle(Context context, String str, String str2, Bundle bundle) {
        return e.a().b(context, str, str2, bundle);
    }

    @Override // cn.jiguang.internal.JCoreHelperAction
    public Object onCommonMethod(Context context, String str, Object obj) {
        return cn.jiguang.i.a.a(context, str, obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:194:0x0345 A[Catch: all -> 0x008b, TryCatch #2 {all -> 0x008b, blocks: (B:3:0x001b, B:6:0x0029, B:8:0x0033, B:11:0x003b, B:15:0x0086, B:18:0x008e, B:25:0x00ab, B:21:0x0096, B:24:0x009d, B:27:0x00b3, B:28:0x00b8, B:30:0x00c4, B:32:0x00c7, B:34:0x00d0, B:36:0x00dc, B:38:0x00e9, B:39:0x00f2, B:42:0x00fd, B:44:0x0100, B:46:0x0106, B:48:0x0113, B:50:0x0116, B:52:0x011c, B:53:0x0127, B:216:0x03b5, B:55:0x0132, B:57:0x013e, B:58:0x0142, B:60:0x014b, B:70:0x0184, B:72:0x018a, B:74:0x018f, B:76:0x0192, B:78:0x0198, B:80:0x01a5, B:82:0x01a8, B:84:0x01ae, B:86:0x01bb, B:87:0x01c0, B:93:0x01d5, B:95:0x01de, B:97:0x01e1, B:99:0x01e4, B:101:0x01eb, B:103:0x01f0, B:105:0x01f5, B:107:0x01fe, B:109:0x0204, B:112:0x020c, B:114:0x020f, B:116:0x0215, B:117:0x0236, B:120:0x0245, B:122:0x0249, B:124:0x024f, B:126:0x0257, B:127:0x0264, B:129:0x0267, B:132:0x026d, B:134:0x0270, B:136:0x0276, B:137:0x0285, B:141:0x028d, B:143:0x0291, B:145:0x0297, B:147:0x029d, B:148:0x02ad, B:150:0x02b0, B:151:0x02b5, B:153:0x02bc, B:155:0x02c0, B:157:0x02c6, B:159:0x02cc, B:162:0x02db, B:164:0x02de, B:166:0x02e4, B:173:0x02f8, B:168:0x02eb, B:170:0x02ee, B:172:0x02f4, B:175:0x02ff, B:177:0x0302, B:179:0x0308, B:181:0x0311, B:183:0x0314, B:185:0x031a, B:186:0x031e, B:188:0x0325, B:190:0x0328, B:192:0x032e, B:194:0x0345, B:196:0x034e, B:198:0x0352, B:200:0x0358, B:202:0x0360, B:204:0x0368, B:205:0x0385, B:206:0x038e, B:208:0x0399, B:210:0x039d, B:212:0x03a3, B:214:0x03a9, B:215:0x03b0, B:217:0x03ba, B:220:0x03c7, B:222:0x03ca, B:224:0x03d0, B:226:0x03d6, B:234:0x0418, B:237:0x043b, B:447:0x0838, B:238:0x044f, B:240:0x0459, B:241:0x045e, B:228:0x03f4, B:230:0x03fa, B:233:0x0414, B:242:0x0463, B:246:0x046e, B:248:0x0472, B:250:0x0478, B:252:0x047e, B:253:0x0483, B:255:0x048c, B:257:0x0490, B:259:0x0496, B:261:0x049c, B:264:0x04a3, B:266:0x04bf, B:269:0x04c8, B:271:0x04cc, B:274:0x04e3, B:276:0x04e6, B:278:0x04f5, B:280:0x04f9, B:283:0x0546, B:285:0x0549, B:287:0x054f, B:289:0x0557, B:291:0x055b, B:293:0x0561, B:294:0x0564, B:297:0x056f, B:298:0x0574, B:300:0x057d, B:302:0x0585, B:304:0x0589, B:305:0x0592, B:307:0x059a, B:309:0x059e, B:310:0x05a7, B:312:0x05af, B:313:0x05b8, B:316:0x05c0, B:318:0x05c3, B:320:0x05c9, B:321:0x05da, B:324:0x05e4, B:326:0x05e7, B:328:0x05ed, B:329:0x05fe, B:332:0x0608, B:334:0x060b, B:336:0x0611, B:337:0x061e, B:340:0x0628, B:342:0x062b, B:344:0x0631, B:345:0x063e, B:347:0x0645, B:349:0x0649, B:350:0x067a, B:352:0x0687, B:354:0x068e, B:356:0x0692, B:358:0x0698, B:360:0x06b4, B:362:0x06b7, B:363:0x06bc, B:365:0x06c5, B:368:0x06cc, B:370:0x06cf, B:372:0x06d5, B:375:0x06de, B:377:0x06e2, B:379:0x06e8, B:381:0x06ee, B:384:0x06fd, B:386:0x0701, B:388:0x0707, B:390:0x070d, B:392:0x0715, B:394:0x071b, B:396:0x0748, B:398:0x074c, B:399:0x0751, B:401:0x075a, B:403:0x075d, B:405:0x0763, B:407:0x0770, B:409:0x0773, B:411:0x0779, B:413:0x0782, B:415:0x0786, B:417:0x078c, B:419:0x0794, B:421:0x079a, B:422:0x07de, B:426:0x07e7, B:428:0x07ea, B:430:0x07f0, B:432:0x07fe, B:434:0x0801, B:436:0x0807, B:440:0x0818, B:444:0x0820, B:446:0x0828, B:449:0x083f, B:451:0x0842, B:453:0x0848, B:454:0x085c, B:456:0x0863, B:458:0x0867, B:460:0x086d, B:462:0x0871, B:464:0x0875, B:467:0x0880, B:469:0x0883, B:471:0x0889, B:472:0x089c, B:475:0x08a5, B:477:0x08a8, B:479:0x08ae, B:480:0x08c8, B:483:0x08d9, B:484:0x08ea, B:486:0x08f3, B:489:0x08fe, B:491:0x0901, B:493:0x0907, B:495:0x0916, B:498:0x0921, B:500:0x0925, B:502:0x092a, B:504:0x0930, B:507:0x0938, B:511:0x0962, B:513:0x0966, B:515:0x096c, B:517:0x0979, B:519:0x097c, B:523:0x098c, B:525:0x098f, B:527:0x0995, B:529:0x099b, B:533:0x09aa, B:536:0x09bc, B:538:0x09bf, B:540:0x09c5, B:542:0x09cb, B:550:0x09e5, B:545:0x09d6, B:551:0x09eb, B:552:0x09f0, B:553:0x09f5, B:555:0x09fa, B:557:0x09ff, B:559:0x0a04, B:561:0x0a09, B:563:0x0a0e, B:564:0x0a13, B:565:0x0a18, B:566:0x0a1c, B:69:0x0173, B:62:0x0158, B:64:0x0162, B:66:0x0168), top: B:576:0x001b, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x03f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:228:0x03f4 A[Catch: all -> 0x008b, TryCatch #2 {all -> 0x008b, blocks: (B:3:0x001b, B:6:0x0029, B:8:0x0033, B:11:0x003b, B:15:0x0086, B:18:0x008e, B:25:0x00ab, B:21:0x0096, B:24:0x009d, B:27:0x00b3, B:28:0x00b8, B:30:0x00c4, B:32:0x00c7, B:34:0x00d0, B:36:0x00dc, B:38:0x00e9, B:39:0x00f2, B:42:0x00fd, B:44:0x0100, B:46:0x0106, B:48:0x0113, B:50:0x0116, B:52:0x011c, B:53:0x0127, B:216:0x03b5, B:55:0x0132, B:57:0x013e, B:58:0x0142, B:60:0x014b, B:70:0x0184, B:72:0x018a, B:74:0x018f, B:76:0x0192, B:78:0x0198, B:80:0x01a5, B:82:0x01a8, B:84:0x01ae, B:86:0x01bb, B:87:0x01c0, B:93:0x01d5, B:95:0x01de, B:97:0x01e1, B:99:0x01e4, B:101:0x01eb, B:103:0x01f0, B:105:0x01f5, B:107:0x01fe, B:109:0x0204, B:112:0x020c, B:114:0x020f, B:116:0x0215, B:117:0x0236, B:120:0x0245, B:122:0x0249, B:124:0x024f, B:126:0x0257, B:127:0x0264, B:129:0x0267, B:132:0x026d, B:134:0x0270, B:136:0x0276, B:137:0x0285, B:141:0x028d, B:143:0x0291, B:145:0x0297, B:147:0x029d, B:148:0x02ad, B:150:0x02b0, B:151:0x02b5, B:153:0x02bc, B:155:0x02c0, B:157:0x02c6, B:159:0x02cc, B:162:0x02db, B:164:0x02de, B:166:0x02e4, B:173:0x02f8, B:168:0x02eb, B:170:0x02ee, B:172:0x02f4, B:175:0x02ff, B:177:0x0302, B:179:0x0308, B:181:0x0311, B:183:0x0314, B:185:0x031a, B:186:0x031e, B:188:0x0325, B:190:0x0328, B:192:0x032e, B:194:0x0345, B:196:0x034e, B:198:0x0352, B:200:0x0358, B:202:0x0360, B:204:0x0368, B:205:0x0385, B:206:0x038e, B:208:0x0399, B:210:0x039d, B:212:0x03a3, B:214:0x03a9, B:215:0x03b0, B:217:0x03ba, B:220:0x03c7, B:222:0x03ca, B:224:0x03d0, B:226:0x03d6, B:234:0x0418, B:237:0x043b, B:447:0x0838, B:238:0x044f, B:240:0x0459, B:241:0x045e, B:228:0x03f4, B:230:0x03fa, B:233:0x0414, B:242:0x0463, B:246:0x046e, B:248:0x0472, B:250:0x0478, B:252:0x047e, B:253:0x0483, B:255:0x048c, B:257:0x0490, B:259:0x0496, B:261:0x049c, B:264:0x04a3, B:266:0x04bf, B:269:0x04c8, B:271:0x04cc, B:274:0x04e3, B:276:0x04e6, B:278:0x04f5, B:280:0x04f9, B:283:0x0546, B:285:0x0549, B:287:0x054f, B:289:0x0557, B:291:0x055b, B:293:0x0561, B:294:0x0564, B:297:0x056f, B:298:0x0574, B:300:0x057d, B:302:0x0585, B:304:0x0589, B:305:0x0592, B:307:0x059a, B:309:0x059e, B:310:0x05a7, B:312:0x05af, B:313:0x05b8, B:316:0x05c0, B:318:0x05c3, B:320:0x05c9, B:321:0x05da, B:324:0x05e4, B:326:0x05e7, B:328:0x05ed, B:329:0x05fe, B:332:0x0608, B:334:0x060b, B:336:0x0611, B:337:0x061e, B:340:0x0628, B:342:0x062b, B:344:0x0631, B:345:0x063e, B:347:0x0645, B:349:0x0649, B:350:0x067a, B:352:0x0687, B:354:0x068e, B:356:0x0692, B:358:0x0698, B:360:0x06b4, B:362:0x06b7, B:363:0x06bc, B:365:0x06c5, B:368:0x06cc, B:370:0x06cf, B:372:0x06d5, B:375:0x06de, B:377:0x06e2, B:379:0x06e8, B:381:0x06ee, B:384:0x06fd, B:386:0x0701, B:388:0x0707, B:390:0x070d, B:392:0x0715, B:394:0x071b, B:396:0x0748, B:398:0x074c, B:399:0x0751, B:401:0x075a, B:403:0x075d, B:405:0x0763, B:407:0x0770, B:409:0x0773, B:411:0x0779, B:413:0x0782, B:415:0x0786, B:417:0x078c, B:419:0x0794, B:421:0x079a, B:422:0x07de, B:426:0x07e7, B:428:0x07ea, B:430:0x07f0, B:432:0x07fe, B:434:0x0801, B:436:0x0807, B:440:0x0818, B:444:0x0820, B:446:0x0828, B:449:0x083f, B:451:0x0842, B:453:0x0848, B:454:0x085c, B:456:0x0863, B:458:0x0867, B:460:0x086d, B:462:0x0871, B:464:0x0875, B:467:0x0880, B:469:0x0883, B:471:0x0889, B:472:0x089c, B:475:0x08a5, B:477:0x08a8, B:479:0x08ae, B:480:0x08c8, B:483:0x08d9, B:484:0x08ea, B:486:0x08f3, B:489:0x08fe, B:491:0x0901, B:493:0x0907, B:495:0x0916, B:498:0x0921, B:500:0x0925, B:502:0x092a, B:504:0x0930, B:507:0x0938, B:511:0x0962, B:513:0x0966, B:515:0x096c, B:517:0x0979, B:519:0x097c, B:523:0x098c, B:525:0x098f, B:527:0x0995, B:529:0x099b, B:533:0x09aa, B:536:0x09bc, B:538:0x09bf, B:540:0x09c5, B:542:0x09cb, B:550:0x09e5, B:545:0x09d6, B:551:0x09eb, B:552:0x09f0, B:553:0x09f5, B:555:0x09fa, B:557:0x09ff, B:559:0x0a04, B:561:0x0a09, B:563:0x0a0e, B:564:0x0a13, B:565:0x0a18, B:566:0x0a1c, B:69:0x0173, B:62:0x0158, B:64:0x0162, B:66:0x0168), top: B:576:0x001b, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x03fa A[Catch: all -> 0x008b, TryCatch #2 {all -> 0x008b, blocks: (B:3:0x001b, B:6:0x0029, B:8:0x0033, B:11:0x003b, B:15:0x0086, B:18:0x008e, B:25:0x00ab, B:21:0x0096, B:24:0x009d, B:27:0x00b3, B:28:0x00b8, B:30:0x00c4, B:32:0x00c7, B:34:0x00d0, B:36:0x00dc, B:38:0x00e9, B:39:0x00f2, B:42:0x00fd, B:44:0x0100, B:46:0x0106, B:48:0x0113, B:50:0x0116, B:52:0x011c, B:53:0x0127, B:216:0x03b5, B:55:0x0132, B:57:0x013e, B:58:0x0142, B:60:0x014b, B:70:0x0184, B:72:0x018a, B:74:0x018f, B:76:0x0192, B:78:0x0198, B:80:0x01a5, B:82:0x01a8, B:84:0x01ae, B:86:0x01bb, B:87:0x01c0, B:93:0x01d5, B:95:0x01de, B:97:0x01e1, B:99:0x01e4, B:101:0x01eb, B:103:0x01f0, B:105:0x01f5, B:107:0x01fe, B:109:0x0204, B:112:0x020c, B:114:0x020f, B:116:0x0215, B:117:0x0236, B:120:0x0245, B:122:0x0249, B:124:0x024f, B:126:0x0257, B:127:0x0264, B:129:0x0267, B:132:0x026d, B:134:0x0270, B:136:0x0276, B:137:0x0285, B:141:0x028d, B:143:0x0291, B:145:0x0297, B:147:0x029d, B:148:0x02ad, B:150:0x02b0, B:151:0x02b5, B:153:0x02bc, B:155:0x02c0, B:157:0x02c6, B:159:0x02cc, B:162:0x02db, B:164:0x02de, B:166:0x02e4, B:173:0x02f8, B:168:0x02eb, B:170:0x02ee, B:172:0x02f4, B:175:0x02ff, B:177:0x0302, B:179:0x0308, B:181:0x0311, B:183:0x0314, B:185:0x031a, B:186:0x031e, B:188:0x0325, B:190:0x0328, B:192:0x032e, B:194:0x0345, B:196:0x034e, B:198:0x0352, B:200:0x0358, B:202:0x0360, B:204:0x0368, B:205:0x0385, B:206:0x038e, B:208:0x0399, B:210:0x039d, B:212:0x03a3, B:214:0x03a9, B:215:0x03b0, B:217:0x03ba, B:220:0x03c7, B:222:0x03ca, B:224:0x03d0, B:226:0x03d6, B:234:0x0418, B:237:0x043b, B:447:0x0838, B:238:0x044f, B:240:0x0459, B:241:0x045e, B:228:0x03f4, B:230:0x03fa, B:233:0x0414, B:242:0x0463, B:246:0x046e, B:248:0x0472, B:250:0x0478, B:252:0x047e, B:253:0x0483, B:255:0x048c, B:257:0x0490, B:259:0x0496, B:261:0x049c, B:264:0x04a3, B:266:0x04bf, B:269:0x04c8, B:271:0x04cc, B:274:0x04e3, B:276:0x04e6, B:278:0x04f5, B:280:0x04f9, B:283:0x0546, B:285:0x0549, B:287:0x054f, B:289:0x0557, B:291:0x055b, B:293:0x0561, B:294:0x0564, B:297:0x056f, B:298:0x0574, B:300:0x057d, B:302:0x0585, B:304:0x0589, B:305:0x0592, B:307:0x059a, B:309:0x059e, B:310:0x05a7, B:312:0x05af, B:313:0x05b8, B:316:0x05c0, B:318:0x05c3, B:320:0x05c9, B:321:0x05da, B:324:0x05e4, B:326:0x05e7, B:328:0x05ed, B:329:0x05fe, B:332:0x0608, B:334:0x060b, B:336:0x0611, B:337:0x061e, B:340:0x0628, B:342:0x062b, B:344:0x0631, B:345:0x063e, B:347:0x0645, B:349:0x0649, B:350:0x067a, B:352:0x0687, B:354:0x068e, B:356:0x0692, B:358:0x0698, B:360:0x06b4, B:362:0x06b7, B:363:0x06bc, B:365:0x06c5, B:368:0x06cc, B:370:0x06cf, B:372:0x06d5, B:375:0x06de, B:377:0x06e2, B:379:0x06e8, B:381:0x06ee, B:384:0x06fd, B:386:0x0701, B:388:0x0707, B:390:0x070d, B:392:0x0715, B:394:0x071b, B:396:0x0748, B:398:0x074c, B:399:0x0751, B:401:0x075a, B:403:0x075d, B:405:0x0763, B:407:0x0770, B:409:0x0773, B:411:0x0779, B:413:0x0782, B:415:0x0786, B:417:0x078c, B:419:0x0794, B:421:0x079a, B:422:0x07de, B:426:0x07e7, B:428:0x07ea, B:430:0x07f0, B:432:0x07fe, B:434:0x0801, B:436:0x0807, B:440:0x0818, B:444:0x0820, B:446:0x0828, B:449:0x083f, B:451:0x0842, B:453:0x0848, B:454:0x085c, B:456:0x0863, B:458:0x0867, B:460:0x086d, B:462:0x0871, B:464:0x0875, B:467:0x0880, B:469:0x0883, B:471:0x0889, B:472:0x089c, B:475:0x08a5, B:477:0x08a8, B:479:0x08ae, B:480:0x08c8, B:483:0x08d9, B:484:0x08ea, B:486:0x08f3, B:489:0x08fe, B:491:0x0901, B:493:0x0907, B:495:0x0916, B:498:0x0921, B:500:0x0925, B:502:0x092a, B:504:0x0930, B:507:0x0938, B:511:0x0962, B:513:0x0966, B:515:0x096c, B:517:0x0979, B:519:0x097c, B:523:0x098c, B:525:0x098f, B:527:0x0995, B:529:0x099b, B:533:0x09aa, B:536:0x09bc, B:538:0x09bf, B:540:0x09c5, B:542:0x09cb, B:550:0x09e5, B:545:0x09d6, B:551:0x09eb, B:552:0x09f0, B:553:0x09f5, B:555:0x09fa, B:557:0x09ff, B:559:0x0a04, B:561:0x0a09, B:563:0x0a0e, B:564:0x0a13, B:565:0x0a18, B:566:0x0a1c, B:69:0x0173, B:62:0x0158, B:64:0x0162, B:66:0x0168), top: B:576:0x001b, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x0413  */
    /* JADX WARN: Code duplicated, block: B:506:0x0936  */
    /* JADX WARN: Code duplicated, block: B:648:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:230:0x03fa, please report this as an issue */
    @Override // cn.jiguang.internal.JCoreHelperAction
    public Object onEvent(Context context, String str, int i, String str2, Bundle bundle, Object... objArr) {
        String str3;
        Runnable runnable;
        Object obj;
        String str4;
        Throwable th;
        Bundle bundle2;
        String str5;
        Object obj2;
        Bundle bundle3;
        Runnable b_1;
        Object obj3;
        boolean zBooleanValue;
        Runnable runnable2;
        String str6;
        String str7;
        try {
            cn.jiguang.al.a.a(context, bundle);
            if (f$a.a().a(bundle)) {
                return null;
            }
            Context contextA = cn.jiguang.av.c.a(context);
            Boolean boolA = a(i);
            if (boolA != null && !boolA.booleanValue()) {
                cn.jiguang.as.b.a().a(str, i, str2, bundle, objArr);
                boolean zBooleanValue2 = false;
                try {
                    switch (i) {
                        case 0:
                            c(contextA, str);
                            return null;
                        case 1:
                            d(contextA, str);
                            return null;
                        case 2:
                            b(contextA, str2, bundle);
                            return null;
                        case 3:
                            a(contextA, str, str2, bundle);
                            return null;
                        case 4:
                            return cn.jiguang.d.a.b(contextA);
                        case 5:
                            return cn.jiguang.d.a.d(contextA);
                        case 6:
                            return cn.jiguang.d.a.h(contextA);
                        case 7:
                            return cn.jiguang.d.a.e(contextA);
                        case 8:
                            return cn.jiguang.d.a.i(contextA);
                        case 9:
                            a(contextA, str2);
                            return null;
                        case 10:
                            a(contextA, str2, bundle);
                            return null;
                        case 11:
                            str3 = "MAJOR_TASK";
                            String str8 = "SCHEDULE_TASK";
                            if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Runnable)) {
                                return null;
                            }
                            if (TextUtils.isEmpty(str) || !str.toLowerCase().equals("jpush")) {
                                if (!Arrays.asList(b).contains(str2)) {
                                    str8 = str2;
                                }
                                str3 = str8;
                            }
                            runnable = (Runnable) objArr[0];
                            d.a(str3, runnable);
                            return null;
                        case 12:
                            if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Runnable)) {
                                return null;
                            }
                            d.a((TextUtils.isEmpty(str) || !str.toLowerCase().equals("jpush")) ? "NORMAL_TASK" : "MAJOR_TASK", (Runnable) objArr[0]);
                            return null;
                        case 13:
                        case 32:
                        case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
                        case 44:
                        case 45:
                        case 47:
                        case 57:
                        case 87:
                        case 100:
                        case 104:
                        case 113:
                        case 114:
                        default:
                            return null;
                        case 14:
                            if (objArr != null && objArr.length > 0) {
                                g.a(contextA, str, objArr[0]);
                                return null;
                            }
                            obj = null;
                            g.a(contextA, str, obj);
                            return null;
                        case 15:
                            if (objArr == null || objArr.length <= 1) {
                                return null;
                            }
                            Object obj4 = objArr[1];
                            if (!(obj4 instanceof ReportCallBack)) {
                                return null;
                            }
                            g.a(contextA, (JSONObject) objArr[0], (ReportCallBack) obj4);
                            return null;
                        case 16:
                            str4 = "tcp_a3";
                            a(contextA, str, bundle, str4);
                            return null;
                        case 17:
                            str4 = "tcp_a5";
                            a(contextA, str, bundle, str4);
                            return null;
                        case 18:
                            if (objArr == null || objArr.length <= 2) {
                                return null;
                            }
                            if (objArr.length > 3) {
                                Object obj5 = objArr[3];
                                if (obj5 instanceof Throwable) {
                                    th = (Throwable) obj5;
                                } else {
                                    th = null;
                                }
                            } else {
                                th = null;
                            }
                            a(str, str2, ((Boolean) objArr[1]).booleanValue(), ((Integer) objArr[0]).intValue(), (String) objArr[2], th);
                            return null;
                        case 19:
                            if (objArr != null && objArr.length > 0) {
                                Object obj6 = objArr[0];
                                if (obj6 instanceof Long) {
                                    return Long.valueOf(cn.jiguang.d.b.a(contextA, ((Long) obj6).longValue()));
                                }
                            }
                            return Long.valueOf(cn.jiguang.d.b.b(contextA));
                        case 20:
                            return Long.valueOf(cn.jiguang.d.a.f(contextA));
                        case JSONToken.SET /* 21 */:
                            return Boolean.valueOf(cn.jiguang.d.b.a(contextA));
                        case JSONToken.TREE_SET /* 22 */:
                            cn.jiguang.e.b.a(contextA, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aa().a(str2)});
                            return null;
                        case JSONToken.UNDEFINED /* 23 */:
                            JConstants.testCountry = str2;
                            Bundle bundle4 = new Bundle();
                            bundle4.putString(DistrictSearchQuery.KEYWORDS_COUNTRY, str2);
                            a(contextA, JConstants.SDK_TYPE, DistrictSearchQuery.KEYWORDS_COUNTRY, bundle4);
                            return null;
                        case JSONToken.SEMI /* 24 */:
                            if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Integer)) {
                                return null;
                            }
                            new Bundle().putInt("cmd", ((Integer) objArr[0]).intValue());
                            a(contextA, JConstants.SDK_TYPE, "old_cmd", (Bundle) null);
                            return null;
                        case JSONToken.DOT /* 25 */:
                            return Integer.valueOf(cn.jiguang.a.a.d);
                        case JSONToken.HEX /* 26 */:
                            if (objArr != null && objArr.length > 1) {
                                Object obj7 = objArr[0];
                                if ((obj7 instanceof JSONObject) && ((obj2 = objArr[1]) == null || (obj2 instanceof String))) {
                                    return cn.jiguang.d.a.a(contextA, (JSONObject) obj7, (String) obj2);
                                }
                            }
                            if (objArr != null || objArr.length <= 0 || !(objArr[0] instanceof Boolean)) {
                                return null;
                            }
                            bundle2 = new Bundle();
                            bundle2.putBoolean("enable", ((Boolean) objArr[0]).booleanValue());
                            str5 = "lbsenable";
                            a(contextA, JConstants.SDK_TYPE, str5, bundle2);
                            return null;
                        case 27:
                            return objArr != null ? null : null;
                        case 28:
                            if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Long)) {
                                return null;
                            }
                            bundle2 = new Bundle();
                            bundle2.putLong("forenry", ((Long) objArr[0]).longValue());
                            str5 = "lbsforenry";
                            a(contextA, JConstants.SDK_TYPE, str5, bundle2);
                            return null;
                        case 29:
                            if (objArr == null) {
                                return null;
                            }
                            if (!(objArr.length > 0) || !(objArr[0] instanceof Integer)) {
                                return null;
                            }
                            bundle3 = new Bundle();
                            bundle3.putInt("scence", ((Integer) objArr[0]).intValue());
                            a(contextA, JConstants.SDK_TYPE, "notification_state", bundle3);
                            return null;
                        case 30:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj8 = objArr[0];
                            if (obj8 instanceof Integer) {
                                return a(contextA, ((Integer) obj8).intValue(), bundle);
                            }
                            return null;
                        case 31:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj9 = objArr[0];
                            if (!(obj9 instanceof Intent)) {
                                return null;
                            }
                            d.a("MAJOR_TASK", new b$b(this, contextA, (Intent) obj9, str));
                            return null;
                        case 34:
                            return cn.jiguang.d.a.j(contextA);
                        case 35:
                            if (objArr == null || objArr.length <= 2 || !(objArr[0] instanceof Long) || !(objArr[1] instanceof String) || !(objArr[2] instanceof String)) {
                                return null;
                            }
                            cn.jiguang.e.a<Long> aVarM = cn.jiguang.e.a.M();
                            Long l = (Long) objArr[0];
                            l.longValue();
                            cn.jiguang.e.b.b(contextA, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{aVarM.a(l), cn.jiguang.e.a.P().a((String) objArr[1]), cn.jiguang.e.a.N().a((String) objArr[2]), cn.jiguang.e.a.O().a(Long.valueOf(System.currentTimeMillis()))});
                            return null;
                        case 36:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj10 = objArr[0];
                            if (!(obj10 instanceof String)) {
                                return null;
                            }
                            cn.jiguang.av.g.a(contextA, (String) obj10);
                            return null;
                        case 37:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj11 = objArr[0];
                            if (!(obj11 instanceof Long)) {
                                return null;
                            }
                            cn.jiguang.d.b.b(contextA, ((Long) obj11).longValue());
                            return null;
                        case 38:
                            cn.jiguang.e.b.a(contextA, "cn.jiguang.sdk.user.profile");
                            return null;
                        case 39:
                            g.a(contextA, objArr != null ? objArr[0] : null);
                            return null;
                        case 40:
                            if (objArr == null || objArr.length <= 1) {
                                return null;
                            }
                            Object obj12 = objArr[0];
                            if (!(obj12 instanceof Boolean) || !(objArr[1] instanceof Long) || !(objArr[2] instanceof Long) || !(objArr[3] instanceof Integer)) {
                                return null;
                            }
                            cn.jiguang.a.a.a(contextA, ((Boolean) obj12).booleanValue(), ((Long) objArr[1]).longValue(), ((Long) objArr[2]).longValue(), ((Integer) objArr[3]).intValue(), true);
                            return null;
                        case 41:
                            if (objArr == null || objArr.length <= 1) {
                                return null;
                            }
                            Object obj13 = objArr[0];
                            if (!(obj13 instanceof String)) {
                                return null;
                            }
                            Object obj14 = objArr[1];
                            if (obj14 instanceof JSONObject) {
                                return Boolean.valueOf(i.a((String) obj13, (JSONObject) obj14));
                            }
                            return null;
                        case 42:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj15 = objArr[0];
                            if (obj15 instanceof String) {
                                return i.a((String) obj15);
                            }
                            return null;
                        case 43:
                            return cn.jiguang.d.a.b();
                        case 46:
                            return Integer.valueOf(cn.jiguang.d.a.k(contextA));
                        case 48:
                            cn.jiguang.y.e.a(contextA);
                            return null;
                        case 49:
                            return Boolean.TRUE;
                        case 50:
                            str4 = "tcp_a4";
                            a(contextA, str, bundle, str4);
                            return null;
                        case 51:
                            if (objArr == null || objArr.length != 1 || !(objArr[0] instanceof Integer)) {
                                return null;
                            }
                            cn.jiguang.e.a<Integer> aVarR = cn.jiguang.e.a.R();
                            Integer num = (Integer) objArr[0];
                            num.intValue();
                            cn.jiguang.e.b.a(contextA, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{aVarR.a(num)});
                            return null;
                        case 52:
                            a(bundle);
                            return null;
                        case 53:
                            return Boolean.valueOf(cn.jiguang.v.c.a().a(contextA));
                        case 54:
                            if (objArr == null || objArr.length <= 2) {
                                return null;
                            }
                            String str9 = (String) objArr[0];
                            int iIntValue = ((Integer) objArr[1]).intValue();
                            int iIntValue2 = ((Integer) objArr[2]).intValue();
                            Bundle bundle5 = new Bundle();
                            bundle5.putString("name", str9);
                            bundle5.putInt("custom", iIntValue);
                            bundle5.putInt("dynamic", iIntValue2);
                            cn.jiguang.i.a.a(contextA, "set_sdktype_info", bundle5);
                            return null;
                        case 55:
                            a(contextA, bundle);
                            return null;
                        case 56:
                            if ("resume".equals(str2)) {
                                if (!JConstants.isInstrumentationHookFailed) {
                                    return null;
                                }
                                PushSA.getInstance().onResume(contextA);
                                return null;
                            }
                            if ("pause".equals(str2)) {
                                if (!JConstants.isInstrumentationHookFailed) {
                                    return null;
                                }
                                PushSA.getInstance().onPause(contextA);
                                return null;
                            }
                            if ("kill".equals(str2)) {
                                PushSA.getInstance().onKillProcess(contextA);
                                return null;
                            }
                            if ("enable".equals(str2)) {
                                if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Boolean)) {
                                    return null;
                                }
                                PushSA.getInstance().setStatEnable(((Boolean) objArr[0]).booleanValue());
                                return null;
                            }
                            if ("s_timeout".equals(str2)) {
                                if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Long)) {
                                    return null;
                                }
                                PushSA.getInstance().setInterval(((Long) objArr[0]).longValue());
                                return null;
                            }
                            if ("f_resume".equals(str2)) {
                                if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof String)) {
                                    return null;
                                }
                                PushSA.getInstance().onFragmentResume(contextA, (String) objArr[0]);
                                return null;
                            }
                            if (!"f_pause".equals(str2) || objArr == null || objArr.length <= 0 || !(objArr[0] instanceof String)) {
                                return null;
                            }
                            PushSA.getInstance().onFragmentPause(contextA, (String) objArr[0]);
                            return null;
                        case 58:
                            return Boolean.valueOf(cn.jiguang.d.a.l(contextA));
                        case 59:
                            str4 = "tcp_a20";
                            a(contextA, str, bundle, str4);
                            return null;
                        case 60:
                            String str10 = "unknown msg";
                            if (objArr != null && objArr.length > 0) {
                                Object obj16 = objArr[0];
                                if (obj16 instanceof Boolean) {
                                    zBooleanValue2 = ((Boolean) obj16).booleanValue();
                                }
                            }
                            if (objArr != null && objArr.length > 1) {
                                Object obj17 = objArr[1];
                                if (obj17 instanceof String) {
                                    str10 = (String) obj17;
                                }
                            }
                            return Boolean.valueOf(JConstants.isAndroidQ(contextA, zBooleanValue2, str10));
                        case 61:
                            if (objArr == null || objArr.length <= 7) {
                                return null;
                            }
                            int iIntValue3 = ((Integer) objArr[0]).intValue();
                            JSONObject jSONObject = (JSONObject) objArr[1];
                            ((Integer) objArr[3]).getClass();
                            File file = (File) objArr[4];
                            Set set = (Set) objArr[5];
                            g.a(contextA, iIntValue3, jSONObject, g$a.a(contextA, jSONObject.toString(), set, true), file, set, (ReportCallBack) objArr[6], (String) objArr[7]);
                            return null;
                        case 62:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            e.a().a(contextA, (String) objArr[0], str2, bundle);
                            return null;
                        case 63:
                            if (objArr == null || objArr.length <= 1) {
                                return null;
                            }
                            return e.a().a(contextA, (String) objArr[0], str2, bundle, (String) objArr[1]);
                        case 64:
                            if (objArr == null || objArr.length != 1 || !(objArr[0] instanceof Integer)) {
                                return null;
                            }
                            if (!cn.jiguang.av.b.c(contextA)) {
                                f.c("JCoreHelper", "user had close dynamic");
                                return null;
                            }
                            try {
                                FutureTask futureTask = new FutureTask(new b$a(contextA, (Integer) objArr[0]));
                                d.a("GET_ON_EVENT_TASK", futureTask);
                                return futureTask.get(2L, TimeUnit.SECONDS);
                            } catch (TimeoutException unused) {
                                f.c("JCoreHelper", "get plugin path timeout");
                                return null;
                            }
                        case 65:
                            if (objArr == null || objArr.length != 1 || !(objArr[0] instanceof Integer)) {
                                return null;
                            }
                            if (!cn.jiguang.av.b.c(contextA)) {
                                f.i("JCoreHelper", "user had close dynamic load");
                                return null;
                            }
                            b_1 = new b$1(this, objArr);
                            d.a("FUTURE_TASK", b_1);
                            return null;
                        case 66:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            int i2 = JConstants.SDK_VERSION_INT;
                            if (i2 >= 250) {
                                if (i2 >= 250) {
                                    obj3 = objArr[0];
                                    if (obj3 instanceof Integer) {
                                        int iIntValue4 = ((Integer) obj3).intValue();
                                        f.c("JCoreHelper", "new change fore:" + iIntValue4);
                                        if (iIntValue4 != 0) {
                                        }
                                        a(contextA, zBooleanValue2, iIntValue4);
                                        zBooleanValue = zBooleanValue2;
                                    }
                                }
                                f.c("JCoreHelper", "unkown change fore");
                                return null;
                            }
                            Object obj18 = objArr[0];
                            if (!(obj18 instanceof Boolean)) {
                                if (i2 >= 250) {
                                    obj3 = objArr[0];
                                    if (obj3 instanceof Integer) {
                                        int iIntValue5 = ((Integer) obj3).intValue();
                                        f.c("JCoreHelper", "new change fore:" + iIntValue5);
                                        zBooleanValue2 = iIntValue5 != 0;
                                        a(contextA, zBooleanValue2, iIntValue5);
                                        zBooleanValue = zBooleanValue2;
                                    }
                                }
                                f.c("JCoreHelper", "unkown change fore");
                                return null;
                            }
                            zBooleanValue = ((Boolean) obj18).booleanValue();
                            f.c("JCoreHelper", "old change fore:" + zBooleanValue);
                            a(contextA, zBooleanValue, -1);
                            boolean z = JConstants.isCallInit.get();
                            f.c("JCoreHelper", "changeForegroudStat isCallInit=" + z + "foreground=" + zBooleanValue);
                            if (!z) {
                                return null;
                            }
                            if (zBooleanValue) {
                                cn.jiguang.a.a.a(contextA, true, 0L);
                                bundle3 = new Bundle();
                                bundle3.putInt("scence", 1);
                                a(contextA, JConstants.SDK_TYPE, "notification_state", bundle3);
                                return null;
                            }
                            if (!cn.jiguang.ad.g.a().d()) {
                                return null;
                            }
                            obj = null;
                            g.a(contextA, (Object) null);
                            g.a(contextA, str, obj);
                            return null;
                        case 67:
                        case 68:
                        case 91:
                        case 94:
                            return cn.jiguang.v.g.a().a(i);
                        case 69:
                            if (objArr == null || objArr.length != 1 || !(objArr[0] instanceof Integer)) {
                                return null;
                            }
                            if (!cn.jiguang.av.b.c(contextA)) {
                                f.i("JCoreHelper", "user had close dynamic load");
                                return null;
                            }
                            b_1 = new b$2(this, objArr);
                            d.a("FUTURE_TASK", b_1);
                            return null;
                        case 70:
                            cn.jiguang.b.a.a().a(contextA);
                            return null;
                        case 71:
                            cn.jiguang.b.a.a().b(contextA);
                            return null;
                        case 72:
                            if (objArr == null || objArr.length != 4) {
                                return null;
                            }
                            Object obj19 = objArr[0];
                            if (!(obj19 instanceof String)) {
                                return null;
                            }
                            Object obj20 = objArr[1];
                            if (!(obj20 instanceof Integer) || !(objArr[2] instanceof Integer)) {
                                return null;
                            }
                            a(contextA, (String) obj19, ((Integer) obj20).intValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue());
                            return null;
                        case 73:
                            if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Boolean)) {
                                Bundle bundle6 = new Bundle();
                                bundle6.putBoolean("enable", ((Boolean) objArr[0]).booleanValue());
                                a(contextA, JConstants.SDK_TYPE, "set_wake_enable", bundle6);
                            }
                            if (bundle != null) {
                                return null;
                            }
                            cn.jiguang.i.a.a(contextA, "waked", bundle);
                            return null;
                        case 74:
                            if (bundle != null) {
                                return null;
                            }
                            cn.jiguang.i.a.a(contextA, "waked", bundle);
                            return null;
                        case 75:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj21 = objArr[0];
                            if (!(obj21 instanceof Runnable)) {
                                return null;
                            }
                            runnable = (Runnable) obj21;
                            str3 = "MAJOR_TASK";
                            d.a(str3, runnable);
                            return null;
                        case 76:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj22 = objArr[0];
                            if (!(obj22 instanceof Runnable)) {
                                return null;
                            }
                            d.a("FUTURE_TASK", (Runnable) obj22);
                            return null;
                        case 77:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj23 = objArr[0];
                            if (!(obj23 instanceof Runnable)) {
                                return null;
                            }
                            runnable2 = (Runnable) obj23;
                            str6 = "NORMAL_TASK";
                            d.a(str6, runnable2);
                            return null;
                        case 78:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj24 = objArr[0];
                            if (!(obj24 instanceof Runnable)) {
                                return null;
                            }
                            runnable2 = (Runnable) obj24;
                            str6 = "SCHEDULE_TASK";
                            d.a(str6, runnable2);
                            return null;
                        case 79:
                            if (objArr == null || objArr.length <= 1) {
                                return null;
                            }
                            Object obj25 = objArr[0];
                            if (!(obj25 instanceof String)) {
                                return null;
                            }
                            Object obj26 = objArr[1];
                            if (obj26 instanceof String) {
                                return Boolean.valueOf(i.b((String) obj25, (String) obj26));
                            }
                            return null;
                        case 80:
                            e(contextA, str, bundle);
                            return null;
                        case 81:
                            d(contextA, str, bundle);
                            return null;
                        case 82:
                            return Boolean.FALSE;
                        case 83:
                            if (objArr == null || objArr.length <= 1) {
                                return null;
                            }
                            Object obj27 = objArr[0];
                            if (!(obj27 instanceof Runnable)) {
                                return null;
                            }
                            Object obj28 = objArr[1];
                            if (!(obj28 instanceof Integer)) {
                                return null;
                            }
                            d.a("DELAY_TASK", (Runnable) obj27, ((Integer) obj28).intValue());
                            return null;
                        case 84:
                        case 85:
                            return "";
                        case 86:
                            return cn.jiguang.v.b.a(contextA);
                        case 88:
                            if (objArr == null || objArr.length <= 0 || JConstants.SDK_VERSION_INT <= 284) {
                                return null;
                            }
                            cn.jiguang.ad.b.a().a(contextA, 20002, 0, (String) objArr[0]);
                            return null;
                        case 89:
                        case 90:
                            c(contextA, str2, bundle);
                            return null;
                        case 92:
                            return cn.jiguang.a.a.c;
                        case 93:
                            if (objArr == null || objArr.length < 2) {
                                return null;
                            }
                            Object obj29 = objArr[0];
                            if (!(obj29 instanceof Thread)) {
                                return null;
                            }
                            Object obj30 = objArr[1];
                            if (!(obj30 instanceof Throwable)) {
                                return null;
                            }
                            h.a().a((Thread) obj29, (Throwable) obj30);
                            return null;
                        case 95:
                            return Boolean.valueOf(cn.jiguang.av.a.a().m(contextA));
                        case 96:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj31 = objArr[0];
                            if (!(obj31 instanceof Boolean)) {
                                return null;
                            }
                            boolean zBooleanValue3 = ((Boolean) obj31).booleanValue();
                            f.d("JCoreHelper", "saveAuth：" + zBooleanValue3);
                            cn.jiguang.av.b.a(zBooleanValue3, true);
                            a(contextA, zBooleanValue3);
                            cn.jiguang.f.b.c(zBooleanValue3);
                            return null;
                        case 97:
                            List<String> listA = cn.jiguang.f.b.A();
                            return listA == null ? new ArrayList() : listA;
                        case 98:
                            return Boolean.valueOf(cn.jiguang.av.b.a());
                        case 99:
                            return a(contextA, objArr);
                        case 101:
                            return cn.jiguang.av.d.a(contextA);
                        case 102:
                            return Integer.valueOf(cn.jiguang.av.g.a);
                        case 103:
                            if (objArr != null && objArr.length > 0) {
                                Object obj32 = objArr[0];
                            }
                            return "";
                        case 105:
                            a(contextA, JConstants.SDK_TYPE, "open_log", bundle);
                            return null;
                        case 106:
                            if (bundle == null) {
                                return null;
                            }
                            bundle.putString("save_exception_data", str2);
                            a(contextA, JConstants.SDK_TYPE, "save_exception_data", bundle);
                            return null;
                        case 107:
                            return new cn.jiguang.ai.c().c(contextA);
                        case 108:
                            if (bundle == null) {
                                return null;
                            }
                            a(contextA, "a7", bundle);
                            return null;
                        case 109:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj33 = objArr[0];
                            if (!(obj33 instanceof Boolean)) {
                                return null;
                            }
                            cn.jiguang.av.b.a(contextA, ((Boolean) obj33).booleanValue());
                            return null;
                        case 110:
                            if (!cn.jiguang.av.b.b(contextA)) {
                                cn.jiguang.a.a.c(contextA);
                            }
                            if (objArr == null && objArr.length > 0) {
                                Object obj34 = objArr[0];
                                if (!(obj34 instanceof Boolean)) {
                                    return null;
                                }
                                cn.jiguang.av.b.c(contextA, ((Boolean) obj34).booleanValue());
                                return null;
                            }
                        case 111:
                            try {
                                Bundle bundleA = cn.jiguang.z.c.a().a(contextA, str, bundle);
                                if (bundleA == null || bundleA.isEmpty()) {
                                    return null;
                                }
                                f.c("JCoreHelper", "start send CMD_EVENT_SET_DATA_CONTROL");
                                a(contextA, "a7", bundleA);
                                return null;
                            } catch (Throwable th2) {
                                f.i("JCoreHelper", "CMD_EVENT_SET_COLLECT_CONFIG throwable:" + th2);
                                return null;
                            }
                        case 112:
                            cn.jiguang.ad.b.a().a(contextA, 35, 0, "start to get");
                            return null;
                        case 115:
                            return objArr == null ? null : null;
                        case 116:
                            return Boolean.valueOf(cn.jiguang.f.b.c(bundle.getInt("configID"), bundle.containsKey("isFromJCore") ? bundle.getBoolean("isFromJCore") : false));
                        case 117:
                            str7 = "a10";
                            a(contextA, str7, bundle);
                            return null;
                        case 118:
                            b_1 = new b$3(this);
                            d.a("FUTURE_TASK", b_1);
                            return null;
                        case 119:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj35 = objArr[0];
                            if (!(obj35 instanceof Boolean)) {
                                return null;
                            }
                            cn.jiguang.av.b.g(contextA, ((Boolean) obj35).booleanValue());
                            return null;
                        case 120:
                            if (objArr == null || objArr.length <= 0) {
                                return null;
                            }
                            Object obj36 = objArr[0];
                            if (!(obj36 instanceof Boolean)) {
                                return null;
                            }
                            cn.jiguang.av.b.b(contextA, ((Boolean) obj36).booleanValue());
                            return null;
                        case 121:
                            return Boolean.valueOf(cn.jiguang.av.b.e(contextA));
                        case 122:
                            cn.jiguang.al.c.a().a(bundle);
                            return null;
                        case 123:
                            return Boolean.valueOf(cn.jiguang.al.c.a().a(contextA));
                        case 124:
                            cn.jiguang.v.c.a();
                            return Boolean.valueOf(cn.jiguang.v.c.b());
                        case 125:
                            return Boolean.valueOf(cn.jiguang.av.b.b(contextA));
                        case 126:
                            return Boolean.TRUE;
                        case 127:
                            cn.jiguang.v.c.a();
                            return Boolean.valueOf(cn.jiguang.v.c.c());
                        case 128:
                            b(contextA, str2);
                            return null;
                        case 129:
                            str7 = "tcp_a26";
                            a(contextA, str7, bundle);
                            return null;
                        case 130:
                            if (bundle == null) {
                                return null;
                            }
                            boolean z2 = bundle.getBoolean("enable", false);
                            bundle.getBoolean("upload", false);
                            cn.jiguang.e.c.a(contextA, z2);
                            str7 = "a13";
                            a(contextA, str7, bundle);
                            return null;
                        case 131:
                            return cn.jiguang.w.a.a(contextA);
                        case 132:
                            str7 = "tcp_a28";
                            a(contextA, str7, bundle);
                            return null;
                        case 133:
                            return cn.jiguang.f.b.a(bundle, objArr);
                        case 134:
                            c.a(contextA, str, str2, bundle, objArr);
                            return null;
                    }
                } catch (Throwable unused2) {
                    return null;
                }
            }
            return boolA;
        } catch (Throwable th3) {
            f.i("JCoreHelper", "onEvent:" + th3);
            return null;
        }
    }

    private static void c(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("sdk_type", str);
        cn.jiguang.a.a.a(context, "tcp_a8", bundle);
    }

    public void b(Context context, String str, Bundle bundle) {
        cn.jiguang.a.a.b(context, str, bundle);
    }

    private static void d(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("sdk_type", str);
        cn.jiguang.a.a.a(context, "tcp_a9", bundle);
    }

    private static Bundle a(Context context, int i, Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            if (i == 4096) {
                if (bundle != null) {
                    a(context, cn.jiguang.v.a.a(bundle, "arg1"));
                }
                return bundle2;
            }
            if (i == 4098) {
                JCoreManager.init(context);
                return bundle2;
            }
            switch (i) {
                case 36864:
                    a(bundle);
                    return null;
                case 36865:
                    if (JCoreManager.isInternal()) {
                        JConstants.testAndroidQ();
                    }
                    return null;
                default:
                    return null;
            }
        } catch (Throwable th) {
            f.l("JCoreHelper", "si e:" + th);
            return null;
        }
    }

    private Boolean a(int i) {
        if (!a.contains(Integer.valueOf(i))) {
            if (cn.jiguang.v.h.b()) {
                if (i == 82) {
                    return Boolean.TRUE;
                }
                return null;
            }
            if (cn.jiguang.v.i.a()) {
                return null;
            }
        }
        return Boolean.FALSE;
    }

    public static String a(Context context) {
        Pair<String, Long> pairD = cn.jiguang.v.a.d(context);
        return (pairD == null || v.a((String) pairD.first)) ? "" : (String) pairD.first;
    }

    private static PackageInfo a(Context context, Object... objArr) {
        Object obj;
        if (context == null || objArr == null) {
            return null;
        }
        int iIntValue = 0;
        String str = "";
        if (objArr.length == 1) {
            obj = objArr[0];
            if (obj instanceof String) {
                str = (String) obj;
            } else if (obj instanceof Integer) {
                iIntValue = ((Integer) obj).intValue();
            }
        } else if (objArr.length > 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof String) {
                obj = objArr[1];
                if (obj instanceof Integer) {
                    str = (String) obj2;
                    iIntValue = ((Integer) obj).intValue();
                }
            }
        }
        return !TextUtils.isEmpty(str) ? o.a(context, str, iIntValue) : o.a(context, iIntValue);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:46:0x006a
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private static void a(android.content.Context r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.c.b.a(android.content.Context, android.os.Bundle):void");
    }

    public static void a(Context context, String str) {
        cn.jiguang.v.a.a(context, str);
    }

    public static void a(Context context, String str, int i, int i2, int i3) {
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        bundle.putInt("custom", i);
        bundle.putInt("dynamic", i2);
        bundle.putInt("sdk_v", i3);
        cn.jiguang.i.a.a(context, "set_sdktype_info", bundle);
    }

    public static void a(Context context, String str, Bundle bundle) {
        cn.jiguang.a.a.a(context, str, bundle);
        m.b(context);
    }

    public static void a(Context context, String str, Bundle bundle, String str2) {
        if (bundle != null) {
            bundle.putString("sdk_type", str);
            cn.jiguang.a.a.a(context, str2, bundle);
        }
    }

    public static void a(Context context, String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        f.d("JCoreHelper", "runActionWithService action:" + str2);
        bundle.putString("sdk_type", str);
        bundle.putString("internal_action", str2);
        cn.jiguang.a.a.a(context, "a3", bundle);
    }

    public static void a(Context context, boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_auth", z);
            a(context, "set_auth", bundle);
        } catch (Throwable th) {
            f.j("JCoreHelper", "sendSaveAuth error:" + th);
        }
    }

    public void a(Context context, boolean z, int i) {
        f.c("JCoreHelper", "changeForegroudStat:" + z + ", userActiveType:" + i);
        cn.jiguang.z.b.b.set(z);
        Bundle bundle = new Bundle();
        bundle.putBoolean("foreground", z);
        bundle.putInt("user_type", i);
        cn.jiguang.a.a.a(context, "a4", bundle);
    }

    public static void a(Bundle bundle) {
    }

    public static /* synthetic */ void a(b bVar, Context context, Intent intent) {
        bVar.a(context, intent);
    }

    private static void a(String str, String str2, boolean z, int i, String str3, Throwable th) {
        cn.jiguang.w.c.a(str, str2, z, i, str3, th);
    }
}
