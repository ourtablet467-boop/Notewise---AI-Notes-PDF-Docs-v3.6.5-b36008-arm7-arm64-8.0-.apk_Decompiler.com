package z30;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends AtomicReferenceArray implements Runnable, Callable, r30.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f47392d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f47393e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f47394f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f47395g = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f47396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47397c;

    public m(Runnable runnable, r30.a aVar) {
        super(3);
        this.f47396b = runnable;
        this.f47397c = true;
        lazySet(0, aVar);
    }

    public final void a(Future future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f47395g) {
                return;
            }
            if (obj == f47393e) {
                future.cancel(false);
                return;
            } else if (obj == f47394f) {
                future.cancel(this.f47397c);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // r30.b
    public final void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        while (true) {
            Object obj6 = get(1);
            obj = f47395g;
            if (obj6 == obj || obj6 == (obj4 = f47393e) || obj6 == (obj5 = f47394f)) {
                break;
            }
            boolean z5 = get(2) != Thread.currentThread();
            if (z5) {
                obj4 = obj5;
            }
            if (compareAndSet(1, obj6, obj4)) {
                if (obj6 == null) {
                    break;
                }
                ((Future) obj6).cancel(z5 && this.f47397c);
                break;
            }
        }
        do {
            obj2 = get(0);
            if (obj2 == obj || obj2 == (obj3 = f47392d) || obj2 == null) {
                return;
            }
        } while (!compareAndSet(0, obj2, obj3));
        ((r30.a) obj2).b(this);
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3 = f47394f;
        Object obj4 = f47393e;
        Object obj5 = f47392d;
        Object obj6 = f47395g;
        lazySet(2, Thread.currentThread());
        try {
            this.f47396b.run();
            Object obj7 = get(0);
            if (obj7 != obj5 && compareAndSet(0, obj7, obj6) && obj7 != null) {
                ((r30.a) obj7).b(this);
            }
            do {
                obj2 = get(1);
                if (obj2 == obj4 || obj2 == obj3) {
                    break;
                }
            } while (!compareAndSet(1, obj2, obj6));
            lazySet(2, null);
        } catch (Throwable th2) {
            try {
                la.q.a(th2);
                throw th2;
            } catch (Throwable th3) {
                Object obj8 = get(0);
                if (obj8 != obj5 && compareAndSet(0, obj8, obj6) && obj8 != null) {
                    ((r30.a) obj8).b(this);
                }
                do {
                    obj = get(1);
                    if (obj == obj4 || obj == obj3) {
                        break;
                    }
                } while (!compareAndSet(1, obj, obj6));
                lazySet(2, null);
                throw th3;
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReferenceArray
    public final String toString() {
        String strI;
        Object obj = get(1);
        if (obj == f47395g) {
            strI = "Finished";
        } else if (obj == f47393e) {
            strI = "Disposed(Sync)";
        } else if (obj == f47394f) {
            strI = "Disposed(Async)";
        } else {
            Object obj2 = get(2);
            strI = obj2 == null ? "Waiting" : a2.b.i(obj2, "Running on ");
        }
        return m.class.getSimpleName() + "[" + strI + "]";
    }
}
