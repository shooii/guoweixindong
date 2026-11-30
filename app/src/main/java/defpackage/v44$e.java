package defpackage;

import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class v44$e extends u74 implements tv1 {
    final /* synthetic */ CharSequence $input;
    final /* synthetic */ int $limit;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ v44 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v44$e(v44 v44Var, CharSequence charSequence, int i, rk0 rk0Var) {
        super(2, rk0Var);
        this.this$0 = v44Var;
        this.$input = charSequence;
        this.$limit = i;
    }

    @Override // defpackage.mn
    public final rk0 create(Object obj, rk0 rk0Var) {
        v44$e v44_e = new v44$e(this.this$0, this.$input, this.$limit, rk0Var);
        v44_e.L$0 = obj;
        return v44_e;
    }

    public final Object invoke(je4 je4Var, rk0 rk0Var) {
        return ((v44$e) create(je4Var, rk0Var)).invokeSuspend(y55.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ae, code lost:
    
        if (r0.a(r4, r10) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cc, code lost:
    
        if (r0.a(r2, r10) == r1) goto L35;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0074 -> B:22:0x0075). Please report as a decompilation issue!!! */
    @Override // defpackage.mn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        Matcher matcher;
        int i2;
        String string;
        int i3;
        int iEnd;
        int i4;
        je4 je4Var = (je4) this.L$0;
        Object objB = pc2.b();
        int i5 = this.label;
        if (i5 == 0) {
            x74.b(obj);
            Matcher matcher2 = v44.access$getNativePattern$p(this.this$0).matcher(this.$input);
            if (this.$limit == 1 || !matcher2.find()) {
                String string2 = this.$input.toString();
                this.L$0 = gl4.a(je4Var);
                this.L$1 = gl4.a(matcher2);
                this.label = 1;
            } else {
                i = 0;
                matcher = matcher2;
                i2 = 0;
                string = this.$input.subSequence(i, matcher.start()).toString();
                this.L$0 = je4Var;
                this.L$1 = matcher;
                this.I$0 = i;
                this.I$1 = i2;
                this.label = 2;
                if (je4Var.a(string, this) != objB) {
                    i3 = i2;
                    iEnd = matcher.end();
                    i4 = i3 + 1;
                    if (i4 == this.$limit - 1) {
                    }
                    CharSequence charSequence = this.$input;
                    String string3 = charSequence.subSequence(iEnd, charSequence.length()).toString();
                    this.L$0 = gl4.a(je4Var);
                    this.L$1 = gl4.a(matcher);
                    this.I$0 = iEnd;
                    this.I$1 = i4;
                    this.label = 3;
                }
            }
            return objB;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                i3 = this.I$1;
                matcher = (Matcher) this.L$1;
                x74.b(obj);
                iEnd = matcher.end();
                i4 = i3 + 1;
                if (i4 == this.$limit - 1 && matcher.find()) {
                    i = iEnd;
                    i2 = i4;
                    string = this.$input.subSequence(i, matcher.start()).toString();
                    this.L$0 = je4Var;
                    this.L$1 = matcher;
                    this.I$0 = i;
                    this.I$1 = i2;
                    this.label = 2;
                    if (je4Var.a(string, this) != objB) {
                        i3 = i2;
                        iEnd = matcher.end();
                        i4 = i3 + 1;
                        if (i4 == this.$limit - 1) {
                        }
                        CharSequence charSequence2 = this.$input;
                        String string4 = charSequence2.subSequence(iEnd, charSequence2.length()).toString();
                        this.L$0 = gl4.a(je4Var);
                        this.L$1 = gl4.a(matcher);
                        this.I$0 = iEnd;
                        this.I$1 = i4;
                        this.label = 3;
                    }
                } else {
                    CharSequence charSequence3 = this.$input;
                    String string5 = charSequence3.subSequence(iEnd, charSequence3.length()).toString();
                    this.L$0 = gl4.a(je4Var);
                    this.L$1 = gl4.a(matcher);
                    this.I$0 = iEnd;
                    this.I$1 = i4;
                    this.label = 3;
                }
                return objB;
            }
            if (i5 != 3) {
                uk5.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x74.b(obj);
            return y55.a;
        }
        x74.b(obj);
        return y55.a;
    }

    @Override // defpackage.tv1
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((je4) obj, (rk0) obj2);
    }
}
