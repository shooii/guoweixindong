package com.iflytek.sparkchain.core;

import android.content.Context;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Auth {
    private static String h;
    private final String a;
    private int b;
    private int c;
    private Context d;
    private CoreListener e;
    private AuthListener f;
    public boolean g;

    static {
        try {
            System.loadLibrary("SparkChain");
        } catch (Exception e) {
            Log.e("AEE", "loadLibrary:" + e.toString());
        }
        h = "1.0.0";
    }

    private Auth() {
        this.a = getClass().getSimpleName();
        this.b = -1;
        this.c = -1;
        this.e = null;
        this.f = null;
        this.g = false;
    }

    public static Auth c() {
        return Auth$b.a();
    }

    public void a(Context context, BaseLibrary$Params baseLibrary$Params) {
        this.c = -1;
        a(ErrType.AUTH.getValue(), initAndCheck(context, baseLibrary$Params.getAppId(), baseLibrary$Params.getApiKey(), baseLibrary$Params.getApiSecret(), baseLibrary$Params.getAuthType(), baseLibrary$Params.getLicenseFile(), baseLibrary$Params.getWorkDir(), baseLibrary$Params.isLogOpen(), baseLibrary$Params.isiLogOpen(), baseLibrary$Params.getiLogMaxCount(), baseLibrary$Params.getiLogMaxSize(), baseLibrary$Params.isRecordOpen(), baseLibrary$Params.getCustomDeviceId(), baseLibrary$Params.getAuthInterval(), baseLibrary$Params.getResDir(), baseLibrary$Params.getBatchID(), baseLibrary$Params.getCfgFile(), baseLibrary$Params.getAbility(), baseLibrary$Params.getApiType()));
        this.g = true;
    }

    public String b() {
        return getDeviceId(this.d);
    }

    public native String getDeviceId(Context context);

    public native int getOaIdWeightValue();

    public native int getState();

    public native int initAndCheck(Context context, String str, String str2, String str3, int i, String str4, String str5, boolean z, boolean z2, int i2, long j, boolean z3, String str6, int i3, String str7, String str8, String str9, String str10, int i4);

    public native int release();

    public native void reset(Context context);

    public void b(Context context, BaseLibrary$Params baseLibrary$Params) {
        a(context, baseLibrary$Params);
    }

    public /* synthetic */ Auth(Auth$a auth$a) {
        this();
    }

    public void a(int i, int i2) {
        this.b = i;
        this.c = i2;
        AuthListener authListener = this.f;
        if (authListener != null) {
            authListener.onAuthStateChange(ErrType.valueOf(i), i2);
            return;
        }
        CoreListener coreListener = this.e;
        if (coreListener != null) {
            coreListener.onAuthStateChange(ErrType.valueOf(i), i2);
        }
    }

    public void a(Context context) {
        this.d = context;
        if (context == null) {
            this.b = -1;
            this.c = -1;
        }
    }

    public Context a() {
        return this.d;
    }

    public void a(AuthListener authListener) {
        this.f = authListener;
    }

    public void a(CoreListener coreListener) {
        this.e = coreListener;
    }
}
