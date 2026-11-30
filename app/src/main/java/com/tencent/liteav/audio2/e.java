package com.tencent.liteav.audio2;

import android.content.Context;
import android.media.AudioManager;
import android.os.Process;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.util.m;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class e extends PhoneStateListener implements c$a {
    static c c = new c();
    Class<?> d;
    Object e;
    private e$b h;
    int g = 0;
    private boolean i = false;
    TelephonyManager a = (TelephonyManager) ContextUtils.getApplicationContext().getSystemService("phone");
    AudioManager b = (AudioManager) ContextUtils.getApplicationContext().getSystemService("audio");
    m f = new m("PhoneStateManager");

    public e(e$b e_b) {
        this.h = e_b;
    }

    public static boolean b() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            return false;
        }
        try {
            return applicationContext.checkPermission("android.permission.READ_PHONE_STATE", Process.myPid(), Process.myUid()) == 0;
        } catch (Throwable th) {
            Log.e("PhoneStateManager", "check permission exception, " + th.getMessage(), new Object[0]);
            return true;
        }
    }

    public static void c() {
        if (c != null) {
            Log.i("PhoneStateManager", "unregister audio playback callback.", new Object[0]);
            c.a = null;
        }
    }

    private void d() {
        e$b e_b = this.h;
        if (e_b == null) {
            return;
        }
        try {
            if (this.b.getMode() == 2) {
                this.i = true;
                e_b.onInterruptedByPhoneCall();
            } else if (this.i) {
                this.i = false;
                e_b.onResumedByPhoneCall();
            }
        } catch (Throwable th) {
            Log.e("PhoneStateManager", "get Mode exception, " + th.getMessage(), new Object[0]);
        }
    }

    @Override // com.tencent.liteav.audio2.c$a
    public final void a() {
        this.f.a(g.a(this), 500L);
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i, String str) {
        e$b e_b = this.h;
        if (e_b == null || this.g == i) {
            return;
        }
        this.g = i;
        if (i == 2) {
            e_b.onInterruptedByPhoneCall();
        } else if (i == 0) {
            e_b.onResumedByPhoneCall();
        }
    }

    public static /* synthetic */ boolean a(e eVar, boolean z) {
        eVar.i = z;
        return z;
    }

    public static /* synthetic */ void a(e eVar) {
        eVar.d();
    }

    public static /* synthetic */ void a(e eVar, Runnable runnable) {
        eVar.f.a(runnable);
    }

    public static /* synthetic */ e$b c(e eVar) {
        return eVar.h;
    }

    public static /* synthetic */ void b(e eVar) {
        eVar.d();
    }

    public static /* synthetic */ boolean d(e eVar) {
        return eVar.i;
    }
}
