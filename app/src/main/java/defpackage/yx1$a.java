package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yx1$a implements Appendable {
    public final Appendable a;
    public boolean b = true;

    public yx1$a(Appendable appendable) {
        this.a = appendable;
    }

    public final CharSequence a(CharSequence charSequence) {
        return charSequence == null ? "" : charSequence;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
        CharSequence charSequenceA = a(charSequence);
        boolean z = false;
        if (this.b) {
            this.b = false;
            this.a.append("  ");
        }
        if (charSequenceA.length() > 0 && charSequenceA.charAt(i2 - 1) == '\n') {
            z = true;
        }
        this.b = z;
        this.a.append(charSequenceA, i, i2);
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence) {
        CharSequence charSequenceA = a(charSequence);
        return append(charSequenceA, 0, charSequenceA.length());
    }

    @Override // java.lang.Appendable
    public Appendable append(char c) throws IOException {
        if (this.b) {
            this.b = false;
            this.a.append("  ");
        }
        this.b = c == '\n';
        this.a.append(c);
        return this;
    }
}
