package oa;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class mg implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient ed f32262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient com.google.android.gms.internal.mlkit_vision_digital_ink.y2 f32263c;

    public final Map a() {
        com.google.android.gms.internal.mlkit_vision_digital_ink.y2 y2Var = this.f32263c;
        if (y2Var != null) {
            return y2Var;
        }
        ng ngVar = (ng) this;
        com.google.android.gms.internal.mlkit_vision_digital_ink.y2 y2Var2 = new com.google.android.gms.internal.mlkit_vision_digital_ink.y2(ngVar, ngVar.f32274d, 1);
        this.f32263c = y2Var2;
        return y2Var2;
    }

    public final Set b() {
        ed edVar = this.f32262b;
        if (edVar != null) {
            return edVar;
        }
        ng ngVar = (ng) this;
        ed edVar2 = new ed(ngVar, ngVar.f32274d);
        this.f32262b = edVar2;
        return edVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            return a().equals(((mg) ((k) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((com.google.android.gms.internal.mlkit_vision_digital_ink.y2) a()).f8297c.hashCode();
    }

    public final String toString() {
        return ((com.google.android.gms.internal.mlkit_vision_digital_ink.y2) a()).f8297c.toString();
    }
}
