package l6;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.functions.Function0;
import o40.w;
import okhttp3.Handshake;
import p40.s;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f27122c;

    public /* synthetic */ d(int i11, Function0 function0) {
        this.f27121b = i11;
        this.f27122c = function0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f27121b;
        Function0 function0 = this.f27122c;
        switch (i11) {
            case 0:
                function0.invoke();
                return w.f31517a;
            default:
                Handshake.Companion companion = Handshake.f32677e;
                try {
                    return (List) function0.invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return s.f34277b;
                }
        }
    }
}
