package cn.jpush.android.s;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private CountDownTimer a;

    public void a(c$a c_a, long j, long j2) {
        this.a = new c$1(this, j, j2, c_a).start();
    }

    public void a() {
        CountDownTimer countDownTimer = this.a;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.a = null;
        }
    }
}
