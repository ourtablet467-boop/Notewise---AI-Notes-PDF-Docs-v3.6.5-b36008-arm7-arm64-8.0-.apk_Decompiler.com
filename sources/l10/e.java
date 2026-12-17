package l10;

import com.huawei.hms.network.inner.api.PolicyNetworkService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ServiceLoader;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f26907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f26908b;

    static {
        ArrayList arrayList;
        b jVar = m.f26925b;
        f26907a = Logger.getLogger(e.class.getName());
        AtomicReference atomicReference = new AtomicReference();
        String property = System.getProperty("io.opentelemetry.context.contextStorageProvider", "");
        int i11 = 0;
        if (!PolicyNetworkService.ProfileConstants.DEFAULT.equals(property)) {
            ClassLoader classLoader = e.class.getClassLoader();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ServiceLoader.load(c.class, classLoader).iterator();
            if (it.hasNext()) {
                throw df.f.f(it);
            }
            if (!arrayList2.isEmpty()) {
                if (!property.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    if (it2.hasNext()) {
                        throw df.f.f(it2);
                    }
                    atomicReference.set(new IllegalStateException("io.opentelemetry.context.contextStorageProvider property set but no matching class could be found, requested: " + property + " but found providers: " + arrayList2));
                } else {
                    if (arrayList2.size() == 1) {
                        arrayList2.get(0).getClass();
                        throw new ClassCastException();
                    }
                    atomicReference.set(new IllegalStateException("Found multiple ContextStorageProvider. Set the io.opentelemetry.context.contextStorageProvider property to the fully qualified class name of the provider to use. Falling back to default ContextStorage. Found providers: " + arrayList2));
                }
            }
        }
        if (Boolean.getBoolean("io.opentelemetry.context.enableStrictContext")) {
            jVar = new j();
        }
        synchronized (d.f26906b) {
            arrayList = d.f26905a;
        }
        int size = arrayList.size();
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            jVar = (b) ((Function) obj).apply(jVar);
        }
        f26908b = jVar;
        synchronized (d.f26906b) {
        }
        Throwable th2 = (Throwable) atomicReference.get();
        if (th2 != null) {
            f26907a.log(Level.WARNING, "ContextStorageProvider initialized failed. Using default", th2);
        }
    }
}
