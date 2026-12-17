package i2;

import android.os.Handler;
import android.os.Looper;
import androidx.core.os.OperationCanceledException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.mlkit_vision_digital_ink.qa;
import com.google.firebase.storage.x;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import k9.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Handler f22894g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f22899f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f22896c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f22897d = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f22898e = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f22895b = new b(this, new x(this, 1));

    public a(d dVar) {
        this.f22899f = dVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a() {
        try {
            d dVar = this.f22899f;
            Iterator it = dVar.f26179j.iterator();
            int i11 = 0;
            while (true) {
                while (true) {
                    if (!it.hasNext()) {
                        try {
                            dVar.f26178i.tryAcquire(i11, 5L, TimeUnit.SECONDS);
                            return;
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    } else if (((GoogleApiClient) it.next()).f(dVar)) {
                        i11++;
                    }
                }
            }
        } catch (OperationCanceledException e10) {
            if (!this.f22897d.get()) {
                throw e10;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(Object obj) {
        Handler handler;
        synchronized (a.class) {
            try {
                if (f22894g == null) {
                    f22894g = new Handler(Looper.getMainLooper());
                }
                handler = f22894g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        handler.post(new qa(this, obj, false, 19));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22899f.b();
    }
}
