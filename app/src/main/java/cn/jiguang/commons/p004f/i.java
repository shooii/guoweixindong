package cn.jiguang.commons.p004f;

import cn.jiguang.commons.w.a;
import cn.jpush.android.api.JPushInterface;
import com.amap.api.services.core.AMapException;
import defpackage.wt3;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map$Entry;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i {
    private final HashSet a;
    private final HashSet c;
    private final HashMap d;
    public boolean e;
    public boolean f;
    public boolean g;
    private final AtomicInteger h;

    private i() {
        this.a = new HashSet();
        this.c = new HashSet();
        this.d = new HashMap();
        this.h = new AtomicInteger(0);
        this.e = l();
        this.f = j();
        this.g = k();
        a.a("SDKConfigManager", "init - isJP=" + this.e + " isJO=" + this.f + " isJV=" + this.g);
        f();
    }

    private void f() {
        g();
        h();
        i();
    }

    private void g() {
        int[] iArr = {2000, 2001, 2002, 2003, wt3.ERROR_CODE_IO_BAD_HTTP_STATUS, wt3.ERROR_CODE_IO_FILE_NOT_FOUND, wt3.ERROR_CODE_IO_NO_PERMISSION, wt3.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED, 2008, 2009, 2010, 2011, 2012, 2013};
        for (int i = 0; i < 14; i++) {
            this.d.put(Integer.valueOf(iArr[i]), Boolean.valueOf(this.f));
        }
    }

    private void h() {
        int[] iArr = {1000, 1001, 1003, AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT, AMapException.CODE_AMAP_INVALID_USER_IP, AMapException.CODE_AMAP_INVALID_USER_DOMAIN, AMapException.CODE_AMAP_INVALID_USER_SCODE, 1010, 1012, 1014};
        for (int i = 0; i < 10; i++) {
            this.d.put(Integer.valueOf(iArr[i]), Boolean.valueOf(this.e));
        }
    }

    private void i() {
        int[] iArr = {AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE, 3001, 3002, 3003, wt3.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED, 3005, 3006, 3007, 3008, 3009, 3010, 3011, 3012, 3013, 3014, 3015, 3016, 3017};
        for (int i = 0; i < 18; i++) {
            this.d.put(Integer.valueOf(iArr[i]), Boolean.valueOf(this.g));
        }
    }

    public boolean a(int i) {
        Boolean bool = (Boolean) this.d.get(Integer.valueOf(i));
        return bool != null && bool.booleanValue();
    }

    public synchronized boolean c(Integer num) {
        if (this.a.contains(num)) {
            return false;
        }
        this.a.add(num);
        return true;
    }

    public synchronized boolean d(Integer num) {
        return this.c.remove(num);
    }

    public synchronized void e() {
        try {
            this.a.clear();
            this.c.clear();
            for (Map$Entry map$Entry : this.d.entrySet()) {
                if (((Boolean) map$Entry.getValue()).booleanValue()) {
                    this.a.add((Integer) map$Entry.getKey());
                }
            }
            a.a("SDKConfigManager", "init default - mAllConfigDisable=" + this.c);
            a.a("SDKConfigManager", "init default -- mAllConfigEnable=" + this.a);
        } catch (Throwable th) {
            a.c("SDKConfigManager", "initDefaultConfig failed: " + th.getMessage());
        }
    }

    public boolean j() {
        if ((this.h.get() & 2048) != 0) {
            return this.f;
        }
        this.h.addAndGet(2048);
        try {
            Class.forName("cn.jiguang.joperate.api.JOperateInterface");
            this.f = true;
            return true;
        } catch (ClassNotFoundException unused) {
            this.f = false;
            return false;
        }
    }

    public boolean k() {
        if ((this.h.get() & 64) != 0) {
            return this.g;
        }
        this.h.addAndGet(64);
        try {
            Class.forName("cn.jiguang.verifysdk.api.JVerificationInterface");
            this.g = true;
            return true;
        } catch (ClassNotFoundException unused) {
            this.g = false;
            return false;
        }
    }

    public boolean l() {
        if ((this.h.get() & 1) != 0) {
            return this.e;
        }
        this.h.addAndGet(1);
        try {
            String str = JPushInterface.PUSH_MESSAGE_PERMISSION_POSTFIX;
            this.e = true;
            return true;
        } catch (ClassNotFoundException unused) {
            this.e = false;
            return false;
        }
    }

    public static i d() {
        return i$b.a();
    }

    public HashSet a() {
        return this.c;
    }

    public HashSet c() {
        return this.a;
    }

    public synchronized boolean a(Integer num) {
        if (this.c.contains(num)) {
            return false;
        }
        this.c.add(num);
        return true;
    }

    public /* synthetic */ i(i$a i_a) {
        this();
    }

    public synchronized boolean e(Integer num) {
        return this.a.remove(num);
    }
}
