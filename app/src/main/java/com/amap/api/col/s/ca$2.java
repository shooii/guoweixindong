package com.amap.api.col.s;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ca$2 extends el {
    final /* synthetic */ boolean a;
    final /* synthetic */ Context b;
    final /* synthetic */ long c;
    final /* synthetic */ JSONObject d;

    public ca$2(boolean z, Context context, long j, JSONObject jSONObject) {
        this.a = z;
        this.b = context;
        this.c = j;
        this.d = jSONObject;
    }

    @Override // com.amap.api.col.s.el
    public final void a() throws JSONException, IOException, bq {
        if (this.a) {
            ArrayList arrayListA = ca.a(ca.a(this.b));
            int size = arrayListA.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListA.get(i);
                i++;
                ca.a(this.b, ((File) obj).getName());
            }
        }
        ca.c(this.b);
        ca.a(this.b, this.d, this.c);
        boolean zA = ca.a(this.b, this.d);
        if (zA) {
            ca.b(this.b, ca.a(this.c));
        }
        if (this.a) {
            ca.b(this.b);
        }
        if (zA) {
            return;
        }
        ca.a(this.b, ca.a(this.c));
    }
}
