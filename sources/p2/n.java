package p2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.RawResourceDataSource$RawResourceDataSourceException;
import com.huawei.hms.mlsdk.productvisionsearch.cloud.MLRemoteProductVisionSearchAnalyzerSetting;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f34151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f34152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AssetFileDescriptor f34153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FileInputStream f34154i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f34155j;
    public boolean k;

    public n(Context context) {
        super(false);
        this.f34151f = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i11) {
        return Uri.parse("rawresource:///" + i11);
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // p2.f
    public final void close() {
        this.f34152g = null;
        try {
            try {
                FileInputStream fileInputStream = this.f34154i;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f34154i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f34153h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                        this.f34153h = null;
                        if (this.k) {
                            this.k = false;
                            b();
                        }
                    } catch (IOException e10) {
                        throw new RawResourceDataSource$RawResourceDataSourceException(null, e10, 2000);
                    }
                } catch (Throwable th2) {
                    this.f34153h = null;
                    if (this.k) {
                        this.k = false;
                        b();
                    }
                    throw th2;
                }
            } catch (IOException e11) {
                throw new RawResourceDataSource$RawResourceDataSourceException(null, e11, 2000);
            }
        } catch (Throwable th3) {
            this.f34154i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f34153h;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f34153h = null;
                    if (this.k) {
                        this.k = false;
                        b();
                    }
                    throw th3;
                } catch (Throwable th4) {
                    this.f34153h = null;
                    if (this.k) {
                        this.k = false;
                        b();
                    }
                    throw th4;
                }
            } catch (IOException e12) {
                throw new RawResourceDataSource$RawResourceDataSourceException(null, e12, 2000);
            }
        }
    }

    @Override // p2.f
    public final Uri getUri() {
        h hVar = this.f34152g;
        if (hVar != null) {
            return hVar.f34116a;
        }
        return null;
    }

    @Override // p2.f
    public final long m(h hVar) throws RawResourceDataSource$RawResourceDataSourceException {
        Resources resourcesForApplication;
        int identifier;
        int i11;
        Resources resources;
        this.f34152g = hVar;
        f();
        Uri uri = hVar.f34116a;
        long j11 = hVar.f34121f;
        long j12 = hVar.f34120e;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        boolean zEquals = TextUtils.equals("rawresource", uriNormalizeScheme.getScheme());
        Context context = this.f34151f;
        if (zEquals) {
            resources = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new RawResourceDataSource$RawResourceDataSourceException("rawresource:// URI must have exactly one path element, found " + pathSegments.size(), null, 2000);
            }
            try {
                i11 = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new RawResourceDataSource$RawResourceDataSourceException("Resource identifier must be an integer.", null, MLRemoteProductVisionSearchAnalyzerSetting.REGION_DR_EUROPE);
            }
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new RawResourceDataSource$RawResourceDataSourceException("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, MLRemoteProductVisionSearchAnalyzerSetting.REGION_DR_EUROPE);
            }
            String path = uriNormalizeScheme.getPath();
            path.getClass();
            if (path.startsWith(AgentHeaderCreator.AGENT_DIVIDER)) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new RawResourceDataSource$RawResourceDataSourceException("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e10, 2005);
                }
            }
            if (path.matches("\\d+")) {
                try {
                    identifier = Integer.parseInt(path);
                } catch (NumberFormatException unused2) {
                    throw new RawResourceDataSource$RawResourceDataSourceException("Resource identifier must be an integer.", null, MLRemoteProductVisionSearchAnalyzerSetting.REGION_DR_EUROPE);
                }
            } else {
                identifier = resourcesForApplication.getIdentifier(xt.c.d(packageName, ":", path), "raw", null);
                if (identifier == 0) {
                    throw new RawResourceDataSource$RawResourceDataSourceException("Resource not found.", null, 2005);
                }
            }
            i11 = identifier;
            resources = resourcesForApplication;
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(i11);
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new RawResourceDataSource$RawResourceDataSourceException("Resource is compressed: " + uriNormalizeScheme, null, 2000);
            }
            this.f34153h = assetFileDescriptorOpenRawResourceFd;
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(this.f34153h.getFileDescriptor());
            this.f34154i = fileInputStream;
            try {
                if (length != -1 && j12 > length) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(null, null, CommonConstant.RETCODE.INVALID_AT_ERROR);
                }
                long startOffset = this.f34153h.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j12) - startOffset;
                if (jSkip != j12) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(null, null, CommonConstant.RETCODE.INVALID_AT_ERROR);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.f34155j = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f34155j = size;
                        if (size < 0) {
                            throw new RawResourceDataSource$RawResourceDataSourceException(null, null, CommonConstant.RETCODE.INVALID_AT_ERROR);
                        }
                    }
                } else {
                    long j13 = length - jSkip;
                    this.f34155j = j13;
                    if (j13 < 0) {
                        throw new DataSourceException(CommonConstant.RETCODE.INVALID_AT_ERROR);
                    }
                }
                if (j11 != -1) {
                    long j14 = this.f34155j;
                    this.f34155j = j14 == -1 ? j11 : Math.min(j14, j11);
                }
                this.k = true;
                g(hVar);
                return j11 != -1 ? j11 : this.f34155j;
            } catch (RawResourceDataSource$RawResourceDataSourceException e11) {
                throw e11;
            } catch (IOException e12) {
                throw new RawResourceDataSource$RawResourceDataSourceException(null, e12, 2000);
            }
        } catch (Resources.NotFoundException e13) {
            throw new RawResourceDataSource$RawResourceDataSourceException(null, e13, 2005);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // k2.k
    public final int read(byte[] bArr, int i11, int i12) throws RawResourceDataSource$RawResourceDataSourceException {
        if (i12 == 0) {
            return 0;
        }
        long j11 = this.f34155j;
        if (j11 != 0) {
            if (j11 != -1) {
                try {
                    i12 = (int) Math.min(j11, i12);
                } catch (IOException e10) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(null, e10, 2000);
                }
            }
            FileInputStream fileInputStream = this.f34154i;
            String str = d0.f29648a;
            int i13 = fileInputStream.read(bArr, i11, i12);
            if (i13 != -1) {
                long j12 = this.f34155j;
                if (j12 != -1) {
                    this.f34155j = j12 - ((long) i13);
                }
                a(i13);
                return i13;
            }
            if (this.f34155j != -1) {
                throw new RawResourceDataSource$RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
            }
        }
        return -1;
    }
}
