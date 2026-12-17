package t6;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f40097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f40098b;

    public y(h hVar) {
        this.f40097a = hVar;
        this.f40098b = null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof y) {
                y yVar = (y) obj;
                h hVar = this.f40097a;
                if (hVar == null || !hVar.equals(yVar.f40097a)) {
                    Throwable th2 = this.f40098b;
                    if (th2 != null && yVar.f40098b != null) {
                        return th2.toString().equals(th2.toString());
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f40097a, this.f40098b});
    }

    public y(Throwable th2) {
        this.f40098b = th2;
        this.f40097a = null;
    }
}
