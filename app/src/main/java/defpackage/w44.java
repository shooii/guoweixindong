package defpackage;

import java.util.Iterator;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class w44 {
    public static final /* synthetic */ fs2 a(Matcher matcher, int i, CharSequence charSequence) {
        return f(matcher, i, charSequence);
    }

    public static final /* synthetic */ fs2 b(Matcher matcher, CharSequence charSequence) {
        return g(matcher, charSequence);
    }

    public static final /* synthetic */ ba2 c(MatchResult matchResult) {
        return h(matchResult);
    }

    public static final /* synthetic */ ba2 d(MatchResult matchResult, int i) {
        return i(matchResult, i);
    }

    public static final /* synthetic */ int e(Iterable iterable) {
        return j(iterable);
    }

    public static final fs2 f(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new is2(matcher, charSequence);
        }
        return null;
    }

    public static final fs2 g(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new is2(matcher, charSequence);
        }
        return null;
    }

    public static final ba2 h(MatchResult matchResult) {
        return l34.g(matchResult.start(), matchResult.end());
    }

    public static final ba2 i(MatchResult matchResult, int i) {
        return l34.g(matchResult.start(i), matchResult.end(i));
    }

    public static final int j(Iterable iterable) {
        Iterator it = iterable.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= ((mq1) it.next()).getValue();
        }
        return value;
    }
}
