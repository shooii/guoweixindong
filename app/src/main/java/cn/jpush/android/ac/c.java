package cn.jpush.android.ac;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.helper.g;
import cn.jpush.android.local.JPushConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static volatile c d;
    private Map<Byte, c$a> a = new HashMap();
    private Map<Byte, HashMap<String, Boolean>> b = new HashMap();
    private Map<Byte, String> c = new HashMap();

    private c() {
    }

    private void b(Context context, byte b, String str, boolean z) {
        long jA = g.a();
        Logger.v("PluginPlatformRidUpdate", "sendRidRequst regid:" + str + ",rid:" + jA + ",whichPlatform:" + ((int) b) + " unBindToken:" + z);
        c$a c_a = new c$a(this, b, str, jA, cn.jpush.android.z.b.a(str, b, z));
        this.a.put(Byte.valueOf(b), c_a);
        a(context, c_a);
    }

    public synchronized void a(Context context, byte b, String str, boolean z) {
        try {
            if (b == 0) {
                Logger.w("PluginPlatformRidUpdate", "unknown plugin platform type");
            } else {
                if (!JPushConstants.isTcpConnected()) {
                    HashMap<String, Boolean> map = new HashMap<>();
                    map.put(str, Boolean.valueOf(z));
                    this.b.put(Byte.valueOf(b), map);
                    cn.jpush.android.helper.d.a("99999363732041973", 1109L, context);
                    Logger.d("PluginPlatformRidUpdate", "tcp disconnected,cache data=" + this.b);
                    Logger.d("PluginPlatformRidUpdate", "tcp disconnected,cache size=" + this.b.size());
                    return;
                }
                if (this.a.containsKey(Byte.valueOf(b)) && TextUtils.equals(this.a.get(Byte.valueOf(b)).b, str)) {
                    Logger.d("PluginPlatformRidUpdate", "same regid request, drop it");
                    return;
                }
                if (this.c.containsKey(Byte.valueOf(b)) && TextUtils.equals(this.c.get(Byte.valueOf(b)), str)) {
                    Logger.ke("PluginPlatformRidUpdate", "rom is " + ((int) b) + " regId had report success,not need report again");
                    return;
                }
                b(context, b, str, z);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void b(Context context, long j) {
        c$a c_aA = a(j);
        Logger.ki("PluginPlatformRidUpdate", "onUpdateRidTimeout rid:" + j + " ,pluginPlatformRegIDBean:" + c_aA);
        if (c_aA != null) {
            int i = c_aA.e;
            if (i < 3) {
                c_aA.e = i + 1;
                a(context, c_aA);
            } else {
                Logger.d("PluginPlatformRidUpdate", "updateRegId failed by timeout");
                this.a.remove(Byte.valueOf(c_aA.a));
            }
        }
    }

    public static c a() {
        if (d == null) {
            synchronized (c.class) {
                try {
                    if (d == null) {
                        d = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public void a(Context context) {
        try {
            Logger.d("PluginPlatformRidUpdate", "reUploadToken cache size=" + this.b.size() + " map=" + this.b);
            if (this.b.isEmpty()) {
                return;
            }
            for (Map$Entry<Byte, HashMap<String, Boolean>> map$Entry : this.b.entrySet()) {
                Byte key = map$Entry.getKey();
                for (Map$Entry<String, Boolean> map$Entry2 : map$Entry.getValue().entrySet()) {
                    String key2 = map$Entry2.getKey();
                    Boolean value = map$Entry2.getValue();
                    Logger.d("PluginPlatformRidUpdate", "reUploadToken platform=" + key + " regID=" + key2 + " unBindToken=" + value);
                    a(context, key.byteValue(), key2, value.booleanValue());
                }
            }
        } catch (Throwable unused) {
        }
    }

    private c$a a(long j) {
        for (Map$Entry<Byte, c$a> map$Entry : this.a.entrySet()) {
            if (map$Entry.getValue().c == j) {
                return map$Entry.getValue();
            }
        }
        Logger.d("PluginPlatformRidUpdate", "can not find uploadBean by rid");
        return null;
    }

    public void a(Context context, long j) {
        c$a c_aA = a(j);
        Logger.ki("PluginPlatformRidUpdate", "onUpdateRidSuccess rid:" + j + " ,pluginPlatformRegIDBean:" + c_aA);
        if (c_aA != null) {
            Sp.set(context, Key.ThirdPush_RegID(c_aA.a).set(c_aA.b));
            Sp.set(context, Key.ThirdPush_RegUpload(c_aA.a).set(Boolean.TRUE));
            e.a().a(context, c_aA.a);
            this.a.remove(Byte.valueOf(c_aA.a));
            this.b.remove(Byte.valueOf(c_aA.a));
            this.c.put(Byte.valueOf(c_aA.a), c_aA.b);
            e.a().b(context, c_aA.a, c_aA.b);
        }
    }

    public void a(Context context, long j, int i) {
        c$a c_aA = a(j);
        Logger.ki("PluginPlatformRidUpdate", "onUpdateRidFailed rid:" + j + ",errorCode:" + i + " ,pluginPlatformRegIDBean:" + c_aA);
        if (c_aA != null) {
            int i2 = c_aA.e;
            if (i2 < 3) {
                c_aA.e = i2 + 1;
                a(context, c_aA);
            } else {
                Logger.d("PluginPlatformRidUpdate", "updateRegId failed");
                this.a.remove(Byte.valueOf(c_aA.a));
            }
        }
    }

    private synchronized void a(Context context, c$a c_a) {
        JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, 27, 2, c_a.c, 10000L, c_a.d);
    }
}
