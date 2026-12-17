package eh;

import java.util.Arrays;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends xg.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f18088d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f18089c;

    public b(c cVar) {
        super("digital_ink_recognition_model_".concat(String.valueOf(cVar)));
        this.f18089c = cVar;
    }

    @Override // xg.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b) && super.equals(obj)) {
            return e0.k(this.f18089c, ((b) obj).f18089c);
        }
        return false;
    }

    @Override // xg.c
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f18089c});
    }
}
