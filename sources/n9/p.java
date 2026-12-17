package n9;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import na.tf;
import p9.b0;
import p9.c0;
import p9.d0;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f29972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f29973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile d0 f29974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f29975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f29976e;

    static {
        Charset charset = StandardCharsets.ISO_8859_1;
        new k(0, "0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±".getBytes(charset));
        new k(1, "0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<".getBytes(charset));
        new k(2, "0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí".getBytes(charset));
        new k(3, "0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì".getBytes(charset));
        f29972a = new k(4, "0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0".getBytes(charset));
        f29973b = new k(5, "0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0".getBytes(charset));
        f29975d = new Object();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a() {
        d0 b0Var;
        if (f29974c != null) {
            return;
        }
        e0.g(f29976e);
        synchronized (f29975d) {
            try {
                if (f29974c == null) {
                    IBinder iBinderB = aa.e.c(f29976e, aa.e.f249e, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i11 = c0.f34452b;
                    if (iBinderB == null) {
                        b0Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        b0Var = iInterfaceQueryLocalInterface instanceof d0 ? (d0) iInterfaceQueryLocalInterface : new b0(iBinderB, "com.google.android.gms.common.internal.IGoogleCertificatesApi", 4);
                    }
                    f29974c = b0Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static t b(String str, m mVar, boolean z5, boolean z11) {
        try {
            a();
            e0.g(f29976e);
            try {
                d0 d0Var = f29974c;
                z9.b bVar = new z9.b(f29976e.getPackageManager());
                b0 b0Var = (b0) d0Var;
                Parcel parcelM = b0Var.M();
                int i11 = ha.h.f22166a;
                char c8 = true;
                parcelM.writeInt(1);
                int iM = tf.m(20293, parcelM);
                tf.h(parcelM, 1, str);
                tf.d(parcelM, 2, mVar);
                tf.l(parcelM, 3, 4);
                parcelM.writeInt(z5 ? 1 : 0);
                tf.l(parcelM, 4, 4);
                parcelM.writeInt(z11 ? 1 : 0);
                tf.n(iM, parcelM);
                ha.h.b(parcelM, bVar);
                Parcel parcelK = b0Var.K(5, parcelM);
                if (parcelK.readInt() == 0) {
                    c8 = false;
                }
                parcelK.recycle();
                return c8 != false ? t.f29984c : new s(new n(z5, str, mVar));
            } catch (RemoteException e10) {
                return t.c("module call", e10);
            }
        } catch (DynamiteModule$LoadingException e11) {
            return t.c("module init: ".concat(String.valueOf(e11.getMessage())), e11);
        }
    }
}
