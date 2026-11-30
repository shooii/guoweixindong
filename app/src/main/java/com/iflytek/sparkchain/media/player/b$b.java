package com.iflytek.sparkchain.media.player;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$b extends Handler {
    final /* synthetic */ b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$b(b bVar, Looper looper) {
        super(looper);
        this.a = bVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            b.access$2200(this.a, (SpeechError) message.obj);
            return;
        }
        if (i == 1) {
            b.access$100(this.a);
            return;
        }
        if (i == 2) {
            b.access$200(this.a);
        } else if (i == 3) {
            b.access$2300(this.a, message.arg1, message.arg2);
        } else {
            if (i != 4) {
                return;
            }
            b.access$2400(this.a);
        }
    }
}
