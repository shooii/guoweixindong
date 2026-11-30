package defpackage;

import com.bluetrum.devicemanager.cmd.payloadhandler.TlvResponsePayloadHandler;
import java.util.HashMap;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class zz4 implements BiConsumer {
    public final /* synthetic */ HashMap a;

    public /* synthetic */ zz4(HashMap map) {
        this.a = map;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        TlvResponsePayloadHandler.a(this.a, (Byte) obj, (byte[]) obj2);
    }
}
