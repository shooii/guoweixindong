package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface Http2Reader$Handler {
    void ackSettings();

    void alternateService(int i, String str, ByteString byteString, String str2, int i2, long j);

    void data(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException;

    void goAway(int i, ErrorCode errorCode, ByteString byteString);

    void headers(boolean z, int i, int i2, List<Header> list);

    void ping(boolean z, int i, int i2);

    void priority(int i, int i2, int i3, boolean z);

    void pushPromise(int i, int i2, List<Header> list) throws IOException;

    void rstStream(int i, ErrorCode errorCode);

    void settings(boolean z, Settings settings);

    void windowUpdate(int i, long j);
}
