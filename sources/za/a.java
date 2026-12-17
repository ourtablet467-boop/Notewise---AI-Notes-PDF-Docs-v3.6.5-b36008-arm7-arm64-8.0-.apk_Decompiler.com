package za;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.stats.zzi;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import jc.x;
import kotlin.jvm.internal.LongCompanionObject;
import p9.e0;
import w9.d;
import w9.e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f47826n = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile ScheduledExecutorService f47827o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f47828p = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f47829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f47830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture f47832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f47833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f47834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f47835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public qa.a f47836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w9.a f47837i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f47838j;
    public final HashMap k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f47839l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f47840m;

    /* JADX WARN: Code duplicated, block: B:63:0x0160 A[PHI: r4
      0x0160: PHI (r4v5 android.os.WorkSource) = (r4v4 android.os.WorkSource), (r4v4 android.os.WorkSource), (r4v4 android.os.WorkSource), (r4v7 android.os.WorkSource) binds: [B:41:0x00f9, B:43:0x00fc, B:62:0x015a, B:56:0x0143] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x017a  */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public a(Context context) {
        boolean zBooleanValue;
        String packageName = context.getPackageName();
        this.f47829a = new Object();
        this.f47831c = 0;
        this.f47834f = new HashSet();
        this.f47835g = true;
        this.f47837i = w9.a.f44129a;
        this.k = new HashMap();
        this.f47839l = new AtomicInteger(0);
        e0.e("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f47836h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f47838j = "wake:com.google.firebase.iid.WakeLockHolder";
        } else {
            this.f47838j = "wake:com.google.firebase.iid.WakeLockHolder".length() != 0 ? "*gcore*:".concat("wake:com.google.firebase.iid.WakeLockHolder") : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new zzi(sb2.toString());
        }
        this.f47830b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
        Method method = e.f44140a;
        synchronized (e.class) {
            try {
                Boolean bool = e.f44142c;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = j0.b.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
                    e.f44142c = Boolean.valueOf(zBooleanValue);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zBooleanValue) {
            int i11 = d.f44139a;
            packageName = packageName == null || packageName.trim().isEmpty() ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo applicationInfoB = y9.b.a(context).b(packageName, 0);
                    if (applicationInfoB == null) {
                        "Could not get applicationInfo from package: ".concat(packageName);
                    } else {
                        int i12 = applicationInfoB.uid;
                        workSource = new WorkSource();
                        Method method2 = e.f44141b;
                        if (method2 != null) {
                            try {
                                method2.invoke(workSource, Integer.valueOf(i12), packageName);
                            } catch (Exception e10) {
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e10);
                            }
                        } else {
                            Method method3 = e.f44140a;
                            if (method3 != null) {
                                try {
                                    method3.invoke(workSource, Integer.valueOf(i12));
                                } catch (Exception e11) {
                                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e11);
                                }
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    "Could not find package: ".concat(packageName);
                }
            }
            if (workSource != null) {
                try {
                    this.f47830b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e12) {
                    Log.wtf("WakeLock", e12.toString());
                }
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f47827o;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f47828p) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f47827o;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f47827o = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        this.f47840m = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(long j11) {
        this.f47839l.incrementAndGet();
        long j12 = f47826n;
        long j13 = LongCompanionObject.MAX_VALUE;
        long jMax = Math.max(Math.min(LongCompanionObject.MAX_VALUE, j12), 1L);
        if (j11 > 0) {
            jMax = Math.min(j11, jMax);
        }
        synchronized (this.f47829a) {
            try {
                if (!b()) {
                    this.f47836h = qa.a.f36685b;
                    this.f47830b.acquire();
                    this.f47837i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f47831c++;
                if (this.f47835g) {
                    TextUtils.isEmpty(null);
                }
                b bVar = (b) this.k.get(null);
                if (bVar == null) {
                    bVar = new b();
                    this.k.put(null, bVar);
                }
                bVar.f47841a++;
                this.f47837i.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (LongCompanionObject.MAX_VALUE - jElapsedRealtime > jMax) {
                    j13 = jElapsedRealtime + jMax;
                }
                if (j13 > this.f47833e) {
                    this.f47833e = j13;
                    ScheduledFuture scheduledFuture = this.f47832d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f47832d = this.f47840m.schedule(new x(this, 23), jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean b() {
        boolean z5;
        synchronized (this.f47829a) {
            z5 = this.f47831c > 0;
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c() {
        if (this.f47839l.decrementAndGet() < 0) {
            String.valueOf(this.f47838j).concat(" release without a matched acquire!");
        }
        synchronized (this.f47829a) {
            try {
                if (this.f47835g) {
                    TextUtils.isEmpty(null);
                }
                if (this.k.containsKey(null)) {
                    b bVar = (b) this.k.get(null);
                    if (bVar != null) {
                        int i11 = bVar.f47841a - 1;
                        bVar.f47841a = i11;
                        if (i11 == 0) {
                            this.k.remove(null);
                        }
                    }
                    e();
                } else {
                    String.valueOf(this.f47838j).concat(" counter does not exist");
                }
                e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void d() {
        HashSet hashSet = this.f47834f;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void e() {
        synchronized (this.f47829a) {
            try {
                if (b()) {
                    if (this.f47835g) {
                        int i11 = this.f47831c - 1;
                        this.f47831c = i11;
                        if (i11 > 0) {
                            return;
                        }
                    } else {
                        this.f47831c = 0;
                    }
                    d();
                    Iterator it = this.k.values().iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).f47841a = 0;
                    }
                    this.k.clear();
                    ScheduledFuture scheduledFuture = this.f47832d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f47832d = null;
                        this.f47833e = 0L;
                    }
                    if (this.f47830b.isHeld()) {
                        try {
                            try {
                                this.f47830b.release();
                                if (this.f47836h != null) {
                                    this.f47836h = null;
                                }
                            } catch (Throwable th2) {
                                if (this.f47836h != null) {
                                    this.f47836h = null;
                                }
                                throw th2;
                            }
                        } catch (RuntimeException e10) {
                            if (!e10.getClass().equals(RuntimeException.class)) {
                                throw e10;
                            }
                            String.valueOf(this.f47838j).concat(" failed to release!");
                            if (this.f47836h != null) {
                                this.f47836h = null;
                            }
                        }
                    }
                    String.valueOf(this.f47838j).concat(" should be held!");
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
