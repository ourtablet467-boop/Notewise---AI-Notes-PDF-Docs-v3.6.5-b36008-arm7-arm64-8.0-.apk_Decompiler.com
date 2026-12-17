package oa;

import com.google.firebase.encoders.EncodingException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements me.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ w f32409b = new w(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ w f32410c = new w(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32411a;

    public /* synthetic */ w(int i11) {
        this.f32411a = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // me.a
    public final void a(Object obj, Object obj2) {
        switch (this.f32411a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                me.d dVar = (me.d) obj2;
                dVar.b(x.f32444g, entry.getKey());
                dVar.b(x.f32445h, entry.getValue());
                return;
            default:
                throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
