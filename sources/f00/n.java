package f00;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f18849a;

    static {
        o o1Var;
        AtomicReference atomicReference = new AtomicReference();
        try {
            o1Var = (o) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(o.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e10) {
            atomicReference.set(e10);
            o1Var = new o1();
        } catch (Exception e11) {
            throw new RuntimeException("Storage override failed to initialize", e11);
        }
        f18849a = o1Var;
        Throwable th2 = (Throwable) atomicReference.get();
        if (th2 != null) {
            p.f18861a.log(Level.FINE, "Storage override doesn't exist. Using default", th2);
        }
    }
}
