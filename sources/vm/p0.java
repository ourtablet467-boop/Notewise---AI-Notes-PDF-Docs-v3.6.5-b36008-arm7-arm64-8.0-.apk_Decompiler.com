package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43415a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public p0(String str) {
        HashMap map = new HashMap();
        this.f43415a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"audio_id\" is marked as non-null but was passed a null value.");
        }
        map.put("audio_id", str);
    }

    public final String a() {
        return (String) this.f43415a.get("audio_id");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p0.class != obj.getClass()) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (this.f43415a.containsKey("audio_id") != p0Var.f43415a.containsKey("audio_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(p0Var.a())) {
                return false;
            }
            return true;
        }
        if (p0Var.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_rename_audio_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43415a;
        if (map.containsKey("audio_id")) {
            bundle.putString("audio_id", (String) map.get("audio_id"));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.open_rename_audio_dialog);
    }

    public final String toString() {
        return "OpenRenameAudioDialog(actionId=2131363308){audioId=" + a() + "}";
    }
}
