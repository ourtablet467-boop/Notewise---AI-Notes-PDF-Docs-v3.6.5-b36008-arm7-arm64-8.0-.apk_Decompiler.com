package d40;

import java.util.Objects;
import z30.h;
import z30.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f16557a;

    static {
        try {
            Objects.requireNonNull(d.f16556a, "Scheduler Supplier result can't be null");
            try {
                Objects.requireNonNull(a.f16553a, "Scheduler Supplier result can't be null");
                try {
                    h hVar = b.f16554a;
                    Objects.requireNonNull(hVar, "Scheduler Supplier result can't be null");
                    f16557a = hVar;
                    int i11 = q.f47405a;
                    try {
                        Objects.requireNonNull(c.f16555a, "Scheduler Supplier result can't be null");
                    } catch (Throwable th2) {
                        throw b40.b.b(th2);
                    }
                } catch (Throwable th3) {
                    throw b40.b.b(th3);
                }
            } catch (Throwable th4) {
                throw b40.b.b(th4);
            }
        } catch (Throwable th5) {
            throw b40.b.b(th5);
        }
    }
}
