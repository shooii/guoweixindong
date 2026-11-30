package okhttp3.internal.http2;

import okhttp3.internal.concurrent.Task;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1 extends Task {
    final /* synthetic */ boolean $clearPrevious$inlined;
    final /* synthetic */ Settings $settings$inlined;
    final /* synthetic */ Http2Connection$ReaderRunnable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1(String str, boolean z, Http2Connection$ReaderRunnable http2Connection$ReaderRunnable, boolean z2, Settings settings) {
        super(str, z);
        this.this$0 = http2Connection$ReaderRunnable;
        this.$clearPrevious$inlined = z2;
        this.$settings$inlined = settings;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        this.this$0.applyAndAckSettings(this.$clearPrevious$inlined, this.$settings$inlined);
        return -1L;
    }
}
