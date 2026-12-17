package qp;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f36859a = new HashMap();

    public final String a() {
        return (String) this.f36859a.get("parent_folder_id");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f36859a.containsKey("parent_folder_id") != bVar.f36859a.containsKey("parent_folder_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(bVar.a())) {
                return false;
            }
            return true;
        }
        if (bVar.a() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public final String toString() {
        return "CreateNewFolderDialogFragmentArgs{parentFolderId=" + a() + "}";
    }
}
