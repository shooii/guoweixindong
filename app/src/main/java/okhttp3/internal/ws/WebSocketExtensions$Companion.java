package okhttp3.internal.ws;

import defpackage.ap4;
import defpackage.cp4;
import defpackage.ts0;
import defpackage.zo4;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import okhttp3.Headers;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class WebSocketExtensions$Companion {
    public /* synthetic */ WebSocketExtensions$Companion(ts0 ts0Var) {
        this();
    }

    public final WebSocketExtensions parse(Headers headers) throws IOException {
        headers.getClass();
        int size = headers.size();
        boolean z = false;
        Integer numJ = null;
        boolean z2 = false;
        Integer numJ2 = null;
        boolean z3 = false;
        boolean z4 = false;
        for (int i = 0; i < size; i++) {
            if (ap4.p(headers.name(i), "Sec-WebSocket-Extensions", true)) {
                String strValue = headers.value(i);
                int i2 = 0;
                while (i2 < strValue.length()) {
                    int i3 = i2;
                    int iDelimiterOffset$default = Util.delimiterOffset$default(strValue, StringUtil.COMMA, i3, 0, 4, (Object) null);
                    int iDelimiterOffset = Util.delimiterOffset(strValue, ';', i3, iDelimiterOffset$default);
                    String strTrimSubstring = Util.trimSubstring(strValue, i3, iDelimiterOffset);
                    int i4 = iDelimiterOffset + 1;
                    if (!ap4.p(strTrimSubstring, "permessage-deflate", true)) {
                        i2 = i4;
                        z4 = true;
                    } else if (z) {
                        z4 = true;
                    } else {
                        z4 = true;
                        while (i4 < iDelimiterOffset$default) {
                            int iDelimiterOffset2 = Util.delimiterOffset(strValue, ';', i4, iDelimiterOffset$default);
                            int iDelimiterOffset3 = Util.delimiterOffset(strValue, '=', i4, iDelimiterOffset2);
                            String strTrimSubstring2 = Util.trimSubstring(strValue, i4, iDelimiterOffset3);
                            String strF0 = iDelimiterOffset3 < iDelimiterOffset2 ? cp4.f0(Util.trimSubstring(strValue, iDelimiterOffset3 + 1, iDelimiterOffset2), "\"") : null;
                            i4 = iDelimiterOffset2 + 1;
                            if (ap4.p(strTrimSubstring2, "client_max_window_bits", true)) {
                                if (numJ != null) {
                                    z4 = true;
                                }
                                numJ = strF0 != null ? zo4.j(strF0) : null;
                                if (numJ == null) {
                                    z4 = true;
                                }
                            } else if (ap4.p(strTrimSubstring2, "client_no_context_takeover", true)) {
                                if (z2) {
                                    z4 = true;
                                }
                                if (strF0 != null) {
                                    z4 = true;
                                }
                                z2 = true;
                            } else {
                                if (ap4.p(strTrimSubstring2, "server_max_window_bits", true)) {
                                    if (numJ2 != null) {
                                        z4 = true;
                                    }
                                    numJ2 = strF0 != null ? zo4.j(strF0) : null;
                                    if (numJ2 == null) {
                                    }
                                } else if (ap4.p(strTrimSubstring2, "server_no_context_takeover", true)) {
                                    if (z3) {
                                        z4 = true;
                                    }
                                    if (strF0 != null) {
                                        z4 = true;
                                    }
                                    z3 = true;
                                }
                                z4 = true;
                            }
                        }
                        i2 = i4;
                        z = true;
                    }
                }
            }
        }
        return new WebSocketExtensions(z, numJ, z2, numJ2, z3, z4);
    }

    private WebSocketExtensions$Companion() {
    }
}
