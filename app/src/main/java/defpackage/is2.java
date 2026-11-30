package defpackage;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class is2 implements fs2 {
    public final Matcher a;
    public final CharSequence b;
    public final es2 c;

    public is2(Matcher matcher, CharSequence charSequence) {
        matcher.getClass();
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new is2$a(this);
    }

    public static final /* synthetic */ MatchResult b(is2 is2Var) {
        return is2Var.c();
    }

    @Override // defpackage.fs2
    public ba2 a() {
        return w44.c(c());
    }

    public final MatchResult c() {
        return this.a;
    }

    @Override // defpackage.fs2
    public fs2 next() {
        int iEnd = c().end() + (c().end() == c().start() ? 1 : 0);
        if (iEnd > this.b.length()) {
            return null;
        }
        Matcher matcher = this.a.pattern().matcher(this.b);
        matcher.getClass();
        return w44.a(matcher, iEnd, this.b);
    }
}
