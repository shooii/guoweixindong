package defpackage;

import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h95$d implements h95$e {
    @Override // defpackage.h95$e
    public /* bridge */ /* synthetic */ void a(MediaExtractor mediaExtractor, Object obj) throws IOException {
        d(mediaExtractor, (ByteBuffer) obj);
    }

    @Override // defpackage.h95$e
    public /* bridge */ /* synthetic */ void b(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        e(mediaMetadataRetriever, (ByteBuffer) obj);
    }

    public final MediaDataSource c(ByteBuffer byteBuffer) {
        return new h95$d$a(this, byteBuffer);
    }

    public void d(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) throws IOException {
        mediaExtractor.setDataSource(c(byteBuffer));
    }

    public void e(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
        mediaMetadataRetriever.setDataSource(c(byteBuffer));
    }
}
