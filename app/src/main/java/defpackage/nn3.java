package defpackage;

import com.jieli.jl_audio_decode.opus.OpusManager;
import com.jieli.jl_audio_decode.opus.model.OggConfigure;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class nn3 implements Runnable {
    public final /* synthetic */ OpusManager a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ OggConfigure d;
    public final /* synthetic */ jm3 e;

    public /* synthetic */ nn3(OpusManager opusManager, String str, String str2, OggConfigure oggConfigure, jm3 jm3Var) {
        this.a = opusManager;
        this.b = str;
        this.c = str2;
        this.d = oggConfigure;
        this.e = jm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OpusManager.c(this.a, this.b, this.c, this.d, this.e);
    }
}
