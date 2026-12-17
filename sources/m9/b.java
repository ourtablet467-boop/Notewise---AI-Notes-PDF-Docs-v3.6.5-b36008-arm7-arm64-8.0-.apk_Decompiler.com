package m9;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import jc.x;
import ko.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f28629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static PendingIntent f28630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f28631j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w.k f28632a = new w.k(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f28633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d4.f f28634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f28635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Messenger f28636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Messenger f28637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f28638g;

    public b(Context context) {
        this.f28633b = context;
        d4.f fVar = new d4.f();
        fVar.f16418c = 0;
        fVar.f16419d = context;
        this.f28634c = fVar;
        this.f28636e = new Messenger(new f(this, Looper.getMainLooper()));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f28635d = scheduledThreadPoolExecutor;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Task a(Bundle bundle) {
        int i11;
        i iVar = i.f28650d;
        d4.f fVar = this.f28634c;
        if (fVar.k() < 12000000) {
            return fVar.l() != 0 ? b(bundle).continueWithTask(iVar, new q(28, this, bundle)) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
        }
        m mVarB = m.b(this.f28633b);
        synchronized (mVarB) {
            try {
                i11 = mVarB.f28669c;
                mVarB.f28669c = i11 + 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mVarB.c(new l(i11, 1, bundle, 1)).continueWith(iVar, d.f28640c);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0111  */
    /* JADX WARN: Code duplicated, block: B:42:0x011a  */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public final Task b(Bundle bundle) {
        final String string;
        synchronized (b.class) {
            try {
                int i11 = f28629h;
                f28629h = i11 + 1;
                string = Integer.toString(i11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        synchronized (this.f28632a) {
            try {
                this.f28632a.put(string, taskCompletionSource);
            } catch (Throwable th3) {
                throw th3;
            }
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f28634c.l() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context = this.f28633b;
        synchronized (b.class) {
            try {
                if (f28630i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f28630i = PendingIntent.getBroadcast(context, 0, intent2, ga.a.f20416a);
                }
                intent.putExtra("app", f28630i);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        intent.putExtra("kid", "|ID|" + string + "|");
        if (Log.isLoggable("Rpc", 3)) {
            "Sending ".concat(String.valueOf(intent.getExtras()));
        }
        intent.putExtra("google.messenger", this.f28636e);
        if (this.f28637f != null || this.f28638g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f28637f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    Messenger messenger2 = this.f28638g.f28648b;
                    messenger2.getClass();
                    messenger2.send(messageObtain);
                }
            } catch (RemoteException unused) {
                Log.isLoggable("Rpc", 3);
                if (this.f28634c.l() == 2) {
                    this.f28633b.sendBroadcast(intent);
                } else {
                    this.f28633b.startService(intent);
                }
            }
        } else if (this.f28634c.l() == 2) {
            this.f28633b.sendBroadcast(intent);
        } else {
            this.f28633b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.f28635d.schedule(new x(taskCompletionSource, 2), 30L, TimeUnit.SECONDS);
        taskCompletionSource.getTask().addOnCompleteListener(i.f28650d, new OnCompleteListener() { // from class: m9.e
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                b bVar = this.f28644a;
                String str = string;
                ScheduledFuture scheduledFuture = scheduledFutureSchedule;
                synchronized (bVar.f28632a) {
                    try {
                        bVar.f28632a.remove(str);
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                scheduledFuture.cancel(false);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c(Bundle bundle, String str) {
        synchronized (this.f28632a) {
            try {
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f28632a.remove(str);
                if (taskCompletionSource == null) {
                    return;
                }
                taskCompletionSource.setResult(bundle);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
