package m10;

import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends e {
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        boolean z5;
        ClassLoader classLoader = c.class.getClassLoader();
        if (classLoader != null) {
            z5 = false;
            try {
                if (classLoader == ClassLoader.getSystemClassLoader() || classLoader == ClassLoader.getSystemClassLoader().getParent()) {
                    z5 = true;
                }
            } catch (Throwable unused) {
            }
        } else {
            z5 = true;
        }
        super(z5, new ConcurrentHashMap());
    }

    @Override // m10.b
    public final Object a(Object obj) {
        while (true) {
            Reference referencePoll = poll();
            if (referencePoll == null) {
                return super.a(obj);
            }
            this.f28264b.remove(referencePoll);
        }
    }

    @Override // m10.e, m10.b
    public final c b(Object obj) {
        c cVar = this.f28268c ? (c) e.f28267d.get() : new c();
        cVar.f28265a = obj;
        cVar.f28266b = System.identityHashCode(obj);
        return cVar;
    }

    @Override // m10.b
    public final Object c(Object obj, Object obj2) {
        while (true) {
            Reference referencePoll = poll();
            if (referencePoll == null) {
                return super.c(obj, obj2);
            }
            this.f28264b.remove(referencePoll);
        }
    }

    @Override // m10.e, m10.b
    public final void d(Object obj) {
        c cVar = (c) obj;
        cVar.f28265a = null;
        cVar.f28266b = 0;
    }

    @Override // m10.b, java.lang.Iterable
    public final Iterator iterator() {
        while (true) {
            Reference referencePoll = poll();
            if (referencePoll == null) {
                return super.iterator();
            }
            this.f28264b.remove(referencePoll);
        }
    }
}
