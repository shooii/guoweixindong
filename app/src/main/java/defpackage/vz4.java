package defpackage;

import com.bluetrum.devicemanager.cmd.request.TlvRequest;
import java.io.ByteArrayOutputStream;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class vz4 implements BiConsumer {
    public final /* synthetic */ ByteArrayOutputStream a;

    public /* synthetic */ vz4(ByteArrayOutputStream byteArrayOutputStream) {
        this.a = byteArrayOutputStream;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        TlvRequest.a(this.a, (Byte) obj, (byte[]) obj2);
    }
}
