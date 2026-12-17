package p9;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o0 implements Handler.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f34550b;

    public /* synthetic */ o0(p0 p0Var) {
        this.f34550b = p0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i11 = message.what;
        if (i11 == 0) {
            p0 p0Var = this.f34550b;
            synchronized (p0Var.f34560a) {
                try {
                    m0 m0Var = (m0) message.obj;
                    n0 n0Var = (n0) p0Var.f34560a.get(m0Var);
                    if (n0Var != null && n0Var.f34540b.isEmpty()) {
                        if (n0Var.f34542d) {
                            m0 m0Var2 = n0Var.f34544f;
                            p0 p0Var2 = n0Var.f34546h;
                            p0Var2.f34562c.removeMessages(1, m0Var2);
                            p0Var2.f34563d.c(p0Var2.f34561b, n0Var);
                            n0Var.f34542d = false;
                            n0Var.f34541c = 2;
                        }
                        p0Var.f34560a.remove(m0Var);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
        if (i11 != 1) {
            return false;
        }
        p0 p0Var3 = this.f34550b;
        synchronized (p0Var3.f34560a) {
            try {
                m0 m0Var3 = (m0) message.obj;
                n0 n0Var2 = (n0) p0Var3.f34560a.get(m0Var3);
                if (n0Var2 != null && n0Var2.f34541c == 3) {
                    new StringBuilder(String.valueOf(m0Var3).length() + 47);
                    new Exception();
                    ComponentName componentName = n0Var2.f34545g;
                    if (componentName == null) {
                        m0Var3.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = m0Var3.f34529b;
                        e0.g(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    n0Var2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }
}
