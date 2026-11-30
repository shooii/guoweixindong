package okhttp3.internal.cache2;

import defpackage.nc2;
import defpackage.ts0;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import okio.Buffer;
import okio.ByteString;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Relay$Companion {
    public /* synthetic */ Relay$Companion(ts0 ts0Var) {
        this();
    }

    public final Relay edit(File file, Source source, ByteString byteString, long j) throws IOException {
        file.getClass();
        source.getClass();
        byteString.getClass();
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        Relay relay = new Relay(randomAccessFile, source, 0L, byteString, j, null);
        randomAccessFile.setLength(0L);
        Relay.access$writeHeader(relay, Relay.PREFIX_DIRTY, -1L, -1L);
        return relay;
    }

    public final Relay read(File file) throws IOException {
        file.getClass();
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        FileChannel channel = randomAccessFile.getChannel();
        channel.getClass();
        FileOperator fileOperator = new FileOperator(channel);
        Buffer buffer = new Buffer();
        fileOperator.read(0L, buffer, 32L);
        ByteString byteString = Relay.PREFIX_CLEAN;
        if (!nc2.a(buffer.readByteString(byteString.size()), byteString)) {
            sk5.a("unreadable cache file");
            return null;
        }
        long j = buffer.readLong();
        long j2 = buffer.readLong();
        Buffer buffer2 = new Buffer();
        fileOperator.read(32 + j, buffer2, j2);
        return new Relay(randomAccessFile, null, j, buffer2.readByteString(), 0L, null);
    }

    private Relay$Companion() {
    }
}
