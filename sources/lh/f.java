package lh;

import androidx.lifecycle.k0;
import androidx.lifecycle.n;
import androidx.lifecycle.v;
import com.google.android.gms.common.api.l;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public interface f extends Closeable, v, l {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    @k0(n.ON_DESTROY)
    void close();
}
