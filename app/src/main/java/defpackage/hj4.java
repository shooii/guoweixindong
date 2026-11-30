package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$e;
import com.google.android.material.tabs.b;
import io.netty.handler.codec.rtsp.RtspHeaders$Values;
import java.util.ArrayList;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.VoiceModel;
import net.bitdynamic.bitdynamicapp.model.VoiceTypeModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class hj4 extends ws1 {
    public TabLayout f0;
    public ViewPager2 g0;
    public ce5 h0;
    public a i0;

    public static /* synthetic */ void O1(hj4 hj4Var, View view, TabLayout$e tabLayout$e, int i) {
        hj4Var.b2(view, tabLayout$e, i);
    }

    public static /* synthetic */ void P1(hj4 hj4Var) {
        hj4Var.e2();
    }

    public static /* synthetic */ void Q1(hj4 hj4Var) {
        hj4Var.d2();
    }

    public static /* synthetic */ void R1(hj4 hj4Var, View view) {
        hj4Var.c2(view);
    }

    public static /* bridge */ /* synthetic */ void S1(hj4 hj4Var) {
        hj4Var.W1();
    }

    public static /* bridge */ /* synthetic */ void T1(hj4 hj4Var) {
        hj4Var.Z1();
    }

    public static /* bridge */ /* synthetic */ void U1(hj4 hj4Var, String str, JSONArray jSONArray) {
        hj4Var.a2(str, jSONArray);
    }

    private View V1(String str) {
        try {
            if (m() != null) {
                View viewInflate = LayoutInflater.from(m()).inflate(R$layout.o1, (ViewGroup) null);
                ((TextView) viewInflate.findViewById(R$id.E0)).setText(str);
                return viewInflate;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private void W1() {
        a aVar = this.i0;
        if (aVar != null) {
            aVar.dismiss();
            this.i0 = null;
        }
    }

    private void Y1(View view) {
        this.f0 = view.findViewById(R$id.j6);
        ViewPager2 viewPager2FindViewById = view.findViewById(R$id.B9);
        this.g0 = viewPager2FindViewById;
        viewPager2FindViewById.post(new cj4(this, view));
    }

    private /* synthetic */ void c2(View view) {
        if (m() != null) {
            ce5 ce5Var = new ce5(m());
            this.h0 = ce5Var;
            this.g0.setAdapter(ce5Var);
        }
        new b(this.f0, this.g0, new ej4(this, view)).a();
        this.f0.h(new hj4$a(this));
    }

    public void O0() {
        try {
            ViewPager2 viewPager2 = this.g0;
            if (viewPager2 != null) {
                viewPager2.post(new dj4(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.O0();
    }

    public void X1() {
        try {
            W1();
            a aVarE = p11.e(m());
            this.i0 = aVarE;
            aVarE.show();
            new m42().F(new hj4$b(this));
        } catch (Exception e) {
            W1();
            e.printStackTrace();
        }
    }

    public final void Z1() {
        if (m() != null) {
            m().runOnUiThread(new fj4(this));
        }
    }

    public final void a2(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.size(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            VoiceModel voiceModel = new VoiceModel();
            voiceModel.setVoiceMgrTitle(jSONObject.getString("voiceMgrTitle"));
            voiceModel.setVoiceFileId(jSONObject.getString("voiceFileId"));
            voiceModel.setVoiceMgrPlayNum(jSONObject.getIntValue("voiceMgrPlayNum"));
            voiceModel.setVoiceMgrId(jSONObject.getString("voiceMgrId"));
            JSONObject jSONObject2 = jSONObject.getJSONObject("voiceMgrImage");
            if (jSONObject2 != null) {
                voiceModel.setVoiceMgrImage(jSONObject2.getString(RtspHeaders$Values.URL));
            }
            arrayList.add(voiceModel);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        fy1.z.put(str, arrayList);
    }

    public final /* synthetic */ void b2(View view, TabLayout$e tabLayout$e, int i) {
        try {
            if (fy1.A.size() > i) {
                View viewV1 = V1(((VoiceTypeModel) fy1.A.get(i)).getVoiceTypeName());
                if (view != null) {
                    tabLayout$e.m(viewV1);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void d2() {
        this.h0.T(fy1.A);
        this.h0.l();
    }

    public final /* synthetic */ void e2() {
        f2();
    }

    public final void f2() {
        try {
            if (fy1.A.isEmpty()) {
                X1();
            } else {
                Z1();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public View x0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.A0, viewGroup, false);
        Y1(viewInflate);
        return viewInflate;
    }
}
