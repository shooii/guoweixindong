package com.microsoft.cognitiveservices.speech.util;

import defpackage.lj5;
import defpackage.uk5;
import defpackage.xm5;
import java.io.File;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Contracts {
    private static final native String getErrorCallStack(long j);

    private static final native int getErrorCode(long j);

    private static final native String getErrorMessage(long j);

    public static void logErrorIfFail(long j) {
        if (j != 0) {
            int errorCode = getErrorCode(j);
            if (getErrorMessage(j) == "") {
                Integer.toString(errorCode);
            }
            releaseErrorHandle(j);
        }
    }

    private static final native long releaseErrorHandle(long j);

    public static void throwIfDirectoryDoesNotExist(String str, String str2) {
        throwIfNullOrWhitespace(str, str2);
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            return;
        }
        xm5.a(str2);
    }

    public static void throwIfFail(long j) {
        if (j != 0) {
            int errorCode = getErrorCode(j);
            String errorMessage = getErrorMessage(j);
            if (errorMessage == "") {
                errorMessage = "Exception with an error code:" + Integer.toString(errorCode);
            }
            releaseErrorHandle(j);
            tl5.a(errorMessage);
        }
    }

    public static void throwIfFileDoesNotExist(String str, String str2) {
        throwIfNullOrWhitespace(str, str2);
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            return;
        }
        xm5.a(str2);
    }

    public static void throwIfIllegalLanguage(String str, String str2) {
        throwIfNullOrWhitespace(str, str2);
    }

    public static void throwIfIllegalSubscriptionKey(String str, String str2) {
        throwIfNullOrWhitespace(str, str2);
    }

    public static void throwIfNull(long j, String str) {
        if (j != 0) {
            return;
        }
        lj5.a(str);
    }

    public static void throwIfNullOrWhitespace(String str, String str2) {
        if (str == null) {
            lj5.a(str2);
        } else if (str.length() == 0 || str.trim().length() == 0) {
            xm5.a(str2);
        }
    }

    public static void throwIfStateIsTrue(Boolean bool, String str) {
        if (!bool.booleanValue()) {
            return;
        }
        uk5.a(str);
    }

    public static void throwIfNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        lj5.a(str);
    }
}
