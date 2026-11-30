package defpackage;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class v44$b implements Serializable {
    public static final v44$b$a Companion = new v44$b$a(null);
    private static final long serialVersionUID = 0;
    private final int flags;
    private final String pattern;

    public v44$b(String str, int i) {
        str.getClass();
        this.pattern = str;
        this.flags = i;
    }

    private final Object readResolve() {
        Pattern patternCompile = Pattern.compile(this.pattern, this.flags);
        patternCompile.getClass();
        return new v44(patternCompile);
    }

    public final int getFlags() {
        return this.flags;
    }

    public final String getPattern() {
        return this.pattern;
    }
}
