package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c55$c {
    public static final String[] a;
    public static final String[] b;

    static {
        String[] strArr = new String[128];
        for (char c = 0; c < 128; c = (char) (c + 1)) {
            strArr[c] = Character.toString(c);
        }
        a = strArr;
        String[] strArr2 = new String[9025];
        for (char c2 = ' '; c2 <= '~'; c2 = (char) (c2 + 1)) {
            for (char c3 = ' '; c3 <= '~'; c3 = (char) (c3 + 1)) {
                strArr2[((c2 - ' ') * 95) + (c3 - ' ')] = new String(new char[]{c2, c3});
            }
        }
        b = strArr2;
    }
}
