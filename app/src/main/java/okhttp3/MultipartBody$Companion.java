package okhttp3;

import defpackage.ts0;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class MultipartBody$Companion {
    public /* synthetic */ MultipartBody$Companion(ts0 ts0Var) {
        this();
    }

    public final void appendQuotedString$okhttp(StringBuilder sb, String str) {
        sb.getClass();
        str.getClass();
        sb.append(StringUtil.DOUBLE_QUOTE);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt == '\"') {
                sb.append("%22");
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append(StringUtil.DOUBLE_QUOTE);
    }

    private MultipartBody$Companion() {
    }
}
