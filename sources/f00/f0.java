package f00;

import h00.c5;
import java.nio.charset.Charset;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f18771a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wc.c f18772b = y0.f18900e;

    public static w0 a(String str, c5 c5Var) {
        boolean z5 = false;
        if (!str.isEmpty() && str.charAt(0) == ':') {
            z5 = true;
        }
        BitSet bitSet = v0.f18888d;
        return new w0(str, z5, c5Var);
    }
}
