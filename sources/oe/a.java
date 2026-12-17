package oe;

import com.google.firebase.encoders.EncodingException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32535a;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // me.a
    public final void a(Object obj, Object obj2) {
        switch (this.f32535a) {
            case 0:
                throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                me.d dVar = (me.d) obj2;
                dVar.b(pe.e.f35330g, entry.getKey());
                dVar.b(pe.e.f35331h, entry.getValue());
                return;
            default:
                throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
