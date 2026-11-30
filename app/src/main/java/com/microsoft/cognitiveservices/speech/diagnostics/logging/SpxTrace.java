package com.microsoft.cognitiveservices.speech.diagnostics.logging;

import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SpxTrace {
    private static final int __SPX_TRACE_LEVEL_ERROR = 2;
    private static final int __SPX_TRACE_LEVEL_INFO = 8;
    private static final int __SPX_TRACE_LEVEL_VERBOSE = 16;
    private static final int __SPX_TRACE_LEVEL_WARNING = 4;

    static {
        try {
            Class.forName(SpeechConfig.class.getName());
        } catch (ClassNotFoundException e) {
            d43.a(e);
        }
    }

    private SpxTrace() {
    }

    public static void SPX_TRACE_ERROR(String str) {
        SpxTrace$CallerInfo callerInfo = getCallerInfo();
        SPX_TRACE_ERROR(str, args(new Object[0]), callerInfo.lineNumber, callerInfo.fileName);
    }

    private static void SPX_TRACE_HELPER(int i, String str, String str2, Object[] objArr, int i2, String str3) {
        Contracts.throwIfNull(str, "title");
        Contracts.throwIfNull(str2, "format");
        Contracts.throwIfNull(objArr, "args");
        Contracts.throwIfNull(str3, "file");
        Contracts.throwIfFail(logTraceString(i, str, str3, i2, String.format(str2, objArr)));
    }

    public static void SPX_TRACE_INFO(String str) {
        SpxTrace$CallerInfo callerInfo = getCallerInfo();
        SPX_TRACE_INFO(str, args(new Object[0]), callerInfo.lineNumber, callerInfo.fileName);
    }

    public static void SPX_TRACE_VERBOSE(String str) {
        SpxTrace$CallerInfo callerInfo = getCallerInfo();
        SPX_TRACE_VERBOSE(str, args(new Object[0]), callerInfo.lineNumber, callerInfo.fileName);
    }

    public static void SPX_TRACE_WARNING(String str) {
        SpxTrace$CallerInfo callerInfo = getCallerInfo();
        SPX_TRACE_WARNING(str, args(new Object[0]), callerInfo.lineNumber, callerInfo.fileName);
    }

    private static SpxTrace$CallerInfo getCallerInfo() {
        String str = "";
        int lineNumber = 0;
        try {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[2];
            if (stackTraceElement != null) {
                String fileName = stackTraceElement.getFileName();
                try {
                    lineNumber = stackTraceElement.getLineNumber();
                    if (fileName != null) {
                        str = fileName;
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
        return new SpxTrace$CallerInfo(str, lineNumber);
    }

    private static final native long logTraceString(int i, String str, String str2, int i2, String str3);

    public static void SPX_TRACE_ERROR(String str, Object[] objArr, int i, String str2) {
        SPX_TRACE_HELPER(2, "SPX_TRACE_ERROR", str, objArr, i, str2);
    }

    public static void SPX_TRACE_INFO(String str, Object[] objArr, int i, String str2) {
        SPX_TRACE_HELPER(8, "SPX_TRACE_INFO", str, objArr, i, str2);
    }

    public static void SPX_TRACE_VERBOSE(String str, Object[] objArr, int i, String str2) {
        SPX_TRACE_HELPER(16, "SPX_TRACE_VERBOSE", str, objArr, i, str2);
    }

    public static void SPX_TRACE_WARNING(String str, Object[] objArr, int i, String str2) {
        SPX_TRACE_HELPER(4, "SPX_TRACE_WARNING", str, objArr, i, str2);
    }

    private static Object[] args(Object... objArr) {
        return objArr;
    }
}
