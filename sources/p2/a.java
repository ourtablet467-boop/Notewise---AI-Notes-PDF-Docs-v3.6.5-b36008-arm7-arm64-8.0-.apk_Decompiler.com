package p2;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.media3.datasource.AssetDataSource$AssetDataSourceException;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AssetManager f34092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Uri f34093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InputStream f34094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f34095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f34096j;

    public a(Context context) {
        super(false);
        this.f34092f = context.getAssets();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // p2.f
    public final void close() {
        this.f34093g = null;
        try {
            try {
                InputStream inputStream = this.f34094h;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f34094h = null;
                if (this.f34096j) {
                    this.f34096j = false;
                    b();
                }
            } catch (IOException e10) {
                throw new AssetDataSource$AssetDataSourceException(e10, 2000);
            }
        } catch (Throwable th2) {
            this.f34094h = null;
            if (this.f34096j) {
                this.f34096j = false;
                b();
            }
            throw th2;
        }
    }

    @Override // p2.f
    public final Uri getUri() {
        return this.f34093g;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // p2.f
    public final long m(h hVar) throws AssetDataSource$AssetDataSourceException {
        try {
            Uri uri = hVar.f34116a;
            long j11 = hVar.f34120e;
            this.f34093g = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith(AgentHeaderCreator.AGENT_DIVIDER)) {
                path = path.substring(1);
            }
            f();
            InputStream inputStreamOpen = this.f34092f.open(path, 1);
            this.f34094h = inputStreamOpen;
            if (inputStreamOpen.skip(j11) < j11) {
                throw new AssetDataSource$AssetDataSourceException(null, CommonConstant.RETCODE.INVALID_AT_ERROR);
            }
            long j12 = hVar.f34121f;
            if (j12 != -1) {
                this.f34095i = j12;
            } else {
                long jAvailable = this.f34094h.available();
                this.f34095i = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f34095i = -1L;
                }
            }
            this.f34096j = true;
            g(hVar);
            return this.f34095i;
        } catch (AssetDataSource$AssetDataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new AssetDataSource$AssetDataSourceException(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // k2.k
    public final int read(byte[] bArr, int i11, int i12) throws AssetDataSource$AssetDataSourceException {
        if (i12 == 0) {
            return 0;
        }
        long j11 = this.f34095i;
        if (j11 != 0) {
            if (j11 != -1) {
                try {
                    i12 = (int) Math.min(j11, i12);
                } catch (IOException e10) {
                    throw new AssetDataSource$AssetDataSourceException(e10, 2000);
                }
            }
            InputStream inputStream = this.f34094h;
            String str = d0.f29648a;
            int i13 = inputStream.read(bArr, i11, i12);
            if (i13 != -1) {
                long j12 = this.f34095i;
                if (j12 != -1) {
                    this.f34095i = j12 - ((long) i13);
                }
                a(i13);
                return i13;
            }
        }
        return -1;
    }
}
