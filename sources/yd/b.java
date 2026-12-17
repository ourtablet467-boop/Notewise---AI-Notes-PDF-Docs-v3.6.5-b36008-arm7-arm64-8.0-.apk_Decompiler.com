package yd;

import be.b0;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f46203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f46205c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(b0 b0Var, String str, File file) {
        this.f46203a = b0Var;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f46204b = str;
        this.f46205c = file;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f46203a.equals(bVar.f46203a) && this.f46204b.equals(bVar.f46204b) && this.f46205c.equals(bVar.f46205c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.f46203a.hashCode() ^ 1000003) * 1000003) ^ this.f46204b.hashCode()) * 1000003) ^ this.f46205c.hashCode();
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f46203a + ", sessionId=" + this.f46204b + ", reportFile=" + this.f46205c + "}";
    }
}
