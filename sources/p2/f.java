package p2;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public interface f extends k2.k {
    void close();

    void d(p pVar);

    Uri getUri();

    long m(h hVar);

    default Map q() {
        return Collections.EMPTY_MAP;
    }
}
