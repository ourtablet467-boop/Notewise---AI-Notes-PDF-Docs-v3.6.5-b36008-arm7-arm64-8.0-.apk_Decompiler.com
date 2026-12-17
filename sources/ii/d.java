package ii;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.provider.Settings;
import android.view.MotionEvent;
import com.google.firebase.storage.j;
import com.huawei.hms.mlsdk.objects.internal.client.GQfX.kcUYe;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Observer;
import li.f;
import li.h;
import p6.e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile d f23373m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final boolean f23374n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final boolean f23375o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ia.b f23376p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final j f23377q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final h f23378r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final li.c f23379s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final f f23380t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final PathClassLoader f23381u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f23382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f23383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23384c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a8.a f23391j;
    public final a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f23392l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23385d = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ni.c f23389h = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23388g = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23386e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23387f = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final li.a f23390i = new li.a();

    public d() {
        char c8 = 0;
        this.f23383b = new b(this, Looper.getMainLooper(), c8);
        a8.a aVar = new a8.a(c8, 16);
        aVar.f194c = 0;
        aVar.f195d = null;
        this.f23391j = aVar;
        this.f23392l = new c(this);
        this.k = new a(this, 0);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static d e() {
        if (f23373m == null) {
            synchronized (d.class) {
                try {
                    if (f23373m == null) {
                        f23373m = new d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f23373m;
    }

    public static boolean f() {
        return f23375o && f23374n;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(int i11) {
        synchronized (d.class) {
            int i12 = (~i11) & this.f23388g;
            this.f23388g = i12;
            if (i12 == 0 && this.f23385d) {
                ni.c cVar = this.f23389h;
                if (cVar != null) {
                    try {
                        ((ni.a) cVar).H();
                        ((ni.a) this.f23389h).f30782a.unlinkToDeath(this, 0);
                        this.f23389h = null;
                    } catch (RemoteException e10) {
                        e10.toString();
                    }
                }
                this.f23382a.unbindService(this.k);
                this.f23385d = false;
                this.f23382a = null;
            }
        }
    }

    public final void b(boolean z5) {
        ni.c cVar = this.f23389h;
        if (cVar == null) {
            if (z5) {
                this.f23386e = true;
            }
        } else {
            try {
                ((ni.a) cVar).G(1, z5 ? 1 : 0);
            } catch (RemoteException e10) {
                e10.toString();
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f23383b.sendEmptyMessageDelayed(2, 500L);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean c(Context context, int i11) {
        synchronized (d.class) {
            try {
                this.f23388g = i11 | this.f23388g;
                if (this.f23385d) {
                    return true;
                }
                this.f23382a = context;
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.xiaomi.touchservice", "com.xiaomi.touchservice.pencilengine.PencilEngineManagerService"));
                boolean zBindService = this.f23382a.bindService(intent, this.k, 1);
                String string = Settings.System.getString(this.f23382a.getContentResolver(), "stylus_pencil_engine_version");
                if (string != null && string.equals("0.3.2")) {
                    this.f23384c = this.f23382a.getPackageName();
                }
                this.f23385d = zBindService;
                return zBindService;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(boolean z5) {
        ni.c cVar = this.f23389h;
        if (cVar == null) {
            if (z5) {
                this.f23387f = true;
            }
        } else {
            try {
                ((ni.a) cVar).G(2, z5 ? 1 : 0);
            } catch (RemoteException e10) {
                e10.toString();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:134:0x0239  */
    /* JADX WARN: Code duplicated, block: B:136:0x023c  */
    /* JADX WARN: Code duplicated, block: B:157:0x029a  */
    /* JADX WARN: Code duplicated, block: B:235:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x0124  */
    /* JADX WARN: Code duplicated, block: B:96:0x0198  */
    static {
        Class<?>[] clsArr;
        byte b11;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ia.b bVar;
        Method method;
        Method method2;
        f fVar;
        Constructor constructor;
        Class<?>[] clsArr2;
        Class cls = Integer.TYPE;
        if (!new File("/system_ext/framework/xiaomi-pencilengine-pad.jar").exists()) {
            f23374n = false;
            f23379s = li.b.c();
            return;
        }
        f23374n = true;
        PathClassLoader pathClassLoader = new PathClassLoader("/system_ext/framework/xiaomi-pencilengine-pad.jar", ClassLoader.getSystemClassLoader());
        f23381u = pathClassLoader;
        try {
            Class<?> clsLoadClass = pathClassLoader.loadClass("com.miui.penengine.facade.MiuiMotionEventInfo");
            ki.d.k = clsLoadClass;
            Class cls2 = Float.TYPE;
            clsArr = null;
            try {
                ki.d.f26527j = clsLoadClass.getDeclaredConstructor(cls2, cls2, Long.TYPE, cls2, cls2, cls2, cls, Boolean.TYPE);
                try {
                    ki.d.f26519b = ki.d.k.getDeclaredMethod("getX", null);
                    try {
                        ki.d.f26520c = ki.d.k.getDeclaredMethod("getY", null);
                        try {
                            ki.d.f26521d = ki.d.k.getDeclaredMethod("getTime", null);
                            try {
                                ki.d.f26522e = ki.d.k.getDeclaredMethod("getTilt", null);
                                try {
                                    ki.d.f26523f = ki.d.k.getDeclaredMethod("getPressure", null);
                                    try {
                                        ki.d.f26524g = ki.d.k.getDeclaredMethod("getOrientation", null);
                                        try {
                                            ki.d.f26525h = ki.d.k.getDeclaredMethod("isHistoryPoint", null);
                                            try {
                                                ki.d.f26526i = ki.d.k.getDeclaredMethod("getMotionAction", null);
                                                b11 = 0;
                                            } catch (NoSuchMethodException e10) {
                                                e = e10;
                                                e.getMessage();
                                                b11 = -1;
                                            }
                                        } catch (NoSuchMethodException e11) {
                                            e = e11;
                                        }
                                    } catch (NoSuchMethodException e12) {
                                        e = e12;
                                    }
                                } catch (NoSuchMethodException e13) {
                                    e = e13;
                                }
                            } catch (NoSuchMethodException e14) {
                                e = e14;
                            }
                        } catch (NoSuchMethodException e15) {
                            e = e15;
                        }
                    } catch (NoSuchMethodException e16) {
                        e = e16;
                    }
                } catch (NoSuchMethodException e17) {
                    e = e17;
                }
            } catch (Exception e18) {
                e = e18;
                e.getMessage();
                b11 = -1;
                if (b11 != 0) {
                    i11 = b11;
                } else {
                    i11 = 0;
                }
                Class<?> clsLoadClass2 = f23381u.loadClass("com.miui.penengine.impl.algorithm.estimate.EstimateFacade");
                e.f34346c = clsLoadClass2;
                Class<?>[] clsArr3 = {Context.class};
                try {
                    e.f34348e = clsLoadClass2.getDeclaredMethod("getInstance", clsArr);
                    try {
                        e.f34347d = e.f34346c.getDeclaredMethod("init", clsArr3);
                        try {
                            e.f34350g = e.f34346c.getDeclaredMethod("isFeatureEnable", clsArr);
                            try {
                                e.f34349f = e.f34346c.getDeclaredMethod("setRefreshRate", Float.TYPE);
                                e.f34351h = e.f34346c.getDeclaredMethod("getEstimateEvent", List.class, List.class);
                                i12 = 0;
                            } catch (NoSuchMethodException e19) {
                                e = e19;
                            }
                        } catch (NoSuchMethodException e21) {
                            e = e21;
                        }
                    } catch (NoSuchMethodException e22) {
                        e = e22;
                    }
                } catch (NoSuchMethodException e23) {
                    e = e23;
                }
                if (i12 != 0) {
                    i11 |= i12;
                }
                Class<?> clsLoadClass3 = f23381u.loadClass("com.miui.penengine.impl.algorithm.shape.ShapeRecognizeFacade");
                ia.b.f23227b = clsLoadClass3;
                clsArr2 = new Class[]{Context.class};
                try {
                    ia.b.f23230e = clsLoadClass3.getDeclaredMethod("getInstance", clsArr);
                    ia.b.f23228c = ia.b.f23227b.getDeclaredMethod("init", clsArr2);
                    try {
                        ia.b.f23229d = ia.b.f23227b.getDeclaredMethod("destroy", clsArr);
                        try {
                            ia.b.f23233h = ia.b.f23227b.getDeclaredMethod("isFeatureEnable", clsArr);
                            try {
                                ia.b.f23234i = ia.b.f23227b.getDeclaredMethod("processTouchEvent", MotionEvent.class);
                                ia.b.f23232g = ia.b.f23227b.getDeclaredMethod("getShapePath", clsArr);
                                try {
                                    ia.b.f23231f = ia.b.f23227b.getDeclaredMethod("setStopTime", cls);
                                    i13 = 0;
                                } catch (NoSuchMethodException e24) {
                                    e = e24;
                                    e.getMessage();
                                    i13 = -1;
                                }
                            } catch (NoSuchMethodException e25) {
                                e = e25;
                            }
                        } catch (NoSuchMethodException e26) {
                            e = e26;
                        }
                    } catch (NoSuchMethodException e27) {
                        e = e27;
                    }
                } catch (NoSuchMethodException e28) {
                    e = e28;
                }
                if (i13 != 0) {
                    i11 |= i13;
                }
                Class<?> clsLoadClass4 = f23381u.loadClass("com.miui.penengine.impl.algorithm.recognizelib.algorithm.RecognizeFacade");
                j.f9718c = clsLoadClass4;
                j.f9721f = clsLoadClass4.getDeclaredConstructor(Context.class);
                try {
                    j.f9719d = j.f9718c.getDeclaredMethod("recognizeStrokes", List.class);
                    try {
                        j.f9720e = j.f9718c.getDeclaredMethod("onDestroy", clsArr);
                        i14 = 0;
                    } catch (NoSuchMethodException e29) {
                        e = e29;
                        e.getMessage();
                        i14 = -1;
                    }
                } catch (NoSuchMethodException e31) {
                    e = e31;
                }
                if (i14 != 0) {
                    i11 |= i14;
                }
                Class<?> clsLoadClass5 = f23381u.loadClass("com.miui.penengine.impl.manager.PencilEngineManager");
                f.f27730d = clsLoadClass5;
                f.f27734h = clsLoadClass5.getDeclaredConstructor(clsArr);
                f.f27731e = f.f27730d.getDeclaredMethod("pencilEngineInit", Context.class, String.class, Long.TYPE, Observer.class, Boolean.TYPE);
                try {
                    f.f27732f = f.f27730d.getDeclaredMethod("pencilEngineDestroy", clsArr);
                    try {
                        f.f27733g = f.f27730d.getDeclaredMethod(kcUYe.RKVsiBZMdca, clsArr);
                        try {
                            f.f27730d.getDeclaredMethod("setLogLevel", cls);
                            i15 = 0;
                        } catch (NoSuchMethodException e32) {
                            e = e32;
                            e.getMessage();
                            i15 = -1;
                        }
                    } catch (NoSuchMethodException e33) {
                        e = e33;
                    }
                } catch (NoSuchMethodException e34) {
                    e = e34;
                }
                if (i15 != 0) {
                    i11 |= i15;
                }
                if (i11 == 0) {
                    bVar = new ia.b();
                    method = ia.b.f23230e;
                    if (method != null) {
                        try {
                            bVar.f23235a = method.invoke(clsArr, clsArr);
                        } catch (Exception e35) {
                            bVar.f23235a = clsArr;
                            e35.getMessage();
                        }
                    }
                    f23376p = bVar;
                    j jVar = new j();
                    jVar.f9723b = false;
                    f23377q = jVar;
                    h hVar = new h();
                    hVar.f27743d = 0;
                    hVar.f27744e = 1;
                    f23378r = hVar;
                    e eVar = new e(19);
                    method2 = e.f34348e;
                    if (method2 != null) {
                        try {
                            e.f34352i = method2.invoke(clsArr, clsArr);
                        } catch (Exception e36) {
                            e.f34352i = clsArr;
                            e36.getMessage();
                        }
                    }
                    f23379s = eVar;
                    fVar = new f();
                    constructor = f.f27734h;
                    if (constructor != null) {
                        fVar.f27736b = new li.e(fVar);
                        try {
                            fVar.f27735a = constructor.newInstance(clsArr);
                        } catch (Exception e37) {
                            e37.getMessage();
                        }
                    }
                    f23380t = fVar;
                    f23375o = true;
                }
            }
        } catch (Exception e38) {
            e = e38;
            clsArr = null;
        }
        if (b11 != 0) {
            i11 = b11;
        } else {
            i11 = 0;
        }
        try {
            Class<?> clsLoadClass6 = f23381u.loadClass("com.miui.penengine.impl.algorithm.estimate.EstimateFacade");
            e.f34346c = clsLoadClass6;
            Class<?>[] clsArr4 = {Context.class};
            e.f34348e = clsLoadClass6.getDeclaredMethod("getInstance", clsArr);
            e.f34347d = e.f34346c.getDeclaredMethod("init", clsArr4);
            e.f34350g = e.f34346c.getDeclaredMethod("isFeatureEnable", clsArr);
            e.f34349f = e.f34346c.getDeclaredMethod("setRefreshRate", Float.TYPE);
            try {
                e.f34351h = e.f34346c.getDeclaredMethod("getEstimateEvent", List.class, List.class);
                i12 = 0;
            } catch (NoSuchMethodException e39) {
                e = e39;
                e.getMessage();
                i12 = -1;
            }
        } catch (Exception e41) {
            e41.getMessage();
        }
        if (i12 != 0) {
            i11 |= i12;
        }
        try {
            Class<?> clsLoadClass7 = f23381u.loadClass("com.miui.penengine.impl.algorithm.shape.ShapeRecognizeFacade");
            ia.b.f23227b = clsLoadClass7;
            clsArr2 = new Class[]{Context.class};
            ia.b.f23230e = clsLoadClass7.getDeclaredMethod("getInstance", clsArr);
            try {
                ia.b.f23228c = ia.b.f23227b.getDeclaredMethod("init", clsArr2);
                ia.b.f23229d = ia.b.f23227b.getDeclaredMethod("destroy", clsArr);
                ia.b.f23233h = ia.b.f23227b.getDeclaredMethod("isFeatureEnable", clsArr);
                ia.b.f23234i = ia.b.f23227b.getDeclaredMethod("processTouchEvent", MotionEvent.class);
                try {
                    ia.b.f23232g = ia.b.f23227b.getDeclaredMethod("getShapePath", clsArr);
                    ia.b.f23231f = ia.b.f23227b.getDeclaredMethod("setStopTime", cls);
                    i13 = 0;
                } catch (NoSuchMethodException e42) {
                    e = e42;
                }
            } catch (NoSuchMethodException e43) {
                e = e43;
            }
        } catch (Exception e44) {
            e44.getMessage();
        }
        if (i13 != 0) {
            i11 |= i13;
        }
        try {
            Class<?> clsLoadClass8 = f23381u.loadClass("com.miui.penengine.impl.algorithm.recognizelib.algorithm.RecognizeFacade");
            j.f9718c = clsLoadClass8;
            j.f9721f = clsLoadClass8.getDeclaredConstructor(Context.class);
            j.f9719d = j.f9718c.getDeclaredMethod("recognizeStrokes", List.class);
            j.f9720e = j.f9718c.getDeclaredMethod("onDestroy", clsArr);
            i14 = 0;
        } catch (Exception e45) {
            e45.getMessage();
        }
        if (i14 != 0) {
            i11 |= i14;
        }
        try {
            Class<?> clsLoadClass9 = f23381u.loadClass("com.miui.penengine.impl.manager.PencilEngineManager");
            f.f27730d = clsLoadClass9;
            f.f27734h = clsLoadClass9.getDeclaredConstructor(clsArr);
            try {
                f.f27731e = f.f27730d.getDeclaredMethod("pencilEngineInit", Context.class, String.class, Long.TYPE, Observer.class, Boolean.TYPE);
                f.f27732f = f.f27730d.getDeclaredMethod("pencilEngineDestroy", clsArr);
                f.f27733g = f.f27730d.getDeclaredMethod(kcUYe.RKVsiBZMdca, clsArr);
                f.f27730d.getDeclaredMethod("setLogLevel", cls);
                i15 = 0;
            } catch (NoSuchMethodException e46) {
                e = e46;
            }
        } catch (Exception e47) {
            e47.getMessage();
        }
        if (i15 != 0) {
            i11 |= i15;
        }
        if (i11 == 0) {
            bVar = new ia.b();
            method = ia.b.f23230e;
            if (method != null && ia.b.f23227b != null) {
                bVar.f23235a = method.invoke(clsArr, clsArr);
            }
            f23376p = bVar;
            j jVar2 = new j();
            jVar2.f9723b = false;
            f23377q = jVar2;
            h hVar2 = new h();
            hVar2.f27743d = 0;
            hVar2.f27744e = 1;
            f23378r = hVar2;
            e eVar2 = new e(19);
            method2 = e.f34348e;
            if (method2 != null && e.f34346c != null) {
                e.f34352i = method2.invoke(clsArr, clsArr);
            }
            f23379s = eVar2;
            fVar = new f();
            constructor = f.f27734h;
            if (constructor != null) {
                fVar.f27736b = new li.e(fVar);
                fVar.f27735a = constructor.newInstance(clsArr);
            }
            f23380t = fVar;
            f23375o = true;
        }
    }
}
