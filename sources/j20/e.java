package j20;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    public abstract int a();

    public final void b(OutputStream outputStream) throws IOException {
        i iVar = new i(outputStream);
        try {
            c(iVar);
            iVar.close();
        } catch (Throwable th2) {
            try {
                iVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public abstract void c(k kVar);
}
