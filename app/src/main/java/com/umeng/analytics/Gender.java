package com.umeng.analytics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Gender {
    public static final Gender Female;
    public static final Gender Male;
    public static final Gender Unknown;
    private static final /* synthetic */ Gender[] a;
    public int value;

    static {
        Gender$1 gender$1 = new Gender$1("Male", 0, 1);
        Male = gender$1;
        Gender$2 gender$2 = new Gender$2("Female", 1, 2);
        Female = gender$2;
        Gender$3 gender$3 = new Gender$3("Unknown", 2, 0);
        Unknown = gender$3;
        a = new Gender[]{gender$1, gender$2, gender$3};
    }

    private Gender(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static Gender getGender(int i) {
        if (i != 1) {
            return i != 2 ? Unknown : Female;
        }
        return Male;
    }

    public static com.umeng.commonsdk.statistics.proto.Gender transGender(Gender gender) {
        int i = Gender$4.a[gender.ordinal()];
        if (i != 1) {
            return i != 2 ? com.umeng.commonsdk.statistics.proto.Gender.UNKNOWN : com.umeng.commonsdk.statistics.proto.Gender.FEMALE;
        }
        return com.umeng.commonsdk.statistics.proto.Gender.MALE;
    }

    public static Gender valueOf(String str) {
        return (Gender) Enum.valueOf(Gender.class, str);
    }

    public static Gender[] values() {
        return (Gender[]) a.clone();
    }

    public int value() {
        return this.value;
    }

    public /* synthetic */ Gender(String str, int i, int i2, Gender$1 gender$1) {
        this(str, i, i2);
    }
}
