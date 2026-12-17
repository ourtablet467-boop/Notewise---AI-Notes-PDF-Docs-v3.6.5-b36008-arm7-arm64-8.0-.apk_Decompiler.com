package na;

import com.google.firebase.encoders.EncodingException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t8 implements me.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t8 f30536b = new t8(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t8 f30537c = new t8(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ t8 f30538d = new t8(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ t8 f30539e = new t8(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30540a;

    public /* synthetic */ t8(int i11) {
        this.f30540a = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // me.a
    public final void a(Object obj, Object obj2) {
        switch (this.f30540a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                return;
            case 1:
                if (obj != null) {
                    throw new ClassCastException();
                }
                return;
            case 2:
                me.d dVar = (me.d) obj2;
                Map.Entry entry = (Map.Entry) obj;
                dVar.b(k.f30376g, entry.getKey());
                dVar.b(k.f30377h, entry.getValue());
                return;
            default:
                throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
