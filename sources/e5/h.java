package e5;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17791d;

    public h(int i11, int i12, long j11, long j12) {
        this.f17788a = i11;
        this.f17789b = i12;
        this.f17790c = j11;
        this.f17791d = j12;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static h a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            h hVar = new h(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return hVar;
        } catch (Throwable th2) {
            try {
                dataInputStream.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f17788a);
            dataOutputStream.writeInt(this.f17789b);
            dataOutputStream.writeLong(this.f17790c);
            dataOutputStream.writeLong(this.f17791d);
            dataOutputStream.close();
        } catch (Throwable th2) {
            try {
                dataOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof h)) {
            h hVar = (h) obj;
            if (this.f17789b == hVar.f17789b && this.f17790c == hVar.f17790c && this.f17788a == hVar.f17788a && this.f17791d == hVar.f17791d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f17789b), Long.valueOf(this.f17790c), Integer.valueOf(this.f17788a), Long.valueOf(this.f17791d));
    }
}
