package qp;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f36865a = new HashMap();

    public final String a() {
        return (String) this.f36865a.get("folder_id");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f36865a.containsKey("folder_id") != hVar.f36865a.containsKey("folder_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(hVar.a())) {
                return false;
            }
            return true;
        }
        if (hVar.a() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public final String toString() {
        return "RenameFolderDialogFragmentArgs{folderId=" + a() + "}";
    }
}
