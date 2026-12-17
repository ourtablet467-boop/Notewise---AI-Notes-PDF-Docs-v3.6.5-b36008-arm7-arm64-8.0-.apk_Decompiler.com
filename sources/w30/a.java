package w30;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import la.q;
import na.eh;
import oz.f;
import q30.e;
import r30.b;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends AtomicReference implements e, b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f43831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f43832c;

    public a(f fVar, f fVar2) {
        this.f43831b = fVar;
        this.f43832c = fVar2;
    }

    @Override // q30.e
    public final void a(b bVar) {
        while (!compareAndSet(null, bVar)) {
            if (get() != null) {
                bVar.dispose();
                if (get() != u30.b.f40820b) {
                    q.a(new ProtocolViolationException("Disposable already set!"));
                    return;
                }
                return;
            }
        }
    }

    @Override // r30.b
    public final void dispose() {
        u30.b.a(this);
    }

    @Override // q30.e
    public final void onError(Throwable th2) {
        lazySet(u30.b.f40820b);
        try {
            this.f43832c.a(th2);
        } catch (Throwable th3) {
            eh.a(th3);
            q.a(new CompositeException(Arrays.asList(th2, th3)));
        }
    }

    @Override // q30.e
    public final void onSuccess(Object obj) {
        lazySet(u30.b.f40820b);
        try {
            this.f43831b.a(obj);
        } catch (Throwable th2) {
            eh.a(th2);
            q.a(th2);
        }
    }
}
