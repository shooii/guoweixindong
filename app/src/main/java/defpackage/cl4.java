package defpackage;

import android.app.Activity;
import android.content.IntentFilter;
import android.media.AudioAttributes$Builder;
import android.media.AudioFormat$Builder;
import android.media.AudioManager;
import android.media.AudioManager$OnAudioFocusChangeListener;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$string;
import net.bitdynamic.bitdynamicapp.model.NodeInfoModel;
import net.bitdynamic.bitdynamicapp.model.NodeServiceModel;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class cl4 {
    public static String a = "eastasia";
    public static String b = "";
    public static String c = "";
    public static String d = "eastasia";
    public static String e = "eastasia";
    public static String f = "eastasia";
    public static String g = "";
    public static String h = "";
    public static boolean i = false;
    public static String j = "";
    public static String k = "";
    public static String l = "";
    public static NodeServiceModel m = null;
    public static String n = "https://eastasia.api.cognitive.microsoft.com";
    public static boolean o = false;
    public static boolean p = true;
    public static String q = "";
    public static String r = "";
    public static boolean s = false;
    public static final AudioManager$OnAudioFocusChangeListener t = new xk4();

    public static void A() {
        C(g85.b("q67PxM/z69PN7N/Zr8+q0uTU2/up7NDcq6+o+fD5+6/H++jrytjrpM7QrfLz6dCr7/epztfMzNekpN/V3N7VxNXrq8XXruqu3NzcxNze0try5+f2"), g85.b("pdXv3un73vvH66XE99Tn69Lu8dH77s/TrNHv9vj2qsqk76+lrv/w5dfy0Puuq9/K08To5NfMzNekpN/V3N7VxNXrq8XXruqu3NzcxNze0trz0aT7"), "eastus2");
    }

    public static void B() {
        C(g85.b("8NPy+tTI1vbQrNX27P+pyurx1dvk56T27O/YyNPr7/z+8ff2zOzz/OvH3MXJz9P509ut1tfMzNekpN/V3N7s39/R5MXXruqu3NzcxNze0trH5ejM"), g85.b("2K/S8PXs6tbQ2aju6NX+z9zVqOvtqPrK2NDS2trPyPz6qayv6fLE79zMyaulrtn30sr82tfMzNekpN/V3N7s39/R5MXXruqu3NzcxNze0trf+d7s"), "southeastasia");
    }

    public static void C(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            z();
            return;
        }
        d = str3;
        b = str;
        e = str3;
        c = str2;
    }

    public static void D() {
        C(g85.b("q6zF68rv08j25dz50djk3/f/9cWv2vel3tXequnt6/bc5dXV9/Sv2u718tbs8d/Xrvztx9fMzNekpN/V3N7br6nN3sXXruqu3NzcxNze0tro89r3"), g85.b("3Pz+xM3WzPTM98fI+sry9f7k0sWu3Orz/9rkqtrU9fTk2snf+9Lv/Ner5PLw5M7n1PLx0tfMzNekpN/V3N7br6nN3sXXruqu3NzcxNze0trbpa//"), "uaenorth");
    }

    public static void E(Activity activity) {
        try {
            new Thread(new yk4(activity)).start();
        } catch (Exception e2) {
            Log.e("AABB", "setVolume: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public static void F(Activity activity, int i2) {
        try {
            AudioManager audioManager = (AudioManager) activity.getSystemService("audio");
            audioManager.setMode(i2);
            int streamVolume = audioManager.getStreamVolume(i2);
            int streamMaxVolume = (int) (((double) audioManager.getStreamMaxVolume(i2)) * 0.7d);
            if (streamVolume <= streamMaxVolume) {
                audioManager.setStreamVolume(i2, streamMaxVolume, 0);
            }
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
        }
    }

    public static void G() {
        C(g85.b("36TQ/K7n2+3k6vCu39vZ5dPIqa/oxc/p3tGoxOf27c7J1dPk1dXfruzu2fbK6aTO3vLxytfMzNekpN/V3N6oz+zR18XXruqu3NzcxNze0trMx6nK"), g85.b("r9Kl5MTV9tjN1cnEzvL18s38z6ivrPDX2OfT6Ons+PzE3vDN0frtyPDT9uT65cTv+Myl39fMzNekpN/V3N6oz+zR18XXruqu3NzcxNze0tr/1tXQ"), "westeurope");
    }

    public static void H(Activity activity) {
        try {
            new Thread(new bl4(activity)).start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void I(Activity activity) {
        try {
            new Thread(new al4(activity)).start();
        } catch (Exception e2) {
            Log.e("AABB", "setSpeechKey: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public static boolean J(Activity activity) {
        if (!TextUtils.isEmpty((String) xg4.f().c().e())) {
            return true;
        }
        r05.f(activity, activity.getString(R$string.s));
        return false;
    }

    public static boolean K(NodeServiceModel nodeServiceModel) {
        if (nodeServiceModel == null) {
            return false;
        }
        try {
            return NodeServiceModel.SERVICE_XF_API.equals(nodeServiceModel.getServiceNode());
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean L(NodeServiceModel nodeServiceModel, String str) {
        if (nodeServiceModel == null) {
            return false;
        }
        try {
            if (!"20".equals(nodeServiceModel.getServiceNode())) {
                if (NodeServiceModel.SERVICE_XF2.equals(nodeServiceModel.getServiceNode())) {
                }
                return false;
            }
            return p(str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static /* synthetic */ void a(Activity activity) {
        AudioManager audioManager = (AudioManager) activity.getSystemService("audio");
        audioManager.stopBluetoothSco();
        audioManager.setBluetoothScoOn(false);
        audioManager.setMode(3);
        audioManager.setSpeakerphoneOn(true);
    }

    public static /* synthetic */ void b() {
        new m42().I();
    }

    public static /* synthetic */ void c(Activity activity) {
        F(activity, 3);
        F(activity, 0);
        t();
    }

    public static /* synthetic */ void e(Activity activity) {
        g(activity);
    }

    public static boolean f(NodeServiceModel nodeServiceModel) {
        if (nodeServiceModel == null) {
            return false;
        }
        try {
            if (NodeServiceModel.SERVICE_BIT_ARS.equals(nodeServiceModel.getServiceNode())) {
                q = nodeServiceModel.getNodeEndpoint();
                r = nodeServiceModel.getNodeKey();
                return true;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    public static void g(Activity activity) {
        AudioManager audioManager = (AudioManager) activity.getSystemService("audio");
        audioManager.setMode(3);
        audioManager.setSpeakerphoneOn(false);
        audioManager.startBluetoothSco();
        audioManager.setBluetoothScoOn(true);
        ut.a(activity, new cl4$a(), new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
    }

    public static void h(String str) {
        try {
            fy1.w = false;
            if (!"NA".equals(str) && !"SA".equals(str)) {
                if (!"EU".equals(str) && !"AF".equals(str)) {
                    if ("SEA".equals(str)) {
                        B();
                        return;
                    }
                    if ("ME".equals(str)) {
                        D();
                        return;
                    } else if ("SG".equals(str)) {
                        fy1.w = true;
                        return;
                    } else {
                        z();
                        return;
                    }
                }
                G();
                return;
            }
            A();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void i(String str, String str2) {
        d = str2;
        b = str;
    }

    public static void j(String str, String str2, String str3) {
        f = str3;
        g = str;
        h = str2;
    }

    public static void k(String str, String str2) {
        e = str2;
        c = str;
    }

    public static String l(String str) {
        if (str.startsWith("zh")) {
            return "zh";
        }
        if (str.startsWith("pt")) {
            return "pt";
        }
        return str.startsWith("fr") ? "fr" : str;
    }

    public static String m(String str) {
        if (str.startsWith("zh")) {
            return "cn";
        }
        if (str.startsWith("pt")) {
            return "pt";
        }
        return str.startsWith("fr") ? "fr" : str;
    }

    public static void n() {
        f = "eastasia";
        g = g85.b("26zezczk9fvfxNDk/uvaqdDw0fb5ytDr1tzo1MX4z/TR2anT167l1u3W36j55enY2c7v39fMzNekpN/e3N6u7db8z8XXruqu3Nzc/9ze0tqlz6jI");
        h = "https://api-apc.cognitive.microsofttranslator.com";
    }

    public static boolean o(NodeServiceModel nodeServiceModel) {
        if (nodeServiceModel != null) {
            try {
                if (NodeServiceModel.SERVICE_XF_API.equals(nodeServiceModel.getServiceNode())) {
                    fy1.F = true;
                    return true;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        fy1.F = false;
        return false;
    }

    public static boolean p(String str) {
        return Arrays.asList("zh-Hans", "zh-Hant", "en", "ja", "ko", "ru", "fr", "fr-ca", "es", "vi", "th", "pt", "pt-pt", "ar", "fa", "id", "tr", "uz").contains(str);
    }

    public static void q(NodeServiceModel nodeServiceModel) {
        NodeServiceModel asrService;
        if (nodeServiceModel != null) {
            try {
                if ("10".equals(nodeServiceModel.getServiceNode())) {
                    i(nodeServiceModel.getNodeKey(), nodeServiceModel.getNodeDesc());
                    if (TextUtils.isEmpty(nodeServiceModel.getNodeEndpoint())) {
                        return;
                    }
                    n = nodeServiceModel.getNodeEndpoint();
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (fy1.E.size() <= 1 || (asrService = ((NodeInfoModel) fy1.E.get(1)).getAsrService()) == null || !"10".equals(asrService.getServiceNode())) {
            return;
        }
        i(asrService.getNodeKey(), asrService.getNodeDesc());
        if (TextUtils.isEmpty(asrService.getNodeEndpoint())) {
            return;
        }
        n = asrService.getNodeEndpoint();
    }

    public static boolean r(NodeServiceModel nodeServiceModel) {
        NodeServiceModel translateService;
        try {
            if (nodeServiceModel != null) {
                if ("10".equals(nodeServiceModel.getServiceNode())) {
                    j(nodeServiceModel.getNodeKey(), nodeServiceModel.getNodeEndpoint(), nodeServiceModel.getNodeDesc());
                } else {
                    m = nodeServiceModel;
                }
                return true;
            }
            if (fy1.E.size() <= 1 || (translateService = ((NodeInfoModel) fy1.E.get(1)).getTranslateService()) == null) {
                return false;
            }
            if ("10".equals(translateService.getServiceNode())) {
                j(translateService.getNodeKey(), translateService.getNodeEndpoint(), translateService.getNodeDesc());
            } else {
                m = translateService;
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean s(NodeServiceModel nodeServiceModel) {
        NodeServiceModel ttsService;
        if (nodeServiceModel != null) {
            try {
                if ("10".equals(nodeServiceModel.getServiceNode())) {
                    k(nodeServiceModel.getNodeKey(), nodeServiceModel.getNodeDesc());
                    return true;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }
        if (fy1.E.size() <= 1 || (ttsService = ((NodeInfoModel) fy1.E.get(1)).getTtsService()) == null || !"10".equals(ttsService.getServiceNode())) {
            return false;
        }
        k(ttsService.getNodeKey(), ttsService.getNodeDesc());
        return true;
    }

    public static void t() {
        try {
            AudioTrack audioTrack = new AudioTrack(new AudioAttributes$Builder().setUsage(1).setContentType(2).build(), new AudioFormat$Builder().setSampleRate(16000).setEncoding(2).setChannelMask(4).build(), Segment.SHARE_MINIMUM, 1, 0);
            audioTrack.play();
            audioTrack.write(new short[Segment.SHARE_MINIMUM], 0, Segment.SHARE_MINIMUM);
            audioTrack.stop();
            audioTrack.release();
        } catch (Exception e2) {
            Log.e("AABB", "播放静音音频异常: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public static boolean u(Activity activity) {
        List list;
        return x(activity) && J(activity) && (list = (List) ck2.a().b().e()) != null && !list.isEmpty();
    }

    public static boolean v(Activity activity) {
        if (!x(activity) || !J(activity)) {
            return false;
        }
        nw3 nw3Var = new nw3();
        if (nw3Var.i() - nw3Var.l() > 0) {
            return true;
        }
        r05.f(activity, activity.getString(R$string.G2));
        return false;
    }

    public static boolean w(Activity activity) {
        if (!x(activity) || !J(activity)) {
            return false;
        }
        nw3 nw3Var = new nw3();
        if (nw3Var.j() - nw3Var.m() > 0) {
            return true;
        }
        r05.f(activity, activity.getString(R$string.G2));
        return false;
    }

    public static boolean x(Activity activity) {
        if (i) {
            return true;
        }
        new Thread(new zk4()).start();
        r05.d(activity, activity.getString(R$string.a1));
        return false;
    }

    public static void y(Activity activity, boolean z) {
        try {
            AudioManager audioManager = (AudioManager) activity.getSystemService("audio");
            if (audioManager == null) {
                return;
            }
            if (z) {
                audioManager.requestAudioFocus(t, 3, 2);
            } else {
                audioManager.abandonAudioFocus(t);
            }
        } catch (Exception e2) {
            Log.e("AABB", "setAudioFocus: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public static void z() {
        C(g85.b("39Pwy9TF8c7n56rZrMX65PPQx67W1Pzk8fHs3M7fq9fX7fXRz63S+9Xr/tfP/s/x+dH36NfMzNekpN/V3N6u7db8z8XXruqu3NzcxNze0trQ1aWq"), g85.b("383ozejx99Ly9K2r5Oyp+vn02PrL6fz369rapNvny8nVrNTo+fLN2eXHqtzcrtbx+srSztfMzNekpN/e3N6u7db8z8XXruqu3NzcxNze0trJxM/E"), a);
    }

    public static /* synthetic */ void d(int i2) {
    }
}
