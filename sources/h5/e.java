package h5;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import na.fb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public abstract void a(p5.c cVar, Object obj);

    public abstract String b();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c(p5.a connection, Object obj) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (obj == null) {
            return;
        }
        p5.c cVarP0 = connection.P0(b());
        try {
            a(cVarP0, obj);
            cVarP0.H0();
            i6.w.a(cVarP0, null);
            fb.a(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                i6.w.a(cVarP0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void d(p5.a connection, Iterable iterable) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (iterable == null) {
            return;
        }
        p5.c cVarP0 = connection.P0(b());
        try {
            Iterator it = iterable.iterator();
            while (true) {
                while (true) {
                    if (!it.hasNext()) {
                        i6.w.a(cVarP0, null);
                        return;
                    }
                    Object next = it.next();
                    if (next != null) {
                        a(cVarP0, next);
                        cVarP0.H0();
                        cVarP0.reset();
                        fb.a(connection);
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                i6.w.a(cVarP0, th2);
                throw th3;
            }
        }
    }
}
