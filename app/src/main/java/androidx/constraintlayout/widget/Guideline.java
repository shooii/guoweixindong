package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Guideline extends View {
    public boolean a;

    public Guideline(Context context) {
        super(context);
        this.a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.a = z;
    }

    public void setGuidelineBegin(int i) {
        ConstraintLayout$b constraintLayout$b = (ConstraintLayout$b) getLayoutParams();
        if (this.a && constraintLayout$b.a == i) {
            return;
        }
        constraintLayout$b.a = i;
        setLayoutParams(constraintLayout$b);
    }

    public void setGuidelineEnd(int i) {
        ConstraintLayout$b constraintLayout$b = (ConstraintLayout$b) getLayoutParams();
        if (this.a && constraintLayout$b.b == i) {
            return;
        }
        constraintLayout$b.b = i;
        setLayoutParams(constraintLayout$b);
    }

    public void setGuidelinePercent(float f) {
        ConstraintLayout$b constraintLayout$b = (ConstraintLayout$b) getLayoutParams();
        if (this.a && constraintLayout$b.c == f) {
            return;
        }
        constraintLayout$b.c = f;
        setLayoutParams(constraintLayout$b);
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
