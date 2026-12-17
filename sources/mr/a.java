package mr;

import android.net.Uri;
import android.util.Size;
import com.google.android.gms.internal.mlkit_vision_digital_ink.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f29340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size f29342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final au.b f29343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ym.g f29344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29345f;

    public a(Uri uri, String str, Size size, au.b bVar, ym.g gVar, boolean z5) {
        this.f29340a = uri;
        this.f29341b = str;
        this.f29342c = size;
        this.f29343d = bVar;
        this.f29344e = gVar;
        this.f29345f = z5;
    }

    public static e0 a(Uri uri, ym.g gVar) {
        e0 e0Var = new e0();
        e0Var.f7136b = false;
        e0Var.f7137c = (byte) (e0Var.f7137c | 1);
        e0Var.f7135a = uri;
        e0Var.f7141g = gVar;
        return e0Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0038  */
    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    public final boolean equals(Object obj) {
        String str;
        Size size;
        au.b bVar;
        if (obj != this) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                au.b bVar2 = aVar.f29343d;
                Size size2 = aVar.f29342c;
                String str2 = aVar.f29341b;
                Uri uri = aVar.f29340a;
                Uri uri2 = this.f29340a;
                if (uri2 == null) {
                    if (uri == null) {
                        str = this.f29341b;
                        if (str == null) {
                            if (str2 == null) {
                                size = this.f29342c;
                                if (size == null) {
                                    if (size2 == null) {
                                        bVar = this.f29343d;
                                        if (bVar == null) {
                                            if (bVar2 == null) {
                                                if (this.f29344e.equals(aVar.f29344e) && this.f29345f == aVar.f29345f) {
                                                }
                                            }
                                        } else if (bVar.equals(bVar2)) {
                                            if (this.f29344e.equals(aVar.f29344e)) {
                                            }
                                        }
                                    }
                                } else if (size.equals(size2)) {
                                    bVar = this.f29343d;
                                    if (bVar == null) {
                                        if (bVar2 == null) {
                                            if (this.f29344e.equals(aVar.f29344e)) {
                                            }
                                        }
                                    } else if (bVar.equals(bVar2)) {
                                        if (this.f29344e.equals(aVar.f29344e)) {
                                        }
                                    }
                                }
                            }
                        } else if (str.equals(str2)) {
                            size = this.f29342c;
                            if (size == null) {
                                if (size2 == null) {
                                    bVar = this.f29343d;
                                    if (bVar == null) {
                                        if (bVar2 == null) {
                                            if (this.f29344e.equals(aVar.f29344e)) {
                                            }
                                        }
                                    } else if (bVar.equals(bVar2)) {
                                        if (this.f29344e.equals(aVar.f29344e)) {
                                        }
                                    }
                                }
                            } else if (size.equals(size2)) {
                                bVar = this.f29343d;
                                if (bVar == null) {
                                    if (bVar2 == null) {
                                        if (this.f29344e.equals(aVar.f29344e)) {
                                        }
                                    }
                                } else if (bVar.equals(bVar2)) {
                                    if (this.f29344e.equals(aVar.f29344e)) {
                                    }
                                }
                            }
                        }
                    }
                } else if (uri2.equals(uri)) {
                    str = this.f29341b;
                    if (str == null) {
                        if (str2 == null) {
                            size = this.f29342c;
                            if (size == null) {
                                if (size2 == null) {
                                    bVar = this.f29343d;
                                    if (bVar == null) {
                                        if (bVar2 == null) {
                                            if (this.f29344e.equals(aVar.f29344e)) {
                                            }
                                        }
                                    } else if (bVar.equals(bVar2)) {
                                        if (this.f29344e.equals(aVar.f29344e)) {
                                        }
                                    }
                                }
                            } else if (size.equals(size2)) {
                                bVar = this.f29343d;
                                if (bVar == null) {
                                    if (bVar2 == null) {
                                        if (this.f29344e.equals(aVar.f29344e)) {
                                        }
                                    }
                                } else if (bVar.equals(bVar2)) {
                                    if (this.f29344e.equals(aVar.f29344e)) {
                                    }
                                }
                            }
                        }
                    } else if (str.equals(str2)) {
                        size = this.f29342c;
                        if (size == null) {
                            if (size2 == null) {
                                bVar = this.f29343d;
                                if (bVar == null) {
                                    if (bVar2 == null) {
                                        if (this.f29344e.equals(aVar.f29344e)) {
                                        }
                                    }
                                } else if (bVar.equals(bVar2)) {
                                    if (this.f29344e.equals(aVar.f29344e)) {
                                    }
                                }
                            }
                        } else if (size.equals(size2)) {
                            bVar = this.f29343d;
                            if (bVar == null) {
                                if (bVar2 == null) {
                                    if (this.f29344e.equals(aVar.f29344e)) {
                                    }
                                }
                            } else if (bVar.equals(bVar2)) {
                                if (this.f29344e.equals(aVar.f29344e)) {
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        Uri uri = this.f29340a;
        int iHashCode2 = ((uri == null ? 0 : uri.hashCode()) ^ 1000003) * 1000003;
        String str = this.f29341b;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        Size size = this.f29342c;
        int iHashCode4 = (iHashCode3 ^ (size == null ? 0 : size.hashCode())) * 1000003;
        au.b bVar = this.f29343d;
        if (bVar != null) {
            iHashCode = bVar.hashCode();
        }
        return ((((iHashCode ^ iHashCode4) * 1000003) ^ this.f29344e.hashCode()) * 1000003) ^ (this.f29345f ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InsertImageRequest{uri=");
        sb2.append(this.f29340a);
        sb2.append(", imageId=");
        sb2.append(this.f29341b);
        sb2.append(", displaySizeHint=");
        sb2.append(this.f29342c);
        sb2.append(", target=");
        sb2.append(this.f29343d);
        sb2.append(", insertItemSource=");
        sb2.append(this.f29344e);
        sb2.append(", useDefaultImageTool=");
        return df.f.n(sb2, this.f29345f, "}");
    }
}
