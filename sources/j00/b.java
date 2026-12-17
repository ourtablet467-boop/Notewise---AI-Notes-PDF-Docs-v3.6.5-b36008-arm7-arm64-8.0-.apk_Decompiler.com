package j00;

import android.os.CancellationSignal;
import re.x;
import w5.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f24400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f24401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f24402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f24403d;

    public b() {
        this.f24402c = "firestore.googleapis.com";
        this.f24400a = true;
        this.f24401b = true;
    }

    public x a() {
        if (this.f24400a || !((String) this.f24402c).equals("firestore.googleapis.com")) {
            return new x(this);
        }
        throw new IllegalStateException("You can't set the 'sslEnabled' setting unless you also set a non-default 'host'.");
    }

    public void b() {
        synchronized (this) {
            try {
                if (this.f24400a) {
                    return;
                }
                this.f24400a = true;
                this.f24401b = true;
                a9.f fVar = (a9.f) this.f24402c;
                CancellationSignal cancellationSignal = (CancellationSignal) this.f24403d;
                if (fVar != null) {
                    try {
                        Runnable runnable = (Runnable) fVar.f215c;
                        u uVar = (u) fVar.f217e;
                        Runnable runnable2 = (Runnable) fVar.f216d;
                        if (runnable == null) {
                            uVar.cancel();
                            runnable2.run();
                        } else {
                            runnable.run();
                        }
                    } catch (Throwable th2) {
                        synchronized (this) {
                            this.f24401b = false;
                            notifyAll();
                            throw th2;
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.cancel();
                }
                synchronized (this) {
                    this.f24401b = false;
                    notifyAll();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void c(a... aVarArr) {
        if (!this.f24400a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        String[] strArr = new String[aVarArr.length];
        for (int i11 = 0; i11 < aVarArr.length; i11++) {
            strArr[i11] = aVarArr[i11].f24399b;
        }
        this.f24402c = strArr;
    }

    public void d(l... lVarArr) {
        if (!this.f24400a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        if (lVarArr.length == 0) {
            throw new IllegalArgumentException("At least one TlsVersion is required");
        }
        String[] strArr = new String[lVarArr.length];
        for (int i11 = 0; i11 < lVarArr.length; i11++) {
            strArr[i11] = lVarArr[i11].f24443b;
        }
        this.f24403d = strArr;
    }

    public b(c cVar) {
        this.f24400a = cVar.f24405a;
        this.f24402c = cVar.f24406b;
        this.f24403d = cVar.f24407c;
        this.f24401b = cVar.f24408d;
    }
}
