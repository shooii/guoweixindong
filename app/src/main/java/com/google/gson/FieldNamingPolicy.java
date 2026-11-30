package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class FieldNamingPolicy implements FieldNamingStrategy {
    public static final FieldNamingPolicy IDENTITY = new FieldNamingPolicy$1("IDENTITY", 0);
    public static final FieldNamingPolicy UPPER_CAMEL_CASE = new FieldNamingPolicy$2("UPPER_CAMEL_CASE", 1);
    public static final FieldNamingPolicy UPPER_CAMEL_CASE_WITH_SPACES = new FieldNamingPolicy$3("UPPER_CAMEL_CASE_WITH_SPACES", 2);
    public static final FieldNamingPolicy UPPER_CASE_WITH_UNDERSCORES = new FieldNamingPolicy$4("UPPER_CASE_WITH_UNDERSCORES", 3);
    public static final FieldNamingPolicy LOWER_CASE_WITH_UNDERSCORES = new FieldNamingPolicy$5("LOWER_CASE_WITH_UNDERSCORES", 4);
    public static final FieldNamingPolicy LOWER_CASE_WITH_DASHES = new FieldNamingPolicy$6("LOWER_CASE_WITH_DASHES", 5);
    public static final FieldNamingPolicy LOWER_CASE_WITH_DOTS = new FieldNamingPolicy$7("LOWER_CASE_WITH_DOTS", 6);
    private static final /* synthetic */ FieldNamingPolicy[] $VALUES = $values();

    private static /* synthetic */ FieldNamingPolicy[] $values() {
        return new FieldNamingPolicy[]{IDENTITY, UPPER_CAMEL_CASE, UPPER_CAMEL_CASE_WITH_SPACES, UPPER_CASE_WITH_UNDERSCORES, LOWER_CASE_WITH_UNDERSCORES, LOWER_CASE_WITH_DASHES, LOWER_CASE_WITH_DOTS};
    }

    private FieldNamingPolicy(String str, int i) {
        super(str, i);
    }

    public static String separateCamelCase(String str, char c) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static String upperCaseFirstLetter(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    break;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i) + upperCase + str.substring(i + 1);
            }
        }
        return str;
    }

    public static FieldNamingPolicy valueOf(String str) {
        return (FieldNamingPolicy) Enum.valueOf(FieldNamingPolicy.class, str);
    }

    public static FieldNamingPolicy[] values() {
        return (FieldNamingPolicy[]) $VALUES.clone();
    }

    public /* synthetic */ FieldNamingPolicy(String str, int i, FieldNamingPolicy$1 fieldNamingPolicy$1) {
        this(str, i);
    }
}
