package defpackage;

import net.bitdynamic.bitdynamicapp.view.MessageListActivity$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class rx2 implements Runnable {
    public final /* synthetic */ MessageListActivity$a a;
    public final /* synthetic */ int b;

    public /* synthetic */ rx2(MessageListActivity$a messageListActivity$a, int i) {
        this.a = messageListActivity$a;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessageListActivity$a.a(this.a, this.b);
    }
}
