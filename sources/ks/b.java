package ks;

import android.os.Bundle;
import df.f;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f26682a = new HashMap();

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static b a(Bundle bundle) {
        b bVar = new b();
        if (!f.t(bundle, b.class, "selection_request")) {
            throw new IllegalArgumentException("Required argument \"selection_request\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("selection_request");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"selection_request\" is marked as non-null but was passed a null value.");
        }
        bVar.f26682a.put("selection_request", string);
        return bVar;
    }

    public final String b() {
        return (String) this.f26682a.get("selection_request");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f26682a.containsKey("selection_request") != bVar.f26682a.containsKey("selection_request")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(bVar.b())) {
                return false;
            }
            return true;
        }
        if (bVar.b() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + (b() != null ? b().hashCode() : 0);
    }

    public final String toString() {
        return "SelectionScreenshotFragmentArgs{selectionRequest=" + b() + "}";
    }
}
