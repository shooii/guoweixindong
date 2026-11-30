package com.bluetrum.devicemanager.log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Logger {
    public static ILogger a = null;
    public static int b = 4;

    public static void d(String str, String str2) {
        log(3, str, str2, null);
    }

    public static void e(String str, Throwable th) {
        log(6, str, "", th);
    }

    public static void i(String str, String str2) {
        log(4, str, str2, null);
    }

    public static void log(int i, String str, String str2, Throwable th) {
        ILogger iLogger = a;
        if (iLogger == null || i < b) {
            return;
        }
        iLogger.log(i, str, str2, th);
    }

    public static void setLogLevel(int i) {
        b = i;
    }

    public static void setLogger(ILogger iLogger) {
        a = iLogger;
    }

    public static void v(String str, String str2) {
        log(2, str, str2, null);
    }

    public static void w(String str, Throwable th) {
        log(5, str, "", th);
    }

    public static void wtf(String str, Throwable th) {
        log(7, str, "", th);
    }

    public static void d(String str, String str2, Throwable th) {
        log(3, str, str2, th);
    }

    public static void i(String str, String str2, Throwable th) {
        log(4, str, str2, th);
    }

    public static void v(String str, String str2, Throwable th) {
        log(2, str, str2, th);
    }

    public static void e(String str, String str2) {
        log(6, str, str2, null);
    }

    public static void w(String str, String str2, Throwable th) {
        log(5, str, str2, th);
    }

    public static void wtf(String str, String str2) {
        log(7, str, str2, null);
    }

    public static void e(String str, String str2, Throwable th) {
        log(6, str, str2, th);
    }

    public static void w(String str, String str2) {
        log(5, str, str2, null);
    }

    public static void wtf(String str, String str2, Throwable th) {
        log(7, str, str2, th);
    }
}
