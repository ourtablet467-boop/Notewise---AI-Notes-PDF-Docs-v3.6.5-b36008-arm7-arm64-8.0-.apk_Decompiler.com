package ii;

import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.ColorSpace;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.google.android.gms.internal.mlkit_vision_digital_ink.nw;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.miui.penengine.colorpick.MiuiColorPick;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import y2.e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f23371b;

    public /* synthetic */ b() {
        this.f23370a = 1;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0113  */
    /* JADX WARN: Code duplicated, block: B:76:0x0123  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        nw[] nwVarArr;
        y2.d dVar;
        ArrayDeque arrayDeque;
        switch (this.f23370a) {
            case 0:
                d dVar2 = (d) this.f23371b;
                int i11 = message.what;
                if (i11 == 0) {
                    ni.c cVar = dVar2.f23389h;
                    if (cVar == null) {
                        return;
                    }
                    try {
                        String str = dVar2.f23384c;
                        c cVar2 = dVar2.f23392l;
                        if (str != null) {
                            ((ni.a) cVar).J(cVar2, str);
                        } else {
                            ((ni.a) cVar).I(cVar2);
                        }
                    } catch (RemoteException e10) {
                        e10.toString();
                    }
                    if (dVar2.f23386e) {
                        dVar2.f23386e = false;
                        dVar2.b(true);
                    }
                    if (dVar2.f23387f) {
                        dVar2.f23387f = false;
                        dVar2.d(true);
                    }
                    break;
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            return;
                        }
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName("com.xiaomi.touchservice", "com.xiaomi.touchservice.pencilengine.PencilEngineManagerService"));
                        dVar2.f23382a.bindService(intent, dVar2.k, 1);
                        return;
                    }
                    li.a aVar = dVar2.f23390i;
                    if (aVar != null) {
                        Bundle data = message.getData();
                        if (aVar.f27716a == null) {
                            return;
                        }
                        int i12 = data.getInt(RemoteMessageConst.Notification.COLOR);
                        int i13 = data.getInt("color_space");
                        MiuiColorPick.ColorListener colorListener = aVar.f27716a;
                        ColorSpace.Named named = (ColorSpace.Named) li.a.f27715b.get(i13);
                        if (named == null) {
                            named = ColorSpace.Named.SRGB;
                        }
                        colorListener.onChange(ColorSpace.get(named), i12);
                        return;
                    }
                }
                return;
            case 1:
                int i14 = message.what;
                if (i14 == -3 || i14 == -2 || i14 == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.f23371b).get(), message.what);
                    return;
                } else {
                    if (i14 != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            case 2:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                j2.b bVar = (j2.b) this.f23371b;
                while (true) {
                    synchronized (bVar.f24468b) {
                        try {
                            size = bVar.f24470d.size();
                            if (size <= 0) {
                                return;
                            }
                            nwVarArr = new nw[size];
                            bVar.f24470d.toArray(nwVarArr);
                            bVar.f24470d.clear();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    for (int i15 = 0; i15 < size; i15++) {
                        nw nwVar = nwVarArr[i15];
                        int size2 = ((ArrayList) nwVar.f7725d).size();
                        for (int i16 = 0; i16 < size2; i16++) {
                            j2.a aVar2 = (j2.a) ((ArrayList) nwVar.f7725d).get(i16);
                            if (!aVar2.f24464d) {
                                aVar2.f24462b.onReceive(bVar.f24467a, (Intent) nwVar.f7724c);
                            }
                        }
                    }
                }
                break;
            default:
                e eVar = (e) this.f23371b;
                int i17 = message.what;
                y2.d dVar3 = null;
                if (i17 != 1) {
                    if (i17 == 2) {
                        dVar = (y2.d) message.obj;
                        int i18 = dVar.f45840a;
                        MediaCodec.CryptoInfo cryptoInfo = dVar.f45842c;
                        long j11 = dVar.f45843d;
                        int i19 = dVar.f45844e;
                        try {
                            if (Build.VERSION.SDK_INT >= 31) {
                                eVar.f45847b.queueSecureInputBuffer(i18, 0, cryptoInfo, j11, i19);
                            } else {
                                synchronized (e.f45846i) {
                                    try {
                                        eVar.f45847b.queueSecureInputBuffer(i18, 0, cryptoInfo, j11, i19);
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                            break;
                        } catch (RuntimeException e11) {
                            AtomicReference atomicReference = eVar.f45850e;
                            while (!atomicReference.compareAndSet(null, e11) && atomicReference.get() == null) {
                            }
                        }
                    } else if (i17 == 3) {
                        eVar.f45851f.c();
                    } else if (i17 != 4) {
                        AtomicReference atomicReference2 = eVar.f45850e;
                        IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
                        while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                        }
                    } else {
                        try {
                            eVar.f45847b.setParameters((Bundle) message.obj);
                            break;
                        } catch (RuntimeException e12) {
                            AtomicReference atomicReference3 = eVar.f45850e;
                            while (!atomicReference3.compareAndSet(null, e12) && atomicReference3.get() == null) {
                            }
                        }
                    }
                    if (dVar3 != null) {
                        arrayDeque = e.f45845h;
                        synchronized (arrayDeque) {
                            arrayDeque.add(dVar3);
                            break;
                        }
                        return;
                    }
                    return;
                }
                dVar = (y2.d) message.obj;
                try {
                    eVar.f45847b.queueInputBuffer(dVar.f45840a, 0, dVar.f45841b, dVar.f45843d, dVar.f45844e);
                    break;
                } catch (RuntimeException e13) {
                    AtomicReference atomicReference4 = eVar.f45850e;
                    while (!atomicReference4.compareAndSet(null, e13) && atomicReference4.get() == null) {
                    }
                }
                dVar3 = dVar;
                if (dVar3 != null) {
                    arrayDeque = e.f45845h;
                    synchronized (arrayDeque) {
                        arrayDeque.add(dVar3);
                        return;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, Looper looper, int i11) {
        super(looper);
        this.f23370a = i11;
        this.f23371b = obj;
    }
}
