package defpackage;

import com.jieli.jl_audio_decode.opus.model.OpusOption;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ao {
    public abstract boolean nativeAddAudioStream(int i, byte[] bArr);

    public abstract int nativeDecodeFile(String str, String str2, OpusOption opusOption);

    public abstract int nativeEncodeFile(String str, String str2, OpusOption opusOption);
}
