package defpackage;

import android.media.AudioRecord;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class gg {
    public gg$a d;
    public boolean c = false;
    public int b = AudioRecord.getMinBufferSize(16000, 16, 2);
    public AudioRecord a = new AudioRecord(1, 16000, 16, 2, this.b);

    public gg(gg$a gg_a) {
        this.d = gg_a;
    }

    public static /* synthetic */ void a(gg ggVar) {
        ggVar.b();
    }

    public final /* synthetic */ void b() {
        c();
    }

    public final void c() {
        int i = this.b;
        byte[] bArr = new byte[i];
        while (this.c) {
            if (this.a.read(bArr, 0, i) > 0) {
                short[] sArrD = yh.d(bArr);
                new yh();
                double dF = yh.f(sArrD, sArrD.length);
                gg$a gg_a = this.d;
                if (gg_a != null) {
                    gg_a.a(dF);
                }
            }
        }
    }

    public void d() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.startRecording();
        new Thread(new fg(this)).start();
    }

    public void e() {
        if (this.c) {
            this.c = false;
            this.a.stop();
            this.a.release();
        }
    }
}
