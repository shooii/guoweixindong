package defpackage;

import android.util.Log;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ug2$c implements vl3 {
    public final /* synthetic */ ug2 a;

    public ug2$c(ug2 ug2Var) {
        this.a = ug2Var;
    }

    public void c(byte[] bArr) {
        if (bArr.length <= 0 || bArr.length % 4 != 0) {
            Log.w("AABB", "无法解析解码音频数据: " + bArr.length);
            return;
        }
        int length = bArr.length / 2;
        byte[] bArr2 = new byte[length];
        byte[] bArr3 = new byte[length];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < bArr.length; i3 += 4) {
            int i4 = i + 1;
            bArr2[i] = bArr[i3];
            i += 2;
            bArr2[i4] = bArr[i3 + 1];
            int i5 = i2 + 1;
            bArr3[i2] = bArr[i3 + 2];
            i2 += 2;
            bArr3[i5] = bArr[i3 + 3];
        }
        FileOutputStream fileOutputStream = us.n;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.write(bArr);
            } catch (IOException e) {
                Log.w("AABB", "写入PCM文件失败: " + e.getMessage());
            }
        }
        b04 b04Var = us.h;
        if (b04Var != null) {
            b04Var.h(bArr2);
        }
        b04 b04Var2 = us.i;
        if (b04Var2 != null) {
            b04Var2.h(bArr2);
        }
        b04 b04Var3 = us.j;
        if (b04Var3 != null) {
            b04Var3.h(bArr3);
        }
        PushAudioInputStream pushAudioInputStream = us.k;
        if (pushAudioInputStream != null) {
            pushAudioInputStream.write(bArr2);
        }
        PushAudioInputStream pushAudioInputStream2 = us.l;
        if (pushAudioInputStream2 != null) {
            pushAudioInputStream2.write(bArr3);
            this.a.q(bArr3);
        }
    }

    public void onError(int i, String str) {
        Log.w("AABB", "opus解码失败 -> onError : " + i + ", " + str);
    }

    public void onStart() {
    }

    public void a(String str) {
    }
}
