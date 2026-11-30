package com.tencent.trtc.hardwareearmonitor.honor;

import com.tencent.liteav.base.util.LiteavLog;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorLogUtils {
    public static final int DEBUG = 4;
    public static final int ERROR = 1;
    private static final String ERROR_MESSAGE = "log message error : ";
    public static final int INFO = 3;
    public static final int LOG_LEVEL = 6;
    public static final int VERBOSE = 5;
    public static final int WARN = 2;

    private HonorLogUtils() {
    }

    public static <T> void debug(String str, String str2, T... tArr) {
        if (str2 != null) {
            LiteavLog.d(str, getMessageString(str2, tArr));
        }
    }

    public static <T> void error(String str, String str2, T... tArr) {
        if (str2 != null) {
            LiteavLog.e(str, getMessageString(str2, tArr));
        }
    }

    private static <T> String getMessageString(String str, T[] tArr) {
        try {
            return String.format(Locale.ENGLISH, str.replaceAll("\\{\\}", "%s"), tArr);
        } catch (IllegalFormatException | PatternSyntaxException e) {
            return ERROR_MESSAGE + e.getMessage();
        }
    }

    public static <T> void info(String str, String str2, T... tArr) {
        if (str2 != null) {
            LiteavLog.i(str, getMessageString(str2, tArr));
        }
    }

    public static void verbose(String str, String str2) {
        LiteavLog.v(str, str2);
    }

    public static void warn(String str, String str2) {
        LiteavLog.w(str, str2);
    }

    public static void debug(String str, String str2) {
        LiteavLog.d(str, str2);
    }

    public static void error(String str, String str2) {
        LiteavLog.e(str, str2);
    }

    public static void info(String str, String str2) {
        LiteavLog.i(str, str2);
    }
}
