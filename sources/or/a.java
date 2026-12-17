package or;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f33467a = new HashMap();

    public final String a() {
        return (String) this.f33467a.get("external_uri_path");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f33467a.containsKey("external_uri_path") != aVar.f33467a.containsKey("external_uri_path")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(aVar.a())) {
                return false;
            }
            return true;
        }
        if (aVar.a() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public final String toString() {
        return "ConfirmToOpenExternalUriDialogFragmentArgs{externalUriPath=" + a() + "}";
    }
}
