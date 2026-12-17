package g9;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.huawei.hms.mlsdk.common.internal.client.event.Vv.fTxWeNWwRqg;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import n9.f;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n9.a f20403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ca.d f20404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20406d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f20407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f20408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f20409g;

    public b(Context context) {
        e0.g(context);
        Context applicationContext = context.getApplicationContext();
        this.f20408f = applicationContext != null ? applicationContext : context;
        this.f20405c = false;
        this.f20409g = -1L;
    }

    public static a a(Context context) {
        b bVar = new b(context);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            bVar.c();
            a aVarE = bVar.e();
            d(aVarE, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            bVar.b();
            return aVarE;
        } catch (Throwable th2) {
            try {
                d(null, -1L, th2);
                throw th2;
            } catch (Throwable th3) {
                bVar.b();
                throw th3;
            }
        }
    }

    public final void b() {
        e0.f("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f20408f == null || this.f20403a == null) {
                    return;
                }
                try {
                    if (this.f20405c) {
                        v9.a.b().c(this.f20408f, this.f20403a);
                    }
                } catch (Throwable unused) {
                }
                this.f20405c = false;
                this.f20404b = null;
                this.f20403a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        e0.f("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f20405c) {
                    b();
                }
                Context context = this.f20408f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iD = f.f29950b.d(context, 12451000);
                    if (iD != 0 && iD != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    n9.a aVar = new n9.a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!v9.a.b().a(context, intent, aVar, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f20403a = aVar;
                        try {
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            IBinder iBinderA = aVar.a();
                            int i11 = ca.c.f4161a;
                            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.f20404b = iInterfaceQueryLocalInterface instanceof ca.d ? (ca.d) iInterfaceQueryLocalInterface : new ca.b(iBinderA);
                            this.f20405c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th2) {
                            throw new IOException(th2);
                        }
                    } catch (Throwable th3) {
                        throw new IOException(th3);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new GooglePlayServicesNotAvailableException(9);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final a e() {
        a aVar;
        e0.f("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f20405c) {
                    synchronized (this.f20406d) {
                        d dVar = this.f20407e;
                        if (dVar == null || !dVar.f20415e) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        c();
                        if (!this.f20405c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e10) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                    }
                }
                e0.g(this.f20403a);
                e0.g(this.f20404b);
                try {
                    ca.b bVar = (ca.b) this.f20404b;
                    bVar.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    boolean z5 = true;
                    Parcel parcelG = bVar.G(1, parcelObtain);
                    String string = parcelG.readString();
                    parcelG.recycle();
                    ca.b bVar2 = (ca.b) this.f20404b;
                    bVar2.getClass();
                    Parcel parcelObtain2 = Parcel.obtain();
                    parcelObtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    int i11 = ca.a.f4159a;
                    parcelObtain2.writeInt(1);
                    Parcel parcelG2 = bVar2.G(2, parcelObtain2);
                    if (parcelG2.readInt() == 0) {
                        z5 = false;
                    }
                    parcelG2.recycle();
                    aVar = new a(string, z5, 0);
                } catch (RemoteException unused) {
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f20406d) {
            d dVar2 = this.f20407e;
            if (dVar2 != null) {
                dVar2.f20414d.countDown();
                try {
                    this.f20407e.join();
                } catch (InterruptedException unused2) {
                }
            }
            long j11 = this.f20409g;
            if (j11 > 0) {
                this.f20407e = new d(this, j11);
            }
        }
        return aVar;
    }

    public final void finalize() throws Throwable {
        b();
        super.finalize();
    }

    public static void d(a aVar, long j11, Throwable th2) {
        if (Math.random() <= 0.0d) {
            HashMap map = new HashMap();
            String str = "1";
            map.put("app_context", "1");
            if (aVar != null) {
                if (true != aVar.f20401b) {
                    str = "0";
                }
                map.put("limit_ad_tracking", str);
                String str2 = aVar.f20402c;
                if (str2 != null) {
                    map.put("ad_id_size", Integer.toString(str2.length()));
                }
            }
            if (th2 != null) {
                map.put("error", th2.getClass().getName());
            }
            map.put(fTxWeNWwRqg.CLEhnGpHS, "AdvertisingIdClient");
            map.put("time_spent", Long.toString(j11));
            new c(0, map).start();
        }
    }
}
