package defpackage;

import com.bluetrum.devicemanager.eventbus.BluetoothConnectEvent;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;
import net.bitdynamic.bitdynamicapp.model.VoicePlayModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class p91 {
    public static void a(AiMeetingModel aiMeetingModel) {
        jx2 jx2Var = new jx2();
        jx2Var.e(8);
        jx2Var.d(aiMeetingModel);
        l91.c().k(jx2Var);
    }

    public static void b(VoicePlayModel voicePlayModel) {
        jx2 jx2Var = new jx2();
        jx2Var.e(10);
        jx2Var.f(voicePlayModel);
        l91.c().k(jx2Var);
    }

    public static void c(String str, String str2) {
        BluetoothConnectEvent bluetoothConnectEvent = new BluetoothConnectEvent();
        bluetoothConnectEvent.setType(4);
        bluetoothConnectEvent.setAddress(str2);
        bluetoothConnectEvent.setName(str);
        l91.c().k(bluetoothConnectEvent);
    }

    public static void d() {
        jx2 jx2Var = new jx2();
        jx2Var.e(0);
        l91.c().k(jx2Var);
    }

    public static void e() {
        jx2 jx2Var = new jx2();
        jx2Var.e(7);
        l91.c().k(jx2Var);
    }

    public static void f(cj2 cj2Var, cj2 cj2Var2) {
        fj2 fj2Var = new fj2();
        fj2Var.a(cj2Var);
        fj2Var.b(cj2Var2);
        l91.c().n(fj2Var);
    }

    public static void g(VoicePlayModel voicePlayModel) {
        jx2 jx2Var = new jx2();
        jx2Var.e(9);
        jx2Var.f(voicePlayModel);
        l91.c().k(jx2Var);
    }

    public static void h(AiMeetingModel aiMeetingModel) {
        jx2 jx2Var = new jx2();
        jx2Var.e(6);
        jx2Var.d(aiMeetingModel);
        l91.c().k(jx2Var);
    }

    public static void i() {
        jx2 jx2Var = new jx2();
        jx2Var.e(5);
        l91.c().k(jx2Var);
    }
}
