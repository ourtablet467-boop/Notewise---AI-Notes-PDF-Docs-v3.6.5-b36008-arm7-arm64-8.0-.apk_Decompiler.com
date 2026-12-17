package p2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.datasource.ContentDataSource$ContentDataSourceException;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ContentResolver f34101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Uri f34102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AssetFileDescriptor f34103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FileInputStream f34104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f34105j;
    public boolean k;

    public c(Context context) {
        super(false);
        this.f34101f = context.getContentResolver();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // p2.f
    public final void close() {
        this.f34102g = null;
        try {
            try {
                FileInputStream fileInputStream = this.f34104i;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f34104i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f34103h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                        this.f34103h = null;
                        if (this.k) {
                            this.k = false;
                            b();
                        }
                    } catch (IOException e10) {
                        throw new ContentDataSource$ContentDataSourceException(e10, 2000);
                    }
                } catch (Throwable th2) {
                    this.f34103h = null;
                    if (this.k) {
                        this.k = false;
                        b();
                    }
                    throw th2;
                }
            } catch (IOException e11) {
                throw new ContentDataSource$ContentDataSourceException(e11, 2000);
            }
        } catch (Throwable th3) {
            this.f34104i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f34103h;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f34103h = null;
                    if (this.k) {
                        this.k = false;
                        b();
                    }
                    throw th3;
                } catch (Throwable th4) {
                    this.f34103h = null;
                    if (this.k) {
                        this.k = false;
                        b();
                    }
                    throw th4;
                }
            } catch (IOException e12) {
                throw new ContentDataSource$ContentDataSourceException(e12, 2000);
            }
        }
    }

    @Override // p2.f
    public final Uri getUri() {
        return this.f34102g;
    }

    @Override // p2.f
    public final long m(h hVar) throws ContentDataSource$ContentDataSourceException {
        int i11;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            try {
                Uri uri = hVar.f34116a;
                long j11 = hVar.f34121f;
                long j12 = hVar.f34120e;
                Uri uriNormalizeScheme = uri.normalizeScheme();
                this.f34102g = uriNormalizeScheme;
                f();
                boolean zEquals = Objects.equals(uriNormalizeScheme.getScheme(), RemoteMessageConst.Notification.CONTENT);
                ContentResolver contentResolver = this.f34101f;
                if (zEquals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.f34103h = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    i11 = 2000;
                    try {
                        throw new ContentDataSource$ContentDataSourceException(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
                    } catch (IOException e10) {
                        e = e10;
                        if (e instanceof FileNotFoundException) {
                            i11 = 2005;
                        }
                        throw new ContentDataSource$ContentDataSourceException(e, i11);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.f34104i = fileInputStream;
                if (length != -1 && j12 > length) {
                    throw new ContentDataSource$ContentDataSourceException(null, CommonConstant.RETCODE.INVALID_AT_ERROR);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j12) - startOffset;
                if (jSkip != j12) {
                    throw new ContentDataSource$ContentDataSourceException(null, CommonConstant.RETCODE.INVALID_AT_ERROR);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f34105j = -1L;
                    } else {
                        long jPosition = size - channel.position();
                        this.f34105j = jPosition;
                        if (jPosition < 0) {
                            throw new ContentDataSource$ContentDataSourceException(null, CommonConstant.RETCODE.INVALID_AT_ERROR);
                        }
                    }
                } else {
                    long j13 = length - jSkip;
                    this.f34105j = j13;
                    if (j13 < 0) {
                        throw new ContentDataSource$ContentDataSourceException(null, CommonConstant.RETCODE.INVALID_AT_ERROR);
                    }
                }
                if (j11 != -1) {
                    long j14 = this.f34105j;
                    this.f34105j = j14 == -1 ? j11 : Math.min(j14, j11);
                }
                this.k = true;
                g(hVar);
                return j11 != -1 ? j11 : this.f34105j;
            } catch (IOException e11) {
                e = e11;
                i11 = 2000;
            }
        } catch (ContentDataSource$ContentDataSourceException e12) {
            throw e12;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // k2.k
    public final int read(byte[] bArr, int i11, int i12) throws ContentDataSource$ContentDataSourceException {
        if (i12 == 0) {
            return 0;
        }
        long j11 = this.f34105j;
        if (j11 != 0) {
            if (j11 != -1) {
                try {
                    i12 = (int) Math.min(j11, i12);
                } catch (IOException e10) {
                    throw new ContentDataSource$ContentDataSourceException(e10, 2000);
                }
            }
            FileInputStream fileInputStream = this.f34104i;
            String str = d0.f29648a;
            int i13 = fileInputStream.read(bArr, i11, i12);
            if (i13 != -1) {
                long j12 = this.f34105j;
                if (j12 != -1) {
                    this.f34105j = j12 - ((long) i13);
                }
                a(i13);
                return i13;
            }
        }
        return -1;
    }
}
