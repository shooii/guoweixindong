package cn.jpush.android.ac;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.data.JPushConfig;
import cn.jpush.android.data.JPushConfigEx;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ActionHelper;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.service.WakedResultReceiver;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    private static String a = "exception_type";
    private static Map<String, Byte> c = new HashMap();
    private static Map<String, Bundle> d = new HashMap();
    private static Map<JThirdPlatFormInterface, Long> e = new HashMap();
    private static final Object h = new Object();
    private List<JThirdPlatFormInterface> b;
    private Bundle f;
    private boolean g;
    private long i;
    private boolean j;
    private byte[] k;
    private Boolean l;
    private Boolean m;
    private Boolean n;

    static {
        c.put("cn.jpush.android.thirdpush.meizu.MeizuPushManager", (byte) 3);
        c.put("cn.jpush.android.thirdpush.xiaomi.XMPushManager", (byte) 1);
        c.put("cn.jpush.android.thirdpush.huawei.HWPushManager", (byte) 2);
        c.put("cn.jpush.android.thirdpush.fcm.FCMPushManager", (byte) 8);
        c.put("cn.jpush.android.thridpush.oppo.OPushManager", (byte) 4);
        c.put("cn.jpush.android.thirdpush.vivo.VivoPushManager", (byte) 5);
        c.put("cn.jpush.android.thirdpush.honor.HonorPushManager", (byte) 7);
        c.put("cn.jpush.android.thirdpush.nio.NioPushManager", Byte.valueOf(Command.INFO_FW_CHECKSUM));
        c.put(cn.jpush.android.asus.b.class.getName(), (byte) 6);
    }

    private e() {
        this.g = false;
        this.i = 50L;
        this.b = new ArrayList();
    }

    private boolean f(Context context) {
        Object objNewInstance;
        Logger.d("ThirdPushManager", "[loadThirdPush]");
        if (!JCoreHelper.isAuth(context)) {
            Logger.w("ThirdPushManager", "user don't auth, so return init");
            return false;
        }
        for (Map$Entry<String, Byte> map$Entry : c.entrySet()) {
            try {
                Class classInPlugin = map$Entry.getValue().byteValue() == 6 ? ActionHelper.getInstance().getClassInPlugin(map$Entry.getKey()) : null;
                if (classInPlugin == null) {
                    classInPlugin = Class.forName(map$Entry.getKey(), false, context.getClassLoader());
                }
                if (classInPlugin != null && (objNewInstance = classInPlugin.newInstance()) != null && (objNewInstance instanceof JThirdPlatFormInterface)) {
                    ((JThirdPlatFormInterface) objNewInstance).init(context);
                    if (((JThirdPlatFormInterface) objNewInstance).isSupport(context)) {
                        this.b.add((JThirdPlatFormInterface) objNewInstance);
                    }
                }
            } catch (Throwable th) {
                if (a(th)) {
                    if (cn.jpush.android.m.a.e >= 238) {
                        JCoreHelper.futureExecutor(context, new e$1(this, "ThirdPushManager#loadThirdPush", th));
                    } else {
                        new Thread(new e$2(this, th)).start();
                    }
                }
                Logger.w("ThirdPushManager", "loadThirdPush error:" + th.getMessage());
            }
        }
        if (!this.b.isEmpty()) {
            cn.jpush.android.x.a.a(context);
        }
        a(context, this.b);
        Logger.d("ThirdPushManager", "third init success, add " + this.b.size() + " third push channel");
        return true;
    }

    private static boolean g(Context context, String str) {
        try {
            context.getPackageManager().getServiceInfo(new ComponentName(context.getPackageName(), str), 128);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private byte[] h(Context context) {
        try {
            byte bE = e(context);
            if (k(context)) {
                return bE != 0 ? new byte[]{8, bE} : new byte[]{8};
            }
            if (bE != 0) {
                return new byte[]{bE};
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private boolean i(Context context) {
        Boolean boolValueOf = this.l;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(j(context));
            this.l = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    private boolean j(Context context) {
        try {
            Class<?> cls = Class.forName("com.hihonor.push.sdk.HonorPushClient");
            boolean zBooleanValue = ((Boolean) cls.getMethod("checkSupportHonorPush", Context.class).invoke(cls.getMethod("getInstance", null).invoke(null, null), context)).booleanValue();
            Logger.d("ThirdPushManager", "isSupportHonorPush =" + zBooleanValue);
            return zBooleanValue;
        } catch (Throwable th) {
            Logger.e("ThirdPushManager", " isSupportHonorPush error:" + th);
            return false;
        }
    }

    private boolean k(Context context) {
        Boolean boolValueOf = this.m;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(l(context));
            this.m = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    private boolean l(Context context) {
        try {
            if (g(context, "cn.jpush.android.service.PluginFCMMessagingService")) {
                boolean zE = e();
                int i = ly1.a;
                int iIntValue = ((Integer) ly1.class.getMethod("isGooglePlayServicesAvailable", Context.class).invoke(ly1.class.getMethod("getInstance", null).invoke(null, null), context)).intValue();
                if (zE && iIntValue == 0) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public void a(Context context, Bundle bundle, String str) {
        Logger.d("ThirdPushManager", "registerOnMainProcess");
        if (cn.jpush.android.m.a.a()) {
            if (!JCoreHelper.isAuth(context)) {
                Logger.e("ThirdPushManager", "register user don't auth, so return init");
                return;
            }
            a(context);
            if (cn.jpush.android.cache.a.d(context.getApplicationContext())) {
                Logger.d("ThirdPushManager", "push has close");
                return;
            }
            if (bundle != null) {
                try {
                    Serializable serializable = bundle.getSerializable("config");
                    JPushConfigEx jPushConfigEx = serializable instanceof JPushConfigEx ? (JPushConfigEx) serializable : serializable instanceof JPushConfig ? new JPushConfigEx((JPushConfig) serializable) : null;
                    if (jPushConfigEx != null) {
                        bundle.putString("MEIZU_APPID", jPushConfigEx.getMzAppId());
                        bundle.putString("MEIZU_APPKEY", jPushConfigEx.getMzAppKey());
                        bundle.putString("OPPO_APPKEY", jPushConfigEx.getOppoAppKey());
                        bundle.putString("OPPO_APPID", jPushConfigEx.getOppoAppId());
                        bundle.putString("OPPO_APPSECRET", jPushConfigEx.getOppoAppSecret());
                        bundle.putString("XIAOMI_APPID", jPushConfigEx.getXmAppId());
                        bundle.putString("XIAOMI_APPKEY", jPushConfigEx.getXmAppKey());
                        bundle.putString("VIVO_APPKEY", jPushConfigEx.getVivoAppKey());
                        bundle.putString("VIVO_APPID", jPushConfigEx.getVivoAppId());
                        bundle.putString("HW_APPID", jPushConfigEx.getHwAppId());
                        bundle.putString("HONOR_APPID", jPushConfigEx.getHonorAppId());
                    }
                } catch (Throwable unused) {
                }
            }
            this.f = bundle;
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
                try {
                    if (TextUtils.equals(cn.jpush.android.ad.b.d(context), context.getPackageName())) {
                        a(context, jThirdPlatFormInterface);
                    }
                    if (cn.jpush.android.cache.a.t(context) == 2) {
                        a(context, jThirdPlatFormInterface.getRomType(context), jThirdPlatFormInterface.getToken(context));
                    }
                } catch (Throwable th) {
                    if (a(th)) {
                        if (cn.jpush.android.m.a.e >= 238) {
                            JCoreHelper.futureExecutor(context, new e$4(this, "ThirdPushManager#loadThirdPush", th));
                        } else {
                            new Thread(new e$5(this, th)).start();
                        }
                    }
                    Logger.ww("ThirdPushManager", "Third push register failed#", th);
                }
            }
        }
    }

    public void b(Context context, String str, Bundle bundle) {
        Logger.d("ThirdPushManager", "triggerTokenUploadOnMainProcess bundle=" + bundle + " isThirdEnable=" + cn.jpush.android.m.a.a());
        try {
            if (cn.jpush.android.m.a.a()) {
                Logger.d("ThirdPushManager", "triggerTokenUploadOnMainProcess start on main");
                a(context);
                Logger.d("ThirdPushManager", "[triggerTokenUploadOnMainProcess] , platFormInterfaceList size: " + this.b.size());
                for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
                    byte romType = jThirdPlatFormInterface.getRomType(context);
                    String token = jThirdPlatFormInterface.getToken(context);
                    Logger.d("ThirdPushManager", "triggerTokenUploadOnMainProcess token=" + token + " romType=" + ((int) romType));
                    if (!TextUtils.isEmpty(token)) {
                        a(context, romType, token);
                    } else {
                        if (!JCoreHelper.isAuth(context)) {
                            Logger.w("ThirdPushManager", "user don't auth, so return init");
                            return;
                        }
                        a(context, jThirdPlatFormInterface);
                    }
                }
            }
        } catch (Throwable th) {
            if (a(th)) {
                if (cn.jpush.android.m.a.e >= 238) {
                    JCoreHelper.futureExecutor(context, new e$7(this, "ThirdPushManager#loadThirdPush", th));
                } else {
                    new Thread(new e$8(this, th)).start();
                }
            }
            Logger.d("ThirdPushManager", "triggerTokenUploadOnMainProcess on main process throwable=" + th);
        }
    }

    public void c(Context context, String str, Bundle bundle) {
        Logger.d("ThirdPushManager", "dealMessage action=" + str + " bundle=" + bundle);
        if (JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_REFRESSH_REGID.equals(str)) {
            b(context, str, bundle);
            return;
        }
        if ("third_resume".equals(str)) {
            a(context, str);
            return;
        }
        if ("third_stop".equals(str)) {
            c(context, str);
            return;
        }
        if ("third_all_notify".equals(str)) {
            b(context, str);
            return;
        }
        if ("clear_by_id".equals(str)) {
            if (bundle != null) {
                a(context, bundle.getInt("id"), str);
                return;
            }
            return;
        }
        if ("set_tthird_ttoken".equals(str)) {
            if (bundle != null) {
                b(context, bundle.getString("third_ttoken"), str);
                return;
            }
            return;
        }
        if ("dy_register".equals(str)) {
            a(context, bundle.getString("dev_key"), str);
            return;
        }
        if ("third_enable".equals(str)) {
            boolean z = bundle.getBoolean("enable", true);
            try {
                JPushConstants.THIRD_ENABLE = z;
            } catch (Throwable unused) {
            }
            if (z) {
                b(context, str, bundle);
                return;
            }
            return;
        }
        if (JThirdPlatFormInterface.ACTION_NOTIFICATION_ARRIVED.equals(str) || JThirdPlatFormInterface.ACTION_NOTIFICATION_CLCKED.equals(str) || JThirdPlatFormInterface.ACTION_NOTIFICATION_UN_SHOW.equals(str) || JThirdPlatFormInterface.ACTION_NOTIFICATION_SHOW.equals(str) || JThirdPlatFormInterface.ACTION_RREGISTER_TTOKEN.equals(str) || JThirdPlatFormInterface.ACTION_SEND_EXCEPTION.equals(str)) {
            a(context, str, bundle, "");
        }
    }

    public byte d(Context context) {
        byte[] bArrG = g(context);
        this.k = bArrG;
        byte b = 0;
        try {
            if (bArrG == null) {
                Logger.i("ThirdPushManager", " mPlatforms is null return platforms=0");
                return (byte) 0;
            }
            Logger.i("ThirdPushManager", " romType all mPlatforms =" + this.k);
            byte b2 = 0;
            for (byte b3 : this.k) {
                try {
                    b2 = (byte) (b2 | b3);
                    String str = (String) Sp.get(context, Key.ThirdPush_RegID(b3));
                    boolean zBooleanValue = ((Boolean) Sp.get(context, Key.ThirdPush_RegUpload(b3))).booleanValue();
                    Logger.i("ThirdPushManager", " romType first =" + ((int) b3));
                    Logger.i("ThirdPushManager", " romType with 0 =" + ((int) b2));
                    Logger.i("ThirdPushManager", " token =" + str);
                    Logger.i("ThirdPushManager", " regUploaded =" + zBooleanValue);
                    if (b3 == 8) {
                        b2 = (byte) (b2 | 8);
                        if (zBooleanValue && !TextUtils.isEmpty(str)) {
                            b2 = (byte) (b2 | 32);
                        }
                    } else {
                        if (b3 == 2) {
                            b2 = (byte) (b2 | Command.COMMAND_GESTURE_SPECIFIC_SCENE);
                        }
                        if (!zBooleanValue || TextUtils.isEmpty(str)) {
                            Logger.i("ThirdPushManager", " romType before 0x80  =" + ((int) b2));
                            b2 = (byte) (b2 | 128);
                            Logger.i("ThirdPushManager", " romType with 0x80  =" + ((int) b2));
                        }
                    }
                } catch (Throwable unused) {
                    b = b2;
                    b2 = b;
                    Logger.i("ThirdPushManager", "getPlatformsOnServiceProcess final platforms=" + ((int) b2));
                    return b2;
                }
            }
            Logger.i("ThirdPushManager", "getPlatformsOnServiceProcess final platforms=" + ((int) b2));
            return b2;
        } catch (Throwable unused2) {
        }
    }

    public byte e(Context context) {
        try {
            String lowerCase = cn.jpush.android.ad.b.c().toLowerCase();
            if (!lowerCase.contains("xiaomi") && !lowerCase.contains("blackshark")) {
                if (lowerCase.contains("huawei")) {
                    return (byte) 2;
                }
                if (lowerCase.contains("meizu")) {
                    return (byte) 3;
                }
                if (!lowerCase.contains("oppo") && !lowerCase.contains("realme") && !lowerCase.contains("oneplus")) {
                    if (lowerCase.contains("vivo")) {
                        return (byte) 5;
                    }
                    if (lowerCase.contains("honor")) {
                        return (i(context) || !c()) ? (byte) 7 : (byte) 2;
                    }
                    if (lowerCase.contains("nio")) {
                        return Command.INFO_FW_CHECKSUM;
                    }
                    return lowerCase.contains("asus") ? (byte) 6 : (byte) 0;
                }
                return (byte) 4;
            }
            return (byte) 1;
        } catch (Throwable unused) {
            return (byte) 0;
        }
    }

    public /* synthetic */ e(e$1 e_1) {
        this();
    }

    private byte[] g(Context context) {
        byte[] bArr = this.k;
        if (bArr != null && bArr.length != 0) {
            return bArr;
        }
        byte[] bArrH = h(context);
        this.k = bArrH;
        return bArrH;
    }

    public byte e(Context context, String str) {
        Logger.d("ThirdPushManager", "clearThirdNotificaitonOnServiceProcess");
        Bundle bundle = new Bundle();
        if (e(context) != 1) {
            return (byte) -1;
        }
        bundle.putInt("id", cn.jpush.android.x.b.a(str, 1));
        e(context, "clear_by_id", bundle);
        return (byte) 1;
    }

    private void e(Context context, String str, Bundle bundle) {
        try {
            if (cn.jpush.android.ad.b.c(context)) {
                Logger.d("ThirdPushManager", "process is main, do dealMessage action=" + str + " bundle=" + bundle);
                c(context, str, bundle);
                return;
            }
            String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
            if (TextUtils.isEmpty(messageReceiverClass)) {
                return;
            }
            Intent intent = new Intent(context, Class.forName(messageReceiverClass));
            intent.setAction(str);
            if (bundle == null) {
                bundle = new Bundle();
            }
            intent.putExtras(bundle);
            intent.setPackage(context.getPackageName());
            Logger.ww("ThirdPushManager", "send intent=" + intent);
            cn.jpush.android.helper.b.a(context, intent);
        } catch (Throwable th) {
            Logger.ww("ThirdPushManager", "send " + str + " failed:" + th);
        }
    }

    private static boolean e() throws ClassNotFoundException {
        Class.forName("com.google.firebase.messaging.FirebaseMessaging");
        return true;
    }

    public static /* synthetic */ Map b() {
        return d;
    }

    public void b(Context context, int i, String str) {
        try {
            Logger.dd("ThirdPushManager", "[callBackTokenToUser] platform:" + i + ",token:" + str);
            Bundle bundle = new Bundle();
            bundle.putInt(JThirdPlatFormInterface.KEY_PLATFORM, i);
            bundle.putString(JThirdPlatFormInterface.KEY_TTOKEN, str);
            cn.jpush.android.x.b.a(context, 10000, 0, "", bundle);
        } catch (Throwable th) {
            Logger.ww("ThirdPushManager", "callBackTokenToUser failed:" + th.getMessage());
        }
    }

    public void b(Context context, Bundle bundle) {
        try {
            this.k = g(context);
            Logger.i("ThirdPushManager", "unbindOnServiceProcess platforms=" + Arrays.toString(this.k));
            for (byte b : this.k) {
                Sp.set(context, Key.ThirdPush_RegUpload(b).set(Boolean.FALSE));
                Sp.set(context, Key.ThirdPush_RegID(b).set(null));
                a(context, b, (String) null, true);
            }
        } catch (Throwable unused) {
        }
    }

    public void b(Context context, String str) {
        Logger.d("ThirdPushManager", "clearAllNotificationOnMainProcess");
        if (cn.jpush.android.m.a.a()) {
            a(context);
            Iterator<JThirdPlatFormInterface> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().clearAllNotification(context);
            }
        }
    }

    public String b(Context context) {
        Logger.i("ThirdPushManager", "getThirdTokenOnServiceProcess");
        try {
            byte[] bArrG = g(context);
            this.k = bArrG;
            for (byte b : bArrG) {
                if (b != 8) {
                    return (String) Sp.get(context, Key.ThirdPush_RegID(b));
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public void b(Context context, String str, String str2) {
        Logger.d("ThirdPushManager", "uploadThirdTokenFromUserOnMainProcess");
        byte bE = e(context);
        if (bE != 0) {
            if (TextUtils.isEmpty(str)) {
                a(context, bE, (String) null, true);
                return;
            }
            Logger.d("ThirdPushManager", "uploadThirdTokenFromUser platform：" + ((int) bE));
            a(context, bE, str);
        }
    }

    public void c(Context context, Bundle bundle) {
        Logger.i("ThirdPushManager", "uploadOnServiceProcess bundle=" + bundle);
        if (context == null) {
            context = JPushConstants.mApplicationContext;
        }
        if (context == null) {
            Logger.e("ThirdPushManager", "context was null");
        } else if (bundle == null) {
            Logger.ww("ThirdPushManager", "bundle is null");
        } else {
            a(context, bundle.getByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) 0).byteValue(), bundle.getString(JThirdPlatFormInterface.KEY_TTOKEN), false);
        }
    }

    public void c(Context context, String str) {
        Logger.d("ThirdPushManager", "stopPushOnMainProcess");
        if (cn.jpush.android.m.a.a()) {
            a(context);
            Iterator<JThirdPlatFormInterface> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().stopPush(context);
            }
        }
    }

    public void c(Context context) {
        c.a().a(context);
        Logger.i("ThirdPushManager", "uploadRegIdAfterLoginOnServiceProcess, then send broadcast action=intent.plugin.platform.REFRESSH_REGID");
        f(context, JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_REFRESSH_REGID);
    }

    private boolean c() {
        Boolean boolValueOf = this.n;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(d());
            this.n = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    private void f(Context context, String str) {
        e(context, str, new Bundle());
    }

    private void d(Context context, Bundle bundle) {
        try {
            if (cn.jpush.android.m.a.a()) {
                if (context == null) {
                    context = JPushConstants.mApplicationContext;
                }
                if (context == null) {
                    Logger.e("ThirdPushManager", "context was null");
                    return;
                }
                a(context);
                bundle.putString(a, WakedResultReceiver.CONTEXT_KEY);
                JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "send_exception_stats", bundle);
            }
        } catch (Throwable unused) {
        }
    }

    public void d(Context context, String str) {
        JCoreHelper.futureExecutor(context, "ThirdPushManager", new e$9(this, "ThirdPushManager", context, str));
    }

    private void d(Context context, String str, Bundle bundle) {
        try {
            JCoreHelper.majorExecutor(context, "ThirdPushManager", new e$6(this, "ThirdPushManager#doAction", str, bundle, context));
        } catch (Throwable th) {
            Logger.ww("ThirdPushManager", "doAction failed:" + th.getMessage());
        }
    }

    private boolean d() {
        String strA = a("ro.build.version.emui");
        Logger.kd("ThirdPushManager", "isEmotionOs name:" + strA);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        String lowerCase = strA.toLowerCase();
        if (!lowerCase.contains("magicui") && !lowerCase.contains("magicos")) {
            return false;
        }
        Logger.kd("ThirdPushManager", "isEmotionOs true");
        return true;
    }

    public static /* synthetic */ e$b a(e eVar, Bundle bundle) {
        return eVar.a(bundle);
    }

    public static e a() {
        return e$a.a();
    }

    public static String a(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
            Logger.d("ThirdPushManager", "get " + str + " version is:" + str2);
            return str2;
        } catch (Throwable th) {
            Logger.e("ThirdPushManager", " get " + str + "wrong error:" + th.getMessage());
            return "";
        }
    }

    public synchronized void a(Context context) {
        if (this.g) {
            return;
        }
        if (context == null) {
            return;
        }
        Logger.d("ThirdPushManager", "initOnMainProcess");
        try {
            Class.forName("cn.jpush.android.dy.JPushThirdDyManager").getDeclaredMethod("loadByJPush", Context.class).invoke(null, context);
        } catch (Throwable unused) {
        }
        this.g = f(context);
    }

    public void a(Context context, byte b) {
        try {
            byte[] bArrG = g(context);
            this.k = bArrG;
            if (bArrG == null) {
                this.k = new byte[]{b};
                return;
            }
            for (byte b2 : bArrG) {
                if (b2 == b) {
                    return;
                }
            }
            byte[] bArr = this.k;
            byte[] bArr2 = new byte[bArr.length + 1];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bArr2[this.k.length] = b;
            this.k = bArr2;
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, byte b, String str) {
        Logger.d("ThirdPushManager", "uploadRegIdOnMainProcess");
        if (cn.jpush.android.m.a.a()) {
            if (context == null) {
                context = JPushConstants.mApplicationContext;
            }
            if (context == null) {
                Logger.e("ThirdPushManager", "context was null");
                return;
            }
            Logger.ii("ThirdPushManager", "uploadRegID regid:" + str);
            a(context);
            Bundle bundle = new Bundle();
            bundle.putString(JThirdPlatFormInterface.KEY_TTOKEN, str);
            bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, b);
            JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "third_push_upload_regid", bundle);
        }
    }

    private void a(Context context, byte b, String str, boolean z) {
        Logger.d("ThirdPushManager", "sendUpdateRegIDRequest, WhichPlatform:" + ((int) b) + ",regID:" + str);
        c.a().a(context, b, str, z);
    }

    public void a(Context context, int i, String str) {
        Logger.d("ThirdPushManager", "clearNotificationOnMainProcess");
        if (cn.jpush.android.m.a.a()) {
            a(context);
            Iterator<JThirdPlatFormInterface> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().clearNotification(context, i);
            }
        }
    }

    public void a(Context context, Intent intent) {
        if (intent == null) {
            Logger.ww("ThirdPushManager", "dealMessage  intent is null");
            return;
        }
        String action = intent.getAction();
        Bundle extras = intent.getExtras();
        if (TextUtils.isEmpty(action)) {
            Logger.w("ThirdPushManager", "dealMessage  maction is null");
            return;
        }
        if (!action.equals(cn.jpush.android.ad.b.e(context, "cmd_msg"))) {
            c(context, action, extras);
            return;
        }
        int intExtra = intent.getIntExtra(JThirdPlatFormInterface.KEY_CODE, -2);
        int intExtra2 = intent.getIntExtra("cmd", -2);
        Logger.d("ThirdPushManager", "registerOnMainProcess :" + intExtra + ",cmd:" + intExtra2 + ",message:" + intent.getStringExtra("message"));
        if (intExtra2 != 1 || this.j) {
            return;
        }
        this.j = true;
        a(context, extras, action);
        Logger.d("ThirdPushManager", "start to send cache map=" + d);
        for (Map$Entry<String, Bundle> map$Entry : d.entrySet()) {
            d(context, map$Entry.getKey(), map$Entry.getValue());
        }
        d.clear();
        Logger.d("ThirdPushManager", " cache map send finish map=" + d);
    }

    public void a(Context context, Bundle bundle) {
        try {
            Logger.i("ThirdPushManager", "syncPlatformsOnServiceProcess bundle=" + bundle);
            this.k = bundle.getByteArray(JThirdPlatFormInterface.KEY_PLATFORM);
        } catch (Throwable unused) {
        }
    }

    private e$b a(Bundle bundle) {
        e$b e_b;
        if (bundle != null) {
            e_b = new e$b(this);
            e_b.c = bundle.getString(JThirdPlatFormInterface.KEY_DATA);
            e_b.a = bundle.getString(JThirdPlatFormInterface.KEY_MSG_ID);
            e_b.b = bundle.getInt(JThirdPlatFormInterface.KEY_NOTI_ID, 0);
            e_b.d = bundle.getByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) -1).byteValue();
        } else {
            e_b = null;
        }
        Logger.d("ThirdPushManager", "parse third messgae:" + e_b);
        return e_b;
    }

    private void a(Context context, JThirdPlatFormInterface jThirdPlatFormInterface) {
        Map<JThirdPlatFormInterface, Long> map;
        long jCurrentTimeMillis;
        if (jThirdPlatFormInterface == null) {
            return;
        }
        try {
            if (e.containsKey(jThirdPlatFormInterface)) {
                if (Math.abs(System.currentTimeMillis() - e.get(jThirdPlatFormInterface).longValue()) <= this.i) {
                    Logger.d("ThirdPushManager", "is registering,no need to register again < " + this.i + " mills");
                    return;
                }
                Logger.d("ThirdPushManager", "start register > " + this.i + " mills. platImpl=" + jThirdPlatFormInterface);
                jThirdPlatFormInterface.register(context, this.f);
                map = e;
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                Logger.d("ThirdPushManager", "start register platImpl=" + jThirdPlatFormInterface);
                jThirdPlatFormInterface.register(context, this.f);
                map = e;
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            map.put(jThirdPlatFormInterface, Long.valueOf(jCurrentTimeMillis));
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, String str) {
        Logger.d("ThirdPushManager", "resumePushOnMainProcess");
        if (cn.jpush.android.m.a.a()) {
            a(context);
            Iterator<JThirdPlatFormInterface> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().resumePush(context);
            }
        }
    }

    public void a(Context context, String str, Bundle bundle) {
        try {
            JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "third_unbind", bundle);
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, String str, Bundle bundle, String str2) {
        try {
            Logger.d("ThirdPushManager", "doAction,action:" + str + ",bundle:" + bundle + ",enable:" + cn.jpush.android.m.a.a());
            if (cn.jpush.android.m.a.a()) {
                d(context, str, bundle);
            }
        } catch (Throwable th) {
            Logger.ww("ThirdPushManager", "doAction failed:" + th.getMessage());
        }
    }

    public void a(Context context, String str, String str2) {
        e eVar;
        Context context2;
        Logger.d("ThirdPushManager", "registAndConfigureSDKOnMainProcess");
        String strD = cn.jpush.android.ad.b.d(str);
        String strG = cn.jpush.android.cache.a.g(context, strD);
        if (TextUtils.isEmpty(strG)) {
            eVar = this;
            context2 = context;
        } else {
            cn.jpush.android.cache.a.f(context, 1);
            Logger.d("ThirdPushManager", "use cache config register");
            eVar = this;
            context2 = context;
            eVar.a(context2, strG, cn.jpush.android.cache.a.h(context, strD), cn.jpush.android.cache.a.i(context, strD), cn.jpush.android.cache.a.j(context, strD));
        }
        b.a(context2, str, new e$3(eVar, strD, strG));
    }

    private void a(Context context, String str, String str2, String str3, String str4) {
        JPushConfigEx jPushConfigEx = new JPushConfigEx();
        jPushConfigEx.setjAppKey(str);
        byte bE = e(context);
        if (bE == 1) {
            jPushConfigEx.setXmAppKey(str2);
            jPushConfigEx.setXmAppId(str3);
        } else if (bE == 2) {
            jPushConfigEx.setHwAppId(str3);
        } else if (bE == 3) {
            jPushConfigEx.setMzAppKey(str2);
            jPushConfigEx.setMzAppId(str3);
        } else if (bE == 4) {
            jPushConfigEx.setOppoAppKey(str2);
            jPushConfigEx.setOppoAppId(str3);
            jPushConfigEx.setOppoAppSecret(str4);
        } else if (bE == 5) {
            jPushConfigEx.setVivoAppKey(str2);
            jPushConfigEx.setVivoAppId(str3);
        } else if (bE == 7) {
            jPushConfigEx.setHonorAppId(str3);
        }
        JPushInterface.init(context, jPushConfigEx);
    }

    private void a(Context context, List<JThirdPlatFormInterface> list) {
        try {
            Bundle bundle = new Bundle();
            byte[] bArr = new byte[list.size()];
            for (int i = 0; i < list.size(); i++) {
                bArr[i] = list.get(i).getRomType(context);
            }
            bundle.putByteArray(JThirdPlatFormInterface.KEY_PLATFORM, bArr);
            JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "synce_platform", bundle);
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void a(e eVar, Context context, Bundle bundle) {
        eVar.d(context, bundle);
    }

    public static /* synthetic */ void a(e eVar, Context context, String str, Bundle bundle) {
        eVar.e(context, str, bundle);
    }

    public static /* synthetic */ void a(e eVar, Context context, String str, String str2, String str3, String str4) {
        eVar.a(context, str, str2, str3, str4);
    }

    public static /* synthetic */ boolean a(e eVar) {
        return eVar.g;
    }

    private boolean a(Throwable th) {
        return (th instanceof RuntimeException) && th.getMessage() != null && th.getMessage().contains("Please check") && JCoreManager.getDebugMode();
    }
}
