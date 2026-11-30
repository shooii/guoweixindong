package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zm2 implements ym2 {
    public final LocaleList a;

    public zm2(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // defpackage.ym2
    public String a() {
        return this.a.toLanguageTags();
    }

    @Override // defpackage.ym2
    public Object b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return this.a.equals(((ym2) obj).b());
    }

    @Override // defpackage.ym2
    public Locale get(int i) {
        return this.a.get(i);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.ym2
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // defpackage.ym2
    public int size() {
        return this.a.size();
    }

    public String toString() {
        return this.a.toString();
    }
}
