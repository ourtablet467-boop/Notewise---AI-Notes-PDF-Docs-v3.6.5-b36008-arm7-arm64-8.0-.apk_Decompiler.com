package r2;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f37254b = new c(new HashMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f37255a;

    public c(HashMap map) {
        this.f37255a = Collections.unmodifiableMap(map);
    }

    public static b a(MediaFormat mediaFormat, Set set) {
        b bVar = new b(0);
        Iterator it = set.iterator();
        while (true) {
            while (it.hasNext()) {
                String str = (String) it.next();
                if (mediaFormat.containsKey(str)) {
                    int valueTypeForKey = mediaFormat.getValueTypeForKey(str);
                    HashMap map = bVar.f37251a;
                    if (valueTypeForKey == 1) {
                        map.put(str, Integer.valueOf(mediaFormat.getInteger(str)));
                    } else if (valueTypeForKey == 2) {
                        map.put(str, Long.valueOf(mediaFormat.getLong(str)));
                    } else if (valueTypeForKey == 3) {
                        map.put(str, Float.valueOf(mediaFormat.getFloat(str)));
                    } else if (valueTypeForKey == 4) {
                        map.put(str, mediaFormat.getString(str));
                    } else if (valueTypeForKey == 5) {
                        ByteBuffer byteBuffer = mediaFormat.getByteBuffer(str);
                        if (byteBuffer == null) {
                            map.put(str, null);
                        } else {
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
                            byteBufferAllocate.put(byteBuffer.duplicate());
                            byteBufferAllocate.flip();
                            map.put(str, byteBufferAllocate);
                        }
                    }
                }
            }
            return bVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f37255a.equals(((c) obj).f37255a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f37255a.hashCode();
    }
}
