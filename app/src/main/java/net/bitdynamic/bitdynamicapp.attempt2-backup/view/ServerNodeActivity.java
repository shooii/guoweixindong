package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.cj2;
import defpackage.cl4;
import defpackage.fy1;
import defpackage.gj2;
import defpackage.oo;
import defpackage.pw3;
import defpackage.ve4;
import defpackage.we4;
import defpackage.ye4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ServerNodeActivity extends oo {
    public ImageView F;
    public TextView G;
    public EditText H;
    public RecyclerView I;
    public ye4 J;
    public List K = new ArrayList();

    public static /* synthetic */ void J0(ServerNodeActivity serverNodeActivity, View view) {
        serverNodeActivity.P0(view);
    }

    public static /* synthetic */ void K0(ServerNodeActivity serverNodeActivity, View view) {
        serverNodeActivity.Q0(view);
    }

    public static /* bridge */ /* synthetic */ void L0(ServerNodeActivity serverNodeActivity, String str) {
        serverNodeActivity.M0(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void N0() {
        try {
            this.K.clear();
            String[] strArr = {getString(R.string.T0), getString(R.string.X), getString(R.string.E0), getString(R.string.a2), getString(R.string.c2), getString(R.string.q), getString(R.string.Q0), getString(R.string.g), getString(R.string.Y1), getString(R.string.g2)};
            for (int i = 0; i < 10; i++) {
                String[] strArr2 = fy1.C;
                if (i < strArr2.length) {
                    this.K.add(new cj2(strArr[i], "", strArr2[i], ""));
                }
            }
            this.J = new ye4(this, this.K);
            String strB = pw3.b();
            if (!TextUtils.isEmpty(strB)) {
                boolean zContains = Arrays.stream(fy1.C).collect(Collectors.toList()).contains(strB);
                ye4 ye4Var = this.J;
                if (zContains) {
                    ye4Var.F(strB);
                } else {
                    ye4Var.F("CN");
                }
            } else if ("US".equals(fy1.D) || "CA".equals(fy1.D) || "MX".equals(fy1.D) || "BR".equals(fy1.D)) {
                this.J.F("NA");
            } else if ("JP".equals(fy1.D) || "CN".equals(fy1.D)) {
                this.J.F("CN");
            } else {
                String language = gj2.a().getLanguage();
                if (language.startsWith("ja")) {
                    this.J.F("JP");
                } else if (language.startsWith("ru")) {
                    this.J.F("RU");
                } else if (language.startsWith("en")) {
                    this.J.F("NA");
                } else if (language.startsWith("de") || language.startsWith("fr") || language.startsWith("it") || language.startsWith("es") || language.startsWith("pt")) {
                    this.J.F("EU");
                } else if (language.startsWith("in") || language.startsWith("ms") || language.startsWith("th") || language.startsWith("vi")) {
                    this.J.F("SEA");
                } else if (language.startsWith("iw") || language.startsWith("ar")) {
                    this.J.F("ME");
                } else {
                    this.J.F("CN");
                }
            }
            this.I.setAdapter(this.J);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void O0() {
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.F = imageView;
        imageView.setOnClickListener(new ve4(this));
        TextView textView = (TextView) findViewById(R.id.L8);
        this.G = textView;
        textView.setOnClickListener(new we4(this));
        EditText editText = (EditText) findViewById(R.id.u);
        this.H = editText;
        editText.addTextChangedListener(new ServerNodeActivity$a(this));
        this.I = findViewById(R.id.A5);
        this.I.setLayoutManager(new LinearLayoutManager(this));
        N0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void P0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void Q0(View view) {
        String strC = this.J.C();
        pw3.z(strC);
        cl4.h(strC);
        finish();
    }

    public final void M0(String str) {
        try {
            ArrayList arrayList = new ArrayList();
            for (cj2 cj2Var : this.K) {
                if (cj2Var.getName().toUpperCase().contains(str)) {
                    arrayList.add(cj2Var);
                }
            }
            this.J.B(arrayList);
            this.J.l();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.N);
        O0();
    }
}
