package i3;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import h3.x;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends GLSurfaceView {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f22978m = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f22979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SensorManager f22980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Sensor f22981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f22982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f22983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f22984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SurfaceTexture f22985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Surface f22986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f22987j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f22988l;

    public k(Context context) {
        super(context, null);
        this.f22979b = new CopyOnWriteArrayList();
        this.f22983f = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.f22980c = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f22981d = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        i iVar = new i();
        this.f22984g = iVar;
        j jVar = new j(this, iVar);
        View.OnTouchListener lVar = new l(context, jVar);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.f22982e = new d(windowManager.getDefaultDisplay(), lVar, jVar);
        this.f22987j = true;
        setEGLContextClientVersion(2);
        setRenderer(jVar);
        setOnTouchListener(lVar);
    }

    public final void a() {
        boolean z5 = this.f22987j && this.k;
        Sensor sensor = this.f22981d;
        if (sensor != null) {
            if (z5 == this.f22988l) {
                return;
            }
            d dVar = this.f22982e;
            SensorManager sensorManager = this.f22980c;
            if (z5) {
                sensorManager.registerListener(dVar, sensor, 0);
            } else {
                sensorManager.unregisterListener(dVar);
            }
            this.f22988l = z5;
        }
    }

    public a getCameraMotionListener() {
        return this.f22984g;
    }

    public x getVideoFrameMetadataListener() {
        return this.f22984g;
    }

    public Surface getVideoSurface() {
        return this.f22986i;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f22983f.post(new h3.b(this, 6));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.k = false;
        a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.k = true;
        a();
    }

    public void setDefaultStereoMode(int i11) {
        this.f22984g.f22965l = i11;
    }

    public void setUseSensorRotation(boolean z5) {
        this.f22987j = z5;
        a();
    }
}
