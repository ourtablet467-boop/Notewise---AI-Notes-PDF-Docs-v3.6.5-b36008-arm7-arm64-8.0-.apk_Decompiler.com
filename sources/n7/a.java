package n7;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import rs.tYZV.rDwfgPvJwavdOj;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f29913c = {"_data"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f29914d = {"_data"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ContentResolver f29916b;

    public /* synthetic */ a(ContentResolver contentResolver, int i11) {
        this.f29915a = i11;
        this.f29916b = contentResolver;
    }

    @Override // n7.b
    public final Cursor a(Uri uri) {
        switch (this.f29915a) {
            case 0:
                String lastPathSegment = uri.getLastPathSegment();
                return this.f29916b.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f29913c, rDwfgPvJwavdOj.Swla, new String[]{lastPathSegment}, null);
            default:
                String lastPathSegment2 = uri.getLastPathSegment();
                return this.f29916b.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f29914d, "kind = 1 AND video_id = ?", new String[]{lastPathSegment2}, null);
        }
    }
}
