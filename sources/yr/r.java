package yr;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f47049a = new HashMap();

    /* JADX WARN: Unreachable blocks removed: 6, instructions: 6 */
    public static r a(Bundle bundle) {
        r rVar = new r();
        if (!df.f.t(bundle, r.class, "note_id")) {
            throw new IllegalArgumentException("Required argument \"note_id\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("note_id");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"note_id\" is marked as non-null but was passed a null value.");
        }
        HashMap map = rVar.f47049a;
        map.put("note_id", string);
        if (!bundle.containsKey("outline_item_id")) {
            throw new IllegalArgumentException("Required argument \"outline_item_id\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("outline_item_id");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"outline_item_id\" is marked as non-null but was passed a null value.");
        }
        map.put("outline_item_id", string2);
        if (!bundle.containsKey("current_name")) {
            throw new IllegalArgumentException("Required argument \"current_name\" is missing and does not have an android:defaultValue");
        }
        String string3 = bundle.getString("current_name");
        if (string3 == null) {
            throw new IllegalArgumentException("Argument \"current_name\" is marked as non-null but was passed a null value.");
        }
        map.put("current_name", string3);
        return rVar;
    }

    public final String b() {
        return (String) this.f47049a.get("current_name");
    }

    public final String c() {
        return (String) this.f47049a.get("note_id");
    }

    public final String d() {
        return (String) this.f47049a.get("outline_item_id");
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
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        HashMap map = rVar.f47049a;
        HashMap map2 = this.f47049a;
        if (map2.containsKey("note_id") != map.containsKey("note_id")) {
            return false;
        }
        if (c() != null) {
            if (!c().equals(rVar.c())) {
                return false;
            }
            if (map2.containsKey("outline_item_id") != map.containsKey("outline_item_id")) {
                return false;
            }
            if (d() != null) {
                if (!d().equals(rVar.d())) {
                    return false;
                }
                if (map2.containsKey("current_name") != map.containsKey("current_name")) {
                    return false;
                }
                if (b() != null) {
                    if (!b().equals(rVar.b())) {
                        return false;
                    }
                    return true;
                }
                if (rVar.b() != null) {
                    return false;
                }
                return true;
            }
            if (rVar.d() != null) {
                return false;
            }
            if (map2.containsKey("current_name") != map.containsKey("current_name")) {
                return false;
            }
            if (b() != null) {
                if (!b().equals(rVar.b())) {
                    return false;
                }
                return true;
            }
            if (rVar.b() != null) {
                return false;
            }
            return true;
        }
        if (rVar.c() != null) {
            return false;
        }
        if (map2.containsKey("outline_item_id") != map.containsKey("outline_item_id")) {
            return false;
        }
        if (d() != null) {
            if (!d().equals(rVar.d())) {
                return false;
            }
            if (map2.containsKey("current_name") != map.containsKey("current_name")) {
                return false;
            }
            if (b() != null) {
                if (!b().equals(rVar.b())) {
                    return false;
                }
                return true;
            }
            if (rVar.b() != null) {
                return false;
            }
            return true;
        }
        if (rVar.d() != null) {
            return false;
        }
        if (map2.containsKey("current_name") != map.containsKey("current_name")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(rVar.b())) {
                return false;
            }
            return true;
        }
        if (rVar.b() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((((c() != null ? c().hashCode() : 0) + 31) * 31) + (d() != null ? d().hashCode() : 0)) * 31;
        if (b() != null) {
            iHashCode = b().hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    public final String toString() {
        return "RenameOutlineItemDialogFragmentArgs{noteId=" + c() + ", outlineItemId=" + d() + ", currentName=" + b() + "}";
    }
}
