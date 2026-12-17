package wr;

import android.os.Bundle;
import com.tonyodev.fetch2.database.xo.vkdmqDzoxZk;
import com.yygg.note.app.R;
import java.util.HashMap;
import u4.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f44487a;

    public final String a() {
        return (String) this.f44487a.get("current_name");
    }

    public final String b() {
        return (String) this.f44487a.get("note_id");
    }

    public final String c() {
        return (String) this.f44487a.get("outline_item_id");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        HashMap map = jVar.f44487a;
        HashMap map2 = this.f44487a;
        if (map2.containsKey("note_id") != map.containsKey("note_id")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(jVar.b())) {
                return false;
            }
            if (map2.containsKey("outline_item_id") != map.containsKey("outline_item_id")) {
                return false;
            }
            if (c() != null) {
                if (!c().equals(jVar.c())) {
                    return false;
                }
                if (map2.containsKey("current_name") != map.containsKey("current_name")) {
                    return false;
                }
                if (a() != null) {
                    if (!a().equals(jVar.a())) {
                        return false;
                    }
                    return true;
                }
                if (jVar.a() != null) {
                    return false;
                }
                return true;
            }
            if (jVar.c() != null) {
                return false;
            }
            if (map2.containsKey("current_name") != map.containsKey("current_name")) {
                return false;
            }
            if (a() != null) {
                if (!a().equals(jVar.a())) {
                    return false;
                }
                return true;
            }
            if (jVar.a() != null) {
                return false;
            }
            return true;
        }
        if (jVar.b() != null) {
            return false;
        }
        if (map2.containsKey("outline_item_id") != map.containsKey("outline_item_id")) {
            return false;
        }
        if (c() != null) {
            if (!c().equals(jVar.c())) {
                return false;
            }
            if (map2.containsKey("current_name") != map.containsKey("current_name")) {
                return false;
            }
            if (a() != null) {
                if (!a().equals(jVar.a())) {
                    return false;
                }
                return true;
            }
            if (jVar.a() != null) {
                return false;
            }
            return true;
        }
        if (jVar.c() != null) {
            return false;
        }
        if (map2.containsKey("current_name") != map.containsKey("current_name")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(jVar.a())) {
                return false;
            }
            return true;
        }
        if (jVar.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_rename_outline_item_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f44487a;
        if (map.containsKey("note_id")) {
            bundle.putString("note_id", (String) map.get("note_id"));
        }
        if (map.containsKey("outline_item_id")) {
            bundle.putString("outline_item_id", (String) map.get("outline_item_id"));
        }
        if (map.containsKey("current_name")) {
            bundle.putString("current_name", (String) map.get("current_name"));
        }
        return bundle;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((((b() != null ? b().hashCode() : 0) + 31) * 31) + (c() != null ? c().hashCode() : 0)) * 31;
        if (a() != null) {
            iHashCode = a().hashCode();
        }
        return s.f.j(iHashCode2, iHashCode, 31, R.id.open_rename_outline_item_dialog);
    }

    public final String toString() {
        return "OpenRenameOutlineItemDialog(actionId=2131363310){noteId=" + b() + ", outlineItemId=" + c() + ", currentName=" + a() + "}";
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public j(String str, String str2, String str3) {
        HashMap map = new HashMap();
        this.f44487a = map;
        if (str != null) {
            map.put(vkdmqDzoxZk.rQYkilVH, str);
            if (str2 != null) {
                map.put("outline_item_id", str2);
                if (str3 != null) {
                    map.put("current_name", str3);
                    return;
                }
                throw new IllegalArgumentException("Argument \"current_name\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"outline_item_id\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Argument \"note_id\" is marked as non-null but was passed a null value.");
    }
}
