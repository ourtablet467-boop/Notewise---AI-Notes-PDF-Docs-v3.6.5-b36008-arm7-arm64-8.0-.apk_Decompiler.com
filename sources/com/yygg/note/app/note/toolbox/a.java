package com.yygg.note.app.note.toolbox;

import android.os.Bundle;
import android.os.Parcelable;
import df.f;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15209a = new HashMap();

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public static a a(Bundle bundle) {
        a aVar = new a();
        if (!f.t(bundle, a.class, "anchor_view_id")) {
            throw new IllegalArgumentException("Required argument \"anchor_view_id\" is missing and does not have an android:defaultValue");
        }
        Integer numValueOf = Integer.valueOf(bundle.getInt("anchor_view_id"));
        HashMap map = aVar.f15209a;
        map.put("anchor_view_id", numValueOf);
        if (!bundle.containsKey("angle_type")) {
            throw new IllegalArgumentException("Required argument \"angle_type\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(ToolboxAngleControlDialogFragment.AngleType.class) && !Serializable.class.isAssignableFrom(ToolboxAngleControlDialogFragment.AngleType.class)) {
            throw new UnsupportedOperationException(ToolboxAngleControlDialogFragment.AngleType.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
        }
        ToolboxAngleControlDialogFragment.AngleType angleType = (ToolboxAngleControlDialogFragment.AngleType) bundle.get("angle_type");
        if (angleType == null) {
            throw new IllegalArgumentException("Argument \"angle_type\" is marked as non-null but was passed a null value.");
        }
        map.put("angle_type", angleType);
        return aVar;
    }

    public final int b() {
        return ((Integer) this.f15209a.get("anchor_view_id")).intValue();
    }

    public final ToolboxAngleControlDialogFragment.AngleType c() {
        return (ToolboxAngleControlDialogFragment.AngleType) this.f15209a.get("angle_type");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        HashMap map = aVar.f15209a;
        HashMap map2 = this.f15209a;
        if (map2.containsKey("anchor_view_id") == map.containsKey("anchor_view_id") && b() == aVar.b() && map2.containsKey("angle_type") == map.containsKey("angle_type")) {
            if (c() != null) {
                if (!c().equals(aVar.c())) {
                    return false;
                }
                return true;
            }
            if (aVar.c() != null) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((b() + 31) * 31) + (c() != null ? c().hashCode() : 0);
    }

    public final String toString() {
        return "ToolboxAngleControlDialogFragmentArgs{anchorViewId=" + b() + ", angleType=" + c() + "}";
    }
}
