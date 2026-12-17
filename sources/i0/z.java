package i0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z implements Handler.Callback, ServiceConnection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f22740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f22741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f22742d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashSet f22743e = new HashSet();

    public z(Context context) {
        this.f22740b = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f22741c = new Handler(handlerThread.getLooper(), this);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    public final void a(y yVar) {
        boolean z5;
        ArrayDeque arrayDeque = yVar.f22738d;
        ComponentName componentName = yVar.f22735a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
            arrayDeque.size();
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (yVar.f22736b) {
            z5 = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f22740b;
            boolean zBindService = context.bindService(component, this, 33);
            yVar.f22736b = zBindService;
            if (zBindService) {
                yVar.f22739e = 0;
            } else {
                Objects.toString(componentName);
                context.unbindService(this);
            }
            z5 = yVar.f22736b;
        }
        if (!z5 || yVar.f22737c == null) {
            b(yVar);
            return;
        }
        while (true) {
            w wVar = (w) arrayDeque.peek();
            if (wVar == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    wVar.toString();
                }
                wVar.a(yVar.f22737c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Objects.toString(componentName);
                }
            } catch (RemoteException unused2) {
                Objects.toString(componentName);
            }
            if (!arrayDeque.isEmpty()) {
                b(yVar);
            }
        }
        if (!arrayDeque.isEmpty()) {
            b(yVar);
        }
    }

    public final void b(y yVar) {
        ComponentName componentName = yVar.f22735a;
        ArrayDeque arrayDeque = yVar.f22738d;
        Handler handler = this.f22741c;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i11 = yVar.f22739e;
        int i12 = i11 + 1;
        yVar.f22739e = i12;
        if (i12 <= 6) {
            Log.isLoggable("NotifManCompat", 3);
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << i11) * 1000);
        } else {
            arrayDeque.size();
            Objects.toString(componentName);
            arrayDeque.clear();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i11 = message.what;
        c.c cVar = null;
        if (i11 == 0) {
            w wVar = (w) message.obj;
            String string = Settings.Secure.getString(this.f22740b.getContentResolver(), "enabled_notification_listeners");
            synchronized (a0.f22666c) {
                if (string != null) {
                    try {
                        if (!string.equals(a0.f22667d)) {
                            String[] strArrSplit = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(strArrSplit.length);
                            for (String str : strArrSplit) {
                                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                if (componentNameUnflattenFromString != null) {
                                    hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                }
                            }
                            a0.f22668e = hashSet2;
                            a0.f22667d = string;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                hashSet = a0.f22668e;
            }
            if (!hashSet.equals(this.f22743e)) {
                this.f22743e = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.f22740b.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            componentName.toString();
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                Iterator it = hashSet3.iterator();
                loop3: while (true) {
                    while (true) {
                        if (!it.hasNext()) {
                            break loop3;
                        }
                        ComponentName componentName2 = (ComponentName) it.next();
                        if (!this.f22742d.containsKey(componentName2)) {
                            if (Log.isLoggable("NotifManCompat", 3)) {
                                Objects.toString(componentName2);
                            }
                            this.f22742d.put(componentName2, new y(componentName2));
                        }
                    }
                }
                Iterator it2 = this.f22742d.entrySet().iterator();
                loop5: while (true) {
                    while (true) {
                        if (!it2.hasNext()) {
                            break loop5;
                        }
                        Map.Entry entry = (Map.Entry) it2.next();
                        if (!hashSet3.contains(entry.getKey())) {
                            if (Log.isLoggable("NotifManCompat", 3)) {
                                Objects.toString(entry.getKey());
                            }
                            y yVar = (y) entry.getValue();
                            if (yVar.f22736b) {
                                this.f22740b.unbindService(this);
                                yVar.f22736b = false;
                            }
                            yVar.f22737c = null;
                            it2.remove();
                        }
                    }
                }
            }
            for (y yVar2 : this.f22742d.values()) {
                yVar2.f22738d.add(wVar);
                a(yVar2);
            }
        } else if (i11 == 1) {
            x xVar = (x) message.obj;
            ComponentName componentName3 = xVar.f22733a;
            IBinder iBinder = xVar.f22734b;
            y yVar3 = (y) this.f22742d.get(componentName3);
            if (yVar3 != null) {
                int i12 = c.b.f3828a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(c.c.f3829g);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c.c)) {
                        c.a aVar = new c.a();
                        aVar.f3827a = iBinder;
                        cVar = aVar;
                    } else {
                        cVar = (c.c) iInterfaceQueryLocalInterface;
                    }
                }
                yVar3.f22737c = cVar;
                yVar3.f22739e = 0;
                a(yVar3);
                return true;
            }
        } else if (i11 == 2) {
            y yVar4 = (y) this.f22742d.get((ComponentName) message.obj);
            if (yVar4 != null) {
                if (yVar4.f22736b) {
                    this.f22740b.unbindService(this);
                    yVar4.f22736b = false;
                }
                yVar4.f22737c = null;
                return true;
            }
        } else {
            if (i11 != 3) {
                return false;
            }
            y yVar5 = (y) this.f22742d.get((ComponentName) message.obj);
            if (yVar5 != null) {
                a(yVar5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.f22741c.obtainMessage(1, new x(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.f22741c.obtainMessage(2, componentName).sendToTarget();
    }
}
