package gc;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzt;
import com.huawei.hms.push.constant.RemoteMessageConst;
import pf.p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Handler.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20463c;

    public /* synthetic */ k(Object obj, int i11) {
        this.f20462b = i11;
        this.f20463c = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f20462b) {
            case 0:
                if (message.what != 0) {
                    return false;
                }
                p pVar = (p) this.f20463c;
                l lVar = (l) message.obj;
                synchronized (pVar.f35392c) {
                    if (((l) pVar.f35394e) == lVar || ((l) pVar.f35395f) == lVar) {
                        pVar.b(lVar, 2);
                    }
                    break;
                }
                return true;
            case 1:
                int i11 = message.arg1;
                Log.isLoggable("MessengerIpcClient", 3);
                m9.k kVar = (m9.k) this.f20463c;
                synchronized (kVar) {
                    try {
                        m9.l lVar2 = (m9.l) kVar.f28658f.get(i11);
                        if (lVar2 != null) {
                            kVar.f28658f.remove(i11);
                            kVar.c();
                            Bundle data = message.getData();
                            if (!data.getBoolean("unsupported", false)) {
                                switch (lVar2.f28664e) {
                                    case 0:
                                        if (!data.getBoolean("ack", false)) {
                                            lVar2.b(new zzt("Invalid response to one way request", null));
                                        } else {
                                            if (Log.isLoggable("MessengerIpcClient", 3)) {
                                                lVar2.toString();
                                            }
                                            lVar2.f28661b.setResult(null);
                                        }
                                        break;
                                    default:
                                        Bundle bundle = data.getBundle(RemoteMessageConst.DATA);
                                        if (bundle == null) {
                                            bundle = Bundle.EMPTY;
                                        }
                                        if (Log.isLoggable("MessengerIpcClient", 3)) {
                                            lVar2.toString();
                                            String.valueOf(bundle);
                                        }
                                        lVar2.f28661b.setResult(bundle);
                                        break;
                                }
                            } else {
                                lVar2.b(new zzt("Not supported by GmsCore", null));
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return true;
            default:
                z7.f fVar = (z7.f) this.f20463c;
                int i12 = message.what;
                if (i12 == 1) {
                    fVar.b((z7.d) message.obj);
                    return true;
                }
                if (i12 == 2) {
                    fVar.f47783d.l((z7.d) message.obj);
                }
                return false;
        }
    }
}
