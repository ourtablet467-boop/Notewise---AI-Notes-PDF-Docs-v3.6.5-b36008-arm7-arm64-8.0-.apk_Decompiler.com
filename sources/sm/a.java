package sm;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Socket f39335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DataInputStream f39336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DataOutputStream f39337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f39338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f39339e;

    public a() {
        Socket client = new Socket();
        Intrinsics.checkNotNullParameter(client, "client");
        this.f39335a = client;
        this.f39338d = new Object();
        if (client.isConnected() && !client.isClosed()) {
            this.f39336b = new DataInputStream(client.getInputStream());
            this.f39337c = new DataOutputStream(client.getOutputStream());
        }
        if (client.isClosed()) {
            this.f39339e = true;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a() {
        synchronized (this.f39338d) {
            try {
                if (!this.f39339e) {
                    this.f39339e = true;
                    DataOutputStream dataOutputStream = null;
                    try {
                        DataInputStream dataInputStream = this.f39336b;
                        if (dataInputStream == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataInput");
                            dataInputStream = null;
                        }
                        dataInputStream.close();
                    } catch (Exception unused) {
                    }
                    try {
                        DataOutputStream dataOutputStream2 = this.f39337c;
                        if (dataOutputStream2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataOutput");
                        } else {
                            dataOutputStream = dataOutputStream2;
                        }
                        dataOutputStream.close();
                    } catch (Exception unused2) {
                    }
                    try {
                        this.f39335a.close();
                    } catch (Exception unused3) {
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b() throws Exception {
        if (this.f39339e) {
            throw new Exception("FetchFileResourceTransporter is already closed.");
        }
    }

    public final void c() {
        if (this.f39336b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataInput");
        }
        if (this.f39337c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataOutput");
        }
    }
}
