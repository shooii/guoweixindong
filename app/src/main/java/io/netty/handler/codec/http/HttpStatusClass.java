package io.netty.handler.codec.http;

import io.netty.util.AsciiString;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HttpStatusClass {
    private static final /* synthetic */ HttpStatusClass[] $VALUES;
    public static final HttpStatusClass CLIENT_ERROR;
    public static final HttpStatusClass INFORMATIONAL;
    public static final HttpStatusClass REDIRECTION;
    public static final HttpStatusClass SERVER_ERROR;
    public static final HttpStatusClass SUCCESS;
    public static final HttpStatusClass UNKNOWN;
    private final AsciiString defaultReasonPhrase;
    private final int max;
    private final int min;

    static {
        HttpStatusClass httpStatusClass = new HttpStatusClass("INFORMATIONAL", 0, 100, 200, "Informational");
        INFORMATIONAL = httpStatusClass;
        HttpStatusClass httpStatusClass2 = new HttpStatusClass("SUCCESS", 1, 200, 300, "Success");
        SUCCESS = httpStatusClass2;
        HttpStatusClass httpStatusClass3 = new HttpStatusClass("REDIRECTION", 2, 300, 400, "Redirection");
        REDIRECTION = httpStatusClass3;
        HttpStatusClass httpStatusClass4 = new HttpStatusClass("CLIENT_ERROR", 3, 400, 500, "Client Error");
        CLIENT_ERROR = httpStatusClass4;
        HttpStatusClass httpStatusClass5 = new HttpStatusClass("SERVER_ERROR", 4, 500, 600, "Server Error");
        SERVER_ERROR = httpStatusClass5;
        HttpStatusClass$1 httpStatusClass$1 = new HttpStatusClass$1("UNKNOWN", 5, 0, 0, "Unknown Status");
        UNKNOWN = httpStatusClass$1;
        $VALUES = new HttpStatusClass[]{httpStatusClass, httpStatusClass2, httpStatusClass3, httpStatusClass4, httpStatusClass5, httpStatusClass$1};
    }

    private HttpStatusClass(String str, int i, int i2, int i3, String str2) {
        super(str, i);
        this.min = i2;
        this.max = i3;
        this.defaultReasonPhrase = AsciiString.cached(str2);
    }

    private static int digit(char c) {
        return c - '0';
    }

    private static boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    public static HttpStatusClass valueOf(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() != 3) {
            return UNKNOWN;
        }
        char cCharAt = charSequence.charAt(0);
        return (isDigit(cCharAt) && isDigit(charSequence.charAt(1)) && isDigit(charSequence.charAt(2))) ? valueOf(digit(cCharAt) * 100) : UNKNOWN;
    }

    public static HttpStatusClass[] values() {
        return (HttpStatusClass[]) $VALUES.clone();
    }

    public boolean contains(int i) {
        return i >= this.min && i < this.max;
    }

    public AsciiString defaultReasonPhrase() {
        return this.defaultReasonPhrase;
    }

    public /* synthetic */ HttpStatusClass(String str, int i, int i2, int i3, String str2, HttpStatusClass$1 httpStatusClass$1) {
        this(str, i, i2, i3, str2);
    }

    public static HttpStatusClass valueOf(int i) {
        HttpStatusClass httpStatusClass = INFORMATIONAL;
        if (httpStatusClass.contains(i)) {
            return httpStatusClass;
        }
        HttpStatusClass httpStatusClass2 = SUCCESS;
        if (httpStatusClass2.contains(i)) {
            return httpStatusClass2;
        }
        HttpStatusClass httpStatusClass3 = REDIRECTION;
        if (httpStatusClass3.contains(i)) {
            return httpStatusClass3;
        }
        HttpStatusClass httpStatusClass4 = CLIENT_ERROR;
        if (httpStatusClass4.contains(i)) {
            return httpStatusClass4;
        }
        HttpStatusClass httpStatusClass5 = SERVER_ERROR;
        return httpStatusClass5.contains(i) ? httpStatusClass5 : UNKNOWN;
    }

    public static HttpStatusClass valueOf(String str) {
        return (HttpStatusClass) Enum.valueOf(HttpStatusClass.class, str);
    }
}
