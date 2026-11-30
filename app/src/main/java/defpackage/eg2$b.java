package defpackage;

import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum eg2$b {
    Null,
    Boolean,
    Object,
    Array,
    Number,
    String,
    Integer,
    Enum,
    Const,
    OneOf,
    AllOf,
    AnyOf,
    Any;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static eg2$b of(String str) {
        if (str == null) {
            return null;
        }
        byte b = -1;
        switch (str.hashCode()) {
            case -1950496919:
                if (str.equals("Number")) {
                    b = 0;
                }
                break;
            case -1939501217:
                if (str.equals("Object")) {
                    b = 1;
                }
                break;
            case -1808118735:
                if (str.equals("String")) {
                    b = 2;
                }
                break;
            case -1034364087:
                if (str.equals("number")) {
                    b = 3;
                }
                break;
            case -1023368385:
                if (str.equals("object")) {
                    b = 4;
                }
                break;
            case -891985903:
                if (str.equals("string")) {
                    b = 5;
                }
                break;
            case -672261858:
                if (str.equals("Integer")) {
                    b = 6;
                }
                break;
            case 2439591:
                if (str.equals("Null")) {
                    b = 7;
                }
                break;
            case 3392903:
                if (str.equals("null")) {
                    b = 8;
                }
                break;
            case 63537721:
                if (str.equals("Array")) {
                    b = 9;
                }
                break;
            case 64711720:
                if (str.equals("boolean")) {
                    b = 10;
                }
                break;
            case 93090393:
                if (str.equals("array")) {
                    b = Command.INFO_AUTO_ANSWER;
                }
                break;
            case 1729365000:
                if (str.equals("Boolean")) {
                    b = 12;
                }
                break;
            case 1958052158:
                if (str.equals("integer")) {
                    b = Command.INFO_IS_TWS;
                }
                break;
        }
        switch (b) {
            case 0:
            case 3:
                return Number;
            case 1:
            case 4:
                return Object;
            case 2:
            case 5:
                return String;
            case 6:
            case 13:
                return Integer;
            case 7:
            case 8:
                return Null;
            case 9:
            case 11:
                return Array;
            case 10:
            case 12:
                return Boolean;
            default:
                return null;
        }
    }
}
