package p9;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p000firebaseauthapi.d4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f34485a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(f fVar, Looper looper) {
        super(looper, 4);
        this.f34485a = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:205:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0071  */
    /* JADX WARN: Code duplicated, block: B:50:0x007a  */
    /* JADX WARN: Unreachable blocks removed: 10, instructions: 10 */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        z zVar;
        f fVar;
        f fVar2 = this.f34485a;
        if (fVar2.C.get() != message.arg1) {
            int i11 = message.what;
            if (i11 != 2 && i11 != 1 && i11 != 7) {
                return;
            }
            z zVar2 = (z) message.obj;
            if (zVar2 != null) {
                synchronized (zVar2) {
                    try {
                        zVar2.f34600a = null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                f fVar3 = zVar2.f34602c;
                synchronized (fVar3.f34472q) {
                    fVar3.f34472q.remove(zVar2);
                }
            }
        } else {
            int i12 = message.what;
            if (i12 == 1 || i12 == 7 || i12 == 4) {
                if (!fVar2.s()) {
                    zVar = (z) message.obj;
                    if (zVar != null) {
                        synchronized (zVar) {
                            try {
                                zVar.f34600a = null;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        fVar = zVar.f34602c;
                        synchronized (fVar.f34472q) {
                            fVar.f34472q.remove(zVar);
                        }
                        return;
                    }
                }
            } else if (i12 == 5) {
                if (!fVar2.s()) {
                    zVar = (z) message.obj;
                    if (zVar != null) {
                        synchronized (zVar) {
                            zVar.f34600a = null;
                            fVar = zVar.f34602c;
                            synchronized (fVar.f34472q) {
                                fVar.f34472q.remove(zVar);
                                return;
                            }
                        }
                    }
                }
            }
            int i13 = message.what;
            if (i13 == 4) {
                fVar2.f34481z = new n9.b(message.arg2, null, null);
                if (!fVar2.A && !TextUtils.isEmpty(fVar2.o()) && !TextUtils.isEmpty(null)) {
                    try {
                        Class.forName(fVar2.o());
                        if (!fVar2.A) {
                            fVar2.v(3, null);
                            return;
                        }
                    } catch (ClassNotFoundException unused) {
                    }
                }
                n9.b bVar = fVar2.f34481z;
                if (bVar == null) {
                    bVar = new n9.b(8, null, null);
                }
                fVar2.f34470o.a(bVar);
                fVar2.f34460d = bVar.f29935c;
                fVar2.f34461e = System.currentTimeMillis();
                return;
            }
            if (i13 == 5) {
                n9.b bVar2 = fVar2.f34481z;
                if (bVar2 == null) {
                    bVar2 = new n9.b(8, null, null);
                }
                fVar2.f34470o.a(bVar2);
                fVar2.f34460d = bVar2.f29935c;
                fVar2.f34461e = System.currentTimeMillis();
                return;
            }
            if (i13 == 3) {
                Object obj = message.obj;
                PendingIntent pendingIntent = obj instanceof PendingIntent ? (PendingIntent) obj : null;
                int i14 = message.arg2;
                fVar2.f34470o.a(new n9.b(i14, pendingIntent, null));
                fVar2.f34460d = i14;
                fVar2.f34461e = System.currentTimeMillis();
                return;
            }
            if (i13 == 6) {
                fVar2.v(5, null);
                b bVar3 = fVar2.f34475t;
                if (bVar3 != null) {
                    bVar3.onConnectionSuspended(message.arg2);
                }
                fVar2.f34457a = message.arg2;
                fVar2.f34458b = System.currentTimeMillis();
                fVar2.u(5, 1, null);
                return;
            }
            if (i13 != 2 || fVar2.r()) {
                int i15 = message.what;
                if (i15 != 2 && i15 != 1 && i15 != 7) {
                    Log.wtf("GmsClient", n2.q.h(i15, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i15).length() + 34)), new Exception());
                    return;
                }
                z zVar3 = (z) message.obj;
                synchronized (zVar3) {
                    try {
                        bool = zVar3.f34600a;
                        if (zVar3.f34601b) {
                            new StringBuilder(zVar3.toString().length() + 47);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                if (bool != null) {
                    f fVar4 = zVar3.f34605f;
                    int i16 = zVar3.f34603d;
                    if (i16 != 0) {
                        fVar4.v(1, null);
                        Bundle bundle = zVar3.f34604e;
                        zVar3.b(new n9.b(i16, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
                    } else if (!zVar3.a()) {
                        fVar4.v(1, null);
                        zVar3.b(new n9.b(8, null, null));
                    }
                }
                synchronized (zVar3) {
                    try {
                        zVar3.f34601b = true;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                synchronized (zVar3) {
                    try {
                        zVar3.f34600a = null;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                f fVar5 = zVar3.f34602c;
                synchronized (fVar5.f34472q) {
                    fVar5.f34472q.remove(zVar3);
                }
                return;
            }
            z zVar4 = (z) message.obj;
            if (zVar4 != null) {
                synchronized (zVar4) {
                    try {
                        zVar4.f34600a = null;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
                f fVar6 = zVar4.f34602c;
                synchronized (fVar6.f34472q) {
                    fVar6.f34472q.remove(zVar4);
                }
            }
        }
    }
}
