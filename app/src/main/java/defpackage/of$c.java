package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class of$c extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ of c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of$c(of ofVar, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = ofVar;
        this.a = contentResolver;
        this.b = uri;
    }

    public void a() {
        this.a.registerContentObserver(this.b, false, this);
    }

    public void b() {
        this.a.unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        of ofVar = this.c;
        of.d(ofVar, nf.f(of.e(ofVar), of.a(this.c), of.b(this.c)));
    }
}
