package la;

import com.google.firebase.encoders.EncodingException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements me.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ f f27318b = new f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f f27319c = new f(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27320a;

    public /* synthetic */ f(int i11) {
        this.f27320a = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // me.a
    public final void a(Object obj, Object obj2) {
        switch (this.f27320a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                me.d dVar = (me.d) obj2;
                dVar.b(g.f27338g, entry.getKey());
                dVar.b(g.f27339h, entry.getValue());
                return;
            default:
                throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
