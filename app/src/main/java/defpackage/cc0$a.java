package defpackage;

import android.accounts.Account;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class cc0$a {
    public Account a;
    public ud b;
    public String c;
    public String d;
    public final ph4 e = ph4.k;

    public cc0 a() {
        return new cc0(this.a, this.b, null, 0, null, this.c, this.d, this.e, false);
    }

    public cc0$a b(String str) {
        this.c = str;
        return this;
    }

    public final cc0$a c(Collection collection) {
        ud udVar = this.b;
        if (udVar == null) {
            udVar = new ud();
            this.b = udVar;
        }
        udVar.addAll(collection);
        return this;
    }

    public final cc0$a d(Account account) {
        this.a = account;
        return this;
    }

    public final cc0$a e(String str) {
        this.d = str;
        return this;
    }
}
