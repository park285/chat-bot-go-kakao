package Bq;

import Bq.d;
import android.content.Context;
import android.net.Uri;
import iy0.s;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.EnumC3280a;
import vq.C3307e;

/* JADX INFO: renamed from: Bq.c, reason: from toString */
/* JADX INFO: compiled from: MediaStoreImageItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00192\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010)\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010-R\u001a\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b(\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010)\u001a\u0004\b/\u0010\u001dR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b5\u0010'R\u001a\u0010\f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010%\u001a\u0004\b7\u0010'R\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u0010)\u001a\u0004\b6\u0010\u001dR$\u0010>\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b.\u0010;\"\u0004\b<\u0010=R\"\u0010D\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\b8\u0010A\"\u0004\bB\u0010CR\u0011\u0010E\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b4\u0010AR\u0011\u0010F\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b0\u0010A¨\u0006G"}, d2 = {"LBq/c;", "LBq/d;", "", "id", "", "uri", "path", "displayName", "bucketDisplayName", "LBq/g;", "mediaType", "dateModified", "size", "mimeType", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LBq/g;JJLjava/lang/String;)V", "filePath", "Luq/a;", "c", "(Ljava/lang/String;)Luq/a;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "a", "(Landroid/content/Context;Landroid/net/Uri;)Luq/a;", "", "e", "(Landroid/content/Context;)Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "()J", "b", "Ljava/lang/String;", "getUri", "getPath", "l", "(Ljava/lang/String;)V", "d", "n", "f", "LBq/g;", "getMediaType", "()LBq/g;", "g", "o", "h", "getSize", "i", "j", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setGif", "(Ljava/lang/Boolean;)V", "isGif", "k", "Z", "()Z", "p", "(Z)V", "isEditedState", "isWebp", "isGifExtension", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class MediaStoreImageItem implements d {
    public static final int l = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String uri;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String path;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String displayName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String bucketDisplayName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final g mediaType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final long dateModified;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final long size;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String mimeType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Boolean isGif;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isEditedState;

    public MediaStoreImageItem(long j, String str, String str2, String str3, String str4, g gVar, long j2, long j3, String str5) {
        Intrinsics.j(str, "uri");
        Intrinsics.j(str3, "displayName");
        Intrinsics.j(str4, "bucketDisplayName");
        Intrinsics.j(gVar, "mediaType");
        Intrinsics.j(str5, "mimeType");
        this.id = j;
        this.uri = str;
        this.path = str2;
        this.displayName = str3;
        this.bucketDisplayName = str4;
        this.mediaType = gVar;
        this.dateModified = j2;
        this.size = j3;
        this.mimeType = str5;
    }

    public final EnumC3280a a(Context context, Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream;
        Object objB;
        EnumC3280a enumC3280aA;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            Result.Companion companion = Result.D;
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    try {
                        enumC3280aA = EnumC3280a.INSTANCE.a(inputStreamOpenInputStream);
                    } finally {
                    }
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.D;
                    objB = Result.b(ResultKt.a(th));
                }
            } else {
                enumC3280aA = null;
            }
            objectRef.C = enumC3280aA;
            Unit unit = Unit.a;
            CloseableKt.a(inputStreamOpenInputStream, (Throwable) null);
            objB = Result.b((EnumC3280a) objectRef.C);
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenInputStream = null;
        }
        EnumC3280a enumC3280a = (EnumC3280a) (Result.g(objB) ? null : objB);
        if (inputStreamOpenInputStream != null) {
            inputStreamOpenInputStream.close();
        }
        return enumC3280a;
    }

    @Override // Bq.d
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getDisplayName() {
        return this.displayName;
    }

    public final EnumC3280a c(String filePath) throws IOException {
        FileInputStream fileInputStream;
        Object objB;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.C = EnumC3280a.JPEG;
        try {
            fileInputStream = Result.D;
            try {
                if (filePath != null) {
                    fileInputStream = new FileInputStream(new File(filePath));
                    try {
                        objectRef.C = EnumC3280a.INSTANCE.a(fileInputStream);
                        Unit unit = Unit.a;
                        CloseableKt.a(fileInputStream, (Throwable) null);
                    } finally {
                    }
                } else {
                    fileInputStream = null;
                }
                objB = Result.b((EnumC3280a) objectRef.C);
            } catch (Throwable th) {
                th = th;
                Result.Companion companion = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        EnumC3280a enumC3280a = (EnumC3280a) (Result.g(objB) ? null : objB);
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        return enumC3280a;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getIsGif() {
        return this.isGif;
    }

    public final boolean e(Context context) {
        boolean zD0;
        Object objB;
        EnumC3280a enumC3280aA;
        Intrinsics.j(context, "context");
        Boolean bool = this.isGif;
        if (bool != null) {
            return bool.booleanValue();
        }
        C3307e c3307e = C3307e.a;
        boolean z = true;
        if (c3307e.d()) {
            String path = getPath();
            zD0 = s.J(path != null ? kotlin.io.f.x(new File(path)) : null, EnumC3280a.GIF.getExtension(), true);
        } else if (getMimeType().length() == 0) {
            String path2 = getPath();
            zD0 = s.J(path2 != null ? kotlin.io.f.x(new File(path2)) : null, EnumC3280a.GIF.getExtension(), true);
        } else {
            zD0 = StringsKt__StringsKt.d0(getMimeType(), EnumC3280a.GIF.getExtension(), true);
        }
        if (zD0) {
            this.isGif = Boolean.TRUE;
            return true;
        }
        try {
            Result.Companion companion = Result.D;
            if (c3307e.d()) {
                enumC3280aA = c(getPath());
            } else {
                Uri uri = Uri.parse(getUri());
                Intrinsics.i(uri, "parse(...)");
                enumC3280aA = a(context, uri);
            }
            if (enumC3280aA != EnumC3280a.GIF) {
                z = false;
            }
            objB = Result.b(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.g(objB)) {
            objB = bool2;
        }
        Boolean bool3 = (Boolean) objB;
        boolean zBooleanValue = bool3.booleanValue();
        this.isGif = bool3;
        return zBooleanValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaStoreImageItem)) {
            return false;
        }
        MediaStoreImageItem mediaStoreImageItem = (MediaStoreImageItem) other;
        return this.id == mediaStoreImageItem.id && Intrinsics.e(this.uri, mediaStoreImageItem.uri) && Intrinsics.e(this.path, mediaStoreImageItem.path) && Intrinsics.e(this.displayName, mediaStoreImageItem.displayName) && Intrinsics.e(this.bucketDisplayName, mediaStoreImageItem.bucketDisplayName) && this.mediaType == mediaStoreImageItem.mediaType && this.dateModified == mediaStoreImageItem.dateModified && this.size == mediaStoreImageItem.size && Intrinsics.e(this.mimeType, mediaStoreImageItem.mimeType);
    }

    public final boolean f() {
        Boolean bool = this.isGif;
        if (bool != null) {
            return bool.booleanValue();
        }
        String path = getPath();
        String strX = path != null ? kotlin.io.f.x(new File(path)) : null;
        EnumC3280a enumC3280a = EnumC3280a.GIF;
        return s.J(strX, enumC3280a.getExtension(), true) || StringsKt__StringsKt.f0(getMimeType(), enumC3280a.getExtension(), false, 2, (Object) null);
    }

    public final boolean g() {
        String path = getPath();
        String strX = path != null ? kotlin.io.f.x(new File(path)) : null;
        EnumC3280a enumC3280a = EnumC3280a.WEBP;
        return s.J(strX, enumC3280a.getExtension(), true) || StringsKt__StringsKt.f0(getMimeType(), enumC3280a.getExtension(), false, 2, (Object) null);
    }

    @Override // Bq.d
    public long getId() {
        return this.id;
    }

    @Override // Bq.d
    public g getMediaType() {
        return this.mediaType;
    }

    @Override // Bq.d
    public String getPath() {
        return this.path;
    }

    @Override // Bq.d
    public long getSize() {
        return this.size;
    }

    @Override // Bq.d
    public String getUri() {
        return this.uri;
    }

    @Override // Bq.d
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getMimeType() {
        return this.mimeType;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.id) * 31) + this.uri.hashCode()) * 31;
        String str = this.path;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.displayName.hashCode()) * 31) + this.bucketDisplayName.hashCode()) * 31) + this.mediaType.hashCode()) * 31) + Long.hashCode(this.dateModified)) * 31) + Long.hashCode(this.size)) * 31) + this.mimeType.hashCode();
    }

    @Override // Bq.d
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getIsEditedState() {
        return this.isEditedState;
    }

    @Override // Bq.d
    public Uri j() {
        return d.a.c(this);
    }

    @Override // Bq.d
    public Uri k() {
        return d.a.a(this);
    }

    @Override // Bq.d
    public void l(String str) {
        this.path = str;
    }

    @Override // Bq.d
    public String m() {
        return d.a.b(this);
    }

    @Override // Bq.d
    /* JADX INFO: renamed from: n, reason: from getter */
    public String getBucketDisplayName() {
        return this.bucketDisplayName;
    }

    @Override // Bq.d
    /* JADX INFO: renamed from: o, reason: from getter */
    public long getDateModified() {
        return this.dateModified;
    }

    public void p(boolean z) {
        this.isEditedState = z;
    }

    public String toString() {
        return "MediaStoreImageItem(id=" + this.id + ", uri=" + this.uri + ", path=" + this.path + ", displayName=" + this.displayName + ", bucketDisplayName=" + this.bucketDisplayName + ", mediaType=" + this.mediaType + ", dateModified=" + this.dateModified + ", size=" + this.size + ", mimeType=" + this.mimeType + ")";
    }
}
