package defpackage;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gh$a {
    public final AudioTrack a;
    public final AudioTimestamp b = new AudioTimestamp();
    public long c;
    public long d;
    public long e;
    public boolean f;
    public long g;

    public gh$a(AudioTrack audioTrack) {
        this.a = audioTrack;
    }

    public void a() {
        this.f = true;
    }

    public long b() {
        return this.e;
    }

    public long c() {
        return this.b.nanoTime / 1000;
    }

    public boolean d() {
        boolean timestamp = this.a.getTimestamp(this.b);
        if (timestamp) {
            long j = this.b.framePosition;
            long j2 = this.d;
            if (j2 > j) {
                if (this.f) {
                    this.g += j2;
                    this.f = false;
                } else {
                    this.c++;
                }
            }
            this.d = j;
            this.e = j + this.g + (this.c << 32);
        }
        return timestamp;
    }
}
