package zi;

import com.onesignal.session.internal.outcomes.impl.o;
import kotlin.jvm.internal.Intrinsics;
import vi.f;
import yi.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements d {
    private final f _application;
    private final Object lock;
    private c osDatabase;

    public b(f _application) {
        Intrinsics.checkNotNullParameter(_application, "_application");
        this._application = _application;
        this.lock = new Object();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // yi.d
    public yi.c getOs() {
        if (this.osDatabase == null) {
            synchronized (this.lock) {
                try {
                    if (this.osDatabase == null) {
                        this.osDatabase = new c(new o(), this._application.getAppContext(), 0, 4, null);
                    }
                } finally {
                }
            }
        }
        c cVar = this.osDatabase;
        Intrinsics.checkNotNull(cVar);
        return cVar;
    }
}
