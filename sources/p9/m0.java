package p9;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34530c;

    public m0(String str, boolean z5) {
        e0.d(str);
        this.f34528a = str;
        e0.d("com.google.android.gms");
        this.f34529b = "com.google.android.gms";
        this.f34530c = z5;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof m0) {
                m0 m0Var = (m0) obj;
                if (!e0.k(this.f34528a, m0Var.f34528a) || !e0.k(this.f34529b, m0Var.f34529b) || !e0.k(null, null) || this.f34530c != m0Var.f34530c || !e0.k(null, null)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f34528a, this.f34529b, null, 4225, Boolean.valueOf(this.f34530c), null});
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        String str = this.f34528a;
        if (str != null) {
            return str;
        }
        e0.g(null);
        throw null;
    }
}
