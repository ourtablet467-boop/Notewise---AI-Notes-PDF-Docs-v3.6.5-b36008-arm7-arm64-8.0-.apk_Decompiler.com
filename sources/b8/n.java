package b8;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.hardware.fingerprint.FingerprintManager;
import android.net.ConnectivityManager;
import android.os.Binder;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Process;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import k2.i0;
import k2.t;
import ko.k0;
import lo.z;
import n2.d0;
import s7.x;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n implements i8.g, s7.s, y2.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2547b;

    public /* synthetic */ n(Context context) {
        this.f2547b = context;
    }

    public static FingerprintManager d(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }
        return null;
    }

    @Override // s7.s
    public s7.r A(x xVar) {
        return new s7.n(this.f2547b, 0);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(k0 k0Var, j00.b bVar, ja.i iVar) {
        CancellationSignal cancellationSignal;
        CancellationSignal cancellationSignal2;
        FingerprintManager.CryptoObject cryptoObject = null;
        if (bVar != null) {
            synchronized (bVar) {
                try {
                    if (((CancellationSignal) bVar.f24403d) == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        bVar.f24403d = cancellationSignal3;
                        if (bVar.f24400a) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal2 = (CancellationSignal) bVar.f24403d;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            cancellationSignal = cancellationSignal2;
        } else {
            cancellationSignal = null;
        }
        FingerprintManager fingerprintManagerD = d(this.f2547b);
        if (fingerprintManagerD != null) {
            if (k0Var != null) {
                Mac mac = (Mac) k0Var.f26598d;
                Signature signature = (Signature) k0Var.f26596b;
                Cipher cipher = (Cipher) k0Var.f26597c;
                if (cipher != null) {
                    cryptoObject = new FingerprintManager.CryptoObject(cipher);
                } else if (signature != null) {
                    cryptoObject = new FingerprintManager.CryptoObject(signature);
                } else if (mac != null) {
                    cryptoObject = new FingerprintManager.CryptoObject(mac);
                }
            }
            fingerprintManagerD.authenticate(cryptoObject, cancellationSignal, 0, new o0.a(iVar), null);
        }
    }

    public ApplicationInfo b(String str, int i11) {
        return this.f2547b.getPackageManager().getApplicationInfo(str, i11);
    }

    @Override // y2.k
    public y2.l c(z zVar) {
        Context context;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 31 && ((context = this.f2547b) == null || i11 < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new v1.s(21).c(zVar);
        }
        int iH = i0.h(((t) zVar.f28086e).f25634o);
        n2.a.l("Creating an asynchronous MediaCodec adapter for track type " + d0.B(iH));
        r rVar = new r(new y2.b(iH, 0), new y2.b(iH, 1));
        rVar.f2558d = true;
        return rVar.c(zVar);
    }

    public PackageInfo e(String str, int i11) {
        return this.f2547b.getPackageManager().getPackageInfo(str, i11);
    }

    public boolean f() {
        int callingUid = Binder.getCallingUid();
        int iMyUid = Process.myUid();
        Context context = this.f2547b;
        if (callingUid == iMyUid) {
            return y9.a.a(context);
        }
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return context.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }

    @Override // i8.g
    public Object get() {
        return (ConnectivityManager) this.f2547b.getSystemService("connectivity");
    }
}
