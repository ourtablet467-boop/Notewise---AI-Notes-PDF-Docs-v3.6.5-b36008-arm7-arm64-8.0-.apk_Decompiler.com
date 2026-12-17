package be;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import na.qc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class s1 {
    public static final void a(Closeable closeable, Throwable th2) throws IllegalAccessException, IOException, InvocationTargetException {
        if (closeable != null) {
            if (th2 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th3) {
                qc.a(th2, th3);
            }
        }
    }
}
