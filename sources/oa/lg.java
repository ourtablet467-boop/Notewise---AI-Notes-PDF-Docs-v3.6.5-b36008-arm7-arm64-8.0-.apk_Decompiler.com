package oa;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class lg implements Map.Entry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32248b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        switch (this.f32248b) {
            case 0:
                boolean z5 = false;
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (na.yc.a(getKey(), entry.getKey()) && na.yc.a(getValue(), entry.getValue())) {
                        z5 = true;
                    }
                }
                return z5;
            default:
                boolean z11 = false;
                if (obj instanceof Map.Entry) {
                    Map.Entry entry2 = (Map.Entry) obj;
                    if (na.ue.a(getKey(), entry2.getKey()) && na.ue.a(getValue(), entry2.getValue())) {
                        z11 = true;
                    }
                }
                return z11;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map.Entry
    public final int hashCode() {
        switch (this.f32248b) {
            case 0:
                Object key = getKey();
                Object value = getValue();
                int iHashCode = 0;
                int iHashCode2 = key == null ? 0 : key.hashCode();
                if (value != null) {
                    iHashCode = value.hashCode();
                }
                return iHashCode2 ^ iHashCode;
            default:
                Object key2 = getKey();
                Object value2 = getValue();
                int iHashCode3 = 0;
                int iHashCode4 = key2 == null ? 0 : key2.hashCode();
                if (value2 != null) {
                    iHashCode3 = value2.hashCode();
                }
                return iHashCode4 ^ iHashCode3;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        switch (this.f32248b) {
            case 0:
                break;
        }
        return xt.c.d(String.valueOf(getKey()), "=", String.valueOf(getValue()));
    }

    public /* synthetic */ lg(int i11, boolean z5) {
        this.f32248b = i11;
    }
}
