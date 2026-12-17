package lf;

import z.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f27685h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f27690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f27691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f27692g;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static {
        byte b11 = (byte) (((byte) (0 | 2)) | 1);
        if (b11 == 3) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b11 & 1) == 0) {
            sb2.append(" expiresInSecs");
        }
        if ((b11 & 2) == 0) {
            sb2.append(" tokenCreationEpochInSecs");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }

    public b(String str, int i11, String str2, String str3, long j11, long j12, String str4) {
        this.f27686a = str;
        this.f27687b = i11;
        this.f27688c = str2;
        this.f27689d = str3;
        this.f27690e = j11;
        this.f27691f = j12;
        this.f27692g = str4;
    }

    public final a a() {
        a aVar = new a();
        aVar.f27677a = this.f27686a;
        aVar.f27678b = this.f27687b;
        aVar.f27679c = this.f27688c;
        aVar.f27680d = this.f27689d;
        aVar.f27681e = this.f27690e;
        aVar.f27682f = this.f27691f;
        aVar.f27683g = this.f27692g;
        aVar.f27684h = (byte) 3;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj != this) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                String str4 = bVar.f27692g;
                String str5 = bVar.f27689d;
                String str6 = bVar.f27688c;
                String str7 = bVar.f27686a;
                String str8 = this.f27686a;
                if (str8 == null) {
                    if (str7 == null) {
                        if (d.b(this.f27687b, bVar.f27687b)) {
                            str = this.f27688c;
                            if (str == null) {
                                if (str6 == null) {
                                    str2 = this.f27689d;
                                    if (str2 == null) {
                                        if (str5 == null) {
                                            if (this.f27690e == bVar.f27690e && this.f27691f == bVar.f27691f) {
                                                str3 = this.f27692g;
                                                if (str3 == null) {
                                                    if (str4 == null) {
                                                    }
                                                } else if (str3.equals(str4)) {
                                                }
                                            }
                                        }
                                    } else if (str2.equals(str5)) {
                                        if (this.f27690e == bVar.f27690e) {
                                            str3 = this.f27692g;
                                            if (str3 == null) {
                                                if (str4 == null) {
                                                }
                                            } else if (str3.equals(str4)) {
                                            }
                                        }
                                    }
                                }
                            } else if (str.equals(str6)) {
                                str2 = this.f27689d;
                                if (str2 == null) {
                                    if (str5 == null) {
                                        if (this.f27690e == bVar.f27690e) {
                                            str3 = this.f27692g;
                                            if (str3 == null) {
                                                if (str4 == null) {
                                                }
                                            } else if (str3.equals(str4)) {
                                            }
                                        }
                                    }
                                } else if (str2.equals(str5)) {
                                    if (this.f27690e == bVar.f27690e) {
                                        str3 = this.f27692g;
                                        if (str3 == null) {
                                            if (str4 == null) {
                                            }
                                        } else if (str3.equals(str4)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (str8.equals(str7)) {
                    if (d.b(this.f27687b, bVar.f27687b)) {
                        str = this.f27688c;
                        if (str == null) {
                            if (str6 == null) {
                                str2 = this.f27689d;
                                if (str2 == null) {
                                    if (str5 == null) {
                                        if (this.f27690e == bVar.f27690e) {
                                            str3 = this.f27692g;
                                            if (str3 == null) {
                                                if (str4 == null) {
                                                }
                                            } else if (str3.equals(str4)) {
                                            }
                                        }
                                    }
                                } else if (str2.equals(str5)) {
                                    if (this.f27690e == bVar.f27690e) {
                                        str3 = this.f27692g;
                                        if (str3 == null) {
                                            if (str4 == null) {
                                            }
                                        } else if (str3.equals(str4)) {
                                        }
                                    }
                                }
                            }
                        } else if (str.equals(str6)) {
                            str2 = this.f27689d;
                            if (str2 == null) {
                                if (str5 == null) {
                                    if (this.f27690e == bVar.f27690e) {
                                        str3 = this.f27692g;
                                        if (str3 == null) {
                                            if (str4 == null) {
                                            }
                                        } else if (str3.equals(str4)) {
                                        }
                                    }
                                }
                            } else if (str2.equals(str5)) {
                                if (this.f27690e == bVar.f27690e) {
                                    str3 = this.f27692g;
                                    if (str3 == null) {
                                        if (str4 == null) {
                                        }
                                    } else if (str3.equals(str4)) {
                                    }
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
        String str = this.f27686a;
        int iHashCode2 = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ d.e(this.f27687b)) * 1000003;
        String str2 = this.f27688c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f27689d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j11 = this.f27690e;
        int i11 = (iHashCode4 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f27691f;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        String str4 = this.f27692g;
        if (str4 != null) {
            iHashCode = str4.hashCode();
        }
        return iHashCode ^ i12;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb2.append(this.f27686a);
        sb2.append(", registrationStatus=");
        int i11 = this.f27687b;
        if (i11 == 1) {
            str = "ATTEMPT_MIGRATION";
        } else if (i11 == 2) {
            str = "NOT_GENERATED";
        } else if (i11 == 3) {
            str = "UNREGISTERED";
        } else if (i11 != 4) {
            str = i11 != 5 ? "null" : "REGISTER_ERROR";
        } else {
            str = "REGISTERED";
        }
        sb2.append(str);
        sb2.append(", authToken=");
        sb2.append(this.f27688c);
        sb2.append(", refreshToken=");
        sb2.append(this.f27689d);
        sb2.append(", expiresInSecs=");
        sb2.append(this.f27690e);
        sb2.append(", tokenCreationEpochInSecs=");
        sb2.append(this.f27691f);
        sb2.append(", fisError=");
        return a2.b.k(sb2, this.f27692g, "}");
    }
}
