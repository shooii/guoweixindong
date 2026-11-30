package com.amap.api.mapcore2d;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint$Cap;
import android.graphics.Paint$Join;
import android.graphics.Paint$Style;
import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ba$1 implements j {
    final /* synthetic */ List a;
    final /* synthetic */ ba b;

    public ba$1(ba baVar, List list) {
        this.b = baVar;
        this.a = list;
    }

    @Override // com.amap.api.mapcore2d.j
    public void a(Canvas canvas) {
        if (ba.a(this.b) == null) {
            ba.a(this.b, new Paint());
            ba.a(this.b).setStyle(Paint$Style.STROKE);
            ba.a(this.b).setDither(true);
            ba.a(this.b).setAntiAlias(true);
            ba.a(this.b).setStrokeJoin(Paint$Join.ROUND);
            ba.a(this.b).setStrokeCap(Paint$Cap.ROUND);
        }
        if (ba.b(this.b) == null) {
            ba.a(this.b, new Path());
        }
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            bx bxVar = (bx) this.a.get(i);
            if (bxVar != null) {
                ba.a(this.b).setStrokeWidth(3.0f);
                int iB = bxVar.b();
                if (iB == 1) {
                    ba.a(this.b).setColor(-65536);
                } else if (iB == 2) {
                    ba.a(this.b).setColor(-256);
                } else if (iB == 3) {
                    ba.a(this.b).setColor(-16711936);
                }
                List<PointF> listA = bxVar.a();
                int size2 = listA.size();
                boolean z = true;
                for (int i2 = 0; i2 < size2; i2++) {
                    PointF pointF = listA.get(i2);
                    if (pointF != null) {
                        ba baVar = this.b;
                        if (z) {
                            ba.b(baVar).moveTo(pointF.x, pointF.y);
                            z = false;
                        } else {
                            ba.b(baVar).lineTo(pointF.x, pointF.y);
                        }
                    }
                }
                canvas.drawPath(ba.b(this.b), ba.a(this.b));
                ba.b(this.b).reset();
            }
        }
    }
}
