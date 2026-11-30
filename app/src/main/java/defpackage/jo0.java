package defpackage;

import android.text.TextUtils;
import com.jieli.jl_audio_decode.opus.model.OpusOption;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class jo0 extends an3 {
    public final String e;
    public final String f;
    public final OpusOption g;

    public jo0(ao aoVar, String str, String str2, OpusOption opusOption, jm3 jm3Var, lm3 lm3Var) {
        super("DecodeFileThread", aoVar, jm3Var, lm3Var);
        this.e = str;
        this.f = str2;
        this.g = opusOption;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        if (this.a != null) {
            File file = new File(this.e);
            if (TextUtils.isEmpty(this.e) || TextUtils.isEmpty(this.f) || !file.exists() || !file.isFile()) {
                c(-1002);
            } else {
                int iNativeDecodeFile = this.a.nativeDecodeFile(this.e, this.f, this.g);
                if (iNativeDecodeFile != 0) {
                    c(iNativeDecodeFile);
                }
            }
        } else {
            c(-1);
        }
        e();
    }
}
