package Bq;

import Mz0.l;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import vq.C3307e;

/* JADX INFO: compiled from: MediaStoreItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000b\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0014\u0010\u001c\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0014\u0010\u001e\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010$\u001a\u00020\u001f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0004R\u0014\u0010(\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u000b\u0082\u0001\u0002)*¨\u0006+"}, d2 = {"LBq/d;", "", "Landroid/net/Uri;", "k", "()Landroid/net/Uri;", "", "getId", "()J", "id", "", "getUri", "()Ljava/lang/String;", "uri", "getPath", "l", "(Ljava/lang/String;)V", "path", "b", "displayName", "n", "bucketDisplayName", "LBq/g;", "getMediaType", "()LBq/g;", "mediaType", "o", "dateModified", "getSize", "size", "h", "mimeType", "", "i", "()Z", "setEditedState", "(Z)V", "isEditedState", "j", "originalContentUri", "m", "extension", "LBq/c;", "LBq/e;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d {

    /* JADX INFO: compiled from: MediaStoreItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a {
        public static Uri a(d dVar) {
            String path;
            C3307e c3307e = C3307e.a;
            if (!c3307e.d() && Intrinsics.e(dVar.j().getScheme(), "file")) {
                path = dVar.j().getPath();
                if (path == null) {
                    path = "not_required";
                }
            } else {
                path = dVar.getPath();
            }
            if (!c3307e.d()) {
                return dVar.j();
            }
            if (path == null) {
                return null;
            }
            Uri uriFromFile = Uri.fromFile(new File(path));
            String scheme = uriFromFile.getScheme();
            if (scheme != null) {
                if (!Intrinsics.e(scheme, "content")) {
                    uriFromFile = dVar.j();
                }
                if (uriFromFile != null) {
                    return uriFromFile;
                }
            }
            return dVar.j();
        }

        public static String b(d dVar) {
            if (StringsKt__StringsKt.z0(dVar.h())) {
                String strD = l.d(dVar.getPath());
                return strD == null ? "" : strD;
            }
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(dVar.h());
            return extensionFromMimeType == null ? "" : extensionFromMimeType;
        }

        public static Uri c(d dVar) {
            String uri = dVar.getUri();
            if (!StringsKt__StringsKt.z0(uri)) {
                return Uri.parse(uri);
            }
            Uri uriFromFile = Uri.fromFile(new File(uri));
            Intrinsics.g(uriFromFile);
            return uriFromFile;
        }
    }

    String b();

    long getId();

    g getMediaType();

    String getPath();

    long getSize();

    String getUri();

    String h();

    boolean i();

    Uri j();

    Uri k();

    void l(String str);

    String m();

    String n();

    long o();
}
