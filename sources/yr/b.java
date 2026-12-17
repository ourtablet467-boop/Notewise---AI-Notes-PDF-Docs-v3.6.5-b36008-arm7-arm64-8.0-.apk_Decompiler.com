package yr;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f46999a = new HashMap();

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public static b a(Bundle bundle) {
        b bVar = new b();
        if (!df.f.t(bundle, b.class, "note_id")) {
            throw new IllegalArgumentException("Required argument \"note_id\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("note_id");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"note_id\" is marked as non-null but was passed a null value.");
        }
        HashMap map = bVar.f46999a;
        map.put("note_id", string);
        if (!bundle.containsKey("page_id")) {
            throw new IllegalArgumentException("Required argument \"page_id\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("page_id");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"page_id\" is marked as non-null but was passed a null value.");
        }
        map.put("page_id", string2);
        return bVar;
    }

    public final String b() {
        return (String) this.f46999a.get("note_id");
    }

    public final String c() {
        return (String) this.f46999a.get("page_id");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        HashMap map = bVar.f46999a;
        HashMap map2 = this.f46999a;
        if (map2.containsKey("note_id") != map.containsKey("note_id")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(bVar.b())) {
                return false;
            }
            if (map2.containsKey("page_id") != map.containsKey("page_id")) {
                return false;
            }
            if (c() != null) {
                if (!c().equals(bVar.c())) {
                    return false;
                }
                return true;
            }
            if (bVar.c() != null) {
                return false;
            }
            return true;
        }
        if (bVar.b() != null) {
            return false;
        }
        if (map2.containsKey("page_id") != map.containsKey("page_id")) {
            return false;
        }
        if (c() != null) {
            if (!c().equals(bVar.c())) {
                return false;
            }
            return true;
        }
        if (bVar.c() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((b() != null ? b().hashCode() : 0) + 31) * 31;
        if (c() != null) {
            iHashCode = c().hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    public final String toString() {
        return "CreateNewOutlineDialogFragmentArgs{noteId=" + b() + ", pageId=" + c() + "}";
    }
}
