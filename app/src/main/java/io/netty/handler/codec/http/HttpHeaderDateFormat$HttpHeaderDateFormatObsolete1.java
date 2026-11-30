package io.netty.handler.codec.http;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpHeaderDateFormat$HttpHeaderDateFormatObsolete1 extends SimpleDateFormat {
    private static final long serialVersionUID = -3178072504225114298L;

    public HttpHeaderDateFormat$HttpHeaderDateFormatObsolete1() {
        super("E, dd-MMM-yy HH:mm:ss z", Locale.ENGLISH);
        setTimeZone(TimeZone.getTimeZone("GMT"));
    }
}
