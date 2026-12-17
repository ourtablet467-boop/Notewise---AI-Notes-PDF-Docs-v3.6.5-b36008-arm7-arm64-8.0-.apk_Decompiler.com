package mv;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f29449a = new HashMap();

    public final String a() {
        return (String) this.f29449a.get("template_id");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f29449a.containsKey("template_id") != oVar.f29449a.containsKey("template_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(oVar.a())) {
                return false;
            }
            return true;
        }
        if (oVar.a() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public final String toString() {
        return "RenameCustomTemplateDialogFragmentArgs{templateId=" + a() + "}";
    }
}
