package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum bo0$d {
    DATE_FORMAT_10_DASH("yyyy-MM-dd", 10),
    DATE_FORMAT_10_SLASH("yyyy/MM/dd", 10),
    DATE_FORMAT_10_DOT("dd.MM.yyyy", 10),
    DATE_TIME_FORMAT_19_DASH("yyyy-MM-dd HH:mm:ss", 19),
    DATE_TIME_FORMAT_19_DASH_T("yyyy-MM-dd'T'HH:mm:ss", 19),
    DATE_TIME_FORMAT_19_SLASH("yyyy/MM/dd HH:mm:ss", 19),
    DATE_TIME_FORMAT_19_DOT("dd.MM.yyyy HH:mm:ss", 19);

    public final int length;
    public final String pattern;

    bo0$d(String str, int i) {
        this.pattern = str;
        this.length = i;
    }
}
