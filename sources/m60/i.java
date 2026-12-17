package m60;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends l60.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Socket f28525n;

    public i(Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.f28525n = socket;
    }

    @Override // l60.f
    public final void l() {
        Socket socket = this.f28525n;
        try {
            socket.close();
        } catch (AssertionError e10) {
            if (!n.a(e10)) {
                throw e10;
            }
            n.f28553a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e10);
        } catch (Exception e11) {
            n.f28553a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e11);
        }
    }

    public final IOException m(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
