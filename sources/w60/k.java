package w60;

import androidx.datastore.preferences.protobuf.d1;
import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends AbstractMap {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v60.i[] f44082b;

    public k(v60.i[] iVarArr) {
        this.f44082b = iVarArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new d1(this.f44082b);
    }
}
