package defpackage;

import android.media.AudioAttributes$Builder;
import android.media.AudioFormat$Builder;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.microsoft.cognitiveservices.speech.SpeechSynthesizer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class mv4 {
    public AudioTrack a;
    public Runnable c;
    public Handler b = new Handler(Looper.getMainLooper());
    public SpeechSynthesizer d = null;

    public final void a(mv4$a mv4_a) {
        if (mv4_a != null) {
            try {
                this.b.post(new lv4(mv4_a));
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        e();
    }

    public void b(int i, byte[] bArr, int i2, mv4$a mv4_a) {
        try {
            if (bArr.length == 0) {
                return;
            }
            int minBufferSize = AudioTrack.getMinBufferSize(i2, 4, 2);
            AudioTrack audioTrack = new AudioTrack(new AudioAttributes$Builder().setUsage(1).setContentType(2).build(), new AudioFormat$Builder().setEncoding(2).setSampleRate(i2).setChannelMask(4).build(), minBufferSize, 1, 0);
            this.a = audioTrack;
            if (i == 1) {
                audioTrack.setStereoVolume(1.0f, 0.0f);
            } else if (i == 2) {
                audioTrack.setStereoVolume(0.0f, 1.0f);
            }
            this.a.play();
            int i3 = 0;
            while (i3 < bArr.length) {
                int iWrite = this.a.write(bArr, i3, Math.min(minBufferSize, bArr.length - i3));
                if (iWrite < 0) {
                    a(mv4_a);
                    break;
                }
                i3 += iWrite;
            }
            a(mv4_a);
        } catch (Exception e) {
            Log.e("AABB", "播放音频数据失败：" + e.getMessage());
            e.printStackTrace();
            a(mv4_a);
        }
    }

    public void c(byte[] bArr, int i, mv4$a mv4_a) {
        b(-1, bArr, i, mv4_a);
    }

    public void d() {
        AudioTrack audioTrack = this.a;
        if (audioTrack != null) {
            audioTrack.stop();
            this.a.release();
            this.a = null;
        }
        this.b.removeCallbacks(this.c);
    }

    public final void e() {
        Runnable runnable = this.c;
        if (runnable != null) {
            this.b.removeCallbacks(runnable);
            this.c = null;
        }
        AudioTrack audioTrack = this.a;
        if (audioTrack != null) {
            audioTrack.stop();
            this.a.release();
            this.a = null;
        }
    }
}
