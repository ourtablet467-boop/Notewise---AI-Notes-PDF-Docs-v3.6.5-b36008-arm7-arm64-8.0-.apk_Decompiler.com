package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43417a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public q0(String str) {
        HashMap map = new HashMap();
        this.f43417a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"template_id\" is marked as non-null but was passed a null value.");
        }
        map.put("template_id", str);
    }

    public final String a() {
        return (String) this.f43417a.get("template_id");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q0.class != obj.getClass()) {
            return false;
        }
        q0 q0Var = (q0) obj;
        if (this.f43417a.containsKey("template_id") != q0Var.f43417a.containsKey("template_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(q0Var.a())) {
                return false;
            }
            return true;
        }
        if (q0Var.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_rename_custom_template_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43417a;
        if (map.containsKey("template_id")) {
            bundle.putString("template_id", (String) map.get("template_id"));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.open_rename_custom_template_dialog);
    }

    public final String toString() {
        return "OpenRenameCustomTemplateDialog(actionId=2131363309){templateId=" + a() + "}";
    }
}
