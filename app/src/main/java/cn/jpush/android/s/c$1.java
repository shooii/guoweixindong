package cn.jpush.android.s;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$1 extends CountDownTimer {
    final /* synthetic */ c$a a;
    final /* synthetic */ c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c$1(c cVar, long j, long j2, c$a c_a) {
        super(j, j2);
        this.b = cVar;
        this.a = c_a;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        c$a c_a = this.a;
        if (c_a != null) {
            c_a.a();
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) {
    }
}
