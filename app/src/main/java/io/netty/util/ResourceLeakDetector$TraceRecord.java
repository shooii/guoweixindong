package io.netty.util;

import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ResourceLeakDetector$TraceRecord extends Throwable {
    private static final ResourceLeakDetector$TraceRecord BOTTOM = new ResourceLeakDetector$TraceRecord$1();
    private static final long serialVersionUID = 6065153674892850720L;
    private final String hintString;
    private final ResourceLeakDetector$TraceRecord next;
    private final int pos;

    public ResourceLeakDetector$TraceRecord(ResourceLeakDetector$TraceRecord resourceLeakDetector$TraceRecord, Object obj) {
        this.hintString = obj instanceof ResourceLeakHint ? ((ResourceLeakHint) obj).toHintString() : obj.toString();
        this.next = resourceLeakDetector$TraceRecord;
        this.pos = resourceLeakDetector$TraceRecord.pos + 1;
    }

    public static /* synthetic */ ResourceLeakDetector$TraceRecord access$100() {
        return BOTTOM;
    }

    public static /* synthetic */ int access$300(ResourceLeakDetector$TraceRecord resourceLeakDetector$TraceRecord) {
        return resourceLeakDetector$TraceRecord.pos;
    }

    public static /* synthetic */ ResourceLeakDetector$TraceRecord access$400(ResourceLeakDetector$TraceRecord resourceLeakDetector$TraceRecord) {
        return resourceLeakDetector$TraceRecord.next;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder(2048);
        if (this.hintString != null) {
            sb.append("\tHint: ");
            sb.append(this.hintString);
            sb.append(StringUtil.NEWLINE);
        }
        StackTraceElement[] stackTrace = getStackTrace();
        for (int i = 3; i < stackTrace.length; i++) {
            StackTraceElement stackTraceElement = stackTrace[i];
            String[] strArr = (String[]) ResourceLeakDetector.access$600().get();
            int i2 = 0;
            while (true) {
                if (i2 >= strArr.length) {
                    sb.append('\t');
                    sb.append(stackTraceElement.toString());
                    sb.append(StringUtil.NEWLINE);
                    break;
                }
                if (strArr[i2].equals(stackTraceElement.getClassName()) && strArr[i2 + 1].equals(stackTraceElement.getMethodName())) {
                    break;
                }
                i2 += 2;
            }
        }
        return sb.toString();
    }

    public /* synthetic */ ResourceLeakDetector$TraceRecord(ResourceLeakDetector$1 resourceLeakDetector$1) {
        this();
    }

    public ResourceLeakDetector$TraceRecord(ResourceLeakDetector$TraceRecord resourceLeakDetector$TraceRecord) {
        this.hintString = null;
        this.next = resourceLeakDetector$TraceRecord;
        this.pos = resourceLeakDetector$TraceRecord.pos + 1;
    }

    private ResourceLeakDetector$TraceRecord() {
        this.hintString = null;
        this.next = null;
        this.pos = -1;
    }
}
