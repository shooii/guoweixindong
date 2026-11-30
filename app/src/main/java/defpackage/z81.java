package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class z81 {
    public static String a(int i) {
        if (i == -2000) {
            return "IO exception";
        }
        switch (i) {
            case -1004:
                return "Operation Failed";
            case -1003:
                return "Operation in progress";
            case -1002:
                return "File does not exist";
            case -1001:
                return "Function not supported";
            case -1000:
                return "Not initialized";
            default:
                switch (i) {
                    case -130:
                        return "Failed to open file.";
                    case -129:
                        return "Encoding failed";
                    case -128:
                        return "Abnormal output data";
                    default:
                        switch (i) {
                            case -7:
                                return "Memory allocation failed";
                            case -6:
                                return "Invalid state";
                            case -5:
                                return "Request not implemented";
                            case -4:
                                return "Corrupted stream";
                            case -3:
                                return "Internal error";
                            case -2:
                                return "Buffer too small";
                            case -1:
                                return "Invalid Argument";
                            case 0:
                                return "Success";
                            default:
                                return String.format(Locale.ENGLISH, "Unknown Error(%d)", Integer.valueOf(i));
                        }
                }
        }
    }
}
