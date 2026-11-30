package defpackage;

import android.util.Log;
import com.iflytek.sparkchain.core.SparkChain;
import com.iflytek.sparkchain.core.SparkChainConfig;
import com.iflytek.sparkchain.core.asr.ASR;
import com.iflytek.sparkchain.core.asr.Segment;
import com.iflytek.sparkchain.core.asr.Transcription;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map$Entry;
import java.util.stream.Collectors;
import net.bitdynamic.bitdynamicapp.MyApplication;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class nk4 {
    public final String a = "AABB";
    public boolean b = false;
    public ASR c = null;
    public int d = 0;
    public boolean e = false;

    public static /* synthetic */ int a(Map$Entry map$Entry, Map$Entry map$Entry2) {
        return ((Integer) map$Entry2.getValue()).compareTo((Integer) map$Entry.getValue());
    }

    public static /* bridge */ /* synthetic */ String b(nk4 nk4Var, StringBuilder sb, List list) {
        return nk4Var.c(sb, list);
    }

    public final String c(StringBuilder sb, List list) {
        try {
            HashMap map = new HashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                for (Segment segment : ((Transcription) it.next()).getSegments()) {
                    sb.append(segment.getText());
                    String lg = segment.getLg();
                    map.put(lg, Integer.valueOf(((Integer) map.getOrDefault(lg, 0)).intValue() + 1));
                }
            }
            List list2 = (List) map.entrySet().stream().sorted(new mk4()).collect(Collectors.toList());
            if (list2.size() > 0) {
                return (String) ((Map$Entry) list2.get(0)).getKey();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void d() {
        try {
            if (fy1.x != null) {
                if (SparkChain.getInst().init(MyApplication.c, SparkChainConfig.builder().appID(fy1.x.getAppId()).apiKey(fy1.x.getApiKey()).apiSecret(fy1.x.getApiSecret())) == 0) {
                    this.b = true;
                }
            }
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public int e() {
        ASR asr;
        if (this.e || (asr = this.c) == null) {
            return -1;
        }
        asr.vadEos(600);
        this.c.nbest(5);
        int iStart = this.c.start((Object) null);
        if (iStart == 0) {
            this.e = true;
            return iStart;
        }
        Log.e("AABB", "asr start failed: " + iStart);
        return iStart;
    }

    public void f(nk4$b nk4_b) {
        ASR asr = this.c;
        if (asr == null) {
            asr = new ASR("mul_cn", "slm", "mandarin");
            this.c = asr;
        }
        asr.registerCallbacks(new nk4$a(this, nk4_b));
    }

    public void g() {
        ASR asr = this.c;
        if (asr != null) {
            try {
                if (asr.stop(true) == 0) {
                    this.e = false;
                }
            } catch (Exception e) {
                Log.e("AABB", "讯飞识别停止异常: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
