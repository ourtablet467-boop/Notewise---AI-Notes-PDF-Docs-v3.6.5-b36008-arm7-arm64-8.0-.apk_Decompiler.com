package s50;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g60.v f38942a = new g60.v("CLOSED", 4);

    public static final Object a(t tVar, long j11, d50.b bVar) {
        while (true) {
            if (tVar.f38985c >= j11 && !tVar.d()) {
                return tVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f38943a;
            Object obj = atomicReferenceFieldUpdater.get(tVar);
            g60.v vVar = f38942a;
            if (obj == vVar) {
                return vVar;
            }
            t tVar2 = (t) ((b) obj);
            if (tVar2 == null) {
                tVar2 = (t) bVar.invoke(Long.valueOf(tVar.f38985c + 1), tVar);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(tVar, null, tVar2)) {
                        if (tVar.d()) {
                            tVar.e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(tVar) == null);
            }
            tVar = tVar2;
        }
    }
}
