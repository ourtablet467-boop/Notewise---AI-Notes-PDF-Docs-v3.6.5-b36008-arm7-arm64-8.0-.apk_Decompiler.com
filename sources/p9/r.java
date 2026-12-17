package p9;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r implements com.google.android.gms.common.api.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f34568c = new r(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34569b;

    public /* synthetic */ r(String str) {
        this.f34569b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            return e0.k(this.f34569b, ((r) obj).f34569b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f34569b});
    }
}
