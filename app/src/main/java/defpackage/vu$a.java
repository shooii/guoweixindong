package defpackage;

import com.bumptech.glide.load.data.a;
import com.bumptech.glide.load.data.a$a;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vu$a implements a$a {
    @Override // com.bumptech.glide.load.data.a$a
    public Class a() {
        return ByteBuffer.class;
    }

    @Override // com.bumptech.glide.load.data.a$a
    public /* bridge */ /* synthetic */ a b(Object obj) {
        return c((ByteBuffer) obj);
    }

    public a c(ByteBuffer byteBuffer) {
        return new vu(byteBuffer);
    }
}
