package sd;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m implements jf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Set f39275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Set f39276b;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // jf.b
    public final Object get() {
        if (this.f39276b == null) {
            synchronized (this) {
                try {
                    if (this.f39276b == null) {
                        this.f39276b = Collections.newSetFromMap(new ConcurrentHashMap());
                        synchronized (this) {
                            try {
                                Iterator it = this.f39275a.iterator();
                                while (it.hasNext()) {
                                    this.f39276b.add(((jf.b) it.next()).get());
                                }
                                this.f39275a = null;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return Collections.unmodifiableSet(this.f39276b);
    }
}
