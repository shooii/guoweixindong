package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class v44 implements Serializable {
    public static final v44$a Companion = new v44$a(null);
    private Set<? extends x44> _options;
    private final Pattern nativePattern;

    /* JADX WARN: Illegal instructions before constructor call */
    public v44(String str, x44 x44Var) {
        str.getClass();
        x44Var.getClass();
        Pattern patternCompile = Pattern.compile(str, v44$a.a(Companion, x44Var.getValue()));
        patternCompile.getClass();
        this(patternCompile);
    }

    public static fs2 a(v44 v44Var, CharSequence charSequence, int i) {
        return v44Var.find(charSequence, i);
    }

    public static final /* synthetic */ Pattern access$getNativePattern$p(v44 v44Var) {
        return v44Var.nativePattern;
    }

    public static /* synthetic */ fs2 find$default(v44 v44Var, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return v44Var.find(charSequence, i);
    }

    public static /* synthetic */ he4 findAll$default(v44 v44Var, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return v44Var.findAll(charSequence, i);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    public static /* synthetic */ List split$default(v44 v44Var, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return v44Var.split(charSequence, i);
    }

    public static /* synthetic */ he4 splitToSequence$default(v44 v44Var, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return v44Var.splitToSequence(charSequence, i);
    }

    private final Object writeReplace() {
        String strPattern = this.nativePattern.pattern();
        strPattern.getClass();
        return new v44$b(strPattern, this.nativePattern.flags());
    }

    public final boolean containsMatchIn(CharSequence charSequence) {
        charSequence.getClass();
        return this.nativePattern.matcher(charSequence).find();
    }

    public final fs2 find(CharSequence charSequence, int i) {
        charSequence.getClass();
        Matcher matcher = this.nativePattern.matcher(charSequence);
        matcher.getClass();
        return w44.a(matcher, i, charSequence);
    }

    public final he4 findAll(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i >= 0 && i <= charSequence.length()) {
            return oe4.f(new u44(this, charSequence, i), v44$c.INSTANCE);
        }
        t44.a("Start index out of bounds: ", i, ", input length: ", charSequence.length());
        return null;
    }

    public final Set<x44> getOptions() {
        Set set = this._options;
        if (set != null) {
            return set;
        }
        int iFlags = this.nativePattern.flags();
        EnumSet enumSetAllOf = EnumSet.allOf(x44.class);
        enumSetAllOf.getClass();
        mf0.E(enumSetAllOf, new v44$d(iFlags));
        Set<x44> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        setUnmodifiableSet.getClass();
        this._options = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    public final String getPattern() {
        String strPattern = this.nativePattern.pattern();
        strPattern.getClass();
        return strPattern;
    }

    public final fs2 matchAt(CharSequence charSequence, int i) {
        charSequence.getClass();
        Matcher matcherRegion = this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length());
        if (matcherRegion.lookingAt()) {
            return new is2(matcherRegion, charSequence);
        }
        return null;
    }

    public final fs2 matchEntire(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.nativePattern.matcher(charSequence);
        matcher.getClass();
        return w44.b(matcher, charSequence);
    }

    public final boolean matches(CharSequence charSequence) {
        charSequence.getClass();
        return this.nativePattern.matcher(charSequence).matches();
    }

    public final boolean matchesAt(CharSequence charSequence, int i) {
        charSequence.getClass();
        return this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length()).lookingAt();
    }

    public final String replace(CharSequence charSequence, Function1 function1) {
        charSequence.getClass();
        function1.getClass();
        int iIntValue = 0;
        fs2 fs2VarFind$default = find$default(this, charSequence, 0, 2, null);
        if (fs2VarFind$default == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, iIntValue, fs2VarFind$default.a().j().intValue());
            sb.append((CharSequence) function1.invoke(fs2VarFind$default));
            iIntValue = fs2VarFind$default.a().i().intValue() + 1;
            fs2VarFind$default = fs2VarFind$default.next();
            if (iIntValue >= length) {
                break;
            }
        } while (fs2VarFind$default != null);
        if (iIntValue < length) {
            sb.append(charSequence, iIntValue, length);
        }
        return sb.toString();
    }

    public final String replaceFirst(CharSequence charSequence, String str) {
        charSequence.getClass();
        str.getClass();
        String strReplaceFirst = this.nativePattern.matcher(charSequence).replaceFirst(str);
        strReplaceFirst.getClass();
        return strReplaceFirst;
    }

    public final List<String> split(CharSequence charSequence, int i) {
        charSequence.getClass();
        cp4.h0(i);
        Matcher matcher = this.nativePattern.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return gf0.e(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i > 0 ? l34.c(i, 10) : 10);
        int i2 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i2 >= 0 && arrayList.size() == i2) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public final he4 splitToSequence(CharSequence charSequence, int i) {
        charSequence.getClass();
        cp4.h0(i);
        return le4.b(new v44$e(this, charSequence, i, null));
    }

    public final Pattern toPattern() {
        return this.nativePattern;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        string.getClass();
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v44(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this(patternCompile);
    }

    public v44(Pattern pattern) {
        pattern.getClass();
        this.nativePattern = pattern;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v44(String str, Set<? extends x44> set) {
        str.getClass();
        set.getClass();
        Pattern patternCompile = Pattern.compile(str, v44$a.a(Companion, w44.e(set)));
        patternCompile.getClass();
        this(patternCompile);
    }

    public final String replace(CharSequence charSequence, String str) {
        charSequence.getClass();
        str.getClass();
        String strReplaceAll = this.nativePattern.matcher(charSequence).replaceAll(str);
        strReplaceAll.getClass();
        return strReplaceAll;
    }
}
