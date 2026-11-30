package io.netty.resolver;

import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface HostsFileEntriesProvider$Parser {
    HostsFileEntriesProvider parse() throws IOException;

    HostsFileEntriesProvider parse(File file, Charset... charsetArr) throws IOException;

    HostsFileEntriesProvider parse(Reader reader) throws IOException;

    HostsFileEntriesProvider parse(Charset... charsetArr) throws IOException;

    HostsFileEntriesProvider parseSilently();

    HostsFileEntriesProvider parseSilently(File file, Charset... charsetArr);

    HostsFileEntriesProvider parseSilently(Charset... charsetArr);
}
