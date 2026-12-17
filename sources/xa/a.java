package xa;

import java.util.Arrays;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements com.google.android.gms.common.api.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f45108b = new a();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return e0.k(null, null) && e0.k(null, null) && e0.k(null, null) && e0.k(null, null) && e0.k(null, null);
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, bool, null, bool, bool, null, null, null, null});
    }
}
