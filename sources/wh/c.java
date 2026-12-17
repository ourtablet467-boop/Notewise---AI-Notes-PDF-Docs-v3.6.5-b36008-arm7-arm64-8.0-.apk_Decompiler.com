package wh;

import com.huawei.hmf.tasks.Task;
import java.util.ArrayList;
import vh.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends Task {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f44277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f44278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Exception f44279d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f44276a = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f44280e = new ArrayList();

    @Override // com.huawei.hmf.tasks.Task
    public final c a(vh.c cVar) {
        e(new b(f.f43264d.f43267c, cVar));
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.huawei.hmf.tasks.Task
    public final Exception b() {
        Exception exc;
        synchronized (this.f44276a) {
            exc = this.f44279d;
        }
        return exc;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.huawei.hmf.tasks.Task
    public final Object c() {
        Object obj;
        synchronized (this.f44276a) {
            try {
                if (this.f44279d != null) {
                    throw new RuntimeException(this.f44279d);
                }
                obj = this.f44278c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.huawei.hmf.tasks.Task
    public final boolean d() {
        boolean z5;
        synchronized (this.f44276a) {
            try {
                z5 = this.f44277b && this.f44279d == null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void e(b bVar) {
        boolean z5;
        synchronized (this.f44276a) {
            try {
                synchronized (this.f44276a) {
                    try {
                        z5 = this.f44277b;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (!z5) {
                    this.f44280e.add(bVar);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (z5) {
            bVar.a(this);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public final void f() {
        synchronized (this.f44276a) {
            ArrayList arrayList = this.f44280e;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                try {
                    try {
                        ((b) obj).a(this);
                    } catch (RuntimeException e10) {
                        throw e10;
                    }
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f44280e = null;
        }
    }
}
