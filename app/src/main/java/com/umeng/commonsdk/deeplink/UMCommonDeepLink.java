package com.umeng.commonsdk.deeplink;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.huawei.hms.push.constant.RemoteMessageConst$Notification;
import com.umeng.analytics.pro.ab;
import com.umeng.analytics.pro.ay;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class UMCommonDeepLink {
    private static volatile UMCommonDeepLink sInstance;
    private static volatile UMCommonDeepLink$a sPendingAttribution;
    private static volatile UMCommonDeepLink$b sPendingInstall;
    private UMCommonDeepLinkCallback mCallback;
    private Handler mCallbackHandler;

    private UMCommonDeepLink() {
    }

    public static /* synthetic */ void access$000(Handler handler, InstallParamsCallback installParamsCallback, Map map) {
        callbackInstallSuccess(handler, installParamsCallback, map);
    }

    public static /* synthetic */ void access$100(Handler handler, InstallParamsCallback installParamsCallback, int i, String str) {
        callbackInstallFailure(handler, installParamsCallback, i, str);
    }

    private static Map<String, Object> buildHandleOpenURLParams(Uri uri) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null) {
            for (String str : queryParameterNames) {
                map2.put(str, uri.getQueryParameter(str));
            }
        }
        map.put("install_params", map2);
        String path = uri.getPath();
        if (!TextUtils.isEmpty(path)) {
            map.put("install_path", path);
        }
        return map;
    }

    private static void callbackInstallFailure(Handler handler, InstallParamsCallback installParamsCallback, int i, String str) {
        if (installParamsCallback == null) {
            return;
        }
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [deeplink] callbackInstallFailure: code=" + i + ", msg=" + str);
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.post(new UMCommonDeepLink$4(installParamsCallback, i, str));
    }

    private static void callbackInstallSuccess(Handler handler, InstallParamsCallback installParamsCallback, Map<String, Object> map) {
        if (installParamsCallback == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("--->>> [deeplink] callbackInstallSuccess: params=");
        sb.append(map != null ? map.toString() : "null");
        UMRTLog.i(UMRTLog.RTLOG_TAG, sb.toString());
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.post(new UMCommonDeepLink$3(installParamsCallback, map));
    }

    private static String[] decryptPasteboardString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("um:")) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: no 'um:' prefix, not umeng content, ignore");
            return null;
        }
        try {
            String str2 = UMConfigure.sAppkey;
            if (TextUtils.isEmpty(str2)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: appkey is empty, call handlePasteboardURL after UMConfigure.init");
                return null;
            }
            try {
                byte[] bArrDecode = Base64.decode(str.substring(3), 0);
                if (bArrDecode != null && bArrDecode.length != 0) {
                    byte[] bArrA = ay.a(bArrDecode, str2.getBytes("UTF-8"));
                    if (isGzipped(bArrA)) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        ay.b(bArrA, byteArrayOutputStream);
                        bArrA = byteArrayOutputStream.toByteArray();
                    }
                    if (bArrA != null && bArrA.length != 0) {
                        String str3 = new String(bArrA, "UTF-8");
                        int iIndexOf = str3.indexOf(124);
                        if (iIndexOf > 0 && iIndexOf != str3.length() - 1) {
                            String strSubstring = str3.substring(0, iIndexOf);
                            String strSubstring2 = str3.substring(iIndexOf + 1);
                            if (!TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strSubstring2)) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: decrypt success, timestamp=".concat(strSubstring));
                                return new String[]{strSubstring, strSubstring2};
                            }
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: timestamp or url is empty");
                            return null;
                        }
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: plain text is not in 'timestamp|url' format");
                        return null;
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: decrypt/ungzip result is empty");
                    return null;
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: base64 decode result is empty");
                return null;
            } catch (Throwable unused) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: base64 decode failed");
                return null;
            }
        } catch (Throwable th) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: decrypt error: " + th.getMessage());
            return null;
        }
    }

    private void dispatchAttribution(Context context, String str, String str2, String str3, String str4) {
        UMCommonDeepLink$a uMCommonDeepLink$a = new UMCommonDeepLink$a(context, str, str2, str3, str4);
        if (UMConfigure.needSendZcfgEnv(context)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] dispatchAttribution: pending for ZERO_RECV_RESPONSE");
            sPendingAttribution = uMCommonDeepLink$a;
        } else if (!UMConfigure.getInitStatus()) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] dispatchAttribution: pending for SDK init");
            sPendingAttribution = uMCommonDeepLink$a;
        } else if (TextUtils.isEmpty(ab.a().d(context))) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] dispatchAttribution: pending for START_SESSION (sessionId empty)");
            sPendingAttribution = uMCommonDeepLink$a;
        } else {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] dispatchAttribution: execute immediately");
            UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.I, com.umeng.commonsdk.internal.b.a(context).a(), uMCommonDeepLink$a);
        }
    }

    private void dispatchInstallRequest(Context context, Handler handler, InstallParamsCallback installParamsCallback) {
        UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.H, com.umeng.commonsdk.internal.b.a(context).a(), new UMCommonDeepLink$b(context, handler, installParamsCallback));
    }

    public static void executeAttributionReport(Object obj) {
        if (obj instanceof UMCommonDeepLink$a) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] executeAttributionReport: start");
            UMCommonDeepLink$a uMCommonDeepLink$a = (UMCommonDeepLink$a) obj;
            d.a(uMCommonDeepLink$a.a, uMCommonDeepLink$a.b, uMCommonDeepLink$a.c, uMCommonDeepLink$a.d, uMCommonDeepLink$a.e);
        }
    }

    public static void executeInstallRequest(Object obj) {
        if (obj instanceof UMCommonDeepLink$b) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] executeInstallRequest: start DDL request");
            UMCommonDeepLink$b uMCommonDeepLink$b = (UMCommonDeepLink$b) obj;
            Context context = uMCommonDeepLink$b.a;
            Handler handler = uMCommonDeepLink$b.b;
            InstallParamsCallback installParamsCallback = uMCommonDeepLink$b.c;
            try {
                g.a(h.a(context), new UMCommonDeepLink$2(context, handler, installParamsCallback));
            } catch (Throwable th) {
                callbackInstallFailure(handler, installParamsCallback, -4, "Request error: " + th.getMessage());
            }
        }
    }

    public static UMCommonDeepLink getInstance() {
        if (sInstance == null) {
            synchronized (UMCommonDeepLink.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new UMCommonDeepLink();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public static void handleTimeout(Object obj) {
        if (obj instanceof UMCommonDeepLink$b) {
            UMCommonDeepLink$b uMCommonDeepLink$b = (UMCommonDeepLink$b) obj;
            if (uMCommonDeepLink$b.d) {
                return;
            }
            uMCommonDeepLink$b.d = true;
            sPendingInstall = null;
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [deeplink] timeout: callback with error");
            callbackInstallFailure(uMCommonDeepLink$b.b, uMCommonDeepLink$b.c, -5, "处理超时。");
        }
    }

    private static boolean isGzipped(byte[] bArr) {
        return bArr != null && bArr.length >= 2 && bArr[0] == 31 && bArr[1] == -117;
    }

    public static void processPendingAttributionOnSessionStart(Context context) {
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        UMCommonDeepLink$a uMCommonDeepLink$a = sPendingAttribution;
        if (uMCommonDeepLink$a == null || uMCommonDeepLink$a.f) {
            return;
        }
        uMCommonDeepLink$a.f = true;
        sPendingAttribution = null;
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processPendingOnSessionStart: dispatch attribution report");
        UMWorkDispatch.sendEvent(applicationContext, com.umeng.commonsdk.internal.a.I, com.umeng.commonsdk.internal.b.a(applicationContext).a(), uMCommonDeepLink$a);
    }

    public static void processPendingTasks(Context context) {
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        UMCommonDeepLink$b uMCommonDeepLink$b = sPendingInstall;
        if (uMCommonDeepLink$b != null && !uMCommonDeepLink$b.d) {
            uMCommonDeepLink$b.d = true;
            sPendingInstall = null;
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processPending: dispatch install request");
            getInstance().dispatchInstallRequest(applicationContext, uMCommonDeepLink$b.b, uMCommonDeepLink$b.c);
        }
        UMCommonDeepLink$a uMCommonDeepLink$a = sPendingAttribution;
        if (uMCommonDeepLink$a == null || uMCommonDeepLink$a.f) {
            return;
        }
        if (TextUtils.isEmpty(ab.a().d(applicationContext))) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processPending: attribution held, sessionId still empty, wait for START_SESSION");
            return;
        }
        uMCommonDeepLink$a.f = true;
        sPendingAttribution = null;
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processPending: dispatch attribution report");
        UMWorkDispatch.sendEvent(applicationContext, com.umeng.commonsdk.internal.a.I, com.umeng.commonsdk.internal.b.a(applicationContext).a(), uMCommonDeepLink$a);
    }

    private boolean processUrlInternal(Context context, String str, String str2, String str3) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Context applicationContext = context.getApplicationContext();
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("_umlnk_refid");
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processUrl: urlKey=" + str2 + ", url=" + str);
                if (TextUtils.isEmpty(queryParameter)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processUrl: no _umlnk_refid found");
                    return false;
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processUrl: _umlnk_refid=" + queryParameter);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processUrl: callback ".concat(this.mCallback != null ? "will fire" : "is null, skip"));
                if (this.mCallback != null) {
                    Map<String, Object> mapBuildHandleOpenURLParams = buildHandleOpenURLParams(uri);
                    Handler handler = this.mCallbackHandler;
                    if (handler == null) {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.post(new UMCommonDeepLink$1(this, this.mCallback, mapBuildHandleOpenURLParams));
                }
                dispatchAttribution(applicationContext, str, queryParameter, str2, str3);
                return true;
            } catch (Throwable th) {
                UMCrashManager.reportCrash(context, th);
            }
        }
        return false;
    }

    private void scheduleTimeout(Context context, UMCommonDeepLink$b uMCommonDeepLink$b) {
        UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.J, com.umeng.commonsdk.internal.b.a(context).a(), uMCommonDeepLink$b, 5000L);
    }

    public void getInstallParams(Context context, Handler handler, InstallParamsCallback installParamsCallback) {
        Map<String, Object> mapA;
        if (context == null || installParamsCallback == null) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (e.b(applicationContext) && (mapA = e.a(applicationContext)) != null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] getInstallParams: cache hit");
                callbackInstallSuccess(handler, installParamsCallback, mapA);
                return;
            }
            if (UMConfigure.needSendZcfgEnv(applicationContext)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] getInstallParams: pending for ZERO_RECV_RESPONSE");
                UMCommonDeepLink$b uMCommonDeepLink$b = new UMCommonDeepLink$b(applicationContext, handler, installParamsCallback);
                sPendingInstall = uMCommonDeepLink$b;
                scheduleTimeout(applicationContext, uMCommonDeepLink$b);
                return;
            }
            if (UMConfigure.getInitStatus()) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] getInstallParams: execute immediately");
                dispatchInstallRequest(applicationContext, handler, installParamsCallback);
            } else {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] getInstallParams: pending for LOAD_CFGFD_COMPLETE");
                UMCommonDeepLink$b uMCommonDeepLink$b2 = new UMCommonDeepLink$b(applicationContext, handler, installParamsCallback);
                sPendingInstall = uMCommonDeepLink$b2;
                scheduleTimeout(applicationContext, uMCommonDeepLink$b2);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
            callbackInstallFailure(handler, installParamsCallback, -3, "内部错误。");
        }
    }

    public boolean handleOpenURL(Context context, Uri uri) {
        if (uri == null) {
            return false;
        }
        return handleOpenURL(context, uri.toString());
    }

    public boolean handlePasteboardURL(Context context, String str) {
        String[] strArrDecryptPasteboardString;
        if (context == null || (strArrDecryptPasteboardString = decryptPasteboardString(str)) == null) {
            return false;
        }
        return processUrlInternal(context, strArrDecryptPasteboardString[1], "pb_url", strArrDecryptPasteboardString[0]);
    }

    public void setCallback(UMCommonDeepLinkCallback uMCommonDeepLinkCallback, Handler handler) {
        this.mCallback = uMCommonDeepLinkCallback;
        this.mCallbackHandler = handler;
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] setCallback: registered, handler=".concat(handler != null ? "custom" : "mainThread"));
    }

    public boolean handleOpenURL(Context context, String str) {
        return processUrlInternal(context, str, RemoteMessageConst$Notification.URL, null);
    }
}
