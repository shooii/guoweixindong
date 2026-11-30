package defpackage;

import android.media.AudioAttributes$Builder;
import android.media.AudioFormat$Builder;
import android.media.AudioTrack;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class xl {
    public AudioTrack d;
    public Thread g;
    public final int a = 24000;
    public final int b = 4;
    public final int c = 2;
    public final BlockingQueue e = new LinkedBlockingQueue();
    public volatile boolean f = false;

    public static /* synthetic */ void a(xl xlVar) {
        xlVar.c();
    }

    public void b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        if (this.e.size() > 100) {
            this.e.clear();
        }
        yh.a(bArr);
        this.e.offer(bArr);
    }

    public final /* synthetic */ void c() {
        while (this.f) {
            try {
                byte[] bArr = (byte[]) this.e.take();
                AudioTrack audioTrack = this.d;
                if (audioTrack != null) {
                    audioTrack.write(bArr, 0, bArr.length);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void d() {
        AudioTrack audioTrack = new AudioTrack(new AudioAttributes$Builder().setUsage(1).setContentType(2).build(), new AudioFormat$Builder().setEncoding(2).setSampleRate(24000).setChannelMask(4).build(), AudioTrack.getMinBufferSize(24000, 4, 2) * 4, 1, 0);
        this.d = audioTrack;
        audioTrack.play();
        this.f = true;
        Thread thread = new Thread(new wl(this));
        this.g = thread;
        thread.start();
    }

    public void e() {
        this.f = false;
        this.e.clear();
        AudioTrack audioTrack = this.d;
        if (audioTrack != null) {
            audioTrack.stop();
            this.d.release();
            this.d = null;
        }
    }
}
