package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$drawable;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$string;
import net.bitdynamic.bitdynamicapp.model.Device;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class k01 extends BaseAdapter {
    public Context a;
    public LayoutInflater b;
    public List c = new ArrayList();
    public HashMap d = new HashMap();
    public k01$b e;
    public k01$c f;
    public k01$a g;
    public int h;
    public float i;

    public k01(Context context, int i) {
        this.b = null;
        this.h = i;
        this.a = context;
        if (this.b == null) {
            this.b = LayoutInflater.from(context);
        }
    }

    public static /* synthetic */ boolean a(k01 k01Var, k01$d k01_d, int i, Device device, View view, MotionEvent motionEvent) {
        return k01Var.g(k01_d, i, device, view, motionEvent);
    }

    public static /* synthetic */ void b(k01 k01Var, int i, View view) {
        k01Var.e(i, view);
    }

    public static /* synthetic */ void c(k01 k01Var, int i, View view) {
        k01Var.f(i, view);
    }

    public void d(List list) {
        this.c.clear();
        this.c.addAll(list);
    }

    public final /* synthetic */ void e(int i, View view) {
        this.f.a(i, (Device) this.c.get(i));
    }

    public final /* synthetic */ void f(int i, View view) {
        k01$b k01_b = this.e;
        if (k01_b != null) {
            k01_b.a(i);
        }
    }

    public final /* synthetic */ boolean g(k01$d k01_d, int i, Device device, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.i = motionEvent.getRawX();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                i(k01_d, this.i - motionEvent.getRawX());
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        if (Math.abs(motionEvent.getRawX() - this.i) < 10.0f) {
            this.g.a(i, device);
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.c.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate;
        k01$d k01_d;
        String strConcat;
        if (this.d.get(Integer.valueOf(i)) == null) {
            viewInflate = this.b.inflate(R$layout.I0, (ViewGroup) null);
            k01_d = new k01$d();
            k01_d.a = (ImageView) viewInflate.findViewById(R$id.c0);
            k01_d.b = (TextView) viewInflate.findViewById(R$id.d0);
            k01_d.c = (TextView) viewInflate.findViewById(R$id.e0);
            k01_d.d = (LinearLayout) viewInflate.findViewById(R$id.b0);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R$id.f0);
            k01_d.e = linearLayout;
            linearLayout.setOnClickListener(new h01(this, i));
            k01_d.c.setVisibility(0);
            viewInflate.setTag(k01_d);
        } else {
            viewInflate = (View) this.d.get(Integer.valueOf(i));
            k01_d = (k01$d) viewInflate.getTag();
        }
        Device device = (Device) this.c.get(i);
        a.v(this.a).s(device.iconUrl).h(device.iconSrc).y0(k01_d.a);
        String str = device.bleAddress;
        if (str == null || str.length() <= 5) {
            strConcat = "";
        } else {
            String str2 = device.bleAddress;
            strConcat = " > ".concat(str2.substring(str2.length() - 5, device.bleAddress.length()));
        }
        k01_d.b.setText(device.name + strConcat);
        int i2 = device.state;
        if (i2 == 0) {
            k01_d.c.setText(this.a.getString(R$string.x));
            k01_d.c.setTextColor(this.a.getColor(R$color.p));
            k01_d.c.setOnClickListener(new i01(this, i));
            k01_d.c.setBackgroundResource(R$drawable.B);
        } else if (i2 == 1) {
            k01_d.c.setText(this.a.getString(R$string.y));
            k01_d.c.setTextColor(this.a.getColor(R$color.j));
            k01_d.c.setBackgroundResource(android.R$color.transparent);
        } else if (i2 == 2) {
            k01_d.c.setText(this.a.getString(R$string.z));
            k01_d.c.setTextColor(this.a.getColor(R$color.u));
            k01_d.c.setBackgroundResource(android.R$color.transparent);
        }
        if (this.h == 1) {
            viewInflate.setOnTouchListener(new j01(this, k01_d, i, device));
        }
        return viewInflate;
    }

    public void h(Device device) {
        this.c.remove(device);
        notifyDataSetChanged();
    }

    public final void i(k01$d k01_d, float f) {
        if (Math.abs(f) > k01_d.e.getWidth() / 2) {
            float f2 = f > 0.0f ? -k01_d.e.getWidth() : 0.0f;
            k01_d.d.animate().translationX(f2).setDuration(200L).start();
            k01_d.e.animate().translationX(f2).setDuration(200L).start();
        }
    }

    public void j(k01$a k01_a) {
        this.g = k01_a;
    }

    public void k(k01$b k01_b) {
        this.e = k01_b;
    }

    public void l(k01$c k01_c) {
        this.f = k01_c;
    }
}
