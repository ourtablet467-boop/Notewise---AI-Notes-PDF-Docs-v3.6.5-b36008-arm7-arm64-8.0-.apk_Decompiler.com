package p2;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.media3.datasource.FileDataSource$FileDataSourceException;
import com.huawei.hms.mlsdk.productvisionsearch.cloud.MLRemoteProductVisionSearchAnalyzerSetting;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RandomAccessFile f34145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Uri f34146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f34147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f34148i;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // p2.f
    public final void close() {
        this.f34146g = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f34145f;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f34145f = null;
                if (this.f34148i) {
                    this.f34148i = false;
                    b();
                }
            } catch (IOException e10) {
                throw new FileDataSource$FileDataSourceException(e10, 2000);
            }
        } catch (Throwable th2) {
            this.f34145f = null;
            if (this.f34148i) {
                this.f34148i = false;
                b();
            }
            throw th2;
        }
    }

    @Override // p2.f
    public final Uri getUri() {
        return this.f34146g;
    }

    /* JADX WARN: Unreachable blocks removed: 6, instructions: 6 */
    @Override // p2.f
    public final long m(h hVar) throws FileDataSource$FileDataSourceException {
        Uri uri = hVar.f34116a;
        long j11 = hVar.f34120e;
        this.f34146g = uri;
        f();
        int i11 = 2006;
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f34145f = randomAccessFile;
            try {
                randomAccessFile.seek(j11);
                long length = hVar.f34121f;
                if (length == -1) {
                    length = this.f34145f.length() - j11;
                }
                this.f34147h = length;
                if (length < 0) {
                    throw new FileDataSource$FileDataSourceException(null, null, CommonConstant.RETCODE.INVALID_AT_ERROR);
                }
                this.f34148i = true;
                g(hVar);
                return this.f34147h;
            } catch (IOException e10) {
                throw new FileDataSource$FileDataSourceException(e10, 2000);
            }
        } catch (FileNotFoundException e11) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                if (!(e11.getCause() instanceof ErrnoException) || ((ErrnoException) e11.getCause()).errno != OsConstants.EACCES) {
                    i11 = 2005;
                }
                throw new FileDataSource$FileDataSourceException(e11, i11);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder sbY = k2.a.Y("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            sbY.append(fragment);
            throw new FileDataSource$FileDataSourceException(sbY.toString(), e11, MLRemoteProductVisionSearchAnalyzerSetting.REGION_DR_EUROPE);
        } catch (SecurityException e12) {
            throw new FileDataSource$FileDataSourceException(e12, 2006);
        } catch (RuntimeException e13) {
            throw new FileDataSource$FileDataSourceException(e13, 2000);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // k2.k
    public final int read(byte[] bArr, int i11, int i12) throws FileDataSource$FileDataSourceException {
        if (i12 == 0) {
            return 0;
        }
        long j11 = this.f34147h;
        if (j11 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f34145f;
            String str = d0.f29648a;
            int i13 = randomAccessFile.read(bArr, i11, (int) Math.min(j11, i12));
            if (i13 > 0) {
                this.f34147h -= (long) i13;
                a(i13);
            }
            return i13;
        } catch (IOException e10) {
            throw new FileDataSource$FileDataSourceException(e10, 2000);
        }
    }
}
