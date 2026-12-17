package rd;

import com.google.android.gms.internal.p000firebaseauthapi.zzzx;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l00.a f38052a = new l00.a("GetTokenResultFactory", new String[0]);

    public static qd.f a(String str) {
        Map map;
        try {
            map = k.b(str);
        } catch (zzzx unused) {
            f38052a.b("Error parsing token claims", new Object[0]);
            map = new HashMap();
        }
        qd.f fVar = new qd.f();
        fVar.f36706a = str;
        fVar.f36707b = map;
        return fVar;
    }
}
