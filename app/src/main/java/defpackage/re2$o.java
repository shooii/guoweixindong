package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$o extends re2$g {
    public final Pattern g;
    public final boolean h;

    public re2$o(String str, long j, Pattern pattern, boolean z) {
        super(str, j);
        this.g = pattern;
        this.h = z;
    }

    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        boolean zMatches = this.g.matcher(obj.toString()).matches();
        return this.h ? !zMatches : zMatches;
    }
}
