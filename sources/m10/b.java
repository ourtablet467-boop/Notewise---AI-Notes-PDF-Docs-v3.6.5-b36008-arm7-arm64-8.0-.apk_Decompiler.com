package m10;

import com.google.android.gms.internal.mlkit_vision_digital_ink.x2;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends ReferenceQueue implements Runnable, Iterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f28264b;

    public b(ConcurrentHashMap concurrentHashMap) {
        this.f28264b = concurrentHashMap;
    }

    public Object a(Object obj) {
        obj.getClass();
        c cVarB = b(obj);
        try {
            Object obj2 = this.f28264b.get(cVarB);
            d(cVarB);
            if (obj2 == null) {
                return null;
            }
            return obj2;
        } catch (Throwable th2) {
            d(cVarB);
            throw th2;
        }
    }

    public abstract c b(Object obj);

    public Object c(Object obj, Object obj2) {
        if (obj == null) {
            throw null;
        }
        return this.f28264b.put(new a(obj, this), obj2);
    }

    public abstract void d(Object obj);

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new x2(this, this.f28264b.entrySet().iterator());
    }

    public void run() {
        while (!Thread.interrupted()) {
            try {
                this.f28264b.remove(remove());
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public final String toString() {
        return this.f28264b.toString();
    }
}
