package defpackage;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ap5 implements SensorEventListener {
    public Context a;
    public SensorManager b;
    public Sensor c;
    public Sensor d;
    public Sensor e;
    public boolean f = false;
    public double g = 0.0d;
    public float h = 0.0f;
    public float i = 1013.25f;
    public float j = 0.0f;
    public Handler k = new Handler();
    public double l = 0.0d;
    public double m = 0.0d;
    public double n = 0.0d;
    public double o = 0.0d;
    public double[] p = new double[3];
    public volatile double q = 0.0d;
    public long r = 0;
    public long s = 0;
    public final int t = 100;
    public final int u = 30;

    public ap5(Context context) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        try {
            this.a = context;
            SensorManager sensorManager = this.b;
            if (sensorManager == null) {
                sensorManager = (SensorManager) context.getSystemService("sensor");
                this.b = sensorManager;
            }
            try {
                this.c = sensorManager.getDefaultSensor(6);
            } catch (Throwable unused) {
            }
            try {
                this.d = this.b.getDefaultSensor(11);
            } catch (Throwable unused2) {
            }
            try {
                this.e = this.b.getDefaultSensor(1);
            } catch (Throwable unused3) {
            }
        } catch (Throwable th) {
            xp5.h(th, "AMapSensorManager", "<init>");
        }
    }

    public final void a() {
        SensorManager sensorManager = this.b;
        if (sensorManager == null || this.f) {
            return;
        }
        this.f = true;
        try {
            Sensor sensor = this.c;
            if (sensor != null) {
                sensorManager.registerListener(this, sensor, 3, this.k);
            }
        } catch (Throwable th) {
            xp5.h(th, "AMapSensorManager", "registerListener mPressure");
        }
        try {
            Sensor sensor2 = this.d;
            if (sensor2 != null) {
                this.b.registerListener(this, sensor2, 3, this.k);
            }
        } catch (Throwable th2) {
            xp5.h(th2, "AMapSensorManager", "registerListener mRotationVector");
        }
        try {
            Sensor sensor3 = this.e;
            if (sensor3 != null) {
                this.b.registerListener(this, sensor3, 3, this.k);
            }
        } catch (Throwable th3) {
            xp5.h(th3, "AMapSensorManager", "registerListener mAcceleroMeterVector");
        }
    }

    public final void b(float[] fArr) {
        double[] dArr = this.p;
        double d = dArr[0] * 0.800000011920929d;
        float f = fArr[0];
        double d2 = d + ((double) (f * 0.19999999f));
        dArr[0] = d2;
        double d3 = dArr[1] * 0.800000011920929d;
        float f2 = fArr[1];
        double d4 = d3 + ((double) (f2 * 0.19999999f));
        dArr[1] = d4;
        double d5 = dArr[2] * 0.800000011920929d;
        float f3 = fArr[2];
        double d6 = d5 + ((double) (0.19999999f * f3));
        dArr[2] = d6;
        this.l = ((double) f) - d2;
        this.m = ((double) f2) - d4;
        this.n = ((double) f3) - d6;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.r < 100) {
            return;
        }
        double d7 = this.l;
        double d8 = this.m;
        double d9 = (d7 * d7) + (d8 * d8);
        double d10 = this.n;
        double dSqrt = Math.sqrt(d9 + (d10 * d10));
        this.s++;
        this.r = jCurrentTimeMillis;
        this.q += dSqrt;
        if (this.s >= 30) {
            this.o = this.q / this.s;
            this.q = 0.0d;
            this.s = 0L;
        }
    }

    public final void c() {
        SensorManager sensorManager = this.b;
        if (sensorManager == null || !this.f) {
            return;
        }
        this.f = false;
        try {
            Sensor sensor = this.c;
            if (sensor != null) {
                sensorManager.unregisterListener(this, sensor);
            }
        } catch (Throwable unused) {
        }
        try {
            Sensor sensor2 = this.d;
            if (sensor2 != null) {
                this.b.unregisterListener(this, sensor2);
            }
        } catch (Throwable unused2) {
        }
        try {
            Sensor sensor3 = this.e;
            if (sensor3 != null) {
                this.b.unregisterListener(this, sensor3);
            }
        } catch (Throwable unused3) {
        }
    }

    public final void d(float[] fArr) {
        if (fArr != null) {
            this.g = gq5.b(SensorManager.getAltitude(this.i, fArr[0]));
        }
    }

    public final double e() {
        return this.g;
    }

    public final void f(float[] fArr) {
        if (fArr != null) {
            float[] fArr2 = new float[9];
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            float[] fArr3 = new float[3];
            SensorManager.getOrientation(fArr2, fArr3);
            float degrees = (float) Math.toDegrees(fArr3[0]);
            this.j = degrees;
            if (degrees <= 0.0f) {
                degrees += 360.0f;
            }
            this.j = (float) Math.floor(degrees);
        }
    }

    public final float g() {
        return this.j;
    }

    public final double h() {
        return this.o;
    }

    public final void i() {
        try {
            c();
            this.c = null;
            this.d = null;
            this.b = null;
            this.e = null;
            this.f = false;
        } catch (Throwable th) {
            xp5.h(th, "AMapSensorManager", "destroy");
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent == null) {
            return;
        }
        try {
            int type = sensorEvent.sensor.getType();
            if (type == 1) {
                if (this.e != null) {
                    b((float[]) sensorEvent.values.clone());
                }
            } else {
                if (type != 6) {
                    if (type == 11 && this.d != null) {
                        f((float[]) sensorEvent.values.clone());
                        return;
                    }
                    return;
                }
                if (this.c != null) {
                    float[] fArr = (float[]) sensorEvent.values.clone();
                    this.h = fArr[0];
                    d(fArr);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
